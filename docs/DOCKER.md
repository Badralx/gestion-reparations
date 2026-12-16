# Environnement Docker de l'équipe

Tout le monde travaille avec **le même** Java, Maven et MySQL, quel que soit son PC.

| Service | Contenu | Accès depuis le PC |
|---------|---------|--------------------|
| `dev` | Java 17, Maven 3.9, Git, client MySQL, bureau virtuel pour Swing | `docker compose exec dev bash` |
| `db` | MySQL 8.4 (Hibernate / JDBC) | `localhost:3307` |
| `adminer` | Interface web pour voir la base | http://localhost:8081 |
| Fenêtres Swing | Bureau virtuel dans le navigateur | http://localhost:6080 |
| Serveur web | Port de l'application | http://localhost:8080 |

## 1. Installer (une seule fois)

- **Docker Desktop** : https://www.docker.com/products/docker-desktop/
  (sous Windows, accepter l'activation de WSL 2 si demandé)
- **Git**

## 2. Démarrer

```bash
git clone https://github.com/Badralx/gestion-reparations.git
cd gestion-reparations
git checkout <ta-branche>

docker compose up -d --build     # la 1re fois prend quelques minutes
```

Vérifier que tout tourne : `docker compose ps`

## 3. Travailler

```bash
docker compose exec dev bash     # terminal dans le conteneur Java

# dans le conteneur :
mvn clean install                # compiler tous les modules
java -version
mysql -h db -u app -papp123 gestion_reparations   # ouvrir la base
```

Le dossier du projet est **partagé** : tu modifies le code avec ton IDE habituel
(IntelliJ, Eclipse, VS Code) sur ton PC, et tu compiles / lances dans le conteneur.

**Avec VS Code :** installer l'extension *Dev Containers*, puis
`Ctrl+Shift+P` → *Dev Containers: Reopen in Container*. VS Code travaille alors
directement dans le conteneur, avec Java déjà configuré.

## 4. Lancer une interface Swing

1. Ouvrir http://localhost:6080 dans le navigateur, cliquer sur **Connect**.
2. Dans le conteneur, lancer l'application, par exemple :
   ```bash
   mvn -pl <module-swing> exec:java -Dexec.mainClass=com.exemple.Main
   # ou
   java -jar <module-swing>/target/<application>.jar
   ```
3. La fenêtre Swing apparaît dans l'onglet du navigateur.

## 5. Connexion Hibernate / JDBC

Le conteneur `dev` fournit ces variables d'environnement :

| Variable | Valeur par défaut |
|----------|-------------------|
| `DB_URL` | `jdbc:mysql://db:3306/gestion_reparations?...` |
| `DB_USER` | `app` |
| `DB_PASSWORD` | `app123` |

**Dans le conteneur**, l'hôte de la base est `db` (port 3306).
**Depuis le PC** (IDE, DBeaver, Workbench…), c'est `localhost`, port **3307**.

Exemple pour que Hibernate utilise ces variables au lieu d'un mot de passe écrit en dur :

```java
Map<String, String> props = new HashMap<>();
props.put("jakarta.persistence.jdbc.url",
        System.getenv().getOrDefault("DB_URL", "jdbc:mysql://localhost:3307/gestion_reparations"));
props.put("jakarta.persistence.jdbc.user", System.getenv().getOrDefault("DB_USER", "app"));
props.put("jakarta.persistence.jdbc.password", System.getenv().getOrDefault("DB_PASSWORD", "app123"));

EntityManagerFactory emf = Persistence.createEntityManagerFactory("nom-de-ton-unite", props);
```

## 6. Commandes utiles

| Commande | Effet |
|----------|-------|
| `docker compose up -d` | Démarrer |
| `docker compose stop` | Arrêter (les données restent) |
| `docker compose logs -f db` | Voir les logs de MySQL |
| `docker compose up -d --build` | Reconstruire après une modification du `Dockerfile` |
| `docker compose down -v` | ⚠️ Tout supprimer, **y compris la base de données** |

## Problèmes fréquents

- **« port is already allocated »** : un autre programme (XAMPP, MySQL local…) utilise
  le port. Copier `.env.example` en `.env` et changer le port concerné.
- **`start-desktop.sh: not found` ou `\r` sous Windows** : le fichier a été converti en CRLF.
  Lancer `git config --global core.autocrlf input`, supprimer le dossier et recloner.
- **La base a gardé d'anciennes tables** : `docker compose down -v` puis `docker compose up -d`
  (attention : efface toutes les données locales).
