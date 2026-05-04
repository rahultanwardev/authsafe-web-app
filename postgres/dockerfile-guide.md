## 🚀 Steps to Create and Run PostgreSQL Docker Container (and create DB manually)

### 1️⃣ Build Docker Image

docker build -t authsafe-postgres .

### 2️⃣ Run Container (with name and port)

docker run -d --name auth-postgres -p 5432:5432 authsafe-postgres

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



