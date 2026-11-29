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
    public void procesarSiguiente() {
        // poll() saca la operacion mas antigua de la cola
        Operacion op = pendientes.poll();
        if (op == null) {
            System.out.println("No hay operaciones pendientes.");
            return;
        }
        if (op.getTipo().equals("retiro") && op.getMonto() > saldo) {
            op.setEstado("rechazada");
            System.out.println("Fondos insuficientes.");
        } else {
            if (op.getTipo().equals("deposito")) {
                saldo += op.getMonto();
            } else {
                saldo -= op.getMonto();
            }
            op.setEstado("procesada");
            procesadas.push(op); // solo las exitosas se pueden deshacer
        }
        System.out.println(op);
        mostrarSaldo();
    }
    public void deshacerUltima() {
        // poll() saca de la cima la ultima operacion procesada
        Operacion op = procesadas.poll();
        if (op == null) {
            System.out.println("No hay operaciones para deshacer.");
            return;
        }
        if (op.getTipo().equals("deposito")) {
            saldo -= op.getMonto();
        } else {
            saldo += op.getMonto();
        }
        op.setEstado("deshecha");
        System.out.println(op);
        mostrarSaldo();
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