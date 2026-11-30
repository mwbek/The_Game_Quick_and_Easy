package Modelos;

import Interfaces.ICarta;

public class PilaDescendente extends PilaDeIndicacion{

    @Override
    public boolean validarMovimientoPorPila(ICarta cartaNueva) {
        return cartaNueva.getNumero() < getUltimaCarta().getNumero();
    }
}
