#!/bin/bash

CONFIG_FILE="${CONFIG_FILE:-/etc/levelup_arcade_backup.env}"

if [ -f "$CONFIG_FILE" ]; then
    . "$CONFIG_FILE"
fi

FECHA=$(date +"%Y%m%d_%H%M%S")
BASE_DATOS="${DB_NAME:-levelup_arcade}"
USUARIO="${DB_USER:-root}"
DIRECTORIO_BACKUP="${BACKUP_DIR:-/var/backups/levelup_arcade}"
ARCHIVO_BACKUP="${DIRECTORIO_BACKUP}/${BASE_DATOS}_${FECHA}.sql.gz"
DIAS_RETENCION="${BACKUP_RETENTION_DAYS:-7}"

mkdir -p "$DIRECTORIO_BACKUP"

if [ -z "$DB_PASSWORD" ]; then
    echo "Error: la variable DB_PASSWORD no esta configurada."
    exit 1
fi

mysqldump -u "$USUARIO" -p"$DB_PASSWORD" "$BASE_DATOS" | gzip > "$ARCHIVO_BACKUP"

if [ ${PIPESTATUS[0]} -ne 0 ]; then
    echo "Error creando la copia de seguridad de $BASE_DATOS."
    rm -f "$ARCHIVO_BACKUP"
    exit 1
fi

find "$DIRECTORIO_BACKUP" -name "${BASE_DATOS}_*.sql.gz" -type f -mtime +"$DIAS_RETENCION" -delete

echo "Backup creado correctamente: $ARCHIVO_BACKUP"
