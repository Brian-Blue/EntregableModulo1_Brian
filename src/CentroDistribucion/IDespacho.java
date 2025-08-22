package CentroDistribucion;

public interface IDespacho {
    void agregarArticulo(IArticulo articulo, int cantidad);
    void mostrarDetalles();
}