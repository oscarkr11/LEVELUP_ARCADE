package service;

public class ProductoValidator {

    private ProductoValidator() {
    }

    public static boolean esProductoValido(String nombre,
                                           double precio,
                                           int stock,
                                           int categoriaId,
                                           int proveedorId) {

        return esTextoValido(nombre)
                && precio >= 0
                && stock >= 0
                && esIdValido(categoriaId)
                && esIdValido(proveedorId);
    }

    public static boolean esIdValido(int id) {
        return id > 0;
    }

    private static boolean esTextoValido(String texto) {
        return texto != null && !texto.trim().isEmpty();
    }
}
