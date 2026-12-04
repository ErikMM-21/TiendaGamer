
package gameclass.tiendagamer.Controllers;

import gameclass.tiendagamer.ConsultaDB.Productodb;
import gameclass.tiendagamer.Modelo.ItemCarrito;
import gameclass.tiendagamer.Util.Carrito;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import gameclass.tiendagamer.Modelo.Venta;

/**
 * FXML Controller class
 *
 * @author marti
 */
public class CarritoController implements Initializable {
    @FXML VBox itembox;
    @FXML Label lblTotal;
    @FXML Button btnvaciar,btnCerrar,btnpedido;
    private Productodb dao=new Productodb();
    private CatalogoController cl=new CatalogoController();
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
        actualizarVista();
        btnvaciar.setOnAction(evento->{
        Carrito.vaciarCarrito();
        actualizarVista();
        });
        btnCerrar.setOnAction(evento->{
            //cl.actualizarlista(dao.allprod());
            Stage ventana = (Stage) btnCerrar.getScene().getWindow();
            ventana.close();
            
        });
        
        btnpedido.setOnAction(evento -> {

        Venta venta = new Venta();

        if (venta.hacerPedido()) {
          actualizarVista();
         }

        });
        
    }
    
  
    
    public void actualizarVista(){
    itembox.getChildren().clear();
    for(ItemCarrito i:Carrito.listaCarrito()){
        try{
            FXMLLoader detalle=new FXMLLoader(getClass().getResource("/gameclass/tiendagamer/TarjetaCarrito.fxml"));
            Parent xs=detalle.load();
            TarjetaCarritoController dtp=detalle.getController();
            dtp.setTarjeta(i, this);
            itembox.getChildren().add(xs);
            }catch(IOException q){
            q.printStackTrace();
            }
        }
    lblTotal.setText("$" + Carrito.carTotal());
    }
    
}
