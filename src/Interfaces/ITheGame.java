package Interfaces;

import Enumerados.Eventos;

import Persistencia.EstadisticasJugador;
import ar.edu.unlu.rmimvc.observer.IObservableRemoto;
import ar.edu.unlu.rmimvc.observer.IObservadorRemoto;
import java.rmi.RemoteException;
import java.util.List;
import java.util.UUID;

public interface ITheGame extends IObservableRemoto {

    IJugador agregarJugador(String nombre) throws RemoteException;
    void inicializarPartida(IMazo mazo) throws RemoteException;
    void pasarDeRonda(IJugador jugadorTurno) throws RemoteException;
    IJugador getJugadorActual() throws RemoteException;
    IJugador[] getJugadores() throws RemoteException;
    Eventos getEstadoPartida() throws RemoteException;
    void jugarCarta(IJugador jugadorTurno, IPilaDeIndicacion pilaIndicacion, int indiceCarta) throws RemoteException;
    int getRondaActual() throws RemoteException;
    int getCantidadCartasMazo() throws RemoteException;
    ICarta getUltimaCartaAscendente() throws RemoteException;
    ICarta getUltimaCartaDescendente() throws RemoteException;
    IJugador getJugador(UUID id) throws RemoteException;
    IJugador getAnfitrion() throws RemoteException;
    IJugador getUltimoJugadorAgregado() throws RemoteException;
    void cerrar(IObservadorRemoto controlador, IJugador jugador) throws RemoteException;
    IJugador getUltimoJugadorQueSalio() throws RemoteException;
    void resetarPartida() throws RemoteException;
    List<EstadisticasJugador> getHistorial() throws RemoteException;
    IPilaDeIndicacion getPilaAscendente() throws RemoteException;
    IPilaDeIndicacion getPilaDescendente() throws RemoteException;

}
