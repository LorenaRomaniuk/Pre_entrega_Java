package pedidos;
import productos.Productos;

public class LineaPedido {
    private Productos producto;
    private int cantidad;

    public LineaPedido(Productos producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
    }

    public double calcularSubtotal() {
        return producto.getPrecio() * cantidad;
    }

    public Productos getProducto() { return producto; }
    public int getCantidad() { return cantidad; }

    @Override
    public String toString() {
        return producto.getNombre() + " x" + cantidad + " = $" + calcularSubtotal();
    }
}

