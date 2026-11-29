import java.util.ArrayList;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Queue;

public class Banco {
    private double saldo = 1000;
    private ArrayList<Operacion> historial = new ArrayList<>();
    private Queue<Operacion> pendientes = new ArrayDeque<>();
    private Deque<Operacion> procesadas = new ArrayDeque<>();
    private int siguienteId = 1;

    public void registrarOperacion(String tipo, double monto) {
        if (monto <= 0) {
            System.out.println("El monto debe ser mayor a cero.");
            return;
        }
        Operacion nueva = new Operacion(
                siguienteId, tipo, monto, "pendiente"
        );
        historial.add(nueva);
        pendientes.offer(nueva);
        siguienteId++;

        System.out.println("Operacion registrada correctamente.");
        System.out.println("Estado: pendiente de procesamiento.");
    }

    public void mostrarPendientes() {
        if (pendientes.isEmpty()) {
            System.out.println("No hay operaciones pendientes.");
            return;
        }
        System.out.println("OPERACIONES PENDIENTES:");
        for (Operacion op : pendientes) {
            System.out.println(op);
        }
    }

    public void mostrarHistorial() {
        if (historial.isEmpty()) {
            System.out.println("No hay operaciones registradas.");
            return;
        }
        System.out.println("HISTORIAL DE OPERACIONES:");
        for (Operacion op : historial) {
            System.out.println(op);
        }
    }

    public void mostrarSaldo() {
        System.out.println("Saldo disponible: $" + saldo);
    }
}