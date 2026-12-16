# Plateforme de gestion et de suivi des réparations

Projet Java — Maven multi-module, ORM (JPA/Hibernate), serveur web, Gson.

## Équipe

| Rôle | Membre | Branche |
|------|--------|---------|
| Chef de projet | @Badralx | `main` (validation) |
| Développeur 1 | _à compléter_ | `Marwan` |
| Développeur 2 | _à compléter_ | `Walid` |
| Développeur 3 | _à compléter_ | `Othmane` |
| Développeur 4 | _à compléter_ | `Mehdi` |

## Conception

| # | Diagramme |
|---|-----------|
| 01 | [Cas d'utilisation](docs/diagrammes/01-cas-utilisation.png) |
| 02 | [Activité — Création d'une réparation](docs/diagrammes/02-activite-creation-reparation.png) |
| 03 | [Activité — Enregistrement d'un paiement](docs/diagrammes/03-activite-paiement.png) |
| 04 | [Activité — Gestion de la caisse](docs/diagrammes/04-activite-caisse.png) |
| 05 | [Activité — Prêts et remboursements](docs/diagrammes/05-activite-prets.png) |
| 06 | [Séquence — Connexion](docs/diagrammes/06-sequence-connexion.png) |
| 07 | [Séquence — Création d'une réparation](docs/diagrammes/07-sequence-creation-reparation.png) |
| 08 | [Séquence — Suivi par le client](docs/diagrammes/08-sequence-suivi-client.png) |
| 09 | [Séquence — Enregistrement d'un paiement](docs/diagrammes/09-sequence-paiement.png) |
| 10 | [Séquence — Prêt et remboursement](docs/diagrammes/10-sequence-pret-remboursement.png) |
| 11 | [Diagramme de classes](docs/diagrammes/11-diagramme-classes.png) |
| 12 | [États — Appareil](docs/diagrammes/12-etats-appareil.png) |
| 13 | [États — Réparation](docs/diagrammes/13-etats-reparation.png) |
| 14 | [Activité — Suivi et mise à jour des états](docs/diagrammes/14-activite-suivi-etats.png) |

## Architecture

Projet Maven multi-module (`common`, `model`, `dao`, `service`, `server`, `client-swing`) : voir [docs/ARCHITECTURE.md](docs/ARCHITECTURE.md) pour la structure, les exemples à copier et la répartition du travail.

## Environnement de développement (Docker)

Java 17, Maven, MySQL et l'affichage Swing dans un seul environnement : voir [docs/DOCKER.md](docs/DOCKER.md).

```bash
docker compose up -d --build
docker compose exec dev bash
```

## Règles de travail

Personne ne pousse directement sur `main`. Voir [CONTRIBUTING.md](CONTRIBUTING.md).
