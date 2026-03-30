package pedidos;

public class PagoEfectivo implements EstrategiaPago {
    @Override
    public double pagar(double total) {
        return total * 0.9;
    }
}