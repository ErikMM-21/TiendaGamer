
package gameclass.tiendagamer.ConsultaDB;

import gameclass.tiendagamer.Modelo.Producto;
import gameclass.tiendagamer.Util.Conexiondb;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;


public class Productodb {
    
    
    public ArrayList<Producto> allprod(){
    
        ArrayList<Producto> lista=new ArrayList<>();
        
        try(Connection conn=Conexiondb.conectar();
            PreparedStatement ps=conn.prepareStatement("SELECT producto_id, Nombre, Tipo, Plataforma, Precio, Garantia, Stock, ruta_imagen, tags FROM Productos");
            ResultSet rs=ps.executeQuery();
                ){
            
                while(rs.next()){
                   Producto p=new Producto(
                   rs.getInt("producto_id"),
                   rs.getString("Nombre"),
                   rs.getString("Tipo"),
                   rs.getString("Plataforma"),
                   rs.getDouble("Precio"),
                   rs.getString("Garantia"),
                   rs.getInt("Stock"),
                   rs.getString("ruta_imagen"),
                   rs.getString("tags"));
                   lista.add(p);
                }
            
            }catch(SQLException e){
                System.out.println(e);
            }
        return lista;
    }
    
    public ArrayList<Producto> busquedafiltros(String busqueda){
        ArrayList<Producto> lista=new ArrayList<>();
        if(busqueda==null||busqueda.trim().length()<3)return lista;
        busqueda=busqueda.trim();
        String qr="SELECT * FROM Productos WHERE Nombre LIKE ?"
                + " OR Plataforma LIKE ? OR tags LIKE ?";
        try(Connection conn=Conexiondb.conectar();
            PreparedStatement ps=conn.prepareStatement(qr);
            ){
            ps.setString(1, "%"+busqueda+"%");
            ps.setString(2, "%"+busqueda+"%");
            ps.setString(3, "%"+busqueda+"%");
                try(ResultSet rs=ps.executeQuery();){
                        while(rs.next()){
                       Producto p=new Producto(
                       rs.getInt("producto_id"),
                       rs.getString("Nombre"),
                       rs.getString("Tipo"),
                       rs.getString("Plataforma"),
                       rs.getDouble("Precio"),
                       rs.getString("Garantia"),
                       rs.getInt("Stock"),
                       rs.getString("ruta_imagen"),
                       rs.getString("tags"));
                       lista.add(p);
                    }
                }
        }catch(SQLException e){
                    System.out.println("Error filtros: "+e.getMessage());
                    }
    return lista;
    }
    
    public boolean nuevoproducto(Producto p){
        String upd="INSERT INTO Productos (Nombre, Tipo, Plataforma, Precio, Garantia,"
                + " Stock, ruta_imagen, tags) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try(Connection conn=Conexiondb.conectar();
            PreparedStatement ps=conn.prepareStatement(upd);){
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getTipo());
            ps.setString(3, p.getPlataforma());
            ps.setDouble(4, p.getPrecio());
            ps.setString(5, p.getGarantia());
            ps.setInt(6, p.getStock());
            ps.setString(7, p.getRuta_imagen());
            ps.setString(8, p.getTags());
            return ps.executeUpdate()>0;
        }catch(SQLException e){
        System.out.println(e.getMessage());
        return false;
        }
    }
    
    public boolean editproducto(Producto p){
        String upd="UPDATE Productos SET  Nombre = ?, Tipo = ?, Plataforma = ?, Precio = ?, Garantia = ?,"
                + " Stock =?, ruta_imagen = ?, tags =? WHERE Producto_id = ?";
        try(Connection conn=Conexiondb.conectar();
            PreparedStatement ps=conn.prepareStatement(upd);){
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getTipo());
            ps.setString(3, p.getPlataforma());
            ps.setDouble(4, p.getPrecio());
            ps.setString(5, p.getGarantia());
            ps.setInt(6, p.getStock());
            ps.setString(7, p.getRuta_imagen());
            ps.setString(8, p.getTags());
            ps.setInt(9, p.getProducto_id());
            return ps.executeUpdate()>0;
        }catch(SQLException e){
        System.out.println(e.getMessage());
        return false;
        }
    }
    
}
