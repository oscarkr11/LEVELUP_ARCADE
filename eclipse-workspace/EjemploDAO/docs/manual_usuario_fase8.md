# Manual de usuario - LevelUp Arcade

## Descripcion del sistema

LevelUp Arcade es una aplicacion de consola desarrollada en Java para gestionar una tienda arcade. El sistema permite trabajar con productos, clientes, categorias, proveedores, usuarios y pedidos, conectandose a una base de datos MySQL.

Tambien incluye funcionalidades de inteligencia artificial mediante OpenRouter para ayudar en la generacion de descripciones de productos y sugerencia de categorias.

## Requisitos de instalacion

Para ejecutar la aplicacion en otro equipo se necesita:

- Java instalado.
- Servidor MySQL disponible.
- Base de datos `levelup_arcade` creada.
- Tabla `usuarios` con al menos un usuario administrador.
- Archivo ejecutable `LevelUpArcade.jar`.

Si se van a usar las funciones de IA, tambien se debe configurar la variable de entorno:

```text
OPENROUTER_API_KEY
```

## Archivo ejecutable

El ejecutable generado se encuentra en:

```text
dist/LevelUpArcade.jar
```

Tambien se incluye un archivo para ejecutarlo facilmente:

```text
dist/ejecutar_levelup_arcade.bat
```

## Ejecucion

Desde la terminal, situarse en la carpeta `dist` y ejecutar:

```bash
java -jar LevelUpArcade.jar
```

En Windows tambien se puede ejecutar:

```text
ejecutar_levelup_arcade.bat
```

## Login

Al iniciar la aplicacion aparece el login:

```text
===== LOGIN =====
Usuario:
Password:
```

El sistema comprueba el usuario en la base de datos y carga su rol.

## Roles

### Administrador

El administrador puede realizar todas las operaciones:

- Crear registros.
- Listar registros.
- Actualizar registros.
- Eliminar registros.
- Gestionar usuarios.
- Crear pedidos.
- Usar las opciones de IA.

### Empleado

El empleado solo puede consultar datos. Puede entrar en los menus y usar las opciones de listado, pero no puede crear, modificar ni eliminar informacion.

Si intenta modificar datos, el sistema muestra:

```text
No tienes permisos para realizar esta operacion.
Los empleados solo pueden consultar datos.
```

## Funcionalidades principales

### Gestion de productos

Permite:

- Anadir producto.
- Listar productos.
- Actualizar producto.
- Eliminar producto.
- Generar descripcion de producto con IA.
- Sugerir categoria para producto con IA.

Los empleados solo pueden listar productos.

### Gestion de clientes

Permite:

- Anadir cliente.
- Listar clientes.
- Actualizar cliente.
- Eliminar cliente.

Los empleados solo pueden listar clientes.

### Gestion de categorias

Permite:

- Anadir categoria.
- Listar categorias.
- Actualizar categoria.
- Eliminar categoria.

Los empleados solo pueden listar categorias.

### Gestion de proveedores

Permite:

- Anadir proveedor.
- Listar proveedores.
- Actualizar proveedor.
- Eliminar proveedor.

Los empleados solo pueden listar proveedores.

### Gestion de usuarios

Disponible solo para administradores.

Permite:

- Crear usuarios.
- Listar usuarios.
- Actualizar usuarios.
- Eliminar usuarios.

Los roles disponibles son:

```text
ADMINISTRADOR
EMPLEADO
```

### Gestion de pedidos

Disponible solo para administradores.

Permite crear pedidos indicando:

- ID del cliente.
- Total del pedido.

La fecha se registra automaticamente con la fecha actual.

## Seguridad

Las contrasenas se guardan con hash PBKDF2, no en texto plano. Si existe algun usuario antiguo con contrasena en texto plano, el sistema la migra automaticamente a hash cuando el login es correcto.

## Verificacion del despliegue

Para comprobar que el despliegue funciona:

1. Copiar `LevelUpArcade.jar` a otro equipo.
2. Comprobar que Java esta instalado.
3. Comprobar que MySQL esta disponible.
4. Ejecutar `java -jar LevelUpArcade.jar`.
5. Iniciar sesion con un usuario real de la tabla `usuarios`.
6. Probar una consulta, por ejemplo listar productos.
7. Probar que un empleado no puede modificar datos.

## Errores frecuentes

### Acceso denegado

El usuario o la contrasena no son correctos, o no existe el usuario en la tabla `usuarios`.

### Error de conexion con base de datos

Revisar en `ConexionBD.java`:

- URL de MySQL.
- Usuario.
- Password.
- Nombre de la base de datos.

### La IA no responde

Comprobar que existe la variable de entorno:

```text
OPENROUTER_API_KEY
```
