FROM postgres:17
ENV POSTGRES_USER=postgres
ENV POSTGRES_PASSWORD=postgres
ENV POSTGRES_DB=authsafe
VOLUME ["/var/lib/postgresql/data"]
EXPOSE 5432

#   docker build -t authsafe-postgres .
#   docker run -d --name auth-postgres -p 5432:5432 authsafe-postgres
#   docker exec -it auth-postgres bash
#   su - postgres
#   psql
#   CREATE DATABASE authsafe;