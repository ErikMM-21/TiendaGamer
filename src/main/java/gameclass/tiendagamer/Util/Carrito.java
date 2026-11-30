
package gameclass.tiendagamer.Util;

import gameclass.tiendagamer.Modelo.ItemCarrito;
import gameclass.tiendagamer.Modelo.Producto;
import java.util.ArrayList;

/**
 *
 * @author marti
 */
public class Carrito {
    private static ArrayList<ItemCarrito> items=new ArrayList<>();
    
    
    public static boolean agregarprod(Producto p){
        if(p.getStock()<=0)return false;
        for(ItemCarrito e:items){
            if(e.getProducto().getProducto_id()==p.getProducto_id()){
                if((e.getCantidad()+1)<=p.getStock()){
                    e.setCantidad(e.getCantidad()+1);
                    return true;
                    }else{
                        return false;
                        }
                }
            }
                ItemCarrito n=new ItemCarrito(p,1);
                items.add(n);
                return true;
        }
    
    public static ArrayList<ItemCarrito> listaCarrito(){
      return items;  
    }
    public static double carTotal(){
    double total=0.0;
    for(ItemCarrito t:items){
        total=total+t.subtotal();
        }
    return total;
    }
    public static int cantCarrito(){
    int cc=0;
    for(ItemCarrito c:items){
        cc=cc+c.getCantidad();
        }
    return cc;
    }
    public static void vaciarCarrito(){
    items.clear();
    }
    public static void eliminarC(ItemCarrito i){
    items.remove(i);
    }
    public static void restarUno(ItemCarrito i){
        if(i.getCantidad()<=1){
            items.remove(i);
            }else{
            i.setCantidad(i.getCantidad()-1);
        }
    }
}
