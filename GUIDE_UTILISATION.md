# 🔐 Système d'Authentification et Messagerie

## 📋 Fonctionnalités ajoutées

### ✅ Authentification
- Base de données utilisateurs dans `server/users.txt`
- Vérification username/password au moment de la connexion
- Refus automatique des mauvais identifiants

### ✅ Communication Continue
- Échange de messages bidirectionnel en temps réel
- Le serveur et le client peuvent envoyer/recevoir simultanément
- Threads séparés pour l'envoi et la réception

## 👥 Comptes disponibles

Fichier: `server/users.txt`
```
admin:admin123
user1:password1
user2:password2
gael:monpass
test:test123
```

## 🚀 Utilisation

### 1. Démarrer le serveur

```bash
cd server/src
javac Main.java
java Main
```

Le serveur:
- Charge les utilisateurs depuis `users.txt`
- Écoute sur le port 8000
- Attend les connexions clients

### 2. Démarrer le client

```bash
cd client/src
javac Main.java
java Main
```

Le client demande:
1. **Adresse du serveur** (par défaut: localhost)
2. **Port** (par défaut: 8000)
3. **Nom d'utilisateur**
4. **Mot de passe**

### 3. Communication

Une fois authentifié:
- Tapez votre message et appuyez sur Entrée
- Le serveur le reçoit et peut répondre
- Les messages s'affichent en temps réel
- Tapez `EXIT` pour se déconnecter

## 📝 Exemple de session

**Serveur:**
```
=== SERVEUR DE MESSAGERIE ===
Serveur demarre sur le port 8000...
Utilisateurs charges: 5 comptes
En attente de connexion...

Nouvelle connexion: /127.0.0.1
✓ Authentification reussie: admin

admin: Bonjour serveur!
Vous: Bonjour admin, comment puis-je vous aider?
```

**Client:**
```
=== CLIENT DE MESSAGERIE ===
Adresse du serveur [localhost]: 
Port [8000]: 

✓ Connecte au serveur localhost:8000

--- AUTHENTIFICATION ---
Nom d'utilisateur: admin
Mot de passe: admin123

✓ Authentification reussie!
=== CHAT ACTIF ===
(Tapez 'EXIT' pour quitter)

Vous: Bonjour serveur!
Serveur: Bonjour admin, comment puis-je vous aider?
Vous: EXIT

[Deconnexion...]
```

## 🔧 Ajouter des utilisateurs

Éditez le fichier `server/users.txt`:
```
nouveau_user:son_password
```

Format: `username:password` (un par ligne)

## ⚠️ Notes importantes

- Le serveur doit être démarré AVANT le client
- Les mots de passe sont en clair (pour l'apprentissage uniquement)
- Le port 8000 doit être disponible
- Tapez `EXIT` (en majuscules) pour quitter proprement
