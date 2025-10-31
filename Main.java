// Main.java
import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = null;
        try {
            scanner = new Scanner(System.in);

            System.out.print("Ingrese código del producto alimenticio: ");
            String codigo = scanner.nextLine();

            System.out.print("Ingrese nombre del producto: ");
            String nombre = scanner.nextLine();

            System.out.print("Ingrese precio del producto: ");
            double precio = scanner.nextDouble();
            scanner.nextLine(); // Consumir salto de línea pendiente

            System.out.print("Ingrese fecha de caducidad (YYYY-MM-DD): ");
            String fechaCaducidad = scanner.nextLine();
            
            System.out.print("Ingrese stock inicial: ");
            int stock = scanner.nextInt();

            ProductoAlimenticio prodAli = new ProductoAlimenticio(codigo, nombre, precio, fechaCaducidad,stock);

            System.out.println("\nProducto alimenticio registrado correctamente:");
            System.out.println("Código: " + prodAli.getCodigo());
            System.out.println("Nombre: " + prodAli.getNombre());
            System.out.println("Precio: " + prodAli.getPrecio());
            System.out.println("Fecha de Caducidad: " + prodAli.getFechaCaducidad());
            System.out.println("Stock inicial: " + prodAli.getStock());

            System.out.println("cuántas unidades desea comprar");
             int cantidad= scanner.nextInt();
             prodAli.vender(cantidad);


         System.out.println("Venta exitosa. Nuevo stock:" + prodAli.getStock());

        } catch (StockInsuficienteException e) {
            System.out.println("Error de inventario: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Error de validación: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Error de entrada: Tipo de dato incorrecto.");
        } catch (Exception e) {   
        System.out.println("Error inesperado: " + e.getMessage());
        } finally {
            if (scanner != null) {
                scanner.close();
            }
            System.out.println("Total de productos creados: " + Producto.getContadorProductos());
        }
 }
}

