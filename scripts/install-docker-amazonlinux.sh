#!/bin/bash
# Instala Docker + Docker Compose en Amazon Linux 2023
set -e

echo "==> Actualizando paquetes..."
sudo dnf update -y

echo "==> Instalando Docker..."
sudo dnf install -y docker

echo "==> Instalando Docker Compose plugin..."
COMPOSE_VERSION=$(curl -s https://api.github.com/repos/docker/compose/releases/latest | grep tag_name | cut -d'"' -f4)
sudo mkdir -p /usr/local/lib/docker/cli-plugins
sudo curl -SL "https://github.com/docker/compose/releases/download/${COMPOSE_VERSION}/docker-compose-linux-x86_64" \
  -o /usr/local/lib/docker/cli-plugins/docker-compose
sudo chmod +x /usr/local/lib/docker/cli-plugins/docker-compose

echo "==> Añadiendo usuario al grupo docker..."
sudo usermod -aG docker $USER

echo "==> Habilitando Docker al inicio..."
sudo systemctl enable docker
sudo systemctl start docker

echo ""
echo "✓ Docker instalado. Cierra y vuelve a conectarte por SSH para aplicar el grupo docker."
docker --version
docker compose version
