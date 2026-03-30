package pedidos;

import java.util.*;

public class Restaurante {
    private String nombre;
    private List<Producto> productos;

    public Restaurante(String nombre) {
        this.nombre = nombre;
        this.productos = new ArrayList<>();
    }

    public void agregarProducto(Producto p) {
        productos.add(p);
    }

    public String getNombre() {
        return nombre;
    }

    public List<Producto> getProductos() {
        return productos;
    }
}