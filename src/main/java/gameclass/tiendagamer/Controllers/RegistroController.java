
package gameclass.tiendagamer.Controllers;

import gameclass.tiendagamer.App;
import gameclass.tiendagamer.ConsultaDB.Usuariodb;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

/**
 *
 * @author marti
 */
public class RegistroController implements Initializable{
    @FXML TextField txtusuario;
    @FXML PasswordField txtcontra, txtrepetir;
    @FXML Button btncrear, btnvolver;
    @FXML Label lblmensaje;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        btncrear.setOnAction(evento->{
            String us=txtusuario.getText().trim();
            String contra=txtcontra.getText();
            if(us.isEmpty()||contra.isEmpty()){
                lblmensaje.setText("Llena todos los campos");
            }else if(!contra.equals(txtrepetir.getText())){
                lblmensaje.setText("Las contrasenias no son iguales");
            }else{
                Usuariodb dao=new Usuariodb();
                if(dao.registrar(us, contra)){
                    txtusuario.clear();
                    txtcontra.clear();
                    txtrepetir.clear();
                    lblmensaje.setText("Cuenta creada, ya puedes iniciar sesion");
                }else{
                    lblmensaje.setText("No se pudo crear la cuenta, quiza ese usuario ya existe");
                }
            }
        });
        btnvolver.setOnAction(evento->{
            try{
                App.setRoot("primary");
            }catch(IOException ex){
                System.out.println("Error al volver: "+ex.getMessage());
            }
        });
    }
    
    
    
    
}
