package CentroDistribucion;

public class DetalleDespacho {
    private Articulo articulo;
    private int cantidad;

    public DetalleDespacho(Articulo articulo, int cantidad) {
        this.articulo = articulo;
        this.cantidad = cantidad;
    }

    public Articulo getArticulo() {
        return articulo;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void mostrarDetalle() {
        System.out.printf("Artículo: %-15s | SKU: %-8s | Cantidad: %d %s%n",
                articulo.getNombre(), articulo.getSku(), cantidad, articulo.getUnidadMedida());
    }
}

