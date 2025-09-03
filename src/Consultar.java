public class Consultar {
    private Cuenta cuenta;

    public Consultar(Cuenta cuenta) {
        this.cuenta = cuenta;
    }

    public void consultar() {
        System.out.println("Saldo:" + cuenta.getSaldo());
    }
}
