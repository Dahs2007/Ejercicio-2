public class Controlador1 {
    private Salon1[] salones;
    private Evento1[] listaEspera;
    private Reserva1[] reservas;
    private int contadorEspera;
    private int contadorReservas;

    public Controlador1(Salon1[] salones) {
        this.salones = salones;
        this.listaEspera = new Evento1[20];
        this.reservas = new Reserva1[20];
        this.contadorEspera = 0;
        this.contadorReservas = 0;
    }

    public boolean asignarSalon(Evento1 evento) {
        for (int i = 0; i < salones.length; i++) {
            Salon1 salon = salones[i];
            if (salon.isDisponible() && evento.getPersonas() <= salon.getCapacidad()) {
                if (salon.getTipo().equals("Grande") && !evento.isVip()) {
                    continue;
                }
                reservas[contadorReservas++] = new Reserva1(evento, salon);
                salon.setDisponible(false);
                return true;
            }
        }
        listaEspera[contadorEspera++] = evento;
        return false;
    }

    public Reserva1[] getReservas() {
        return reservas;
    }

    public Evento1[] getListaEspera() {
        return listaEspera;
    }

    public int getContadorReservas() {
        return contadorReservas;
    }

    public int getContadorEspera() {
        return contadorEspera;
    }
}
