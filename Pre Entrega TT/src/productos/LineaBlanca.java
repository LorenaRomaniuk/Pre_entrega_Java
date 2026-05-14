package productos;
public class LineaBlanca extends Productos {
    private String tipo;
    private int capacidad;

    public LineaBlanca(String nombre, double precio, int cantidadStock,int categoriaProducto, String tipo, int capacidad) {
        super(nombre, precio, cantidadStock,categoriaProducto);
        this.tipo = tipo;
        this.capacidad = capacidad;
    }
    public String getTipo() {
        return tipo;
    }
    public int getCapacidad() {
        return capacidad;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }
    @Override
    public String toString() {
        return super.toString() +
                "| Tipo: " + tipo + 
                "| Capacidad: " + capacidad+ " litros";
                
    }
   
}