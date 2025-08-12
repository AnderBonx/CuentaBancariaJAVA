import java.util.Scanner;

public class CuentaBancaria {
    private String propietario;
    private int numero;
    private double balance;

    Scanner scan = new Scanner(System.in);

    public CuentaBancaria(String propietario, int numero, double balance) {
        this.propietario = propietario;
        this.numero = numero;
        this.balance = balance;
    }

    public void menu(CuentaBancaria otraCuenta) {
        int opcion;
        do {
            System.out.println("\n=== Menú de Operaciones ===");
            System.out.println("1. Ver datos de la cuenta");
            System.out.println("2. Ingresar dinero");
            System.out.println("3. Retirar dinero");
            System.out.println("4. Salir");
            System.out.print("Opción: ");
            opcion = scan.nextInt();

            switch (opcion) {
                case 1:
                    mostrarDatos();
                    break;
                case 2:
                    ingresar();
                    break;
                case 3:
                    retirar();
                    break;
                case 4:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 4);
    }

    public void mostrarDatos() {
        System.out.println("\n--- Datos de la cuenta ---");
        System.out.println("Propietario: " + propietario);
        System.out.println("Número de cuenta: " + numero);
        System.out.println("Balance: $" + balance);
    }

    public void ingresar() {
        System.out.print("Monto a ingresar: ");
        double monto = scan.nextDouble();
        if (monto > 0) {
            balance += monto;
            System.out.println("Ingreso realizado. Nuevo saldo: $" + balance);
        } else {
            System.out.println("Monto inválido.");
        }
    }

    public void retirar() {
        System.out.print("Monto a retirar: ");
        double monto = scan.nextDouble();
        if (monto > 0 && monto <= balance) {
            balance -= monto;
            System.out.println("Retiro realizado. Nuevo saldo: $" + balance);
        } else {
            System.out.println("Monto inválido o saldo insuficiente.");
        }
    }



    public static void main(String[] args) {
        CuentaBancaria cuentaA = new CuentaBancaria("Ana", 123456, 5000);
        cuentaA.menu();
    }
}