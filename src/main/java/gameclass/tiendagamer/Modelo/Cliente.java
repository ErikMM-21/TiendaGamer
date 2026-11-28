
package gameclass.tiendagamer.Modelo;

public class Cliente extends Usuario{
    
    public Cliente(int User_id, String username, String password, String rol) {
        super(User_id, username, password, rol);
    }

    @Override
    public boolean permisoinventario() {
        return false;
    }
    
}
