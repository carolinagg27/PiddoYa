package pedidos;

import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        SistemaPedidos sistema = SistemaPedidos.getInstancia();

        try {
            
            // MENÚ INICIAL
            
            System.out.println("Seleccione una opción:");
            System.out.println("1. Usuario");
            System.out.println("2. Administrador");
            System.out.print("Opción: ");
            int tipo = sc.nextInt();
            sc.nextLine();

            
            // MODO USUARIO
            
            if (tipo == 1) {

                System.out.print("Nombre del cliente: ");
                String nombre = sc.nextLine();

                System.out.print("Dirección: ");
                String direccion = sc.nextLine();

                Cliente cliente = new Cliente(nombre, direccion);
                Pedido pedido = new Pedido(cliente);

                
                // SELECCIÓN RESTAURANTE
                
                List<Restaurante> restaurantes = sistema.getRestaurantes();

                System.out.println("\n--- RESTAURANTES ---");

                for (int i = 0; i < restaurantes.size(); i++) {
                    System.out.println((i + 1) + ". " + restaurantes.get(i).getNombre());
                }

                System.out.print("Seleccione restaurante: ");
                int opcionRest = sc.nextInt();

                if (opcionRest < 1 || opcionRest > restaurantes.size()) {
                    throw new IllegalArgumentException("Restaurante inválido");
                }

                Restaurante seleccionado = restaurantes.get(opcionRest - 1);

                
                // SELECCIÓN DE PRODUCTOS CON CANTIDAD
                
                List<Producto> productos = seleccionado.getProductos();

                int opcionProd;

                do {
                    System.out.println("\n--- MENÚ ---");

                    for (int i = 0; i < productos.size(); i++) {
                        Producto p = productos.get(i);
                        System.out.println((i + 1) + ". " + p.getNombre() + " - $" + p.getPrecio());
                    }

                    System.out.println("0. Terminar pedido");

                    System.out.print("Seleccione producto: ");
                    opcionProd = sc.nextInt();

                    if (opcionProd == 0) break;

                    if (opcionProd < 1 || opcionProd > productos.size()) {
                        System.out.println("Opción inválida");
                        continue;
                    }

                    System.out.print("Cantidad: ");
                    int cantidad = sc.nextInt();

                    if (cantidad <= 0) {
                        System.out.println("Cantidad inválida");
                        continue;
                    }

                    Producto seleccionadoProd = productos.get(opcionProd - 1);

                    for (int i = 0; i < cantidad; i++) {
                        pedido.agregarProducto(seleccionadoProd);
                    }

                    System.out.println("Producto agregado correctamente");

                } while (true);

                
                // PAGO
                
                System.out.println("\n1. Efectivo (10% descuento)");
                System.out.println("2. Tarjeta");
                int opcionPago = sc.nextInt();

                if (opcionPago == 1) {
                    pedido.setEstrategia(new PagoEfectivo());
                } else {
                    pedido.setEstrategia(new PagoTarjeta());
                }

                sistema.agregarPedido(pedido);

                
                // RESUMEN
                
                System.out.println("\n--- RESUMEN ---");

                pedido.getProductos().forEach(p ->
                        System.out.println(p.getNombre() + " - $" + p.getPrecio())
                );

                System.out.println("Total: $" + pedido.calcularTotal());
                System.out.println("Total final: $" + pedido.totalConPago());

                
                // STREAMS
                
                System.out.println("\n--- TODOS LOS PEDIDOS ---");

                sistema.getPedidos().stream()
                        .forEach(p -> System.out.println(
                                p.getCliente().getNombre() + " - $" + p.calcularTotal()
                        ));
            }

            
            // MODO ADMIN
            
            else if (tipo == 2) {

                System.out.print("Ingrese contraseña: ");
                String pass = sc.nextLine();

                if (!pass.equals("admin123")) {
                    System.out.println("Acceso denegado");
                    return;
                }

                int opcionAdmin;

                do {
                    System.out.println("\n--- MODO ADMIN ---");
                    System.out.println("1. Ver restaurantes");
                    System.out.println("2. Agregar restaurante");
                    System.out.println("3. Ver productos de un restaurante");
                    System.out.println("4. Salir");

                    System.out.print("Seleccione opción: ");
                    opcionAdmin = sc.nextInt();
                    sc.nextLine();

                    switch (opcionAdmin) {

                        case 1:
                            System.out.println("\n--- RESTAURANTES ---");

                            sistema.getRestaurantes().forEach(r ->
                                    System.out.println("- " + r.getNombre())
                            );
                            break;

                        case 2:
                            System.out.print("Nombre del restaurante: ");
                            String nombreRest = sc.nextLine();

                            Restaurante nuevo = new Restaurante(nombreRest);

                            System.out.print("¿Cuántos productos?: ");
                            int cant = sc.nextInt();
                            sc.nextLine();

                            for (int i = 0; i < cant; i++) {
                                System.out.print("Producto: ");
                                String nom = sc.nextLine();

                                System.out.print("Precio: ");
                                double precio = sc.nextDouble();
                                sc.nextLine();

                                if (precio <= 0) {
                                    System.out.println("Precio inválido, se omite producto");
                                    continue;
                                }

                                nuevo.agregarProducto(new Producto(nom, precio));
                            }

                            sistema.getRestaurantes().add(nuevo);
                            System.out.println("Restaurante agregado correctamente");
                            break;

                        case 3:
                            System.out.println("\nSeleccione restaurante:");

                            List<Restaurante> lista = sistema.getRestaurantes();

                            for (int i = 0; i < lista.size(); i++) {
                                System.out.println((i + 1) + ". " + lista.get(i).getNombre());
                            }

                            int opcionR = sc.nextInt();

                            if (opcionR < 1 || opcionR > lista.size()) {
                                System.out.println("Restaurante inválido");
                                break;
                            }

                            Restaurante r = lista.get(opcionR - 1);

                            System.out.println("\n--- PRODUCTOS DE " + r.getNombre() + " ---");

                            if (r.getProductos().isEmpty()) {
                                System.out.println("No hay productos");
                            } else {
                                r.getProductos().forEach(p ->
                                        System.out.println("- " + p.getNombre() + " $" + p.getPrecio())
                                );
                            }
                            break;

                        case 4:
                            System.out.println("Saliendo del modo admin...");
                            break;

                        default:
                            System.out.println("Opción inválida");
                    }

                } while (opcionAdmin != 4);
            }

        } catch (InputMismatchException e) {
            System.out.println("Error: dato inválido");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Fin del programa");
            sc.close();
        }
    }
}