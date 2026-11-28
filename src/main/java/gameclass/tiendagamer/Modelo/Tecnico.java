
package gameclass.tiendagamer.Modelo;

public class Tecnico extends Usuario{
    private int id_empleado;
    
    public Tecnico(int User_id, String username, String password, String rol,int id_empleado) {
        super(User_id, username, password, rol);
    }

    @Override
    public boolean permisoinventario() {
        return false;
    }
    
}
