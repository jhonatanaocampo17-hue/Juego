import java.util.Random;

public class Personaje {
    private Luchador luchador;
    private int puntosDeVida;
    private final int MAX_DANO = 25;
    private final int MIN_DANO = 15;

    public Personaje(Luchador luchador) {
        this.luchador = luchador;
        this.puntosDeVida = 100;
    }

    public void atacar(Personaje oponente) {
        Random rand = new Random();
        int dano = rand.nextInt((MAX_DANO - MIN_DANO) + 1) + MIN_DANO;

        // ataque aleatorio
        String ataque = (rand.nextBoolean()) ? luchador.ataqueMax() : luchador.ataqueMin();

        oponente.recibirDano(dano);

        System.out.println(luchador.getNombre() + " usa " + ataque +
                " contra " + oponente.getNombre() +
                " causando " + dano + " puntos de daño.");
    }

    public void recibirDano(int dano) {
        this.puntosDeVida -= dano;
        if (this.puntosDeVida < 0) this.puntosDeVida = 0;
    }

    public boolean estaVivo() {
        return this.puntosDeVida > 0;
    }

    public String getNombre() {
        return luchador.getNombre();
    }

    public int getPuntosDeVida() {
        return puntosDeVida;
    }
}
