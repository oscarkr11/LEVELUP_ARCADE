# Fase 7 - Seguridad

## Objetivo

Se ha protegido el acceso al sistema mediante login con roles y almacenamiento seguro de contrasenas.

## Roles

- Administrador: puede realizar todas las operaciones del sistema, incluyendo crear, modificar, eliminar, gestionar usuarios, pedidos e IA.
- Empleado: solo puede consultar datos mediante las opciones de listado. Si intenta modificar datos, el sistema muestra un mensaje de permiso denegado.

## Cambios realizados

- `LoginView` ahora devuelve el usuario autenticado en lugar de solo `true` o `false`.
- `Main` pasa el usuario autenticado a `MenuPrincipal`.
- `MenuPrincipal` comprueba el rol antes de permitir operaciones de escritura.
- `UsuarioDAO` autentica por username y verifica la contrasena con hash.
- `PasswordService` genera hashes PBKDF2 con salt aleatorio.

## Seguridad de contrasenas

Las contrasenas nuevas se guardan con este formato:

```text
pbkdf2$iteraciones$salt$hash
```

No se guarda la contrasena real en texto plano.

## Migracion

Si hay usuarios antiguos con contrasenas en texto plano, el sistema permite el primer login correcto y actualiza automaticamente la contrasena a hash seguro.

## Base de datos

Ejecutar el script:

```sql
sql/fase7_seguridad.sql
```

Esto amplia la columna `password` para que quepan los hashes.
