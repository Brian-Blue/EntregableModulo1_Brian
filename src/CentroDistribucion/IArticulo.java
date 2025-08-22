package CentroDistribucion;

public interface IArticulo {
    String getSku();
    String getNombre();
    int getStock();
    String getUnidad();
    String getUbicacion();
    double getPesoUnitario();
    void setStock(int nuevoStock);
}