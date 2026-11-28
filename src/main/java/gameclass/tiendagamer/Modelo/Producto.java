
package gameclass.tiendagamer.Modelo;

public class Producto {
    private int producto_id;
    private String Nombre;
    private String Tipo;
    private String Plataforma;
    private double Precio;
    private String Garantia;
    private int Stock;
    private String ruta_imagen;
    private String tags;

    public Producto() {
    }

    public Producto(String Nombre, String Tipo, String Plataforma, double Precio, String Garantia, int Stock, String ruta_imagen, String tags) {
        this.Nombre = Nombre;
        this.Tipo = Tipo;
        this.Plataforma = Plataforma;
        this.Precio = Precio;
        this.Garantia = Garantia;
        this.Stock = Stock;
        this.ruta_imagen = ruta_imagen;
        this.tags = tags;
    }
    
    public Producto(int producto_id, String Nombre, String Tipo, String Plataforma, double Precio, String Garantia, int Stock, String ruta_imagen, String tags) {
        this.producto_id = producto_id;
        this.Nombre = Nombre;
        this.Tipo = Tipo;
        this.Plataforma = Plataforma;
        this.Precio = Precio;
        this.Garantia = Garantia;
        this.Stock = Stock;
        this.ruta_imagen = ruta_imagen;
        this.tags = tags;
    }

    public int getProducto_id() {
        return producto_id;
    }

    public String getNombre() {
        return Nombre;
    }

    public String getTipo() {
        return Tipo;
    }

    public String getPlataforma() {
        return Plataforma;
    }

    public double getPrecio() {
        return Precio;
    }

    public String getGarantia() {
        return Garantia;
    }

    public int getStock() {
        return Stock;
    }

    public String getRuta_imagen() {
        return ruta_imagen;
    }

    public String getTags() {
        return tags;
    }

    public void setProducto_id(int producto_id) {
        this.producto_id = producto_id;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public void setTipo(String Tipo) {
        this.Tipo = Tipo;
    }

    public void setPlataforma(String Plataforma) {
        this.Plataforma = Plataforma;
    }

    public void setPrecio(double Precio) {
        this.Precio = Precio;
    }

    public void setGarantia(String Garantia) {
        this.Garantia = Garantia;
    }

    public void setStock(int Stock) {
        this.Stock = Stock;
    }

    public void setRuta_imagen(String ruta_imagen) {
        this.ruta_imagen = ruta_imagen;
    }

    public void setTags(String tags) {
        this.tags = tags;
    }
    
    
    
    
    
}
