# 📦 AuthSafe Docker Setup – Clean Notes

## 🔹 Step 1: Setup PostgreSQL Container

📁 **Navigate to:**

```
D:\User\hulk-hub\authsafe-web-app\postgres
```

### ▶️ Build PostgreSQL Image

```
docker build -t authsafe-postgres .
```

### ▶️ Run PostgreSQL Container

```
docker run -d --name auth-postgres -p 5432:5432 authsafe-postgres
```

### ▶️ Access PostgreSQL Inside Container

```
docker exec -it auth-postgres bash
su - postgres
psql
```

### ▶️ Create Database

```
CREATE DATABASE authsafe;
```

---

## 🔹 Step 2: Setup Backend Service

📁 **Navigate to:**

```
D:\User\hulk-hub\authsafe-web-app\auth-safe-backend
```

### ▶️ Build Backend Image

```
docker build -t authsafe-backend .
```

### ▶️ Run Backend Container

```
docker run -d -p 4300:8080 --name auth-backend authsafe-backend
```

---

## 🔹 Step 3: Setup Frontend Service

📁 **Navigate to:**

```
D:\User\hulk-hub\authsafe-web-app\auth-safe-frontend
```

### ▶️ Build Frontend Image

```
docker build -t authsafe-frontend .
```

### ▶️ Run Frontend Container

```
docker run -d -p 4200:80 --name auth-frontend authsafe-frontend
```

---

## ✅ Final Result

* 🗄️ PostgreSQL → running on **localhost:5432**
* ⚙️ Backend API → running on **localhost:4300**
* 🌐 Frontend App → running on **localhost:4200**
