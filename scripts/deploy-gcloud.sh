#!/bin/bash
# Deploy de Scouteo API en Google Cloud Run
#
# Requisitos previos:
#   - gcloud CLI instalado y autenticado: gcloud auth login
#   - Docker corriendo en local
#   - Proyecto creado en Google Cloud
#
# Uso:
#   bash scripts/deploy-gcloud.sh <PROJECT_ID> [REGION]
#
# Ejemplo:
#   bash scripts/deploy-gcloud.sh mi-proyecto-gcp europe-west1

set -e

PROJECT_ID=$1
REGION=${2:-europe-west1}
SERVICE_NAME="scouteo-api"
IMAGE="gcr.io/$PROJECT_ID/$SERVICE_NAME"

if [ -z "$PROJECT_ID" ]; then
  echo "Uso: bash scripts/deploy-gcloud.sh <PROJECT_ID> [REGION]"
  echo "Ejemplo: bash scripts/deploy-gcloud.sh mi-proyecto europe-west1"
  exit 1
fi

echo "==> [1/5] Compilando JAR..."
mvn clean package -DskipTests

echo "==> [2/5] Construyendo imagen Docker..."
docker build -t "$IMAGE" .

echo "==> [3/5] Configurando proyecto gcloud..."
gcloud config set project "$PROJECT_ID"
gcloud auth configure-docker --quiet

echo "==> [4/5] Subiendo imagen a Container Registry..."
docker push "$IMAGE"

echo "==> [5/5] Desplegando en Cloud Run..."
# SPRING_DATASOURCE_URL formato Supabase:
#   jdbc:postgresql://db.<ref>.supabase.co:5432/postgres
#
# Puedes pasar las variables aqui directamente o usar Secret Manager:
#   gcloud secrets create scouteo-db-url --data-file=-
gcloud run deploy "$SERVICE_NAME" \
  --image "$IMAGE" \
  --platform managed \
  --region "$REGION" \
  --port 8080 \
  --memory 512Mi \
  --cpu 1 \
  --min-instances 0 \
  --max-instances 3 \
  --set-env-vars "SPRING_PROFILES_ACTIVE=prod" \
  --set-env-vars "SPRING_DATASOURCE_URL=${SPRING_DATASOURCE_URL}" \
  --set-env-vars "SPRING_DATASOURCE_USERNAME=${SPRING_DATASOURCE_USERNAME}" \
  --set-env-vars "SPRING_DATASOURCE_PASSWORD=${SPRING_DATASOURCE_PASSWORD}" \
  --set-env-vars "JWT_SECRET=${JWT_SECRET}" \
  --allow-unauthenticated

echo ""
echo "✓ Despliegue completado."
URL=$(gcloud run services describe "$SERVICE_NAME" --region "$REGION" --format "value(status.url)")
echo "  API disponible en: $URL"
echo ""
echo "  Logs en tiempo real:"
echo "  gcloud run services logs tail $SERVICE_NAME --region $REGION"
