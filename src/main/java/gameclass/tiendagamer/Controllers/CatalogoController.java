
package gameclass.tiendagamer.Controllers;

import gameclass.tiendagamer.App;
import gameclass.tiendagamer.ConsultaDB.Productodb;
import gameclass.tiendagamer.ConsultaDB.Usuariodb;
import gameclass.tiendagamer.Modelo.Producto;
import gameclass.tiendagamer.Modelo.Usuario;
import gameclass.tiendagamer.Util.Sesion;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author marti
 */
public class CatalogoController implements Initializable {
    
    @FXML Label lblbuscador;
    @FXML TextField txtbuscador;
    @FXML Button btnlimpiar,btnnuevo,btncerrarS;
    @FXML FlowPane tarjetas;
    private String carrito = new String(Character.toChars(0x1F6D2));

    
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    lblbuscador.setText("Bienvenido: "+Sesion.getuser().getUsername());
    Productodb dao=new Productodb();
    
    /*Usuariodb user=new Usuariodb();
    Usuario u = user.login("Erik", "1234");
    Sesion.inicialsesion(u);*/
    
    btncerrarS.setOnAction(evento->{
    Sesion.cerrarsesion();
        try {
            App.setRoot("primary");
        } catch (IOException ex) {
            System.getLogger(CatalogoController.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    });

    
    if(Sesion.getuser()==null){
        btncerrarS.setText("Inicia Sesion");
        btnnuevo.setDisable(true);
        btnnuevo.setManaged(false);
        btnnuevo.setVisible(false);
        }else if(Sesion.getuser().permisoinventario()){
            btnnuevo.setDisable(false);
            }else{
                btnnuevo.setDisable(true);
                btnnuevo.setManaged(false);
                btnnuevo.setVisible(false);
                }
    
     btnnuevo.setOnAction(evento -> {
            try {
                App.setRoot("tertiary");
            } catch (IOException ex) {
                System.out.println("Error al abrir Nuevo Producto: " + ex.getMessage());
            }
        });
    
    
    txtbuscador.textProperty().addListener((obs,txtanterior,txtnuevo)->{
        String filtro=txtnuevo.trim();
            if(filtro.isEmpty()||filtro.length()<3){
                actualizarlista(dao.allprod());
                }
            if(filtro.length()>=3){
                actualizarlista(dao.busquedafiltros(filtro));
                }
        });
    btnlimpiar.setText("Carrito "+carrito);
    btnlimpiar.setOnAction(evento->{
        
                try {
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/gameclass/tiendagamer/Carrito.fxml"));
                    Parent root = loader.load();

                    // Crea la ventana emergente para mostrar Carrito.fxml
                    Stage ventanaCarrito = new Stage();
                    ventanaCarrito.setTitle("Tu Carrito de Compras");
                    ventanaCarrito.setScene(new Scene(root));
                    ventanaCarrito.setResizable(false);
                    ventanaCarrito.initModality(Modality.APPLICATION_MODAL);
                    ventanaCarrito.showAndWait();
                    actualizarlista(dao.allprod());

                } catch (IOException e) {
                    e.printStackTrace();
                }
        
        });
        actualizarlista(dao.allprod());
    }
    
    public void actualizarlista(ArrayList<Producto> lista){
       tarjetas.getChildren().clear();
       for(Producto e:lista){
           try{
               FXMLLoader tarjeta=new FXMLLoader(getClass().getResource("/gameclass/tiendagamer/TarjetaProducto.fxml"));
               VBox vtarjeta=tarjeta.load();
               TarjetaProductoController Controller=tarjeta.getController();
               Controller.setdata(e);
               tarjetas.getChildren().add(vtarjeta);
                }catch(IOException z){
               z.printStackTrace();
           }
        }
    }    
    
}
