package CentroDistribucion;

import java.util.HashMap;
import java.util.Map;

public class Inventario {
    private Map<String, Articulo> articulos;

    public Inventario() {
        this.articulos = new HashMap<>();
    }

    // ✅ Agregar artículo
    public void agregarArticulo(Articulo articulo) {
        articulos.put(articulo.getSku(), articulo);
    }

    // ✅ Buscar artículo
    public boolean buscarArticulo(String sku) {
        return articulos.containsKey(sku);
    }

    // ✅ Obtener artículo por SKU
    public Articulo obtenerArticulo(String sku) {
        return articulos.get(sku);
    }

    // ✅ Mostrar inventario
    public void mostrarInventario() {
        System.out.println("\n=== INVENTARIO DEL CENTRO DE DISTRIBUCIÓN ===");
        System.out.printf("%-10s %-15s %-10s %-12s %-10s%n",
                "SKU", "Nombre", "Stock", "Unidad", "Ubicación");
        System.out.println("---------------------------------------------------------");

        for (Articulo art : articulos.values()) {
            System.out.printf("%-10s %-15s %-10d %-12s %-10s%n",
                    art.getSku(), art.getNombre(), art.getStock(),
                    art.getUnidadMedida(), art.getUbicacion());
        }
    }

    // ✅ Registrar un despacho (descuenta stock)
    public void despacharArticulo(String sku, int cantidad) {
        Articulo art = articulos.get(sku);
        if (art != null) {
            if (art.getStock() >= cantidad) {
                art.setStock(art.getStock() - cantidad);
                System.out.println("📦 Despacho realizado: " + cantidad +
                        " " + art.getUnidadMedida() + " de " + art.getNombre());
            } else {
                System.out.println("❌ Stock insuficiente. Disponible: " + art.getStock());
            }
        } else {
            System.out.println("❌ El artículo con SKU " + sku + " no existe.");
        }
    }
}
