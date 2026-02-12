# Projet Socket Client-Serveur Java

Application client-serveur utilisant les sockets TCP en Java.

## Structure du projet
```
SOCKET_PROJECT/
├── server/
│   ├── src/
│   │   └── Server.java
│   └── README.md
└── client/
    ├── src/
    │   └── Client.java
    └── README.md
```

## Démarrage rapide

### 1. Compiler les projets
```bash
# Compiler le serveur
cd server/src
javac Server.java

# Compiler le client
cd ../../client/src
javac Client.java
```

### 2. Exécuter l'application

**Terminal 1 - Serveur :**
```bash
cd server/src
java Server
```

**Terminal 2 - Client :**
```bash
cd client/src
java Client
```

### 3. Tester la communication
- Dans le terminal client, tapez des messages
- Le serveur reçoit et renvoie un écho
- Tapez "exit" pour terminer

## Configuration
- **Port par défaut :** 8080
- **Adresse serveur :** 127.0.0.1 (localhost)

## Technologies
- Java SE
- Sockets TCP (java.net.Socket, java.net.ServerSocket)
- I/O Streams (BufferedReader, PrintWriter)
