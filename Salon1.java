public class Salon1 {
    private int numero;
    private String tipo; 
    private int capacidad;
    private double costoHora;
    private boolean disponible;

    public Salon1(int numero, String tipo, int capacidad, double costoHora) {
        this.numero = numero;
        this.tipo = tipo;
        this.capacidad = capacidad;
        this.costoHora = costoHora;
        this.disponible = true;
    }

    public int getNumero() {
        return numero;
    }

    public String getTipo() {
        return tipo;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public double getCostoHora() {
        return costoHora;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
}
