MY_MARVIN – Jenkins as Code

📌 Description

MY_MARVIN est un projet DevOps dont l'objectif est de configurer une instance Jenkins entièrement par le code, sans aucune action manuelle.

La configuration repose sur :

- **Jenkins Configuration as Code (JCasC)** pour la configuration globale,
- **Job DSL** pour la création des jobs et dossiers,
- **Docker** pour garantir un environnement reproductible.

🧱 Technologies utilisées

- Jenkins (LTS)
- Docker / Docker Compose
- Jenkins Configuration as Code
- Job DSL
- Git

📂 Structure du projet

```
.
├── Dockerfile              # Image Jenkins personnalisée avec plugins et configuration
├── docker-compose.yml      # Orchestration Docker Compose
├── my_marvin.yml          # Configuration JCasC (utilisateurs, rôles, sécurité)
├── job_dsl.groovy         # Script Job DSL pour créer les jobs automatiquement
├── plugins.txt            # Liste des plugins Jenkins à installer
└── README.md              # Documentation du projet
```

📋 Prérequis

- Docker (version 20.10 ou supérieure)
- Docker Compose (version 2.0 ou supérieure)
- Git

🚀 Installation et démarrage

1. **Cloner le dépôt** (si applicable) :
   ```bash
   git clone <repository-url>
   cd T-DOP-502-MPL_14
   ```

2. **Créer le fichier `.env`** :
   Créez un fichier `.env` à la racine du projet avec les mots de passe des utilisateurs :
   ```env
   USER_CHOCOLATEEN_PASSWORD=votre_mot_de_passe
   USER_VAUGIE_G_PASSWORD=votre_mot_de_passe
   USER_I_DONT_KNOW_PASSWORD=votre_mot_de_passe
   USER_NASSO_PASSWORD=votre_mot_de_passe
   ```

3. **Construire et démarrer Jenkins** :
   ```bash
   docker-compose up -d --build
   ```

4. **Accéder à Jenkins** :
   Ouvrez votre navigateur et allez sur `http://localhost:8080`

5. **Se connecter** :
   Utilisez l'un des comptes configurés (voir section "Utilisateurs et rôles")

📁 Description des fichiers

### `Dockerfile`
Construit une image Jenkins personnalisée qui :
- Installe les plugins listés dans `plugins.txt`
- Copie la configuration JCasC (`my_marvin.yml`)
- Copie le script Job DSL (`job_dsl.groovy`)
- Configure la variable d'environnement `CASC_JENKINS_CONFIG` pour activer JCasC

### `docker-compose.yml`
Définit le service Jenkins avec :
- Build depuis le Dockerfile local
- Variables d'environnement chargées depuis `.env`
- Désactivation du setup wizard (`JAVA_OPTS=-Djenkins.install.runSetupWizard=false`)
- Port 8080 exposé
- Redémarrage automatique en cas d'arrêt

### `my_marvin.yml`
Configuration JCasC qui définit :
- **Message système** : "Welcome to the Chocolatine-Powered Marvin Jenkins Instance."
- **Utilisateurs locaux** : 4 utilisateurs avec leurs mots de passe (via variables d'environnement)
- **Stratégie d'autorisation** : 4 rôles avec permissions spécifiques
- **Configuration des jobs** : Référence au script Job DSL

### `job_dsl.groovy`
Script Job DSL qui crée automatiquement :
- **Dossier "Tools"** : Dossier pour organiser les outils
- **Job "Tools/clone-repository"** : Job paramétré pour cloner un dépôt Git
- **Job "Tools/SEED"** : Job qui génère dynamiquement d'autres jobs à partir de dépôts GitHub

### `plugins.txt`
Liste des plugins Jenkins nécessaires :
- `cloudbees-folder` : Gestion des dossiers
- `configuration-as-code` : Support JCasC
- `credentials` : Gestion des credentials
- `github` : Intégration GitHub
- `job-dsl` : Support Job DSL
- `role-strategy` : Gestion des rôles
- `ws-cleanup` : Nettoyage de l'espace de travail
- Et autres dépendances

👥 Utilisateurs et rôles

### Utilisateurs

| ID | Nom | Rôle |
|---|---|---|
| `chocolateen` | Hugo | admin |
| `vaugie_g` | Garance | gorilla |
| `i_dont_know` | Jeremy | ape |
| `nasso` | Nassim | assist |

### Rôles et permissions

#### 🔴 `admin` (Hugo)
- **Permissions** : `Overall/Administer`
- **Description** : Accès complet à l'instance Jenkins

#### 🟡 `gorilla` (Garance)
- **Permissions** :
  - `Overall/Read`
  - `Job/Build`, `Job/Workspace`, `Job/Read`
  - `Job/Create`, `Job/Configure`, `Job/Delete`, `Job/Move`, `Job/Cancel`
- **Description** : Groupe avec permissions complètes sur les jobs

#### 🟢 `ape` (Jeremy)
- **Permissions** :
  - `Overall/Read`
  - `Job/Build`, `Job/Workspace`, `Job/Read`
- **Description** : Équipe pédagogique avec accès en lecture et exécution

#### 🔵 `assist` (Nassim)
- **Permissions** :
  - `Overall/Read`
  - `Job/Read`, `Job/Workspace`
- **Description** : Assistant avec accès en lecture seule

💡 Utilisation

### Jobs disponibles

#### 1. `Tools/clone-repository`
Clone un dépôt Git dans l'espace de travail Jenkins.

**Paramètres** :
- `GIT_REPOSITORY_URL` : URL du dépôt Git à cloner

**Exemple** :
```
GIT_REPOSITORY_URL: https://github.com/user/repo.git
```

#### 2. `Tools/SEED`
Crée dynamiquement un nouveau job Jenkins à partir d'un dépôt GitHub.

**Paramètres** :
- `GITHUB_NAME` : Propriétaire et nom du dépôt (format : `owner/repo_name`)
- `DISPLAY_NAME` : Nom d'affichage du job créé

**Exemple** :
```
GITHUB_NAME: EpitechIT31000/chocolatine
DISPLAY_NAME: chocolatine
```

Le job créé exécutera automatiquement :
- `make fclean`
- `make`
- `make tests_run`
- `make clean`

Et sera configuré pour :
- Surveiller le dépôt toutes les minutes (`* * * * *`)
- Nettoyer l'espace de travail avant chaque build

🛠️ Commandes utiles

```bash
# Démarrer Jenkins
docker-compose up -d

# Arrêter Jenkins
docker-compose down

# Voir les logs
docker-compose logs -f jenkins

# Reconstruire l'image
docker-compose build --no-cache

# Accéder au shell du conteneur
docker exec -it jenkins bash
```

🔧 Personnalisation

### Ajouter un utilisateur

1. Modifiez `my_marvin.yml` pour ajouter l'utilisateur dans la section `securityRealm.local.users`
2. Ajoutez la variable d'environnement correspondante dans `.env`
3. Redémarrez le conteneur : `docker-compose restart`

### Ajouter un plugin

1. Ajoutez le nom du plugin dans `plugins.txt`
2. Reconstruisez l'image : `docker-compose build`
3. Redémarrez : `docker-compose up -d`

### Modifier les jobs

1. Modifiez `job_dsl.groovy` selon vos besoins
2. Redémarrez Jenkins pour que les changements soient pris en compte

📝 Notes

- Le setup wizard est désactivé, la configuration se fait entièrement via JCasC
- Les mots de passe sont stockés dans `.env` (ne pas commiter ce fichier !)
- Les jobs sont créés automatiquement au démarrage de Jenkins via Job DSL
- L'URL de Jenkins est configurée pour `http://localhost:8080/` dans `my_marvin.yml`

🔒 Sécurité

⚠️ **Important** : 
- Ne commitez jamais le fichier `.env` contenant les mots de passe
- Ajoutez `.env` à votre `.gitignore`
- Utilisez des mots de passe forts en production
- En production, utilisez des secrets managers plutôt que des fichiers `.env`

📚 Ressources

- [Jenkins Configuration as Code](https://www.jenkins.io/projects/jcasc/)
- [Job DSL Plugin](https://github.com/jenkinsci/job-dsl-plugin)
- [Jenkins Docker](https://github.com/jenkinsci/docker)
