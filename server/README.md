# Projet Serveur Socket

## Description
Serveur Java utilisant les sockets TCP pour communiquer avec des clients.

## Compilation
```bash
cd server/src
javac Server.java
```

## Exécution
```bash
cd server/src
java Server
```

Le serveur démarre sur le port **8080** et attend les connexions des clients.

## Fonctionnalités
- Accepte les connexions client
- Reçoit les messages des clients
- Renvoie un écho des messages reçus
- Se ferme proprement quand le client envoie "exit"
