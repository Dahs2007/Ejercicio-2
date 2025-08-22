import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Salon1[] salones = new Salon1[4];
        salones[0] = new Salon1(1, "Pequeño", 50, 100);
        salones[1] = new Salon1(2, "Mediano", 100, 200);
        salones[2] = new Salon1(3, "Grande", 300, 500);
        salones[3] = new Salon1(4, "Pequeño", 40, 90);

        Controlador1 controlador = new Controlador1(salones);

        int opcion;
        do {
            System.out.println(" MENU ");
            System.out.println("1. Hacer una reserva");
            System.out.println("2. Ver reservas");
            System.out.println("3. Ver lista de espera");
            System.out.println("0. Salir");
            opcion = sc.nextInt();
            sc.nextLine();

            if (opcion == 1) {
                System.out.println("Ingrese el nombre del encargado:");
                String encargado = sc.nextLine();

                System.out.println("Ingrese el nombre del evento:");
                String nombre = sc.nextLine();

                System.out.println("El evento es VIP? si o no:");
                String vipTexto = sc.nextLine();
                boolean vip = vipTexto.equalsIgnoreCase("si");

                System.out.println("Ingrese la cantidad de personas:");
                int personas = sc.nextInt();
                sc.nextLine();

                System.out.println("Ingrese la fecha (ejemplo 2025-09-10):");
                String fecha = sc.nextLine();

                System.out.println("Ingrese la hora de inicio (ejemplo 14 para 2pm):");
                int horaInicio = sc.nextInt();

                System.out.println("Ingrese la cantidad de horas:");
                int horas = sc.nextInt();
                sc.nextLine();

                Evento1 evento = new Evento1(encargado, nombre, vip, personas, fecha, horaInicio, horas);

                boolean asignado = controlador.asignarSalon(evento);
                if (asignado) {
                    System.out.println("El evento fue asignado a un salon disponible.");
                } else {
                    System.out.println("No hay salon disponible, el evento fue puesto en lista de espera.");
                }
            } else if (opcion == 2) {
                System.out.println("---- Reservas ----");
                for (int i = 0; i < controlador.getContadorReservas(); i++) {
                    Reserva1 r = controlador.getReservas()[i];
                    System.out.println("Evento: " + r.getEvento().getNombre() + " en Salon " + r.getSalon().getNumero());
                }
            } else if (opcion == 3) {
                System.out.println("---- Lista de espera ----");
                for (int i = 0; i < controlador.getContadorEspera(); i++) {
                    Evento1 e = controlador.getListaEspera()[i];
                    System.out.println("Evento en espera: " + e.getNombre());
                }
            }
        } while (opcion != 0);

        sc.close();
    }
}
