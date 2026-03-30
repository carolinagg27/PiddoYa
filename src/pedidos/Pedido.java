package pedidos;

import java.util.*;

public class Pedido {
    private Cliente cliente;
    private List<Producto> productos;
    private EstrategiaPago estrategia;

    public Pedido(Cliente cliente) {
        this.cliente = cliente;
        this.productos = new ArrayList<>();
    }

    public void agregarProducto(Producto p) {
        productos.add(p);
    }

    public List<Producto> getProductos() {
        return productos;
    }

    public double calcularTotal() {
        return productos.stream()
                .mapToDouble(Producto::getPrecio)
                .sum();
    }

    public void setEstrategia(EstrategiaPago estrategia) {
        this.estrategia = estrategia;
    }

    public double totalConPago() {
        return estrategia.pagar(calcularTotal());
    }

    public Cliente getCliente() {
        return cliente;
    }
}