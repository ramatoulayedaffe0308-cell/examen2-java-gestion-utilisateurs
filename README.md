# Gestion des utilisateurs et des rôles

Application Java permettant de gérer des utilisateurs et leurs rôles à l'aide de Java, JDBC et MySQL.

## Fonctionnalités

- Ajouter un rôle
- Ajouter un utilisateur
- Supprimer un rôle
- Calculer la moyenne d'âge des utilisateurs
- Afficher l'utilisateur le plus âgé
- Afficher les utilisateurs selon leur rôle

## Technologies utilisées

- Java
- JDBC
- MySQL
- IntelliJ IDEA

## Architecture du projet

Le projet est organisé en plusieurs packages :

### DAO

Contient les classes responsables de l'accès à la base de données :

- `Connection`
- `RoleDAO`
- `UtilisateurDAO`

### Models

Contient les modèles de données :

- `Role`
- `Utilisateur`

### Repositories

Contient la logique du menu :

- `Interface`
- `MenuImplementation`

### Main

La classe `Main` constitue le point d'entrée de l'application.

## Base de données

La base de données contient notamment les tables :

- `role`
- `utilisateur`

La table `utilisateur` est liée à la table `role` grâce à la clé étrangère `idRole`.

## Exemple

Le menu principal permet d'effectuer les opérations suivantes :

1. Ajouter un rôle
2. Ajouter un utilisateur
3. Supprimer un rôle
4. Afficher la moyenne d'âge
5. Afficher l'utilisateur le plus âgé
6. Afficher les utilisateurs par rôle
7. Quitter

## Auteur

**Ramatoulaye Daffe**