public class Main {
    public static void main(String[] args) {
        MetodoPago formaPagoUno = new TarjetaCredito("BRAYAN LIMACHI");
        MetodoPago formaPagoDos = new PayPal("MARIA VILLCA");

        formaPagoUno.procesarPago(345.90);
        formaPagoDos.procesarPago(143.20);
    }
}