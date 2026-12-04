package gameclass.tiendagamer;

import gameclass.tiendagamer.ConsultaDB.Productodb;
import gameclass.tiendagamer.ConsultaDB.Usuariodb;
import gameclass.tiendagamer.Modelo.Producto;
import gameclass.tiendagamer.Modelo.Usuario;
import gameclass.tiendagamer.Util.Seguridad;
import gameclass.tiendagamer.Util.Sesion;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class PrimaryController implements Initializable{
    
    @FXML Button btniniciar,btncrearcuenta;
    @FXML Label txt1;
    @FXML TextField txtuser,txtcontra;
    
    @FXML
    private void switchToSecondary() throws IOException {
        App.setRoot("secondary");
    }
    @FXML
    private void switchToTertiary() throws IOException {
        App.setRoot("tertiary");
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
    btniniciar.setOnAction(evento->{
        String us=txtuser.getText();
        String contra=txtcontra.getText();
        Usuariodb dao=new Usuariodb();
        Usuario u= dao.login(us, contra);
        txt1.setText("");
        if(u !=null){
            Sesion.inicialsesion(u);
            txt1.setText("Sesion iniciada="+u.getUsername());
            }else{
            txt1.setText("Error Usuario o contrasenia incorrecto");
            }
        
        try {
            App.setRoot("Catalogo");
        } catch (IOException ex) {
            System.getLogger(PrimaryController.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    
        });
    /*buscar.setOnAction(evento->{
        txt1.clear();
        //Producto h=new Producto("Holow Knight","Videojuego","PlayStation",200.99,"1 Mes",10,"caballerito.jpg","Caballero noche ps5 aventura metroid espada");
        String busqueda=txtuser.getText();
        Productodb dao=new Productodb();
        //dao.nuevoproducto(h);
        if(busqueda.isEmpty()){
        ArrayList<Producto> lista=dao.allprod();
            for(Producto e: lista){
                txt1.appendText("Producto: "+e.getNombre()+"| "+e.getTipo()+"| "+e.getPlataforma()+"| "+e.getPrecio()+"| "+e.getGarantia()+"| "+e.getStock()+"\n");
                txt1.appendText("tags: "+e.getTags()+"\n\n");
            }
        }else{
        ArrayList<Producto> lista=dao.busquedafiltros(busqueda);
            for(Producto e: lista){
                txt1.appendText("Producto: "+e.getNombre()+"| "+e.getTipo()+"| "+e.getPlataforma()+"| "+e.getPrecio()+"| "+e.getGarantia()+"| "+e.getStock()+"\n");
                txt1.appendText("tags: "+e.getTags()+"\n\n");
                }
            }
        });*/
    
    btncrearcuenta.setOnAction(evento->{
        try {
            App.setRoot("Registro");
        } catch (IOException ex) {
            System.getLogger(PrimaryController.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    });
    }
}
