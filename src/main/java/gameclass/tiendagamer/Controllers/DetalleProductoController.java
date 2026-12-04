/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package gameclass.tiendagamer.Controllers;

import gameclass.tiendagamer.App;
import gameclass.tiendagamer.Modelo.Producto;
import gameclass.tiendagamer.Util.Carrito;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author marti
 */
public class DetalleProductoController implements Initializable {
    @FXML Label lblNombre,lbltipo,lblPlataforma,lblPrecio,lblStock,lbltags;
    @FXML Button btnagregar,btncerrar,editbtn;
    @FXML ImageView Imagendetalle;
    
    private Producto ProductoDetalle;
    
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
        editbtn.setOnAction(evento->{
            TertiaryController.selecproducto=ProductoDetalle;
            try {
                App.setRoot("tertiary");
            } catch (IOException ex) {
                System.getLogger(DetalleProductoController.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
            Stage detalle=(Stage)btncerrar.getScene().getWindow();
            detalle.close();
        });
        btncerrar.setOnAction(evento->{
            Stage detalle=(Stage)btncerrar.getScene().getWindow();
            detalle.close();
            });
        btnagregar.setOnAction(evento->{
        Carrito.agregarprod(ProductoDetalle);
        Stage detalle=(Stage)btncerrar.getScene().getWindow();
            detalle.close();
        
        });
    } 
    
    public void setProducto(Producto p){
        this.ProductoDetalle=p;
        lblNombre.setText(p.getNombre());
        lbltipo.setText(p.getTipo());
        lblPlataforma.setText("Plataforma: "+p.getPlataforma());
        lblPrecio.setText("$"+p.getPrecio());
        lblStock.setText("Stock: "+p.getStock());
        lbltags.setText("#"+p.getTags().trim()+" ");
        String img=p.getRuta_imagen();
        InputStream is=null;
        if(img==null||img.trim().isEmpty()){
            is=getClass().getResourceAsStream("/gameclass/tiendagamer/img/default.jpg");
            }else{
            is=getClass().getResourceAsStream("/gameclass/tiendagamer/img/"+img.trim());
            if(is==null)is = getClass().getResourceAsStream("/gameclass/tiendagamer/img/default.jpg");
                 }
            if (is != null) {
        Imagendetalle.setImage(new Image(is));
    }
        
        }
    
}
