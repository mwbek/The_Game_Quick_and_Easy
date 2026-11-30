package Modelos;

import Enumerados.CartaDeIndicacion;
import Interfaces.ICarta;

public class PilaAscendente extends PilaDeIndicacion{

    //TODO: Agregar validar por COLOR
    @Override
    public boolean validarMovimientoPorPila(ICarta cartaNueva){
        return cartaNueva.getNumero() > getUltimaCarta().getNumero();
    }



}
