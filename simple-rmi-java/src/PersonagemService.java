import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class PersonagemService extends UnicastRemoteObject implements Personagem {

    private int nivel;
    private int vida;
    private int ataque;

    public PersonagemService() throws RemoteException {
        super();
        this.nivel = 1;
        this.vida = 100;
        this.ataque = 10;
    }

    @Override
    public void subirDeNivel(int valor) throws RemoteException {
        this.nivel += valor;
        this.vida += 10;
        this.ataque += 10;
    }

    @Override
    public void perdeUmNivel(int valor) throws RemoteException {
        if ((this.nivel - valor) <= 0 && (this.vida - 10) <= 0 && (this.ataque - 10) <= 0) {
            System.out.println("Personagem não pode ter nível menor ou igual a 0 ou o debuf e negativo");
        } else {
            this.nivel -= valor;
            this.vida -= 10;
            this.ataque -= 10;
        }
    }

    @Override
    public void adicionarVida(int valor) throws RemoteException {
        this.vida += valor;
    }

    @Override
    public void removerVida(int valor) throws RemoteException {
        if ((this.vida - valor) <= 0) {
            System.out.println("Personagem não pode ter vida menor ou igual a 0");
        } else {
            this.vida -= valor;
        }
    }

    @Override
    public void adicionarAtaque(int valor) throws RemoteException {
        this.ataque += valor;
    }

    @Override
    public void removerAtaque(int valor) throws RemoteException {
        if ((this.ataque - valor) <= 0) {
            System.out.println("Personagem não pode ter ataque menor ou igual a 0");
        } else {
            this.ataque -= valor;
        }
    }

    @Override
    public String getStatus() throws RemoteException {
        return "Personagem [Nível: " + nivel + ", Vida: " + vida + ", Ataque: " + ataque + "]";
    }
}