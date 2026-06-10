# BFHL API

Spring Boot REST API for the SIT API round.

## APIs

- `POST /bfhl`
- `GET /health`

## Local setup

```powershell
.\mvnw.cmd spring-boot:run
```

```powershell
.\mvnw.cmd test
```

## Environment variables

Set these values on Render:

```text
APP_FULL_NAME=your full name
APP_DOB=ddmmyyyy
APP_EMAIL=your email id
APP_ROLL_NUMBER=your roll number
```

## Render commands

```text
Build Command: sh mvnw clean package
Start Command: java -jar target/bfhl-api-0.0.1-SNAPSHOT.jar
```
