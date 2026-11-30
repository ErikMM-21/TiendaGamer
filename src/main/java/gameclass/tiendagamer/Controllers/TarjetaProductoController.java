
package gameclass.tiendagamer.Controllers;

import gameclass.tiendagamer.Modelo.Producto;
import gameclass.tiendagamer.Util.Carrito;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author marti
 */
public class TarjetaProductoController implements Initializable {
    private Producto Productoactual;
    
    @FXML Label lblNombre,lblPlataforma,lblPrecio,lblStock;
    @FXML Button agregarcarrito;
    @FXML ImageView image_product;
    
    private String carrito = new String(Character.toChars(0x1F6D2));
    @FXML
    private void abrirDetalle(MouseEvent event){
        try{
            FXMLLoader detalle=new FXMLLoader(getClass().getResource("/gameclass/tiendagamer/DetalleProducto.fxml"));
            Parent xs=detalle.load();
            DetalleProductoController dtp=detalle.getController();
            dtp.setProducto(Productoactual);
            Stage ventana_detalle=new Stage();
            ventana_detalle.setTitle(Productoactual.getNombre());
            ventana_detalle.setScene(new Scene(xs));
            ventana_detalle.setResizable(false);
            ventana_detalle.initModality(Modality.APPLICATION_MODAL);
            ventana_detalle.showAndWait();
            }catch(IOException q){
            System.out.println(q.getStackTrace());
            }
        }
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
        agregarcarrito.setText(carrito);
        agregarcarrito.setOnAction(evento->{
        Carrito.agregarprod(Productoactual);
        System.out.print(""+Carrito.carTotal());
        });
        
    }

    public void setdata(Producto p){
        this.Productoactual=p;
        lblNombre.setText(p.getNombre());
        lblPlataforma.setText("Plataforma: "+p.getPlataforma());
        lblPrecio.setText("$"+p.getPrecio());
        lblStock.setText("Stock: "+p.getStock());
        String img=p.getRuta_imagen();
        InputStream is=null;
        if(img==null||img.trim().isEmpty()){
            is=getClass().getResourceAsStream("/gameclass/tiendagamer/img/default.jpg");
            }else{
            is=getClass().getResourceAsStream("/gameclass/tiendagamer/img/"+img.trim());
            if(is==null)is = getClass().getResourceAsStream("/gameclass/tiendagamer/img/default.jpg");
                 }
            if (is != null) {
        image_product.setImage(new Image(is));
    }
        
        }
    
}
