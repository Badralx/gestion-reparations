# Workflow de l'équipe

## Règle principale

**Personne ne pousse sur `main`.** Chaque membre travaille sur sa branche
et ouvre une Pull Request. Le chef (@Badralx) vérifie puis fusionne.

## Première fois

```bash
git clone https://github.com/Badralx/gestion-reparations.git
cd gestion-reparations
git checkout dev-membreX        # ta branche
```

## À chaque séance de travail

```bash
git checkout dev-membreX
git pull origin main            # 1. récupérer le travail validé
# ... coder ...
mvn clean install               # 2. vérifier que tout compile
git add .
git commit -m "Ajout du DAO Reparation"
git push origin dev-membreX     # 3. envoyer sur TA branche
```

Ensuite, sur GitHub : **Compare & pull request** → base `main` ← `dev-membreX`.

## Pour le chef

1. Onglet **Pull requests** → ouvrir la PR.
2. **Files changed** : relire le code.
3. **Review changes** → *Request changes* (à corriger) ou *Approve*.
4. **Merge pull request**, puis prévenir l'équipe de faire `git pull origin main`.

## Bonnes pratiques

- Petites PR, une fonctionnalité à la fois.
- Messages de commit clairs (ce qui a été fait, pas « update »).
- Ne jamais committer de mot de passe de base de données.
- Seul le chef modifie le `pom.xml` parent.
