# Fase 6 - Backup automatico en Ubuntu

## Script

El script esta en:

`scripts/backup_levelup_arcade.sh`

Hace una copia comprimida de la base de datos `levelup_arcade` usando `mysqldump` y borra backups antiguos pasados 7 dias.

## Instalacion en Ubuntu

Copiar el script al servidor:

```bash
sudo mkdir -p /opt/levelup_arcade
sudo cp backup_levelup_arcade.sh /opt/levelup_arcade/backup_levelup_arcade.sh
sudo chmod +x /opt/levelup_arcade/backup_levelup_arcade.sh
```

Crear un archivo de variables protegido:

```bash
sudo nano /etc/levelup_arcade_backup.env
```

Contenido:

```bash
DB_NAME=levelup_arcade
DB_USER=root
DB_PASSWORD=tu_password_mysql
BACKUP_DIR=/var/backups/levelup_arcade
BACKUP_RETENTION_DAYS=7
```

Proteger el archivo:

```bash
sudo chmod 600 /etc/levelup_arcade_backup.env
```

## Programar cron

Editar cron:

```bash
sudo crontab -e
```

Ejecutar todos los dias a las 02:00:

```bash
0 2 * * * /opt/levelup_arcade/backup_levelup_arcade.sh >> /var/log/levelup_arcade_backup.log 2>&1
```

## Comprobar el backup

```bash
ls -lh /var/backups/levelup_arcade
tail -n 20 /var/log/levelup_arcade_backup.log
```

## Restaurar una copia

```bash
gunzip < /var/backups/levelup_arcade/levelup_arcade_YYYYMMDD_HHMMSS.sql.gz | mysql -u root -p levelup_arcade
```
