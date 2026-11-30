package Interfaces;
import Modelos.Turno;

public interface ITurno {
    boolean esTurno(IJugador otroJugador);
    void registrarJugada();
    boolean puedePasar();
    IJugador getJugador();
    Turno siguiente(IJugador jugador);
    int getRonda();
}
