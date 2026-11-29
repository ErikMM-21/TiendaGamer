
package gameclass.tiendagamer.Controllers;

import gameclass.tiendagamer.Modelo.Producto;
import java.io.InputStream;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

/**
 * FXML Controller class
 *
 * @author marti
 */
public class TarjetaProductoController implements Initializable {
    @FXML Label lblNombre,lblPlataforma,lblPrecio,lblStock;
    @FXML ImageView image_product;
    
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }

    public void setdata(Producto p){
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
