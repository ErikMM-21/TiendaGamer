
package gameclass.tiendagamer.Modelo;

public abstract class Usuario {
    protected int User_id;
    protected String username;
    protected String password;
    protected String rol;
    
    //puede manipular inventario
    public abstract boolean permisoinventario();

    public Usuario(int User_id, String username, String password, String rol) {
        this.User_id = User_id;
        this.username = username;
        this.password = password;
        this.rol = rol;
    }

    public int getUser_id() {
        return User_id;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getRol() {
        return rol;
    }

    public void setUser_id(int User_id) {
        this.User_id = User_id;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }
    
    
}
