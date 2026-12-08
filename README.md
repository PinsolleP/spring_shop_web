# Spring MVC – Gestion d'articles

## 1. Présentation du projet

Ce projet consiste à développer une application web côté serveur permettant la gestion d'articles à l'aide de Spring Boot et Spring MVC.

L'application permettra de gérer un catalogue d'articles, de consulter les produits, de les rechercher et de les organiser par catégories. Elle intégrera également un système de panier permettant de préparer une commande sans authentification.

Le projet est réalisé dans le cadre d'un apprentissage de Spring MVC, en suivant les étapes du cours.

## 2. Technologies utilisées

- **Java 17**
- **Spring Boot 4**
- **Spring MVC**
- **Spring Data JPA**
- **Hibernate**
- **Maven**
- **MariaDB**
- **Thymeleaf**
- **Lombok**
- **Bootstrap**
- **IntelliJ IDEA**

## 3. Fonctionnalités prévues

### Gestion des articles

- Ajouter un article.
- Consulter un article.
- Modifier un article.
- Supprimer un article.
- Afficher la liste des articles avec pagination.
- Rechercher des articles à partir d'un mot-clé.

Chaque article possède les informations suivantes :
- Identifiant.
- Nom.
- Marque.
- Prix.

### Gestion des catégories

- Ajouter des catégories en base de données.
- Afficher la liste des catégories.
- Afficher les articles associés à une catégorie.
- Conserver le système de pagination lors de l'affichage des articles d'une catégorie.

### Gestion du panier

- Ajouter des articles au panier.
- Consulter le contenu du panier à tout moment.
- Préparer le passage d'une commande.

La gestion du panier sera réalisée sans authentification.

## 4. Architecture du projet

Le projet adoptera une architecture organisée en différentes couches :

- **Entities** : représentation des entités persistées en base de données.
- **DAO / Repository** : accès aux données avec Spring Data JPA.
- **Controller** : gestion des requêtes HTTP avec Spring MVC.
- **Service** : gestion de la logique métier.
- **Templates** : pages HTML générées avec Thymeleaf.
- **Static** : ressources CSS, JavaScript et images.

## 5. Gestion des utilisateurs

Pour cette première version, l'application sera utilisée avec les droits d'un administrateur.

La distinction entre les rôles ADMIN et USER ainsi que la gestion des autorisations avec Spring Security sont reportées à une évolution ultérieure.

Aucune authentification ne sera mise en place dans cette version.

## 6. Progression du projet

Le développement suivra progressivement les étapes du cours :

1. Création et configuration du projet Spring Boot.
2. Configuration de la connexion à MariaDB.
3. Création des entités JPA.
4. Vérification de la génération des tables en base de données.
5. Création des interfaces Repository.
6. Insertion de données de test.
7. Mise en place de la couche web avec Spring MVC et Thymeleaf.
8. Développement des fonctionnalités de gestion des articles.
9. Ajout de la pagination et de la recherche.
10. Intégration de la gestion des catégories.
11. Intégration du panier.

Chaque étape sera testée et validée avant de passer à la suivante.

## 7. Objectifs pédagogiques

Ce projet a pour objectif de mettre en pratique les concepts suivants :

- Comprendre l'architecture MVC.
- Maîtriser le fonctionnement des contrôleurs Spring MVC.
- Manipuler les requêtes HTTP GET et POST.
- Utiliser Thymeleaf pour générer des pages HTML dynamiques.
- Gérer les formulaires et les données utilisateur.
- Utiliser Spring Data JPA pour manipuler les données.
- Mettre en place une pagination et une recherche.
- Comprendre la gestion d'une session HTTP pour le panier.

---

*Projet pédagogique réalisé dans le cadre de l'apprentissage de Spring MVC.*