package pedidos;

public class PagoTarjeta implements EstrategiaPago {
    @Override
    public double pagar(double total) {
        return total;
    }
}