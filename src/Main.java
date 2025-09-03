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
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese cantidad: ");
                    cantidad = sc.nextDouble();
                    deposito.depositar(cantidad);
                    break;
                case 2:
                    System.out.print("Ingrese cantidad: ");
                    cantidad = sc.nextDouble();
                    retiro.retirar(cantidad);
                    break;
                case 3:
                    consulta.consultar();
                    break;
                case 4:
                    break;
                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 4);

        sc.close();
    }
}