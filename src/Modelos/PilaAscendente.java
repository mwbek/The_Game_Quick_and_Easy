package Modelos;

import Interfaces.ICarta;

public class PilaAscendente extends PilaDeIndicacion{
    @Override
    public boolean validarMovimientoPorPila(ICarta cartaNueva){
        return cartaNueva.getNumero() > getUltimaCarta().getNumero();
    }



}
