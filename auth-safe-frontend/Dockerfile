# Stage 1
FROM node:20 as build
WORKDIR /app

COPY package*.json ./
RUN npm install

COPY . .
RUN npm run build --prod

# Stage 2
FROM nginx:alpine

RUN rm -rf /usr/share/nginx/html/*
COPY --from=build /app/dist/authsafe/browser /usr/share/nginx/html

# fix Angular SSR naming
RUN mv /usr/share/nginx/html/index.csr.html /usr/share/nginx/html/index.html

EXPOSE 80

#   docker build -t authsafe-frontend .
#   docker run -d -p 4200:80 --name auth-frontend authsafe-frontend