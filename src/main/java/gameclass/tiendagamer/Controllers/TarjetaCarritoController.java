
package gameclass.tiendagamer.Controllers;

import gameclass.tiendagamer.Modelo.ItemCarrito;
import gameclass.tiendagamer.Util.Carrito;
import java.io.InputStream;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class TarjetaCarritoController implements Initializable {
    @FXML Label lbltitulo,lblprecio,lblsubtotal,lblcant;
    @FXML Button btnmenos,btnmas,btndelete;
    @FXML ImageView imgPcarrito;
    private ItemCarrito itemactual;
    private CarritoController carritoController;
    private Alert alerta=new Alert(Alert.AlertType.WARNING);
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
        btnmenos.setOnAction(evento->{
        Carrito.restarUno(itemactual);
        carritoController.actualizarVista();
        });
        btnmas.setOnAction(evento->{
        if(Carrito.agregarprod(itemactual.getProducto())){
             carritoController.actualizarVista();
            }else{
            alerta.setTitle("Stock");
            alerta.setContentText("no hay inventario");
            alerta.showAndWait();
            }
        });
        btndelete.setOnAction(evento->{
        Carrito.eliminarC(itemactual);
        carritoController.actualizarVista();
        });
    } 
    
    public void setTarjeta(ItemCarrito item,CarritoController carritoController){
    this.carritoController=carritoController;
    this.itemactual=item;
    lbltitulo.setText(item.getProducto().getNombre());
    lblprecio.setText(String.format("$%.2f",item.getProducto().getPrecio()));
    lblsubtotal.setText(item.subtotal()+"");
    lblcant.setText(item.getCantidad()+"");
    String img=item.getProducto().getRuta_imagen();
        InputStream is=null;
        if(img==null||img.trim().isEmpty()){
            is=getClass().getResourceAsStream("/gameclass/tiendagamer/img/default.jpg");
            }else{
            is=getClass().getResourceAsStream("/gameclass/tiendagamer/img/"+img.trim());
            if(is==null)is = getClass().getResourceAsStream("/gameclass/tiendagamer/img/default.jpg");
                 }
            if (is != null) {
            imgPcarrito.setImage(new Image(is));
            }
    }
    
}
