# 📦 AuthSafe Docker Setup – Clean Notes

## 🔹 Step 1: Setup PostgreSQL Container

D:\User\hulk-hub\authsafe-web-app\postgres
docker build -t authsafe-postgres .
docker run -d --name auth-postgres -p 5432:5432 authsafe-postgres
docker exec -it auth-postgres bash
su - postgres
psql
CREATE DATABASE authsafe;

## 🔹 Step 2: Setup Backend Service

D:\User\hulk-hub\authsafe-web-app\auth-safe-backend
docker build -t authsafe-backend .
docker run -d -p 4300:8080 --name auth-backend authsafe-backend

## 🔹 Step 3: Setup Frontend Service

D:\User\hulk-hub\authsafe-web-app\auth-safe-frontend
docker build -t authsafe-frontend .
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