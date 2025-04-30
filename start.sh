#!/bin/bash
echo "Parando e removendo containers antigos..."
docker compose down || true

echo "deb http://apt.postgresql.org/pub/repos/apt $(lsb_release -cs)-pgdg main" | sudo tee /etc/apt/sources.list.d/pgdg.list

wget --quiet -O - https://www.postgresql.org/media/keys/ACCC4CF8.asc | sudo gpg --dearmor -o /usr/share/keyrings/postgresql-keyring.gpg

echo "Construindo a imagem do backend..."
docker build -t backend-imobiliaria:latest .

echo "Subindo os containers..."
docker compose up --build --force-recreate --remove-orphans -d

echo "Containers rodando!"
docker ps