package CentroDistribucion;

public interface IInventario {
    void agregarArticulo(IArticulo articulo);
    void mostrarInventario();
    IArticulo obtenerArticulo(String sku);
}