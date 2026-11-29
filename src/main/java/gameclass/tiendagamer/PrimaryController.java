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
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class PrimaryController implements Initializable{
    
    @FXML Button buscar;
    @FXML TextArea txt1;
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
    /*buscar.setOnAction(evento->{
        String us=txtuser.getText();
        String contra=txtcontra.getText();
        Usuariodb dao=new Usuariodb();
        Usuario u= dao.login(us, contra);
        txt1.clear();
        if(u !=null){
            Sesion.inicialsesion(u);
            txt1.appendText("Sesion iniciada="+u.getUsername());
            txt1.appendText("\nRol detectado: "+u.getRol());
            txt1.appendText("\nPermiso de inventario?: "+ u.permisoinventario());
            }else{
            txt1.appendText("Error Usuario o contrasenia incorrecto");
            txt1.appendText("\ncontra: "+ Seguridad.MD5(contra));
            txt1.appendText("\nname: "+us);
            txt1.appendText("\nRuta db: "+ new java.io.File("Tienda.db").getAbsolutePath());
            txt1.appendText("\nRuta db: "+ new java.io.File("Tienda.db").exists());
            try(java.sql.Connection c=gameclass.tiendagamer.Util.Conexiondb.conectar();
                    java.sql.ResultSet r= c.createStatement().executeQuery("SELECT * FROM Usuarios")){
                    while(r.next()){
                    txt1.appendText("\nDB fila-> ["+r.getString("username")+"]|["+r.getString("password")+"]|["+r.getString("rol")+"]");
                    }
            }catch(Exception ex){
            txt1.appendText("\nException: "+ ex.getMessage());
            }
            }
        });*/
    buscar.setOnAction(evento->{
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
        });
    }
}
