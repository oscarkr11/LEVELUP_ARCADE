package view;

import dao.*;
import model.*;
import service.LlmService;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class MenuPrincipal {

    Scanner sc = new Scanner(System.in);
    Usuario usuarioActual;

    ProductoDAO productoDAO = new ProductoDAO();
    ClienteDAO clienteDAO = new ClienteDAO();
    CategoriaDAO categoriaDAO = new CategoriaDAO();
    ProveedorDAO proveedorDAO = new ProveedorDAO();
    UsuarioDAO usuarioDAO = new UsuarioDAO();
    PedidoDAO pedidoDAO = new PedidoDAO();
    LlmService llmService = new LlmService();

    public MenuPrincipal(Usuario usuarioActual) {
        this.usuarioActual = usuarioActual;
    }

    public MenuPrincipal() {
        this.usuarioActual = new Usuario("Administrador", "admin", "", "ADMINISTRADOR");
    }

    public void mostrarMenu() {

        int opcion;

        do {

            System.out.println("\n===== LEVELUP ARCADE =====");
            System.out.println("Usuario: " + usuarioActual.getUsername() + " | Rol: " + usuarioActual.getRol());
            System.out.println("1. Gestion productos");
            System.out.println("2. Gestion clientes");
            System.out.println("3. Gestion categorias");
            System.out.println("4. Gestion proveedores");

            if (esAdministrador()) {
                System.out.println("5. Gestion usuarios");
                System.out.println("6. Gestion pedidos");
            }

            System.out.println("7. Salir");

            System.out.print("Opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    menuProductos();
                    break;

                case 2:
                    menuClientes();
                    break;

                case 3:
                    menuCategorias();
                    break;

                case 4:
                    menuProveedores();
                    break;

                case 5:
                    if (esAdministrador()) {
                        menuUsuarios();
                    } else {
                        mostrarSinPermiso();
                    }
                    break;

                case 6:
                    if (esAdministrador()) {
                        menuPedidos();
                    } else {
                        mostrarSinPermiso();
                    }
                    break;

                case 7:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opcion incorrecta");
            }

        } while (opcion != 7);
    }

    private boolean esAdministrador() {
        return usuarioActual != null
                && usuarioActual.getRol() != null
                && (usuarioActual.getRol().equalsIgnoreCase("ADMINISTRADOR")
                || usuarioActual.getRol().equalsIgnoreCase("ADMIN"));
    }

    private boolean puedeModificar() {
        if (!esAdministrador()) {
            mostrarSinPermiso();
            return false;
        }

        return true;
    }

    private void mostrarSinPermiso() {
        System.out.println("No tienes permisos para realizar esta operacion.");
        System.out.println("Los empleados solo pueden consultar datos.");
    }

    // ================= PRODUCTOS =================

    public void menuProductos() {

        int opcion;

        do {

            System.out.println("\n===== PRODUCTOS =====");
            System.out.println("1. Anadir producto");
            System.out.println("2. Listar productos");
            System.out.println("3. Actualizar producto");
            System.out.println("4. Eliminar producto");
            System.out.println("5. Generar descripcion de producto con IA");
            System.out.println("6. Sugerir categoria para producto con IA");
            System.out.println("7. Volver");

            System.out.print("Opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    if (!puedeModificar()) {
                        break;
                    }

                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();

                    System.out.print("Descripcion: ");
                    String descripcion = sc.nextLine();

                    System.out.print("Precio: ");
                    double precio = sc.nextDouble();

                    System.out.print("Stock: ");
                    int stock = sc.nextInt();

                    System.out.print("ID categoria: ");
                    int categoria = sc.nextInt();

                    System.out.print("ID proveedor: ");
                    int proveedor = sc.nextInt();

                    Producto producto = new Producto(
                            nombre,
                            descripcion,
                            precio,
                            stock,
                            categoria,
                            proveedor
                    );

                    productoDAO.insertarProducto(producto);

                    break;

                case 2:
                    productoDAO.listarProductos();
                    break;

                case 3:
                    if (!puedeModificar()) {
                        break;
                    }

                    System.out.print("ID producto: ");
                    int idActualizar = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Nuevo nombre: ");
                    String nuevoNombre = sc.nextLine();

                    System.out.print("Nueva descripcion: ");
                    String nuevaDescripcion = sc.nextLine();

                    System.out.print("Nuevo precio: ");
                    double nuevoPrecio = sc.nextDouble();

                    System.out.print("Nuevo stock: ");
                    int nuevoStock = sc.nextInt();

                    System.out.print("Nueva categoria: ");
                    int nuevaCategoria = sc.nextInt();

                    System.out.print("Nuevo proveedor: ");
                    int nuevoProveedor = sc.nextInt();

                    Producto productoActualizado = new Producto(
                            nuevoNombre,
                            nuevaDescripcion,
                            nuevoPrecio,
                            nuevoStock,
                            nuevaCategoria,
                            nuevoProveedor
                    );

                    productoActualizado.setIdProducto(idActualizar);
                    productoDAO.actualizarProducto(productoActualizado);

                    break;

                case 4:
                    if (!puedeModificar()) {
                        break;
                    }

                    System.out.print("ID producto eliminar: ");
                    int idEliminar = sc.nextInt();

                    productoDAO.eliminarProducto(idEliminar);

                    break;

                case 5:
                    if (!puedeModificar()) {
                        break;
                    }

                    generarDescripcionProductoConIA();

                    break;

                case 6:
                    if (!puedeModificar()) {
                        break;
                    }

                    sugerirCategoriaProductoConIA();

                    break;

                case 7:
                    break;

                default:
                    System.out.println("Opcion incorrecta");
            }

        } while (opcion != 7);
    }

    private void generarDescripcionProductoConIA() {

        System.out.print("Nombre del producto: ");
        String nombre = sc.nextLine();

        System.out.print("Caracteristicas principales: ");
        String caracteristicas = sc.nextLine();

        System.out.print("Publico objetivo: ");
        String publico = sc.nextLine();

        String prompt = "Genera una descripcion comercial breve para este producto de una tienda arcade. "
                + "Nombre: " + nombre + ". "
                + "Caracteristicas: " + caracteristicas + ". "
                + "Publico objetivo: " + publico + ". "
                + "Devuelve solo la descripcion, sin comillas ni explicaciones.";

        System.out.println("\nGenerando descripcion...");
        System.out.println("\nDescripcion sugerida:");
        System.out.println(llmService.generarRespuesta(prompt));
    }

    private void sugerirCategoriaProductoConIA() {

        System.out.print("Nombre del producto: ");
        String nombre = sc.nextLine();

        System.out.print("Descripcion o caracteristicas: ");
        String descripcion = sc.nextLine();

        List<Categoria> categorias = categoriaDAO.obtenerCategorias();
        String categoriasDisponibles = construirTextoCategorias(categorias);

        String prompt = "Sugiere la categoria mas adecuada para este producto de una tienda arcade. "
                + "Nombre: " + nombre + ". "
                + "Descripcion: " + descripcion + ". "
                + "Categorias disponibles: " + categoriasDisponibles + ". "
                + "Responde con el ID y nombre de la categoria recomendada y una razon breve.";

        System.out.println("\nAnalizando categoria...");
        System.out.println("\nCategoria sugerida:");
        System.out.println(llmService.generarRespuesta(prompt));
    }

    private String construirTextoCategorias(List<Categoria> categorias) {

        if (categorias.isEmpty()) {
            return "No hay categorias registradas. Propone un nombre de categoria nueva.";
        }

        StringBuilder texto = new StringBuilder();

        for (Categoria categoria : categorias) {
            if (texto.length() > 0) {
                texto.append(", ");
            }

            texto.append(categoria.getIdCategoria())
                    .append(" - ")
                    .append(categoria.getNombre());
        }

        return texto.toString();
    }

    // ================= CLIENTES =================

    public void menuClientes() {

        int opcion;

        do {

            System.out.println("\n===== CLIENTES =====");
            System.out.println("1. Anadir cliente");
            System.out.println("2. Listar clientes");
            System.out.println("3. Actualizar cliente");
            System.out.println("4. Eliminar cliente");
            System.out.println("5. Volver");

            System.out.print("Opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    if (!puedeModificar()) {
                        break;
                    }

                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    System.out.print("Telefono: ");
                    String telefono = sc.nextLine();

                    System.out.print("Direccion: ");
                    String direccion = sc.nextLine();

                    Cliente cliente = new Cliente(
                            nombre,
                            email,
                            telefono,
                            direccion
                    );

                    clienteDAO.insertarCliente(cliente);

                    break;

                case 2:
                    clienteDAO.listarClientes();
                    break;

                case 3:
                    if (!puedeModificar()) {
                        break;
                    }

                    System.out.print("ID cliente: ");
                    int idCliente = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Nuevo nombre: ");
                    String nuevoNombre = sc.nextLine();

                    System.out.print("Nuevo email: ");
                    String nuevoEmail = sc.nextLine();

                    System.out.print("Nuevo telefono: ");
                    String nuevoTelefono = sc.nextLine();

                    System.out.print("Nueva direccion: ");
                    String nuevaDireccion = sc.nextLine();

                    Cliente clienteActualizado = new Cliente(
                            nuevoNombre,
                            nuevoEmail,
                            nuevoTelefono,
                            nuevaDireccion
                    );

                    clienteActualizado.setIdCliente(idCliente);
                    clienteDAO.actualizarCliente(clienteActualizado);

                    break;

                case 4:
                    if (!puedeModificar()) {
                        break;
                    }

                    System.out.print("ID cliente eliminar: ");
                    int eliminar = sc.nextInt();

                    clienteDAO.eliminarCliente(eliminar);

                    break;
            }

        } while (opcion != 5);
    }

    // ================= CATEGORIAS =================

    public void menuCategorias() {

        int opcion;

        do {

            System.out.println("\n===== CATEGORIAS =====");
            System.out.println("1. Anadir categoria");
            System.out.println("2. Listar categorias");
            System.out.println("3. Actualizar categoria");
            System.out.println("4. Eliminar categoria");
            System.out.println("5. Volver");

            System.out.print("Opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    if (!puedeModificar()) {
                        break;
                    }

                    System.out.print("Nombre categoria: ");
                    String nombre = sc.nextLine();

                    Categoria categoria = new Categoria(nombre);
                    categoriaDAO.insertarCategoria(categoria);

                    break;

                case 2:
                    categoriaDAO.listarCategorias();
                    break;

                case 3:
                    if (!puedeModificar()) {
                        break;
                    }

                    System.out.print("ID categoria: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Nuevo nombre: ");
                    String nuevoNombre = sc.nextLine();

                    Categoria categoriaActualizar = new Categoria(nuevoNombre);
                    categoriaActualizar.setIdCategoria(id);
                    categoriaDAO.actualizarCategoria(categoriaActualizar);

                    break;

                case 4:
                    if (!puedeModificar()) {
                        break;
                    }

                    System.out.print("ID categoria eliminar: ");
                    int eliminar = sc.nextInt();

                    categoriaDAO.eliminarCategoria(eliminar);

                    break;
            }

        } while (opcion != 5);
    }

    // ================= PROVEEDORES =================

    public void menuProveedores() {

        int opcion;

        do {

            System.out.println("\n===== PROVEEDORES =====");
            System.out.println("1. Anadir proveedor");
            System.out.println("2. Listar proveedores");
            System.out.println("3. Actualizar proveedor");
            System.out.println("4. Eliminar proveedor");
            System.out.println("5. Volver");

            System.out.print("Opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    if (!puedeModificar()) {
                        break;
                    }

                    System.out.print("Nombre empresa: ");
                    String nombreEmpresa = sc.nextLine();

                    System.out.print("Contacto: ");
                    String contacto = sc.nextLine();

                    System.out.print("Telefono: ");
                    String telefono = sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    Proveedor proveedor = new Proveedor(nombreEmpresa, contacto, telefono, email);
                    proveedorDAO.insertarProveedor(proveedor);

                    break;

                case 2:
                    proveedorDAO.listarProveedores();
                    break;

                case 3:
                    if (!puedeModificar()) {
                        break;
                    }

                    System.out.print("ID proveedor: ");
                    int idProveedor = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Nuevo nombre empresa: ");
                    String nuevoNombreEmpresa = sc.nextLine();

                    System.out.print("Nuevo contacto: ");
                    String nuevoContacto = sc.nextLine();

                    System.out.print("Nuevo telefono: ");
                    String nuevoTelefono = sc.nextLine();

                    System.out.print("Nuevo email: ");
                    String nuevoEmail = sc.nextLine();

                    Proveedor proveedorActualizado = new Proveedor(
                            nuevoNombreEmpresa,
                            nuevoContacto,
                            nuevoTelefono,
                            nuevoEmail
                    );

                    proveedorActualizado.setIdProveedor(idProveedor);
                    proveedorDAO.actualizarProveedor(proveedorActualizado);

                    break;

                case 4:
                    if (!puedeModificar()) {
                        break;
                    }

                    System.out.print("ID proveedor eliminar: ");
                    int idEliminar = sc.nextInt();

                    proveedorDAO.eliminarProveedor(idEliminar);

                    break;
            }

        } while (opcion != 5);
    }

    // ================= USUARIOS =================

    public void menuUsuarios() {

        int opcion;

        do {

            System.out.println("\n===== USUARIOS =====");
            System.out.println("1. Crear usuario");
            System.out.println("2. Listar usuarios");
            System.out.println("3. Actualizar usuario");
            System.out.println("4. Eliminar usuario");
            System.out.println("5. Volver");

            System.out.print("Opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {

                case 1:
                    if (!puedeModificar()) {
                        break;
                    }

                    System.out.print("Nombre: ");
                    sc.nextLine();
                    String nombre = sc.nextLine();

                    System.out.print("Username: ");
                    String username = sc.nextLine();

                    System.out.print("Password: ");
                    String password = sc.nextLine();

                    System.out.print("Rol (ADMINISTRADOR/EMPLEADO): ");
                    String rol = sc.nextLine();

                    Usuario usuario = new Usuario(nombre, username, password, rol);
                    usuarioDAO.insertarUsuario(usuario);

                    break;

                case 2:
                    usuarioDAO.listarUsuarios();
                    break;

                case 3:
                    if (!puedeModificar()) {
                        break;
                    }

                    System.out.print("ID usuario: ");
                    int idActualizar = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Nuevo nombre: ");
                    String nuevoNombre = sc.nextLine();

                    System.out.print("Nuevo username: ");
                    String nuevoUsername = sc.nextLine();

                    System.out.print("Nueva password: ");
                    String nuevaPassword = sc.nextLine();

                    System.out.print("Nuevo rol (ADMINISTRADOR/EMPLEADO): ");
                    String nuevoRol = sc.nextLine();

                    Usuario usuarioActualizado = new Usuario(
                            nuevoNombre,
                            nuevoUsername,
                            nuevaPassword,
                            nuevoRol
                    );

                    usuarioActualizado.setIdUsuario(idActualizar);
                    usuarioDAO.actualizarUsuario(usuarioActualizado);

                    break;

                case 4:
                    if (!puedeModificar()) {
                        break;
                    }

                    System.out.print("ID usuario eliminar: ");
                    int id = sc.nextInt();

                    usuarioDAO.eliminarUsuario(id);

                    break;
            }

        } while (opcion != 5);
    }

    // ================= PEDIDOS =================

    public void menuPedidos() {

        int opcion;

        do {

            System.out.println("\n===== PEDIDOS =====");
            System.out.println("1. Crear pedido");
            System.out.println("2. Volver");

            System.out.print("Opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {

                case 1:
                    if (!puedeModificar()) {
                        break;
                    }

                    System.out.print("ID cliente: ");
                    int cliente = sc.nextInt();

                    System.out.print("Total pedido: ");
                    double total = sc.nextDouble();

                    Pedido pedido = new Pedido(
                            cliente,
                            LocalDate.now(),
                            total
                    );

                    pedidoDAO.insertarPedido(pedido);

                    break;
            }

        } while (opcion != 2);
    }
}
