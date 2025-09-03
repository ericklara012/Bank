public class Depositar {
    private Cuenta cuenta;

    public Depositar(Cuenta cuenta) {
        this.cuenta = cuenta;
    }

    public void depositar(double cantidad) {
        if (cantidad > 0) {
            double nuevoSaldo = cuenta.getSaldo() + cantidad;
            cuenta.setSaldo(nuevoSaldo);
            System.out.println("Depósito hecho.");
        } else {
            System.out.println("Cantidad no válida.");
        }
    }
}
