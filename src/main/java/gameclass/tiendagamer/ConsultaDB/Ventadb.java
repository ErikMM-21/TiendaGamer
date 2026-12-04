
package gameclass.tiendagamer.ConsultaDB;

import gameclass.tiendagamer.Modelo.ItemCarrito;
import gameclass.tiendagamer.Modelo.Venta;
import gameclass.tiendagamer.Util.Conexiondb;
import gameclass.tiendagamer.Util.Sesion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author marti
 */
public class Ventadb {
    
    public boolean Rventa(Venta v){
        int id=0;
        if (v == null || v.getProductos().isEmpty() || Sesion.getuser() == null) {
        return false;
    }
    String upd="INSERT INTO Ventas (producto_id, User_id, Cantidad, Total, Fecha) VALUES (?, ?, ?, ?, ?)";
        try(Connection conn=Conexiondb.conectar();
            PreparedStatement ps=conn.prepareStatement(upd);){
            int sesion=Sesion.getuser().getUser_id();
            String fecha=v.getFecha().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
            for (ItemCarrito item : v.getProductos()) {
            id=item.getProducto().getProducto_id();
            ps.setInt(1, id);
            ps.setInt(2, sesion);
            ps.setInt(3, item.getCantidad());
            ps.setDouble(4, item.subtotal());
            ps.setString(5, fecha);
            ps.addBatch();
            }
            int[] filasAfectadas = ps.executeBatch();
            return filasAfectadas.length == v.getProductos().size();
        }catch(SQLException e){
        System.out.println(e.getMessage());
        return false;
        }
    }
    
}
