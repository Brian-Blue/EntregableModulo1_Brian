package CentroDistribucion;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Inventario inventario = new Inventario();

        // Inicializar con 5 artículos de ejemplo
        inventario.agregarArticulo(new Articulo("SKU001", "Laptop", 10, "Unidad", "A1"));
        inventario.agregarArticulo(new Articulo("SKU002", "Mouse", 50, "Unidad", "B3"));
        inventario.agregarArticulo(new Articulo("SKU003", "Teclado", 30, "Unidad", "B4"));
        inventario.agregarArticulo(new Articulo("SKU004", "Monitor", 15, "Unidad", "C2"));
        inventario.agregarArticulo(new Articulo("SKU005", "Impresora", 8, "Unidad", "C5"));

        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n=== MENÚ CENTRO DE DISTRIBUCIÓN ===");
            System.out.println("1. Mostrar Inventario");
            System.out.println("2. Agregar Artículo");
            System.out.println("3. Buscar Artículo");
            System.out.println("4. Registrar Despacho");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1 -> inventario.mostrarInventario();
                case 2 -> {
                    System.out.print("SKU: ");
                    String sku = scanner.nextLine();
                    System.out.print("Nombre: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Cantidad: ");
                    int cantidad = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Unidad de Medida: ");
                    String unidad = scanner.nextLine();
                    System.out.print("Ubicación: ");
                    String ubicacion = scanner.nextLine();
                    inventario.agregarArticulo(new Articulo(sku, nombre, cantidad, unidad, ubicacion));
                }
                case 3 -> {
                    System.out.print("Ingrese el SKU a buscar: ");
                    String sku = scanner.nextLine();
                    Articulo encontrado = inventario.obtenerArticulo(sku);
                    if (encontrado != null) {
                        System.out.println("✅ Encontrado: " + encontrado.getNombre() +
                                " | Stock: " + encontrado.getStock() +
                                " " + encontrado.getUnidadMedida());
                    } else {
                        System.out.println("❌ No se encontró el artículo.");
                    }
                }
                case 4 -> {
                    System.out.print("Ingrese el SKU del artículo: ");
                    String sku = scanner.nextLine();
                    System.out.print("Cantidad a despachar: ");
                    int cantidad = scanner.nextInt();
                    scanner.nextLine();
                    inventario.despacharArticulo(sku, cantidad);
                }
                case 5 -> System.out.println("👋 Saliendo del sistema...");
                default -> System.out.println("❌ Opción inválida.");
            }
        } while (opcion != 5);
    }
}
