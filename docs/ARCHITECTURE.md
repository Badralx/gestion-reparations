# Architecture du projet

Projet Maven **multi-module** construit à partir des diagrammes UML de `docs/diagrammes/`.

```
gestion-reparations/
├── pom.xml                      parent : versions + liste des modules (seul le chef le modifie)
├── reparation-common/           DTO, énumérations, Gson      (partagé serveur ET client)
├── reparation-model/            entités JPA                  (diagramme de classes 11)
├── reparation-dao/              Hibernate / JDBC, DAO        (accès MySQL)
├── reparation-service/          logique métier               (séquences 06-10, activités 03-05, 14)
├── reparation-server/           serveur web HTTP + JSON Gson (API)
└── reparation-client-swing/     interface Swing              (cas d'utilisation 01)
```

## Comment les modules communiquent

```
 Swing (client-swing) ──HTTP/JSON (Gson)──► server ──► service ──► dao ──► MySQL
          │                                    │           │          │
          └────────────── common (DTO) ────────┘           └─ model ──┘
```

- Le **client Swing** n'accède jamais à la base : il appelle le serveur via `ApiClient`.
- Le **serveur** reçoit du JSON, appelle un **service**, renvoie un **DTO** en JSON.
- Le **service** applique les règles métier dans une transaction (`JpaUtil.inTransaction`).
- Le **DAO** fait les requêtes JPQL avec Hibernate.
- Les **entités JPA ne sortent jamais du serveur** : on les convertit en DTO (`DtoMapper`).

## Exemple complet à copier : suivi client (séquence 08)

| Couche | Fichier |
|--------|---------|
| DAO | `ReparationDao.findByCodeSuivi` |
| Service | `ReparationService.consulterSuivi` |
| Serveur | `SuiviHandler` → `GET /api/suivi/{code}` |
| Client | `ApiClient.consulterSuivi` + `SuiviClientFrame` |

`AuthService.seConnecter` + `AuthHandler` + `LoginFrame` est un deuxième exemple complet.

Tout le reste est préparé : les **routes du serveur sont déjà branchées** sur les services.
Une méthode qui contient `throw new UnsupportedOperationException("TODO ...")`
répond **501 « Pas encore implémenté »** jusqu'à ce qu'elle soit codée.

## Correspondance diagrammes → code

| Diagramme | Où |
|-----------|----|
| 11 Classes | `reparation-model` (10 entités) + `reparation-common/enums` |
| 06 Connexion | `AuthService`, `AuthHandler`, `LoginFrame` |
| 07 Création réparation | `ReparationService.creerReparation`, `ReparationHandler` |
| 08 Suivi client | `ReparationService.consulterSuivi`, `SuiviHandler`, `SuiviClientFrame` |
| 03 / 09 Paiement | `PaiementService`, `PaiementHandler` |
| 04 Caisse | `CaisseService`, `CaisseHandler`, `BoutiqueHandler` (vue propriétaire) |
| 05 / 10 Prêts | `PretService`, `PretHandler` |
| 12 / 13 / 14 États | `Reparation.getEtat()`, `ReparationService.changerEtatAppareil` |

## Répartition proposée (par fonctionnalité, de la base de données à l'écran)

Chacun code **sa fonctionnalité dans toutes les couches** (service + client Swing),
ce qui évite que deux personnes modifient le même fichier.

| Qui | Fonctionnalités | Fichiers principaux |
|-----|-----------------|---------------------|
| **Chef** | Base commune, revue des PR, `pom.xml` | `common`, `model`, `dao`, `JsonHandler` |
| **Marwan** | Connexion, nouveau mot de passe, boutique, comptes réparateurs | `AuthService`, `BoutiqueService`, `LoginFrame`, onglets Boutique/Réparateurs de `ProprietaireFrame` |
| **Walid** | Créer / suivre une réparation, états des appareils | `ReparationService`, onglets Mes réparations / Nouvelle réparation, Réparations (propriétaire) |
| **Othmane** | Paiements, caisse, part du propriétaire | `PaiementService`, `CaisseService`, onglets Paiement / Ma caisse, Caisses / Ma part |
| **Mehdi** | Prêts et remboursements | `PretService`, onglet Prêts (réparateur et propriétaire) |

Besoin d'une nouvelle requête dans un DAO ou d'un nouveau DTO ? L'ajouter dans sa propre PR,
en le signalant au chef (fichiers partagés).

## Lancer le projet (dans Docker)

```bash
docker compose exec dev bash
mvn clean install                               # compile + tests
mvn -pl reparation-server exec:java             # terminal 1 : serveur sur :8080
mvn -pl reparation-client-swing exec:java       # terminal 2 : Swing sur http://localhost:6080
```

Les tables MySQL sont créées automatiquement par Hibernate au démarrage du serveur.

## Points À CONFIRMER (repris des diagrammes)

Marqués `À CONFIRMER` ou `TODO` dans le code : format du code de suivi, transitions d'états,
règlement en une ou plusieurs fois, acceptation d'un prêt, fréquence de calcul de la part,
nature des opérations justifiées, hachage des mots de passe, vrai jeton de session.
