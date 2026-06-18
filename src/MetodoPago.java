public abstract class MetodoPago {

    // Atributos
    private String titular;

    // Constructor (Alt + Insert (Ins))
    public MetodoPago(String titular) {
        this.titular = titular;
    }

    // Metodo abstracto para el proceso de pago
    public abstract void procesarPago(double monto);
}