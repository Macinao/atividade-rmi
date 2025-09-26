import java.rmi.Remote;
import java.rmi.RemoteException;

public interface Personagem extends Remote {
    void subirDeNivel(int valor) throws RemoteException;
    void perdeUmNivel(int valor) throws RemoteException;
    void adicionarVida(int valor) throws RemoteException;
    void removerVida(int valor) throws RemoteException;
    void adicionarAtaque(int valor) throws RemoteException;
    void removerAtaque(int valor) throws RemoteException;
    String getStatus() throws RemoteException;
}