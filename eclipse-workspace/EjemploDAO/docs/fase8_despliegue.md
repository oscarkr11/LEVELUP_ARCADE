# Fase 8 - Despliegue

## Objetivo

Preparar el sistema para ejecutarlo fuera de Eclipse mediante un archivo `.jar` ejecutable.

## Archivo generado

Se ha generado:

```text
dist/LevelUpArcade.jar
```

El JAR incluye:

- Clases compiladas del proyecto.
- Manifest con `Main-Class: Main`.
- Driver MySQL integrado para facilitar la ejecucion en otro equipo.

## Comando de ejecucion

```bash
java -jar LevelUpArcade.jar
```

## Verificacion realizada

Se ha ejecutado el JAR desde la carpeta del proyecto, fuera de Eclipse:

```bash
java -jar dist/LevelUpArcade.jar
```

Resultado observado:

```text
===== LOGIN =====
Usuario:
Password:
Usuario o password incorrectos
Acceso denegado
```

Esto confirma que el JAR arranca correctamente y llega al login. Para una prueba completa se necesita que exista un usuario real en la base de datos MySQL.

## Entregables

- `dist/LevelUpArcade.jar`
- `dist/ejecutar_levelup_arcade.bat`
- `docs/manual_usuario_fase8.md`
