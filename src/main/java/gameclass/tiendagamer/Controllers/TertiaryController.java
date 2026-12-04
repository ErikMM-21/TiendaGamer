package gameclass.tiendagamer.Controllers;

import gameclass.tiendagamer.App;
import gameclass.tiendagamer.Modelo.Producto;
import gameclass.tiendagamer.ConsultaDB.Productodb;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextField;

public class TertiaryController {

    private static final String TEXTO_DEFAULT_TIPO = "Seleccionar Tipo";
    private static final String TEXTO_DEFAULT_PLATAFORMA = "Seleccionar Plataforma";

    @FXML
    private TextField txtnombre;

    @FXML
    private MenuButton txttipo;

    @FXML
    private MenuButton txtplataforma;

    @FXML
    private TextField txtprecio;

    @FXML
    private TextField txtgarantia;

    @FXML
    private TextField txtstock;

    @FXML
    private TextField txtri;

    @FXML
    private TextField txttags;
    
    static Producto selecproducto=null;

    // Acceso a la base de datos
    private final Productodb dao = new Productodb();

    @FXML
    public void initialize() {
        
        if(selecproducto!=null){
        txtnombre.setText(selecproducto.getNombre());
        txtgarantia.setText(selecproducto.getGarantia());
        txtprecio.setText(""+selecproducto.getPrecio());
        txtstock.setText(""+selecproducto.getStock());
        txttags.setText(selecproducto.getTags());
        }
        
        for (MenuItem item : txttipo.getItems()) {
            item.setOnAction(event -> txttipo.setText(item.getText()));
        }

        for (MenuItem item : txtplataforma.getItems()) {
            item.setOnAction(event -> txtplataforma.setText(item.getText()));
        }
    }

    @FXML
    private void agregarProducto() {
        // Obtener datos de la vista limpiando espacios extra
        String nombre = txtnombre.getText().trim();
        String tipo = txttipo.getText();
        String plataforma = txtplataforma.getText();
        String precioTexto = txtprecio.getText().trim();
        String garantia = txtgarantia.getText().trim();
        String stockTexto = txtstock.getText().trim();
        String rutaImagen = txtri.getText().trim();
        String tags = txttags.getText().trim();

        // Validar campos vacíos
        if (nombre.isEmpty() || tipo.equals(TEXTO_DEFAULT_TIPO)
                || plataforma.equals(TEXTO_DEFAULT_PLATAFORMA) || precioTexto.isEmpty()
                || garantia.isEmpty() || stockTexto.isEmpty()
                || tags.isEmpty()) {

            mostrarMensaje("Error",
                    "Todos los campos son obligatorios.",
                    Alert.AlertType.WARNING);
            return;
        }

        try {
            // Convertir datos numéricos
            double precio = Double.parseDouble(precioTexto);
            int stock = Integer.parseInt(stockTexto);

            // Validar valores negativos
            if (precio < 0 || stock < 0) {
                mostrarMensaje("Error",
                        "El precio y el stock no pueden ser negativos.",
                        Alert.AlertType.WARNING);
                return;
            }

            // Crear objeto Producto
            Producto p = new Producto(
                    nombre,
                    tipo,
                    plataforma,
                    precio,
                    garantia,
                    stock,
                    rutaImagen,
                    tags
            );

            // Guardar en SQLite
            if(selecproducto!=null){
                selecproducto.setNombre(nombre);
                selecproducto.setTipo(tipo);
                selecproducto.setPlataforma(plataforma);
                selecproducto.setPrecio(precio);
                selecproducto.setGarantia(garantia);
                selecproducto.setStock(stock);
                if(rutaImagen!="")selecproducto.setRuta_imagen(rutaImagen);
                selecproducto.setTags(tags);
            if(dao.editproducto(selecproducto)){
            mostrarMensaje("Producto se edito correctamente",
                        "El producto se guardó correctamente.",
                        Alert.AlertType.INFORMATION);
            limpiarCampos();}else{System.out.print("Error al agregar");}
            }else{
            boolean resultado = dao.nuevoproducto(p);
            if (resultado) {
                mostrarMensaje("Producto agregado",
                        "El producto se guardó correctamente.",
                        Alert.AlertType.INFORMATION);
                limpiarCampos();
            } else {
                mostrarMensaje("Error",
                        "No se pudo guardar el producto.",
                        Alert.AlertType.ERROR);
            }
            }

            

        } catch (NumberFormatException e) {
            mostrarMensaje("Error de formato",
                    "El precio debe ser decimal y el stock un número entero.",
                    Alert.AlertType.WARNING);
        }
        selecproducto=null;
    }

    private void mostrarMensaje(String titulo, String mensaje, Alert.AlertType tipo) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

    private void limpiarCampos() {
        txtnombre.clear();
        txtprecio.clear();
        txtgarantia.clear();
        txtstock.clear();
        txtri.clear();
        txttags.clear();
        txttipo.setText(TEXTO_DEFAULT_TIPO);
        txtplataforma.setText(TEXTO_DEFAULT_PLATAFORMA);
    }

    @FXML
    private void switchToPrimary() throws IOException {
        App.setRoot("Catalogo");
    }
}

