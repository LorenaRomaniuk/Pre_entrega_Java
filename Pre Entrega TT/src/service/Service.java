package service;
import java.util.ArrayList;
import java.util.Scanner;
import exception.ProductoNoEncontradoException;
import exception.StockInsuficienteException;
import pedidos.Pedido;
import productos.LineaBlanca;
import productos.Productos;
import productos.Tecnologia;
import util.Validador;

public class Service {

    private ArrayList<Productos> productos;
    private ArrayList<Pedido> pedidos;
    private Scanner sc;

    public Service() {
        productos = new ArrayList<>();
        pedidos = new ArrayList<>();
        sc = new Scanner(System.in);

        // Productos de ejemplo:
        productos.add(new Tecnologia("Tablet Samsung", 120000, 50,1, "10.5 pulgadas", "Exynos 9611", "4GB", "64GB")); 
        productos.add(new Tecnologia("Smartphone Motorola", 800000, 30,1, "6.5 pulgadas", "Snapdragon 865", "8GB", "128GB"));    
        productos.add(new Tecnologia("Laptop HP", 1500000, 20,1, "15.6 pulgadas", "Intel Core i7", "16GB", "512GB"));
        productos.add(new Tecnologia("Smartwatch Lenovo", 90000, 40,1, "1.4 pulgadas", "Snapdragon Wear 4100", "512MB", "4GB"));
        productos.add(new LineaBlanca("Heladera Samsung", 2000000, 60,2, "No Frost", 300));
        productos.add(new LineaBlanca("Aire Acondicionado", 900000, 15,2, "Split", 120));
    }

    
    public void Case1(){

        System.out.println("\n--- AGREGAR PRODUCTO ---");
                System.out.println("Seleccione tipo de producto: 1. Tecnología | 2. Línea Blanca");
                int tipo = sc.nextInt();
                sc.nextLine();


                System.out.print("Nombre: ");
                String nombre = sc.nextLine();
                Validador.validarNombre(nombre);

                System.out.print("Precio: ");
                double precio = sc.nextDouble();
                Validador.validarPrecio(precio);

                System.out.print("Stock: ");
                int stock = sc.nextInt();
                sc.nextLine();
                Validador.validarStock(stock);

                Productos nuevo;
                if (tipo == 1) {
                    System.out.print("Pantalla: ");
                    String pantalla = sc.nextLine();
                    System.out.print("Procesador: ");
                    String procesador = sc.nextLine();
                    System.out.print("RAM: ");
                    String ram = sc.nextLine();
                    System.out.print("Almacenamiento: ");
                    String almacenamiento = sc.nextLine();

                nuevo = new Tecnologia(nombre, precio, stock,tipo, pantalla, procesador, ram, almacenamiento);
                } else {
                    System.out.print("Tipo: ");
                    String tipoLB = sc.nextLine();
                    System.out.print("Capacidad: ");
                    int capacidad = sc.nextInt();
                    sc.nextLine();

                nuevo = new LineaBlanca(nombre, precio, stock,tipo, tipoLB, capacidad);
                }

                productos.add(nuevo);
                System.out.println("Producto agregado exitosamente.");
            }
 
        public void Case2(){

             System.out.println("\n--- LISTA DE PRODUCTOS ---");
             System.out.println("Cantidad de productos: " + productos.size());

            for (Productos p : productos) {
                System.out.println(p); 
                }
        }
    
        public void Case3() {
                System.out.println("\n--- BUSCAR PRODUCTO ---");
                System.out.print("Ingrese el ID del producto a buscar: ");
                int buscarId = sc.nextInt();
                sc.nextLine();

                Productos encontrado = null;
                for (Productos p : productos) {
                    if (p.getId() == buscarId) {
                        encontrado = p;
                        break;
                    }
                }

                if (encontrado == null) {
                    throw new ProductoNoEncontradoException("Producto con ID " + buscarId + " no existe.");
                }

            
                System.out.println("Producto encontrado: " + encontrado.getNombre() +
                                " | Precio: $" + encontrado.getPrecio() +
                                " | Stock: " + encontrado.getCantidadStock());

                if (encontrado instanceof Tecnologia) {
                    Tecnologia t = (Tecnologia) encontrado;
                    System.out.println("Pantalla: " + t.getTamañoPantalla() +
                                    " | Procesador: " + t.getProcesador() +
                                    " | RAM: " + t.getMemoriaRAM() +
                                    " | Almacenamiento: " + t.getAlmacenamiento());
                } else if (encontrado instanceof LineaBlanca) {
                    LineaBlanca lb = (LineaBlanca) encontrado;
                    System.out.println("Tipo: " + lb.getTipo() +
                                    " | Capacidad: " + lb.getCapacidad() + " litros");
                }
            }
        public void Case4(){
                System.out.println("\n--- ACTUALIZAR PRODUCTO ---");
                System.out.print("Ingrese el Id del producto a actualizar: ");
                int actualizarId = sc.nextInt();
                sc.nextLine();
                boolean actualizado = false;
                for (Productos p : productos) {
                    if (p.getId()==actualizarId) {

                System.out.print("Nuevo nombre (dejar vacío si no cambia): ");
                String nuevoNombre = sc.nextLine();
                if (!nuevoNombre.isEmpty()) {
                    Validador.validarNombre(nuevoNombre);
                    p.setNombre(nuevoNombre);
               
        }
                System.out.print("Nuevo precio: ");
                double nuevoPrecio = sc.nextDouble();
                Validador.validarPrecio(nuevoPrecio);

                System.out.print("Nuevo stock: ");
                int nuevoStock = sc.nextInt();
                sc.nextLine(); 
                Validador.validarStock(nuevoStock);

                p.setPrecio(nuevoPrecio);
                p.setCantidadStock(nuevoStock);

                if (p.getCategoriaProducto() == 1) {
                    System.out.print("Nueva pantalla: ");
                    String nuevaPantalla = sc.nextLine();
                    System.out.print("Nuevo procesador: ");
                    String nuevoProcesador = sc.nextLine();
                    System.out.print("Nueva RAM: ");
                    String nuevaRAM = sc.nextLine();
                    System.out.print("Nuevo almacenamiento: ");
                    String nuevoAlmacenamiento = sc.nextLine();
                    ((Tecnologia) p).setTamañoPantalla(nuevaPantalla);
                    ((Tecnologia) p).setProcesador(nuevoProcesador);
                    ((Tecnologia) p).setMemoriaRAM(nuevaRAM);
                    ((Tecnologia) p).setAlmacenamiento(nuevoAlmacenamiento);
                } else if (p.getCategoriaProducto() == 2) {
                    System.out.print("Nuevo tipo: ");
                    String nuevoTipoLB = sc.nextLine();
                    System.out.print("Nueva capacidad: ");
                    int nuevaCapacidad = sc.nextInt();
                    sc.nextLine(); 
                    ((LineaBlanca) p).setTipo(nuevoTipoLB);
                    ((LineaBlanca) p).setCapacidad(nuevaCapacidad);
                }
                System.out.println("Producto actualizado exitosamente.");
                actualizado = true;
                break;
            }
        }
                
           
}
        public void Case5(){
                System.out.println("\n--- ELIMINAR PRODUCTO ---");  
                System.out.print("Ingrese el Id del producto a eliminar: ");
                int eliminarId = sc.nextInt();
                sc.nextLine();
                boolean eliminado = false;

                for (int i = 0; i < productos.size(); i++) {
                if (productos.get(i).getId() == eliminarId) {
                    
                    System.out.println("Producto encontrado: " + productos.get(i));
                    System.out.print("¿Está seguro que desea eliminar este producto? (S/N): ");
                    String confirmacion = sc.nextLine();

                    if (confirmacion.equalsIgnoreCase("S")) {
                        productos.remove(i);
                        System.out.println("Producto eliminado exitosamente.");
                    
                    } else {
                        System.out.println("Eliminación cancelada.");
                    }
                    return;
                    }
                }
                throw new ProductoNoEncontradoException("No existe producto con ID " + eliminarId);
            }

        public void Case6() {
            Pedido nuevoPedido = new Pedido();
            boolean seguir = true;

            while (seguir) {
            System.out.print("Ingrese ID del producto: ");
            int idProd = sc.nextInt();
            sc.nextLine();

            Productos prod = null;
            for (Productos p : productos) {
                if (p.getId() == idProd) {
                    prod = p;
                    break;
                 }
                    }

                if (prod != null) {
                    boolean cantidadValida = false;
                    int cant = 0;

                while (!cantidadValida) {
                System.out.print("Ingrese cantidad: ");
                cant = sc.nextInt();
                sc.nextLine();

                try {
                   Validador.validarCantidad(cant);
                   Validador.validarStock(cant, prod.getCantidadStock(), prod.getNombre());
                   cantidadValida = true; 

                    } catch (IllegalArgumentException e) {
                        System.out.println(">>> ERROR: " + e.getMessage());
                    } catch (StockInsuficienteException e) {
                        System.out.println(e.getMessage());
                        System.out.println("Ingrese una cantidad acorde al stock disponible.");
                    }
                    }

                    
                    nuevoPedido.agregarLinea(prod, cant);
                    prod.setCantidadStock(prod.getCantidadStock() - cant);

                    System.out.println("Producto agregado al pedido.");

                    System.out.print("¿Desea agregar otro producto al pedido? (S/N): ");
                    seguir = sc.nextLine().equalsIgnoreCase("S");

                    } else {
                    System.out.println(">>> ERROR: Producto no encontrado.");
                    }
                    }

                    pedidos.add(nuevoPedido);
                    System.out.println("Pedido creado exitosamente.");
                    }


        public void Case7(){
                if (pedidos.isEmpty()) {
                System.out.println("No hay pedidos registrados.");
                } else {
                    for (Pedido ped : pedidos) {
                    ped.mostrarPedido();
                    }
                }

            }
        }
                
          
            
