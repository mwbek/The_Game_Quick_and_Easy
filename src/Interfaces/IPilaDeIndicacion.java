package Interfaces;
import java.util.UUID;

public interface IPilaDeIndicacion {

    boolean agregarCarta(ICarta carta);
    boolean puedeAgregarCarta(ICarta carta);
    ICarta getUltimaCarta();
}
