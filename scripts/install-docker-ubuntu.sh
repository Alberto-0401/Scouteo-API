#!/bin/bash
# Instala Docker + Docker Compose en Ubuntu 22.04/24.04
set -e

echo "==> Actualizando paquetes..."
sudo apt-get update -y

echo "==> Instalando dependencias..."
sudo apt-get install -y ca-certificates curl gnupg lsb-release

echo "==> Añadiendo clave GPG de Docker..."
sudo install -m 0755 -d /etc/apt/keyrings
curl -fsSL https://download.docker.com/linux/ubuntu/gpg | \
  sudo gpg --dearmor -o /etc/apt/keyrings/docker.gpg
sudo chmod a+r /etc/apt/keyrings/docker.gpg

echo "==> Añadiendo repositorio de Docker..."
echo \
  "deb [arch=$(dpkg --print-architecture) signed-by=/etc/apt/keyrings/docker.gpg] \
  https://download.docker.com/linux/ubuntu $(lsb_release -cs) stable" | \
  sudo tee /etc/apt/sources.list.d/docker.list > /dev/null

echo "==> Instalando Docker..."
sudo apt-get update -y
sudo apt-get install -y docker-ce docker-ce-cli containerd.io docker-compose-plugin

echo "==> Añadiendo usuario al grupo docker..."
sudo usermod -aG docker $USER

echo "==> Habilitando Docker al inicio..."
sudo systemctl enable docker
sudo systemctl start docker

echo ""
echo "✓ Docker instalado. Cierra y vuelve a conectarte por SSH para aplicar el grupo docker."
docker --version
docker compose version
