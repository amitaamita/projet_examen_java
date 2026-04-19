# Tp_Gestion_Etudiant

## 📋 Description

Système complet de gestion des étudiants développé en Java avec une architecture MVC. L'application permet de gérer les informations des étudiants(Étudiant, Note, Classe, Formation, Paiement, inscrition deconnexion).
 

## 🎯 Fonctionnalités

 Opérations CRUD Intégrales : Ajouter, Modifier, Supprimer et Lister pour chaque module (Étudiant, Note, Classe, Formation, Paiement, inscrition deconnexion).

 Interface Swing Intuitive : Design gris bleu nuit avec composants JTable pour un affichage clair des données.

 Architecture MVC & DAO : Séparation stricte de l'interface, de la logique métier et de la base de données MySQL.

 Communication Socket : Serveur multi-threadé permettant des échanges de données fluides entre le client et la base de données.
## 📁 Structure du Projet


Tp_Gestion_Etudiant/
└── mvc/
    ├── src/
    │   ├── model/       # Classes métier (Etudiant, Note, Request...)
    │   ├── dao/         # Accès à la base de données (NoteDAO, AdminDAO...)
    │   ├── view/        # Interfaces Swing (NoteView, LoginView...)
    │   ├── socket/      # Logique réseau (Server, ClientHandler, Client)
    │   └── controller/  # Logique de contrôle
    ├── lib/             # Driver MySQL (mysql-connector-java)
    ├── bin/             # Fichiers .class compilés
    └── database/        # Script SQL d'importation
    └── README.md
## 🛠️ Prérequis

- **Java JDK 11** ou supérieur
- **Visual Studio Code**
- Extension : **Extension Pack for Java** (Microsoft)

## 🚀 Installation et Démarrage
crer une base de donne  ipg
### 1. Cloner le projet
```bash
1.git clone <https://github.com/amitaamita/projet_examen_java.git>
cd projet_examen_java
2. Ouvrir dans VS Code
code .
3. Compiler le projet

javac -d bin -cp "lib/*" src/Main.java src/model/*.java src/dao/*.java src/socket/*.java src/view/*.java src/controller/*.java

java -cp "bin;lib/*" socket.Server

Ctrl+Shift+B

4. Exécuter l'application

java -cp "bin;lib/*" Main

F5
 Architecture MVC





