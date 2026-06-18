public class TarjetaCredito extends MetodoPago {

    // Atributos

    // Constructor
    public TarjetaCredito(String titular) {
        super(titular);
    }

    // Implementar el método abstracto

    // @Override es una ANOTACION que indica que un método en una cualquier clase
    //  esta SOBRESCRIBIENDO UN METODO DEFINIDO DE UNA CLASE PADRE
    @Override
    public void procesarPago(double monto) {
        System.out.println("Conectando con el banco... Cobrando " +monto+ " de la tarjeta de credito");
    }
}