
package gameclass.tiendagamer.Util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexiondb {
    private static final String url="jdbc:sqlite:Tienda.db";

    
    
    public static Connection conectar(){
        Connection conn=null;
        try{
         conn =DriverManager.getConnection(url);
        }catch(SQLException e){
         System.err.println(e.getMessage());
        }
        
        return conn;
    }
}
