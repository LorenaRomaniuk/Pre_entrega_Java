package productos;
public class Productos {
    
    private static int contadorId = 0; 
    private int id;
    private String nombre;
    private double precio;
    private int cantidadStock;
    private int categoriaProducto;


    
    public Productos(String nombre, double precio, int cantidadStock,int categoriaProducto) {
        this.id = ++contadorId;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidadStock = cantidadStock;
        this.categoriaProducto = categoriaProducto;
    }
 

    public int getId() {
        return id;
    }   
    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }


    public int getCantidadStock() {
        return cantidadStock;
    }

    public int getCategoriaProducto() {
        return categoriaProducto;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setCantidadStock(int cantidadStock) {
        this.cantidadStock = cantidadStock;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
    
    public static void CantidadStock(int cantidadStock) {
        System.out.println("La cantidad de stock es: " + cantidadStock);
    }

    public static void CategoriaProducto(int categoriaProducto) {
        System.out.println("La categoria del producto es: " + categoriaProducto);
    }
   @Override
    public String toString() {
        return "ID: " + id + " | Nombre: " + nombre + " | Precio: $" + precio + " | Stock: " + cantidadStock ;
    }
}     

    
