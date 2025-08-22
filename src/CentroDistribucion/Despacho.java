package CentroDistribucion;

import java.util.ArrayList;
import java.util.List;

public class Despacho implements IDespacho {
    private List<String> registros;

    public Despacho() {
        registros = new ArrayList<>();
    }

    @Override
    public void agregarArticulo(IArticulo articulo, int cantidad) {
        double pesoTotal = articulo.getPesoUnitario() * cantidad;
        String registro = String.format("SKU: %s | %s | Cantidad: %d | Peso total: %.2f kg",
                articulo.getSku(), articulo.getNombre(), cantidad, pesoTotal);
        registros.add(registro);
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("\n=== HISTORIAL DE DESPACHOS ===");
        if (registros.isEmpty()) {
            System.out.println("No hay despachos realizados.");
        } else {
            for (String reg : registros) {
                System.out.println(reg);
            }
        }
    }
}
