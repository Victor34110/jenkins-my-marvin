<p align="center">
  <img src="https://img.shields.io/badge/Jenkins-LTS-red?style=for-the-badge&logo=jenkins&logoColor=white" />
  <img src="https://img.shields.io/badge/JCasC-Configuration%20as%20Code-blue?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Job%20DSL-Automation-black?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Docker-Reproducible-2496ED?style=for-the-badge&logo=docker&logoColor=white" />
</p>

<h1 align="center">🤖 MY_MARVIN — Jenkins as Code</h1>

<p align="center">
  <b>Configuration complète d’une instance Jenkins via le code : JCasC + Job DSL + Docker.</b>
</p>

---

## 📌 Description

**MY_MARVIN** est un projet DevOps dont l’objectif est de configurer une instance Jenkins **sans aucune action manuelle**.

✅ Configuration globale via **Jenkins Configuration as Code (JCasC)**  
✅ Création automatique des dossiers / jobs via **Job DSL**  
✅ Environnement reproductible via **Docker**

---

## 🛠️ Technologies

- Jenkins (LTS)
- Docker / Docker Compose
- Jenkins Configuration as Code (JCasC)
- Job DSL

---

## 📁 Structure du projet

```txt
.
├── Dockerfile
├── docker-compose.yml
├── my_marvin.yml
├── job_dsl.groovy
└── plugins.txt
```

---

## ✅ Configuration JCasC

La configuration Jenkins est centralisée dans **`my_marvin.yml`** :

- Message système :
  **"Welcome to the Chocolatine-Powered Marvin Jenkins Instance."**
- Création des utilisateurs (sans signup)
- Mise en place d’une stratégie d’autorisations **Role-Based**
- Chargement automatique du script Job DSL

⚠️ Aucun mot de passe n’est stocké en dur : ils sont récupérés via **variables d’environnement**.

---

## 👥 Utilisateurs & rôles

| ID | Nom | Rôle |
|---|---|---|
| `chocolateen` | Hugo | admin |
| `vaugie_g` | Garance | gorilla |
| `i_dont_know` | Jeremy | ape |
| `nasso` | Nassim | assist |

### Permissions (résumé)
- 🔴 **admin** : administration complète
- 🟢 **ape** : lecture + build + workspace
- 🟡 **gorilla** : permissions *ape* + gestion des jobs + cancel builds
- 🔵 **assist** : lecture uniquement (jobs + workspaces)

---

## ✅ Contraintes respectées (énoncé)

- Configuration Jenkins 100% **as code**
- Fichier unique **`my_marvin.yml`** (JCasC)
- Script unique **`job_dsl.groovy`** (Job DSL)
- Plugins strictement nécessaires
- Aucun mot de passe en dur (variables d’environnement uniquement)
- Rôles strictement demandés (admin / ape / gorilla / assist)
- Dossier `Tools` + jobs conformes aux spécifications

---

## 👤 Auteur

Victor Galian
