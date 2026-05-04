## 🚀 PostgreSQL Docker Compose Setup Guide

### 1️⃣ Create file

docker-compose.yml

docker-compose up -d

### 3️⃣ Verify Container is Running

docker ps

### 4️⃣ Access PostgreSQL inside Container

docker exec -it auth-postgres bash

### 5️⃣ Switch to postgres user

su - postgres

### 6️⃣ Open PostgreSQL shell

psql

### 7️⃣ Create Database

CREATE DATABASE authsafe;

## 🧠 Notes

* `-d` → runs container in background
* `-p 5432:5432` → allows external connection
* `--name` → avoids random container name
* No need for `sudo` inside container



