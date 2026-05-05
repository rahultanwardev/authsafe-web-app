FROM maven:3.9.9-eclipse-temurin-17 AS builder

WORKDIR /workspace

RUN apt-get update && apt-get install -y --no-install-recommends make && rm -rf /var/lib/apt/lists/*

COPY . .

RUN chmod +x mvnw && make build

FROM eclipse-temurin:17-jre

ARG PROJECT_NAME=authsafe-backend
ENV PROJECT_NAME=${PROJECT_NAME}
ENV PROJECT_DIR=/opt/${PROJECT_NAME}
ENV SERVER_PORT=8080
ENV DB_URL=jdbc:postgresql://host.docker.internal:5432/authsafe
ENV DB_USERNAME=postgres
ENV DB_PASSWORD=postgres
ENV JWT_SECRET=change-this-to-a-long-random-secret-key-at-least-32-bytes
ENV MASTER_PASSWORD=ChangeMeNow!

WORKDIR ${PROJECT_DIR}

COPY --from=builder /workspace/build ${PROJECT_DIR}/build

EXPOSE 8080

CMD ["sh", "-c", "java -jar /opt/${PROJECT_NAME}/build/${PROJECT_NAME}.jar"]

#   docker build -t authsafe-backend .
#   docker run -d -p 4300:8080 --name auth-backend authsafe-backend

