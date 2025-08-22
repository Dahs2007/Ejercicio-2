public class Evento1 {
    private String encargado;
    private String nombre;
    private boolean vip;
    private int personas;
    private String fecha;
    private int horaInicio;
    private int horas;

    public Evento1(String encargado, String nombre, boolean vip, int personas, String fecha, int horaInicio, int horas) {
        this.encargado = encargado;
        this.nombre = nombre;
        this.vip = vip;
        this.personas = personas;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.horas = horas;
    }

    public String getEncargado() {
        return encargado;
    }

    public String getNombre() {
        return nombre;
    }

    public boolean isVip() {
        return vip;
    }

    public int getPersonas() {
        return personas;
    }

    public String getFecha() {
        return fecha;
    }

    public int getHoraInicio() {
        return horaInicio;
    }

    public int getHoras() {
        return horas;
    }
}
