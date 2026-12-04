
package gameclass.tiendagamer.ConsultaDB;

import gameclass.tiendagamer.Modelo.Cliente;
import gameclass.tiendagamer.Modelo.Tecnico;
import gameclass.tiendagamer.Modelo.Usuario;
import gameclass.tiendagamer.Modelo.Vendedor;
import gameclass.tiendagamer.Util.Conexiondb;
import gameclass.tiendagamer.Util.Seguridad;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


public class Usuariodb {
    public Usuario login(String Usuario,String simple_password){
        String contra=Seguridad.MD5(simple_password);
        String qr="SELECT * "
                + "FROM Usuarios WHERE username = ? AND password = ?";
        try(Connection conn=Conexiondb.conectar();
            PreparedStatement ps=conn.prepareStatement(qr);
                ){
        ps.setString(1, Usuario);
        ps.setString(2, contra);
        try(ResultSet rs=ps.executeQuery();){
            if(!rs.next()){
                return null;
            } else {
                int id=rs.getInt("User_id");
                String rol=rs.getString("rol");
                int eid=rs.getInt("id_empleado");
                if(rol.equalsIgnoreCase("Vendedor"))return new Vendedor(id,Usuario,contra,rol,eid);
                if(rol.equalsIgnoreCase("Tecnico"))return new Tecnico(id,Usuario,contra,rol,eid);
                if(rol.equalsIgnoreCase("Cliente"))return new Cliente(id,Usuario,contra,rol);
            }
         }
        }catch(SQLException e){
            System.err.println(e.getMessage());
        }
        return null;
    }
    public boolean registrar(String usuario,String contrasenia_simple){
        String contra=Seguridad.MD5(contrasenia_simple);
        String qr="INSERT INTO Usuarios (username, password, rol) VALUES (?, ?, 'Cliente')";
        try(Connection conexion=Conexiondb.conectar();
            PreparedStatement consulta=conexion.prepareStatement(qr);
                ){
        consulta.setString(1, usuario);
        consulta.setString(2, contra);
        consulta.executeUpdate();
        return true;
        }catch(SQLException e){
            System.err.println(e.getMessage());
            return false;
        }
    }
}
