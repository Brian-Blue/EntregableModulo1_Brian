package CentroDistribucion;

public class Articulo {
    private String sku;
    private String nombre;
    private int stock;
    private String unidadMedida;
    private String ubicacion;

    public Articulo(String sku, String nombre, int stock, String unidadMedida, String ubicacion) {
        this.sku = sku;
        this.nombre = nombre;
        this.stock = stock;
        this.unidadMedida = unidadMedida;
        this.ubicacion = ubicacion;
    }

    public String getSku() {
        return sku;
    }

    public String getNombre() {
        return nombre;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getUnidadMedida() {
        return unidadMedida;
    }

    public String getUbicacion() {
        return ubicacion;
    }
}
