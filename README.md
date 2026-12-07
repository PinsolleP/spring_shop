# TP Shop – Application de gestion d'une boutique

## 1. Présentation du projet

**TP Shop** est une application console développée avec Java et Spring Boot.

Le projet a pour objectif de permettre la gestion des articles et des catégories d'une boutique en ligne depuis une interface en ligne de commande.

L'application permet à un administrateur de consulter, créer, modifier et supprimer des articles et des catégories, tout en assurant la persistance des données dans une base de données relationnelle.

### Objectifs

- Gérer les articles d'une boutique.
- Gérer les catégories associées aux articles.
- Faciliter la consultation et la modification des données.
- Mettre en place une architecture organisée et évolutive.
- Utiliser Spring Boot et Spring Data JPA pour gérer l'accès aux données.

## 2. Fonctionnalités

L'application propose un menu interactif composé de douze choix.

### Gestion des articles

- Afficher tous les articles sans pagination.
- Afficher tous les articles avec pagination.
- Ajouter un nouvel article.
- Consulter un article à partir de son identifiant.
- Supprimer un article.
- Modifier un article existant.

### Gestion des catégories

- Ajouter une nouvelle catégorie.
- Consulter une catégorie à partir de son identifiant.
- Supprimer une catégorie.
- Modifier le nom d'une catégorie.
- Afficher toutes les catégories.

### Navigation

- Quitter l'application depuis le menu principal.

## 3. Règles de gestion

L'application applique plusieurs règles afin de garantir la cohérence des données :

- Un article est associé à une catégorie.
- Le nom d'une catégorie doit être renseigné.
- Deux catégories ne peuvent pas posséder le même nom, sans distinction entre majuscules et minuscules.
- Une catégorie ne peut pas être supprimée si des articles lui sont associés.
- La modification d'une catégorie vérifie également l'unicité de son nom.
- Les identifiants utilisés pour consulter, modifier ou supprimer des éléments doivent correspondre à des enregistrements existants.

## 4. Environnement technique

| **Technologie** | **Utilisation** |
| --------------- | --------------- |
| Java 17 | Langage de programmation |
| Spring Boot 4.2.0 | Framework applicatif |
| Spring Data JPA | Gestion de la persistance et des accès aux données |
| Hibernate | Implémentation de JPA |
| MariaDB | Base de données relationnelle |
| Gradle | Gestion des dépendances et construction du projet |
| IntelliJ IDEA | Environnement de développement |
| Git | Gestion de versions |
| GitHub | Hébergement du projet |

## 5. Installation et configuration

### Prérequis

- Java 17
- Gradle (ou utilisation du Gradle Wrapper fourni avec le projet)
- MariaDB
- Git

### Récupération du projet

```bash
git clone URL_DU_DEPOT
cd spring_shop
```

### Configuration de la base de données

Créer une base de données MariaDB destinée au projet.

Configurer ensuite la connexion à la base de données dans le fichier `application.properties` :

```properties
spring.datasource.url=jdbc:mariadb://localhost:3306/NOM_DE_LA_BASE
spring.datasource.username=root
spring.datasource.password=

spring.jpa.hibernate.ddl-auto=update
```

Les informations de connexion doivent être adaptées à l'environnement local.

### Construction du projet

Sous Windows :

```bash
gradlew.bat build
```

Sous Linux ou macOS :

```bash
./gradlew build
```

### Lancement de l'application

Sous Windows :

```bash
gradlew.bat bootRun
```

Sous Linux ou macOS :

```bash
./gradlew bootRun
```

L'application démarre dans la console et affiche le menu principal permettant d'accéder aux différentes fonctionnalités.

## 6. Architecture du projet

L'application repose sur une architecture organisée en plusieurs packages, chacun ayant une responsabilité précise.

Les principales responsabilités sont réparties entre :

- **Model** : représentation des entités métier `Article` et `Category`.
- **DAO** : accès aux données à travers les interfaces Spring Data JPA.
- **Console** : gestion du menu principal et des interactions avec l'utilisateur.
- **Utils** : outils réutilisables pour la saisie, l'affichage des tableaux et la gestion des actions.
- **Exception** : gestion des exceptions personnalisées.
- **ShopApplication** : point d'entrée de l'application et gestion de la boucle principale.

Cette organisation permet de séparer les responsabilités et de faciliter la maintenance et l'évolution du projet.

## 7. Gestion du projet

Le développement est réalisé à l'aide de Git afin de suivre les évolutions du code et de conserver un historique des modifications.

Les bonnes pratiques mises en œuvre comprennent :

- Utilisation de la programmation orientée objet.
- Séparation des responsabilités entre les différentes classes.
- Utilisation de l'injection de dépendances avec Spring.
- Utilisation des repositories Spring Data JPA pour l'accès aux données.
- Utilisation de méthodes génériques pour mutualiser certains traitements.
- Gestion des erreurs et des exceptions.
- Utilisation de conventions de nommage en anglais.
- Documentation du code avec des docstrings.
- Gestion des versions avec Git.

## 8. Contexte de réalisation

Projet réalisé dans le cadre d'un travail pratique de développement Java et Spring Boot.

**Formation :** Préparation au titre professionnel Concepteur Développeur d'Applications (CDA).