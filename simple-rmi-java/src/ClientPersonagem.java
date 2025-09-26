import java.rmi.Naming;
import java.util.Scanner;

public class ClientPersonagem {
    public static void main(String[] args) {
        try {
            Personagem personagem = (Personagem) Naming.lookup("rmi://localhost:1099/PersonagemService");
            System.out.println("Conectado ao servidor RMI!");

            Scanner scanner = new Scanner(System.in);

            while (true) {
                System.out.println("\n@@@@@ RPG do erlon @@@@@");

                System.out.println("Estado atual: " + personagem.getStatus());

                System.out.println("1. Subir de nivel");
                System.out.println("2. Perder um nivel");
                System.out.println("3. Ganhar vida");
                System.out.println("4. Perder vida");
                System.out.println("5. Ganhar ataque");
                System.out.println("6. Perder ataque");
                System.out.println("0. Sair");
                System.out.print("Escolha uma opção: ");

                int opcao = scanner.nextInt();

                if (opcao == 0) {
                    break;
                }

                System.out.print("Digite o valor: ");
                int valor = scanner.nextInt();

                switch (opcao) {
                    case 1:
                        personagem.subirDeNivel(valor);
                        System.out.println("Nível aumentado!");
                        break;
                    case 2:
                        personagem.perdeUmNivel(valor);
                        System.out.println("Nível diminuído!");
                        break;
                    case 3:
                        personagem.adicionarVida(valor);
                        System.out.println("Vida aumentada!");
                        break;
                    case 4:
                        personagem.removerVida(valor);
                        System.out.println("Vida diminuída!");
                        break;
                    case 5:
                        personagem.adicionarAtaque(valor);
                        System.out.println("Ataque aumentado!");
                        break;
                    case 6:
                        personagem.removerAtaque(valor);
                        System.out.println("Ataque diminuído!");
                        break;
                    default:
                        System.out.println("Opção inválida!");
                }
            }

            scanner.close();
            System.out.println("Cliente finalizado!");

        } catch (Exception e) {
            System.err.println("Erro no cliente: " + e.getMessage());
            e.printStackTrace();
        }
    }
}