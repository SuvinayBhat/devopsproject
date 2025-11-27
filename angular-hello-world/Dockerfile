# Stage 1
FROM node:lts-alpine as build-step
RUN mkdir -p /app
WORKDIR /app
COPY package.json /app
RUN npm install --legacy-peer-deps
COPY . /app
ENV NODE_OPTIONS=--openssl-legacy-provider
RUN npm run build --prod

# Stage 2
FROM nginx:stable-alpine
COPY --from=build-step /app/dist/angular-hello-world /usr/share/nginx/html
