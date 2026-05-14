package util;
import exception.StockInsuficienteException;

public class Validador {
    public static void validarNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del producto no puede estar vacío.");
        }
    }
    
    public static void validarPrecio(double precio) {
        if (precio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo.");
        }
    }
    public static void validarStock(int stock) {
        if (stock < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo.");
        }
    }
    public static void validarCantidad(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a cero.");
        }
    }
    public static void validarStock(int cantidad, int stockDisponible, String nombreProducto) {
        if (cantidad > stockDisponible) {
            throw new StockInsuficienteException(
                ">>> ERROR: Stock insuficiente para el producto '" + nombreProducto +
                "'. Disponible: " + stockDisponible);
        }
    }
}
