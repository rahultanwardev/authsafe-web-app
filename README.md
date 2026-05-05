# 📦 AuthSafe Docker Setup – Clean Notes

## 🔹 Step 1: Setup PostgreSQL Container

📁 **Navigate to:**

D:\User\hulk-hub\authsafe-web-app\postgres

### ▶️ Build PostgreSQL Image

docker build -t authsafe-postgres .

### ▶️ Run PostgreSQL Container

docker run -d --name auth-postgres -p 5432:5432 authsafe-postgres

### ▶️ Access PostgreSQL Inside Container

docker exec -it auth-postgres bash
su - postgres
psql

### ▶️ Create Database

CREATE DATABASE authsafe;

## 🔹 Step 2: Setup Backend Service

📁 **Navigate to:**

D:\User\hulk-hub\authsafe-web-app\auth-safe-backend

### ▶️ Build Backend Image

docker build -t authsafe-backend .

### ▶️ Run Backend Container

docker run -d -p 4300:8080 --name auth-backend authsafe-backend

## 🔹 Step 3: Setup Frontend Service

📁 **Navigate to:**

D:\User\hulk-hub\authsafe-web-app\auth-safe-frontend

### ▶️ Build Frontend Image

docker build -t authsafe-frontend .

### ▶️ Run Frontend Container

docker run -d -p 4200:80 --name auth-frontend authsafe-frontend

## ✅ Final Result

* 🗄️ PostgreSQL → running on **localhost:5432**
* ⚙️ Backend API → running on **localhost:4300**
* 🌐 Frontend App → running on **localhost:4200**

#################       Docker Hub     ##########################

1) Create Docker Hub repos
Create 2 repos in Docker Hub:

devopsrahul01/authsafe-backend
devopsrahul01/authsafe-frontend
(Keep postgres separate; in K8s you usually use Helm chart/operator/managed DB.)

2) Login once
docker login
3) Build and tag images with versions
From project root:

cd D:\User\hulk-hub\authsafe-web-app
docker build -t devopsrahul01/authsafe-backend:1.0.0 ./auth-safe-backend
docker build -t devopsrahul01/authsafe-frontend:1.0.0 ./auth-safe-frontend
Also tag latest if you want:

docker tag devopsrahul01/authsafe-backend:1.0.0 devopsrahul01/authsafe-backend:latest
docker tag devopsrahul01/authsafe-frontend:1.0.0 devopsrahul01/authsafe-frontend:latest
4) Push to Docker Hub

docker push devopsrahul01/authsafe-backend:1.0.0
docker push devopsrahul01/authsafe-frontend:1.0.0
docker push devopsrahul01/authsafe-backend:latest
docker push devopsrahul01/authsafe-frontend:latest