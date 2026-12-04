package gameclass.tiendagamer.Util;

import com.lowagie.text.Document;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.PdfWriter;
import gameclass.tiendagamer.Modelo.ItemCarrito;
import gameclass.tiendagamer.Modelo.Venta;
import java.io.File;
import java.io.FileOutputStream;
import java.time.format.DateTimeFormatter;

public class GeneradorFactura {

    public static File generarTicketPDF(Venta venta) throws Exception {
        File temporal = File.createTempFile("ticket_", ".pdf");
        temporal.deleteOnExit();

        Document doc = new Document(new Rectangle(220f, 500f), 10f, 10f, 12f, 12f);
        PdfWriter.getInstance(doc, new FileOutputStream(temporal));
        doc.open();

        Font titulo = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12);
        Font texto = FontFactory.getFont(FontFactory.HELVETICA, 9);

        doc.add(new Paragraph("TIENDA GAMER", titulo));
        doc.add(new Paragraph("Venta #" + venta.getNumeroVenta(), texto));

        if (venta.getFecha() != null) {
            String fecha = venta.getFecha().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
            doc.add(new Paragraph("Fecha: " + fecha, texto));
        }

        doc.add(new Paragraph("------------------------------", texto));

        for (ItemCarrito item : venta.getProductos()) {
            String linea = String.format(
                "%s x%d - $%.2f",
                item.getProducto().getNombre(),
                item.getCantidad(),
                item.subtotal()
            );
            doc.add(new Paragraph(linea, texto));
        }

        doc.add(new Paragraph("------------------------------", texto));
        doc.add(new Paragraph(String.format("TOTAL: $%.2f", venta.getTotal()), titulo));
        doc.add(new Paragraph("Gracias por tu compra", texto));

        doc.close();
        return temporal;
    }
}