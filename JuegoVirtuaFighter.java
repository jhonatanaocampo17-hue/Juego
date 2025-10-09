import java.util.Scanner;

public class JuegoVirtuaFighter {
    private Personaje jugador1;
    private Personaje jugador2;

    public JuegoVirtuaFighter(Luchador l1, Luchador l2) {
        this.jugador1 = new Personaje(l1);
        this.jugador2 = new Personaje(l2);
    }

    public void iniciarPelea() {
        System.out.println("\n ¡Comienza la batalla entre " +
                jugador1.getNombre() + " y " +
                jugador2.getNombre() + "! \n");

        while (jugador1.estaVivo() && jugador2.estaVivo()) {
            turno(jugador1, jugador2);
            if (jugador2.estaVivo()) turno(jugador2, jugador1);
        }

        if (jugador1.estaVivo())
            System.out.println("\n " + jugador1.getNombre() + " ha ganado la pelea!");
        else
            System.out.println("\n " + jugador2.getNombre() + " ha ganado la pelea!");
    }

    private void turno(Personaje atacante, Personaje defensor) {
        System.out.println("Turno de " + atacante.getNombre() +
                " — Vida de " + defensor.getNombre() + ": " +
                defensor.getPuntosDeVida());
        atacante.atacar(defensor);
        System.out.println("Vida actual de " + defensor.getNombre() + ": " +
                defensor.getPuntosDeVida() + "\n");
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {

            System.out.println(" Bienvenido a VIRTUA FIGHTER 4 🎮");
            System.out.println("Elige tu luchador (1: Akira, 2: Pai, 3: Lau, 4: Kage): ");
            int p1 = sc.nextInt();

            System.out.println("Elige al oponente (1: Akira, 2: Pai, 3: Lau, 4: Kage): ");
            int p2 = sc.nextInt();

            Luchador luchador1 = elegirLuchador(p1);
            Luchador luchador2 = elegirLuchador(p2);

            if (luchador1 != null && luchador2 != null) {
                JuegoVirtuaFighter juego = new JuegoVirtuaFighter(luchador1, luchador2);
                juego.iniciarPelea();
            } else {
                System.out.println(" Opción no válida, el juego no puede iniciar.");
            }
        }
    }

    public static Luchador elegirLuchador(int opcion) {
        switch (opcion) {
            case 1: return new Akira();
            case 2: return new Pai();
            case 3: return new Lau();
            case 4: return new Kage();
            default: return null;
        }
    }
}
