#!/bin/bash
# Script de despliegue en la instancia AWS
# Ejecutar desde tu máquina local:
#   bash scripts/deploy.sh <IP_ELASTICA> <RUTA_AL_PEM> <RUTA_AL_DUMP_SQL>
#
# Ejemplo:
#   bash scripts/deploy.sh 54.123.45.67 ~/scouteo.pem ~/club_manager_dump.sql

set -e

IP=$1
PEM=$2
DUMP=$3
REMOTE_USER="ubuntu"   # Cambia a "ec2-user" si es Amazon Linux

if [ -z "$IP" ] || [ -z "$PEM" ] || [ -z "$DUMP" ]; then
  echo "Uso: bash deploy.sh <IP> <ruta.pem> <dump.sql>"
  exit 1
fi

SSH="ssh -i $PEM -o StrictHostKeyChecking=no $REMOTE_USER@$IP"
SCP="scp -i $PEM -o StrictHostKeyChecking=no"

echo "==> [1/5] Limpiando instancia y preparando directorio..."
$SSH "sudo rm -rf ~/scouteo && mkdir -p ~/scouteo"

echo "==> [2/5] Subiendo archivos..."
$SCP Dockerfile docker-compose.yml .env "$REMOTE_USER@$IP:~/scouteo/"
$SCP "$DUMP" "$REMOTE_USER@$IP:~/scouteo/init.sql"

echo "==> [3/5] Parando contenedores anteriores (si los hay)..."
$SSH "cd ~/scouteo && docker compose down --volumes 2>/dev/null || true"

echo "==> [4/5] Construyendo y levantando servicios..."
$SSH "cd ~/scouteo && docker compose up -d --build"

echo "==> [5/5] Esperando que la API arranque..."
sleep 15
$SSH "docker compose -f ~/scouteo/docker-compose.yml ps"

echo ""
echo "✓ Despliegue completado."
echo "  API disponible en: http://$IP:8080"
echo "  Logs API: ssh -i $PEM $REMOTE_USER@$IP 'docker logs scouteo-api -f'"
echo "  Logs DB:  ssh -i $PEM $REMOTE_USER@$IP 'docker logs scouteo-db -f'"
