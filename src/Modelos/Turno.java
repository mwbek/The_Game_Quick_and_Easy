package Modelos;

import Interfaces.IJugador;
import Interfaces.ITurno;

import java.io.Serializable;

public class Turno implements ITurno, Serializable {

    private final IJugador jugador;
    private int ronda = 0;
    private int cartasJugadas = 0;

    public Turno(IJugador jugador, int ronda){
        if(jugador != null){
            this.jugador = jugador;
            this.ronda = ronda;
        }
        else throw new IllegalArgumentException("El jugador no puede ser nulo");
    }

    /// @param otroJugador jugador que consulta si es turno
    ///@return true si es el turno de otroJugador.
    /// false si no es el turno de otroJugador
    @Override
    public boolean esTurno(IJugador otroJugador){
        return jugador.equals(otroJugador);
    }
    @Override
    public void registrarJugada(){
        cartasJugadas++;
    }
    @Override
    public boolean puedePasar(){
        int minimoCartasAJugar = 1;
        return cartasJugadas >= minimoCartasAJugar;
    }

    @Override
    public Turno siguiente(IJugador jugador){
        return new Turno(jugador, ronda+1);
    }

    @Override
    public int getRonda() { return ronda; }

    @Override
    public IJugador getJugador() {
        return jugador;
    }


}
