package pedidos;

public class Cliente extends Usuario {
    private String direccion;

    public Cliente(String nombre, String direccion) {
        super(nombre);
        this.direccion = direccion;
    }

    public String getDireccion() {
        return direccion;
    }
}