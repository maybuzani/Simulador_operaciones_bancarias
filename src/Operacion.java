public class Operacion {
    private int id;
    private String tipo;
    private double monto;
    private String estado;

    public Operacion(int id, String tipo, double monto, String estado) {
        this.id = id;
        this.tipo = tipo;
        this.monto = monto;
        this.estado = estado;
    }
    public int getId() {
        return id;
    }
    public String getTipo() {
        return tipo;
    }
    public double getMonto() {
        return monto;
    }
    public String getEstado() {
        return estado;
    }
    public void setEstado(String estado) {
        this.estado = estado;
    }
    public String toString() {
        return "ID: " + id +
                " | Tipo: " + tipo +
                " | Monto: $" + monto +
                " | Estado: " + estado;
    }
}
