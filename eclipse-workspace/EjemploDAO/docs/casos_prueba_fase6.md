# Fase 6 - Casos de prueba y calidad

## Casos de prueba definidos

| ID | Modulo | Tipo | Caso | Datos de entrada | Resultado esperado |
| --- | --- | --- | --- | --- | --- |
| CP-01 | Productos | CRUD - Crear | Crear producto correcto | nombre, descripcion, precio > 0, stock >= 0, categoria y proveedor validos | Se inserta el producto |
| CP-02 | Productos | CRUD - Leer | Listar productos existentes | Base de datos con productos | Se muestran los productos sin error |
| CP-03 | Productos | CRUD - Actualizar | Actualizar producto correcto | id > 0 y datos validos | Se actualiza el producto |
| CP-04 | Productos | CRUD - Eliminar | Eliminar producto existente | id > 0 | Se elimina el producto |
| CP-05 | Productos | Validacion | Crear producto con precio negativo | precio = -1 | No se inserta |
| CP-06 | Productos | Validacion | Crear producto con stock negativo | stock = -1 | No se inserta |
| CP-07 | Productos | Validacion | Crear producto sin nombre | nombre vacio | No se inserta |
| CP-08 | Productos | Limite | Crear producto con precio cero | precio = 0 | Se acepta |
| CP-09 | Productos | Limite | Crear producto con stock cero | stock = 0 | Se acepta |
| CP-10 | Productos | Error | Actualizar producto con id invalido | id = 0 | No se actualiza |
| CP-11 | Productos | Error | Eliminar producto con id invalido | id < 0 | No se elimina |
| CP-12 | Categorias | CRUD | Listar categorias para sugerencia IA | Categorias registradas | Se obtiene la lista para construir el prompt |
| CP-13 | IA | Error | Ejecutar IA sin API Key | OPENROUTER_API_KEY no configurada | Se informa del error sin cerrar la aplicacion |
| CP-14 | IA | Error | Error de conexion con OpenRouter | Sin red o servicio caido | Se muestra mensaje controlado |
| CP-15 | Login | Error | Credenciales incorrectas | usuario/password no existentes | Acceso denegado |
| CP-16 | Base de datos | Error | MySQL no disponible | Servidor detenido | Se registra el error en logs |

## Pruebas JUnit implementadas

Las pruebas unitarias estan en la carpeta `test`:

- `controller.ProductoControllerTest`
- `service.ProductoValidatorTest`

Estas pruebas no usan la base de datos real. Para probar el controlador se usa un DAO falso que permite comprobar si se llamaria a insertar, actualizar o eliminar.

## Depuracion realizada

- Se separo la validacion de producto en `ProductoValidator`.
- `ProductoController` ahora devuelve `true` o `false`, lo que facilita comprobar si una operacion debe ejecutarse.
- Se evitan llamadas a la base de datos cuando los datos son invalidos.

## Ejecucion en Eclipse

1. Clic derecho sobre el proyecto.
2. `Refresh`.
3. `Project > Clean...`.
4. Clic derecho sobre la carpeta `test`.
5. `Run As > JUnit Test`.
