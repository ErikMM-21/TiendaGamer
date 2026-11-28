
package gameclass.tiendagamer.Util;
import gameclass.tiendagamer.Modelo.Usuario;

public class Sesion {
    
    private static Usuario current_user=null;
    
    public static void inicialsesion(Usuario u){
    current_user=u;
    }
    public static  Usuario getuser(){
        return current_user;
    }
    public static void cerrarsesion(){
    current_user=null;
    }
    public static boolean active_sesion(){
    if(current_user!=null){
        return true;
            }else{
                return false;
            }
    }
    
    
}
