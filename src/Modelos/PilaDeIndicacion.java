package Modelos;

import Enumerados.CartaDeIndicacion;
import Interfaces.ICarta;
import Interfaces.IPilaDeIndicacion;

import java.io.Serializable;
import java.util.Stack;
import java.util.UUID;

/// Representa las cartas de indicacion (Ascendente y Descendente)
public abstract class PilaDeIndicacion implements IPilaDeIndicacion, Serializable {

    protected final Stack<ICarta> cartas;
    private final UUID id = UUID.randomUUID();

    public PilaDeIndicacion() {
        cartas = new Stack<>();
    }

    public abstract boolean validarMovimientoPorPila(ICarta cartaNueva);

    @Override
    public boolean agregarCarta(ICarta carta) {
        if (carta == null) throw new IllegalArgumentException("La carta no puede ser nula");
        if(puedeAgregarCarta(carta)){
            cartas.push(carta);
            return true;
        }
        else return false;
    }
    @Override
    public boolean puedeAgregarCarta(ICarta carta) {

        if(cartas.contains(carta)) return false;

        boolean sePuedeAgregar;
        //Caso 1: Si es la primer carta siendo agregada a la pila. En este caso se puede agregar cualquier carta
        if(cartas.empty()) {
            return true;
        }

        ICarta cartaTope = cartas.peek();

        //Caso 2: No es la primer carta y por lo tanto debo revisar dos condiciones
        //Condicion 1: Son del mismo color, en este caso puede agregar cualquier valor
        if(carta.getColor().equals(cartaTope.getColor())){
            sePuedeAgregar = true;
        }
        else{
            //Condicion 2: Son de distinto color, en este reviso a que pila se quiere agregar la carta
            sePuedeAgregar = validarMovimientoPorPila(carta);
        }

        return sePuedeAgregar;
    }

    //Estos metodos se repiten en pilaAscendent y Desendente. Podrian ir en una clase heredada (abstracta?)
    @Override
    public ICarta getUltimaCarta() {
        if(cartas.isEmpty()) return null;
        return cartas.peek();
    }


    //Estoy aplicando mismo concepto que con jugador.
    //Le doy un ID a las pilas para poder utilizarlas en el controlador (Pasandome por RMI)
    //y que los metodos de TheGame utilicen directamente el objeto de la Pila y no un indice
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PilaDeIndicacion)) return false;
        return id.equals(((PilaDeIndicacion) o).id);
    }

    @Override
    public int hashCode() { return id.hashCode(); }

}
