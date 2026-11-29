import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Banco banco = new Banco();
        int opcion;

        do {
            System.out.println("\n--- SIMULADOR BANCARIO ---");
            System.out.println("1. Registrar deposito");
            System.out.println("2. Registrar retiro");
            System.out.println("3. Procesar siguiente operacion");
            System.out.println("4. Ver operaciones pendientes");
            System.out.println("5. Ver historial");
            System.out.println("6. Consultar saldo");
            System.out.println("7. Deshacer ultima operacion");
            System.out.println("0. Salir");
            opcion = (int) leerNumero(sc, "Opcion: ");

            switch (opcion) {
                case 1:
                    banco.registrarOperacion("deposito", leerNumero(sc, "Monto: "));
                    break;
                case 2:
                    banco.registrarOperacion("retiro", leerNumero(sc, "Monto: "));
                    break;
                case 3:
                    banco.procesarSiguiente();
                    break;
                case 4:
                    banco.mostrarPendientes();
                    break;
                case 5:
                    banco.mostrarHistorial();
                    break;
                case 6:
                    banco.mostrarSaldo();
                    break;
                case 7:
                    banco.deshacerUltima();
                    break;
                case 0:
                    System.out.println("Programa finalizado.");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 0);

        sc.close();
    }

    // se repite la pregunta hasta que se escriba un numero
    private static double leerNumero(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                double valor = Double.parseDouble(sc.nextLine().trim());
                if (Double.isFinite(valor)) {
                    return valor;
                }
            } catch (NumberFormatException e) {
                // se muestra el aviso de abajo
            }
            System.out.println("Entrada no valida, escribe un numero.");
        }
    }
}