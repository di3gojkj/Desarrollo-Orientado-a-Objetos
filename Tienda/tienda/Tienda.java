package tienda;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Tienda {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        List<Producto> productosDisponibles = new ArrayList<>();
        productosDisponibles.add(new Ropa("M", "Rojo", "005", "Polera", 12990));
        productosDisponibles.add(new Ropa("L", "Rojo", "006", "Pantalón", 15990));
        productosDisponibles.add(new Electronico("LG", 30, "007", "Lavadora 20L", 158990));
        productosDisponibles.add(new Electronico("Samsung", 12, "004", "Celular A20", 55990));
        productosDisponibles.add(new Libro(12345, "Tolstoi", 700, "001", "Ana Karenina", 24990));
        productosDisponibles.add(new Libro(12346, "Marcela Paz", 90, "011", "Papelucho", 12950));

        System.out.println("=== CREACIÓN DEL CLIENTE ===");
        System.out.print("Nombre del cliente: ");
        String nombre = input.nextLine();
        System.out.print("ID del cliente: ");
        String id = input.nextLine();

        Cliente cliente = new Cliente(nombre, id);
        Pedido pedido = new Pedido();

        int opcion = 0;
        while (opcion != 6) {
            System.out.println("\n=== MENÚ DE PEDIDOS ===");
            System.out.println("1. Ver productos disponibles");
            System.out.println("2. Agregar producto al pedido");
            System.out.println("3. Calcular total del pedido");
            System.out.println("4. Mostrar total + envío");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");

            if (!input.hasNextInt()) {
                System.out.println("Por favor ingrese un número válido (1-6).");
                input.nextLine();
                continue;
            }

            opcion = input.nextInt();
            input.nextLine();

            if (opcion == 1) {
                System.out.println("\n=== PRODUCTOS DISPONIBLES ===");
                for (int i = 0; i < productosDisponibles.size(); i++) {
                    System.out.println((i + 1) + ". " + productosDisponibles.get(i));
                }

            } else if (opcion == 2) {
                System.out.println("\nSeleccione el número del producto a agregar:");
                for (int i = 0; i < productosDisponibles.size(); i++) {
                    System.out.println((i + 1) + ". " + productosDisponibles.get(i));
                }
                if (!input.hasNextInt()) {
                    System.out.println("Debe ingresar un número válido.");
                    input.nextLine();
                    continue;
                }
                int indice = input.nextInt() - 1;
                input.nextLine();

                if (indice >= 0 && indice < productosDisponibles.size()) {
                    Producto productoSeleccionado = productosDisponibles.get(indice);
                    pedido.agregarProducto(productoSeleccionado);
                    System.out.println("Producto agregado: " + productoSeleccionado.getNombre());
                } else {
                    System.out.println("Opción inválida.");
                }

            } else if (opcion == 3) {
                double total = pedido.calcularTotal();
                System.out.println("Total actual del pedido: $" + total);

            } else if (opcion == 4) {
                double totalEnvio = pedido.calcularTotalConEnvio();
                System.out.println("Total con envío incluido: $" + totalEnvio);

            } else if (opcion == 5) {
                System.out.println("Saliendo del sistema...");

            } else {
                System.out.println("Opción no válida, intente nuevamente.");
            }
        }

        input.close();
    }
}
