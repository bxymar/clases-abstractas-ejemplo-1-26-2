public class PayPal extends MetodoPago {

    // Atributos

    // Constructor
    public PayPal(String titular) {
        super(titular);
    }

    @Override
    public void procesarPago(double monto) {
        System.out.println("Iniciando sesión en PayPal... Transfiriendo: " +monto+ " desde el saldo de la cuenta");
    }
}