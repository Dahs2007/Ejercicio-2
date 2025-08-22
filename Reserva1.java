public class Reserva1 {
    private Evento1 evento;
    private Salon1 salon;

    public Reserva1(Evento1 evento, Salon1 salon) {
        this.evento = evento;
        this.salon = salon;
    }

    public Evento1 getEvento() {
        return evento;
    }

    public Salon1 getSalon() {
        return salon;
    }
}
