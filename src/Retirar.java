public class Retirar {
    private Cuenta cuenta;

    public Retirar(Cuenta cuenta) {
        this.cuenta = cuenta;
    }

    public void retirar(double cantidad) {
        if (cantidad > 0 && cantidad <= cuenta.getSaldo()) {
            double nuevoSaldo = cuenta.getSaldo() - cantidad;
            cuenta.setSaldo(nuevoSaldo);
            System.out.println("Retiro hecho.");
        } else {
            System.out.println("Ingresa cantidad valida.");
        }
    }
}
