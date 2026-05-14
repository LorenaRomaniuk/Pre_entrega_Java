package pedidos;
import java.util.ArrayList;

import productos.Productos;

public class Pedido {
    private int id;
    private ArrayList<LineaPedido> lineas;
    private static int contador = 1;

    public Pedido() {
        this.id = contador++;
        this.lineas = new ArrayList<>();
    }

    public void agregarLinea(Productos producto, int cantidad) {
        if (producto.getCantidadStock() >= cantidad) {
            lineas.add(new LineaPedido(producto, cantidad));
            producto.setCantidadStock(producto.getCantidadStock() - cantidad); 


        } else {
            System.out.println("Stock insuficiente para " + producto.getNombre());
        }
    }

    public double calcularTotal() {
        double total = 0;
        for (LineaPedido lp : lineas) {
            total += lp.calcularSubtotal();
        }
        return total;
    }

    public void mostrarPedido() {
        System.out.println("Pedido #" + id);
        for (LineaPedido lp : lineas) {
            System.out.println(lp);
        }
        System.out.println("Total: $" + calcularTotal());
    }
}
