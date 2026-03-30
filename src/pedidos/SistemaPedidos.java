package pedidos;

import java.util.*;

public class SistemaPedidos {
    private static SistemaPedidos instancia;
    private List<Pedido> pedidos;
    private List<Restaurante> restaurantes;

    private SistemaPedidos() {
        pedidos = new ArrayList<>();
        restaurantes = new ArrayList<>();

        // ======================
        // CREAR RESTAURANTES
        // ======================

        Restaurante dominos = new Restaurante("Dominos");
        dominos.agregarProducto(new Producto("Pizza Pepperoni", 20000));
        dominos.agregarProducto(new Producto("Pizza Hawaiana", 22000));

        Restaurante mcdonalds = new Restaurante("McDonalds");
        mcdonalds.agregarProducto(new Producto("Hamburguesa", 15000));
        mcdonalds.agregarProducto(new Producto("Papas", 8000));

        Restaurante starbucks = new Restaurante("Starbucks");
        starbucks.agregarProducto(new Producto("Café Latte", 12000));
        starbucks.agregarProducto(new Producto("Capuccino", 13000));

        restaurantes.add(dominos);
        restaurantes.add(mcdonalds);
        restaurantes.add(starbucks);
    }

    public static SistemaPedidos getInstancia() {
        if (instancia == null) {
            instancia = new SistemaPedidos();
        }
        return instancia;
    }

    public void agregarPedido(Pedido p) {
        pedidos.add(p);
    }

    public List<Pedido> getPedidos() {
        return pedidos;
    }

    public List<Restaurante> getRestaurantes() {
        return restaurantes;
    }
}