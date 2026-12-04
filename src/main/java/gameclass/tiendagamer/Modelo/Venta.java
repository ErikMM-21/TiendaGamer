
package gameclass.tiendagamer.Modelo;
import gameclass.tiendagamer.Util.Carrito;
import gameclass.tiendagamer.Util.GeneradorFactura;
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

    public Venta() {
    }

    public boolean hacerPedido() {

        // Comprobar carrito vacío
        if (Carrito.listaCarrito().isEmpty()) {
            mostrarAlerta(
                Alert.AlertType.WARNING,
                "Carrito vacío",
                "Agrega productos antes de realizar el pedido."
            );
            return false;
        }

        try {

            // Crear copia de los productos
            productos = new ArrayList<>();

            for (ItemCarrito item : Carrito.listaCarrito()) {
                productos.add(
                    new ItemCarrito(
                        item.getProducto(),
                        item.getCantidad()
                    )
                );
            }

            // Registrar información de la venta
            numeroVenta = contadorVentas++;
            fecha = LocalDateTime.now();
            total = calcularTotal();

            // Generar factura
            File factura = GeneradorFactura.generarTicketPDF(this);

            // Abrir PDF
            if (Desktop.isDesktopSupported()) {
                Desktop.getDesktop().open(factura);
            }

            // Vaciar carrito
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

