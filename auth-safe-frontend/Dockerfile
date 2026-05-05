# Stage 1
FROM node:20 as build
WORKDIR /app

COPY package*.json ./
RUN npm install

COPY . .
RUN npm run build --prod

# Stage 2
FROM nginx:alpine

ENV API_URL=http://localhost:8200/api

RUN rm -rf /usr/share/nginx/html/*
COPY --from=build /app/dist/authsafe/browser /usr/share/nginx/html
COPY docker-entrypoint.sh /docker-entrypoint.sh
RUN chmod +x /docker-entrypoint.sh

# fix Angular SSR naming
RUN mv /usr/share/nginx/html/index.csr.html /usr/share/nginx/html/index.html

EXPOSE 80

ENTRYPOINT ["/docker-entrypoint.sh"]

#   docker build -t authsafe-frontend .
#   docker run -d -p 4200:80 --name auth-frontend authsafe-frontend