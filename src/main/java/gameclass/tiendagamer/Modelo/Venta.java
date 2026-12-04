
package gameclass.tiendagamer.Modelo;
import gameclass.tiendagamer.ConsultaDB.Productodb;
import gameclass.tiendagamer.ConsultaDB.Ventadb;
import gameclass.tiendagamer.Util.Carrito;
import gameclass.tiendagamer.Util.GeneradorFactura;
import gameclass.tiendagamer.Util.Sesion;
import java.awt.Desktop;
import java.io.File;
import java.time.LocalDateTime;
import java.util.ArrayList;
import javafx.scene.control.Alert;

public class Venta {

    private static int contadorVentas = 1;

    private int numeroVenta;
    private LocalDateTime fecha;
    private ArrayList<ItemCarrito> productos;
    private double total;
    private Productodb dao=new Productodb();
    private Ventadb vao=new Ventadb();

    public Venta() {
    }

    public boolean hacerPedido() {

    // 1. Comprobar carrito vacío y sesión activa
    if (Carrito.listaCarrito().isEmpty()) {
        mostrarAlerta(
            Alert.AlertType.WARNING,
            "Carrito vacío",
            "Agrega productos antes de realizar el pedido."
        );
        return false;
    }

    if (Sesion.getuser() == null) {
        mostrarAlerta(
            Alert.AlertType.WARNING,
            "Sesión no iniciada",
            "Debes iniciar sesión para completar la compra."
        );
        return false;
    }

    try {
        // 2. Validar stock de TODOS los productos antes de tocar la base de datos
        for (ItemCarrito item : Carrito.listaCarrito()) {
            if (item.getProducto().getStock() < item.getCantidad()) {
                mostrarAlerta(
                    Alert.AlertType.WARNING,
                    "Stock insuficiente",
                    "No hay suficientes unidades de: " + item.getProducto().getNombre()
                );
                return false;
            }
        }

        // 3. Registrar información de la venta y guardar en BD
        productos = new ArrayList<>();
        for (ItemCarrito item : Carrito.listaCarrito()) {
            productos.add(new ItemCarrito(item.getProducto(), item.getCantidad()));
        }

        numeroVenta = contadorVentas++;
        fecha = LocalDateTime.now();
        total = calcularTotal();

        if (!vao.Rventa(this)) {
            mostrarAlerta(
                Alert.AlertType.ERROR,
                "Error de registro",
                "No se pudo guardar la venta en la base de datos."
            );
            return false;
        }

        // 4. Descontar inventario en memoria y SQLite
        for (ItemCarrito item : productos) {
            int nuevoStock = item.getProducto().getStock() - item.getCantidad();
            item.getProducto().setStock(nuevoStock);
            dao.editproducto(item.getProducto());
        }

        // 5. Generar y abrir factura PDF
        File factura = GeneradorFactura.generarTicketPDF(this);
        if (factura != null && Desktop.isDesktopSupported()) {
            Desktop.getDesktop().open(factura);
        }

        // 6. Vaciar carrito y confirmar
        Carrito.vaciarCarrito();

        mostrarAlerta(
            Alert.AlertType.INFORMATION,
            "Pedido realizado",
            "Tu factura se generó correctamente"
        );

        return true;

    } catch (Exception e) {
        mostrarAlerta(
            Alert.AlertType.ERROR,
            "Error al realizar pedido",
            e.getMessage()
        );
        e.printStackTrace();
        return false;
    }
}

    private double calcularTotal() {

        double suma = 0;

        for (ItemCarrito item : productos) {
            suma += item.subtotal();
        }

        return suma;
    }

    private void mostrarAlerta(
        Alert.AlertType tipo,
        String titulo,
        String mensaje
    ) {

        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

    public int getNumeroVenta() {
        return numeroVenta;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public ArrayList<ItemCarrito> getProductos() {
        return new ArrayList<>(productos);
    }

    public double getTotal() {
        return total;
    }
}

