# 🏋️ Gym Management System — Desktop

> Application de bureau Java (Swing) pour la gestion complète d'une salle de sport, développée dans le cadre du module **POO Java** — Licence 3 DAR.

---

## 📋 Table des matières

- [Aperçu](#-aperçu)
- [Fonctionnalités](#-fonctionnalités)
- [Architecture](#-architecture)
- [Technologies](#-technologies)
- [Prérequis](#-prérequis)
- [Installation](#-installation)
- [Configuration de la base de données](#-configuration-de-la-base-de-données)
- [Lancement](#-lancement)
- [Structure du projet](#-structure-du-projet)
- [Rôles et permissions](#-rôles-et-permissions)
- [Auteur](#-auteur)

---

## 🎯 Aperçu

**Gym Management System** est une application desktop conçue pour faciliter la gestion quotidienne d'une salle de sport. Elle offre une interface graphique intuitive construite avec **Java Swing** et repose sur une base de données **MySQL** pour la persistance des données.

L'application suit le pattern **MVC (Modèle-Vue-Contrôleur)** et intègre une architecture en couches (DAO, Service, Controller, View) assurant une séparation claire des responsabilités.

---

## ✨ Fonctionnalités

### 🔐 Authentification
- Connexion sécurisée avec identifiant et mot de passe
- Redirection automatique vers le tableau de bord correspondant au rôle de l'utilisateur

### 👥 Gestion des clients
- **Ajouter** un nouveau client (nom, prénom, adresse, email, téléphone, date d'anniversaire, sexe, numéro de passeport)
- **Modifier** les informations d'un client existant
- **Supprimer** un client
- **Activer / Désactiver** un client
- Affichage sous forme de tableau interactif

### 📊 Gestion des abonnements
- Types d'abonnements : **Mensuel**, **Trimestriel**, **Annuel**
- Forfaits par séances : **10**, **20**, **30** séances
- Suivi de la date d'abonnement

### 👤 Gestion des utilisateurs (staff)
- Ajouter, modifier, supprimer des utilisateurs
- Activer / Désactiver des comptes utilisateur
- Attribution de rôles : Directeur, Gérant, Réceptionniste

### 📈 Statistiques
- Graphiques circulaires (**PieChart**) pour la visualisation des données
- Tableau de bord avec indicateurs clés (nombre de clients, nombre d'utilisateurs)

---

## 🏗️ Architecture

L'application est structurée selon une **architecture en couches** :

```
┌──────────────────────────────────────┐
│              VIEW (Swing)            │  ← Interface utilisateur
├──────────────────────────────────────┤
│            CONTROLLER                │  ← Logique de contrôle
├──────────────────────────────────────┤
│             SERVICE                  │  ← Logique métier
├──────────────────────────────────────┤
│          DAO (Repository)            │  ← Accès aux données
├──────────────────────────────────────┤
│        MySQL (JDBC)                  │  ← Base de données
└──────────────────────────────────────┘
```

### Diagramme des packages

```
src/
├── entities/       →  Entités métier (Client, User, Abonnement, etc.)
├── dao/            →  Couche d'accès aux données (interfaces + implémentations MySQL)
├── service/        →  Couche métier (BusinessLayer)
├── controller/     →  Contrôleurs MVC
├── view/           →  Interfaces graphiques Swing
├── model/          →  Modèles de données pour les JTable
├── exception/      →  Exceptions personnalisées
├── utils/          →  Classes utilitaires
└── runtime/        →  Point d'entrée de l'application
```

---

## 🛠️ Technologies

| Technologie        | Version   | Utilisation                          |
|--------------------|-----------|--------------------------------------|
| **Java**           | 17        | Langage principal                    |
| **Java Swing**     | —         | Interface graphique                  |
| **MySQL**          | 8.x       | Base de données relationnelle        |
| **MySQL Connector/J** | 8.2.0 | Driver JDBC pour MySQL               |
| **Maven**          | —         | Gestion des dépendances et du build  |
| **Eclipse IDE**    | —         | Environnement de développement       |

---

## 📌 Prérequis

Avant de commencer, assurez-vous d'avoir installé :

- [x] **Java JDK 17** ou supérieur
- [x] **MySQL Server** 8.x
- [x] **Maven** (ou un IDE avec support Maven intégré)
- [x] **Eclipse IDE** (recommandé) ou IntelliJ IDEA

---

## 🚀 Installation

### 1. Cloner le dépôt

```bash
git clone https://github.com/Ibrahim-svmb/gym_management_system.git
cd gym_management_system
```

### 2. Importer dans Eclipse

1. Ouvrir **Eclipse IDE**
2. `File` → `Import` → `Existing Maven Projects`
3. Sélectionner le dossier du projet
4. Cliquer sur `Finish`

### 3. Installer les dépendances

```bash
mvn clean install
```

---

## 🗄️ Configuration de la base de données

### 1. Créer la base de données

```sql
CREATE DATABASE gymmanagementsystem;
USE gymmanagementsystem;
```

### 2. Créer les tables principales

```sql
-- Table des utilisateurs (staff)
CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role ENUM('Directeur', 'Gerant', 'Receptionniste') NOT NULL,
    statut ENUM('Activated', 'Desactivated') DEFAULT 'Activated'
);

-- Table des clients
CREATE TABLE clients (
    id_client INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    prenom VARCHAR(100) NOT NULL,
    adresse VARCHAR(255),
    email VARCHAR(150),
    telephone VARCHAR(20),
    date_anniversaire DATE,
    sexe ENUM('Homme', 'Femme') NOT NULL,
    num_passeport VARCHAR(50),
    abonnement ENUM('Mensuel', 'Trimestriel', 'Annuel', 'Dix', 'Vingt', 'Trente') NOT NULL,
    date_abonnement DATE,
    statut ENUM('Activated', 'Desactivated') DEFAULT 'Activated'
);
```

### 3. Insérer un utilisateur administrateur par défaut

```sql
INSERT INTO users (username, password, role, statut)
VALUES ('admin', 'admin123', 'Directeur', 'Activated');
```

### 4. Vérifier la connexion

La connexion à la base de données est configurée dans `src/dao/DatabaseConnection.java` :

```java
private static final String URL = "jdbc:mysql://localhost:3306/gymmanagementsystem";
private static final String USER = "root";
private static final String PASSWORD = "";
```

> ⚠️ **Important** : Modifiez les identifiants (`USER`, `PASSWORD`) selon votre configuration MySQL locale.

---

## ▶️ Lancement

### Depuis Eclipse

1. Ouvrir le fichier `src/runtime/Main.java`
2. Clic droit → `Run As` → `Java Application`

### Depuis le terminal

```bash
mvn compile exec:java -Dexec.mainClass="runtime.Main"
```

---

## 📁 Structure du projet

```
GymManagementSystem_Desktop/
│
├── pom.xml                          # Configuration Maven
├── README.md                        # Ce fichier
│
└── src/
    ├── runtime/
    │   └── Main.java                # Point d'entrée
    │
    ├── entities/                    # Entités métier
    │   ├── Client.java              # Entité Client
    │   ├── User.java                # Entité Utilisateur
    │   ├── Directeur.java           # Entité Directeur
    │   ├── Gerant.java              # Entité Gérant
    │   ├── Receptionniste.java      # Entité Réceptionniste
    │   ├── Abonnement.java          # Enum des types d'abonnement
    │   ├── Seance.java              # Enum des séances
    │   ├── Sexe.java                # Enum Sexe
    │   ├── Statut.java              # Enum Statut (Activated/Desactivated)
    │   ├── TypeUser.java            # Enum des rôles utilisateur
    │   └── PieChart.java            # Composant graphique circulaire
    │
    ├── dao/                         # Couche d'accès aux données
    │   ├── IRepository.java         # Interface générique CRUD
    │   ├── IClientRepository.java   # Interface spécifique Client
    │   ├── IUserRepository.java     # Interface spécifique User
    │   ├── DatabaseConnection.java  # Connexion JDBC MySQL
    │   ├── Responsables.java        # Classe utilitaire DAO
    │   └── impl/
    │       ├── MySQLClientRepository.java  # Implémentation MySQL Client
    │       └── MySQLUserRepository.java    # Implémentation MySQL User
    │
    ├── service/                     # Couche métier
    │   ├── IService.java            # Interface de service
    │   └── BusinessLayer.java       # Implémentation de la logique métier
    │
    ├── controller/                  # Contrôleurs MVC
    │   ├── LoginController.java     # Contrôleur d'authentification
    │   ├── DirecteurController.java # Contrôleur du tableau de bord Directeur
    │   ├── GerantController.java    # Contrôleur du tableau de bord Gérant
    │   └── ReceptionnisteController.java  # Contrôleur du tableau de bord Réceptionniste
    │
    ├── view/                        # Interfaces graphiques (Swing)
    │   ├── LoginView.java           # Écran de connexion
    │   ├── DirecteurView.java       # Tableau de bord Directeur
    │   ├── GerantView.java          # Tableau de bord Gérant
    │   └── ReceptionnisteView.java  # Tableau de bord Réceptionniste
    │
    ├── model/                       # Modèles de données (TableModel)
    │   ├── ClientModel.java         # Modèle de table Client
    │   ├── UserModel.java           # Modèle de table User
    │   └── ModelPieChart.java       # Modèle pour le PieChart
    │
    ├── exception/                   # Exceptions personnalisées
    │   ├── ActivatedUserException.java
    │   ├── CrudOperationException.java
    │   ├── DesactivatedClientException.java
    │   └── RepositoryException.java
    │
    └── utils/
        └── Utilitaire.java          # Fonctions utilitaires
```

---

## 🔑 Rôles et permissions

| Rôle               | Gestion Clients | Gestion Utilisateurs | Statistiques | Activation/Désactivation |
|--------------------|:---------------:|:--------------------:|:------------:|:------------------------:|
| **Directeur**      | ✅              | ✅                   | ✅           | ✅                       |
| **Gérant**         | ✅              | ❌                   | ✅           | ✅                       |
| **Réceptionniste** | ✅              | ❌                   | ❌           | ❌                       |

---

## 🧩 Concepts POO appliqués

Ce projet met en pratique les principaux concepts de la **Programmation Orientée Objet** :

- **Encapsulation** — Attributs privés avec getters/setters dans toutes les entités
- **Héritage** — Hiérarchie `User` → `Directeur`, `Gerant`, `Receptionniste`
- **Polymorphisme** — Interfaces `IRepository<C>`, `IService` avec implémentations multiples
- **Abstraction** — Interfaces pour les couches DAO et Service
- **Enums** — Utilisation d'enums Java pour `Abonnement`, `Sexe`, `Statut`, `TypeUser`, `Seance`
- **Gestion des exceptions** — Exceptions personnalisées pour les opérations CRUD et métier
- **Pattern MVC** — Séparation claire Model-View-Controller
- **Pattern DAO** — Abstraction de la couche d'accès aux données
- **Generics** — Interface `IRepository<C>` avec paramètre de type générique

---

## 👨‍💻 Auteur

**Papa Ibrahima SAMB**

- 🎓 Licence 3 — Développement d'Applications Réparties (DAR)
- 📧 GitHub : [@Ibrahim-svmb](https://github.com/Ibrahim-svmb)

**Sidi Ahmed Tidjane SARR**

- 🎓 Licence 3 — Développement d'Applications Réparties (DAR)
- 📧 GitHub : [@sats0264](https://github.com/sats0264)

---

## 📄 Licence

Ce projet est développé dans un cadre académique. Tous droits réservés.

---

<p align="center">
  <i>Projet réalisé dans le cadre du cours de <b>POO Java</b> — L3 DAR</i>
</p>
