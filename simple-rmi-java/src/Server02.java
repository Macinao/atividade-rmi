import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class Server02 {
    public static void main(String[] args) {
        try {
            LocateRegistry.createRegistry(1099);
            System.out.println("Registro RMI criado na porta 1099");

            Personagem personagemService = new PersonagemService();

            Naming.rebind("rmi://localhost:1099/PersonagemService", personagemService);
            System.out.println("Serviço do RPG registrado!");
            System.out.println("Servidor RMI rodando...");

        } catch (Exception e) {
            System.err.println("Erro no servidor: " + e.getMessage());
            e.printStackTrace();
        }
    }
}