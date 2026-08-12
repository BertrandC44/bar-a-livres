# Install et lancement du front en local
## Pré-requis: node v24+ 
```
cd ./front/bar-a-livre-front
```
## si PC entreprise
```
npm config set strict-ssl false
```
## puis
```
npm i
ng serve

```



# Install et lancement du back
## Pré-requis: jdk 21
```
cd ./back
.\set-env.ps1
```
## Pour recompiler le back après une modif
```
.\gradlew clean build -x test

```
.\gradlew.bat bootRun

#Setup base de données
## Pré-requis SQL SERVER
Executer dans la base les scripts Init_DB.sql et 1-migration.sql présent dans ./back/src/main/ressources/Script_bdd


# Documentation APi Swagger
http://localhost:8080/swagger-ui/index.html*

# Docker
Lancer Docker Desktop

## Depuis la racine
(docker compose down au besoin)
docker compose build --no-cache
docker compose up -d

## Logs de l'appli
docker ps
docker logs -f baralivres-api

http://localhost:80