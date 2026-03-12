# Microservices de Gestion Hospitalière - Guide d'Installation (Arch Linux)

Ce projet est un système de gestion hospitalière simplifié construit avec Spring Boot et Spring Cloud.

## 1. Prérequis (Arch Linux)

Tout d'abord, assurez-vous que Java 17 et Maven sont installés.

```bash
# Installer OpenJDK 17 et Maven
sudo pacman -S jdk17-openjdk maven

# Définir Java 17 comme version par défaut si vous en avez plusieurs
sudo archlinux-java set java-17-openjdk
```

## 2. Compiler le Projet

Naviguez à la racine du projet et compilez tous les modules :

```bash
mvn clean install -DskipTests
```

## 3. Démarrage des Services

Vous devez démarrer les services dans un ordre spécifique. Ouvrez une nouvelle fenêtre de terminal pour chaque service (ou utilisez des processus en arrière-plan).

### Étape A : Infrastructure (Indispensable en premier)

1. **Serveur de Configuration** (Config Server - Configuration centralisée)
   ```bash
   cd config-server
   mvn spring-boot:run
   ```
   *Attendez de voir "Started ConfigServerApplication" (généralement sur le port 8888).*

2. **Serveur de Découverte** (Discovery Server - Serveur Eureka)
   ```bash
   cd discovery-server
   mvn spring-boot:run
   ```
   *Attendez de voir "Started DiscoveryServerApplication" (généralement sur le port 8761).*

3. **Passerelle API** (API Gateway)
   ```bash
   cd api-gateway
   mvn spring-boot:run
   ```
   *Port 8080.*

### Étape B : Services Métiers

Vous pouvez maintenant démarrer le reste dans n'importe quel ordre :

4. **Service Patient** (Port 8081)
   ```bash
   cd patient-service
   mvn spring-boot:run
   ```

5. **Service Rendez-vous** (Appointment Service - Port 8082)
   ```bash
   cd appointment-service
   mvn spring-boot:run
   ```

6. **Service Dossier Médical** (Medical Record Service - Port 8083)
   ```bash
   cd medical-record-service && mvn spring-boot:run
   ```

7. **Interface Utilisateur** (Hospital UI - Port 8084)
   ```bash
   cd hospital-ui && mvn spring-boot:run
   ```

## 4. Vérification

- **Tableau de bord Eureka** : [http://localhost:8761](http://localhost:8761)
- **Interface Web** : [http://localhost:8084](http://localhost:8084) (Tableau de bord complet)

- **Points d'entrée de la passerelle API** :
  - Patients : `GET http://localhost:8080/api/patients`
  - Rendez-vous : `GET http://localhost:8080/api/appointments`
  - Dossiers : `GET http://localhost:8080/api/medical-records`

## 5. Tests de Résilience
Si vous arrêtez le `patient-service` et essayez de créer un rendez-vous, le `appointment-service` déclenchera son **Disjoncteur (Circuit Breaker)** et renverra une réponse en "mode dégradé" (Patient : Indisponible) au lieu de planter.
