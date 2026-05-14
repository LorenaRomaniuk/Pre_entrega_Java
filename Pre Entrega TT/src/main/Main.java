package main;
import java.util.Scanner;
import service.Service;
import exception.ProductoNoEncontradoException;
import exception.StockInsuficienteException;


public class Main {
    public static void main(String[] args) {
   
    Scanner sc = new Scanner(System.in);
    Service service = new Service();
        int opcion = 0;

        do {
            
            System.out.println("\n-------- MENÚ ----------");
            System.out.println("Bienvenido al sistema de gestión de productos");
            System.out.println("Seleccione una opción:");
            System.out.println("1. Agregar producto");
            System.out.println("2. Listar productos");
            System.out.println("3. Buscar producto");
            System.out.println("4. Actualizar producto"); 
            System.out.println("5. Eliminar producto");
            System.out.println("6. Crear pedido");
            System.out.println("7. Listar pedidos");
            System.out.println("8. Salir");
           
            opcion = sc.nextInt();
            sc.nextLine();

    switch (opcion) {

        case 1:
            service.Case1();
            break;
        case 2:
            service.Case2();
            break;
        case 3:
            try {
            service.Case3();
            } catch (ProductoNoEncontradoException e) {
            System.out.println(">>>> ERROR: " + e.getMessage());            
            }
            break;
        case 4:
           try {
            service.Case4();
            } catch (ProductoNoEncontradoException e) {
            System.out.println(">>>> ERROR: " + e.getMessage());
    }
            break;  
        case 5:
           try {
            service.Case5();
            } catch (ProductoNoEncontradoException e) {
            System.out.println(">>>> ERROR: " + e.getMessage());
    }
                   break;
        case 6: 
            try {
                service.Case6();
            }
            catch (ProductoNoEncontradoException e) {
                System.out.println(">>>> ERROR: " + e.getMessage());
            } catch (StockInsuficienteException e) {
                System.out.println(">>>> ERROR: " + e.getMessage());
            }
            break;

        case 7: 
            try {
                service.Case7();
            } catch (Exception e) {
                System.out.println(">>>> ERROR: " + e.getMessage());
            }
                break;

        case 8:
                System.out.println("Saliendo del sistema...");
                break;
                default:
                System.out.println("Opción inválida,seleccione entre 1 y 8");
                }
                } while (opcion != 8);

                sc.close();
                }

                }

