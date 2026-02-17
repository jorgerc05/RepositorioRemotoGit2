package proyectoAntiguo;
import java.util.Scanner;
public class Banco {
	
	public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("=== CREAR CUENTA ===");
        System.out.print("Nombre del titular: ");
        String nombre = scanner.nextLine();

        System.out.print("Saldo inicial: ");
        double saldoInicial = scanner.nextDouble();

        CuentaBancaria cuenta = new CuentaBancaria(nombre, saldoInicial);

        int opcion;

        do {
            System.out.println("\n=== MENÚ ===");
            System.out.println("1. Depositar");
            System.out.println("2. Retirar");
            System.out.println("3. Ver saldo");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();

            try {
                switch (opcion) {
                    case 1:
                        System.out.print("Monto a depositar: ");
                        double deposito = scanner.nextDouble();
                        cuenta.depositar(deposito);
                        System.out.println("Depósito exitoso.");
                        break;

                    case 2:
                        System.out.print("Monto a retirar: ");
                        double retiro = scanner.nextDouble();
                        cuenta.retirar(retiro);
                        System.out.println("Retiro exitoso.");
                        break;

                    case 3:
                        cuenta.mostrarInformacion();
                        break;

                    case 4:
                        System.out.println("Saliendo del sistema...");
                        break;

                    default:
                        System.out.println("Opción inválida.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (opcion != 4);

        scanner.close();
    }
	
}
