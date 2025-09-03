import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Cuenta cuenta = new Cuenta();
        Depositar deposito = new Depositar(cuenta);
        Retirar retiro = new Retirar(cuenta);
        Consultar consulta = new Consultar(cuenta);

        int opcion;
        double cantidad;

        do {
            System.out.println("1. Depositar");
            System.out.println("2. Retirar");
            System.out.println("3. Consultar");
            System.out.println("4. Salir");
            opcion = sc.nextInt()