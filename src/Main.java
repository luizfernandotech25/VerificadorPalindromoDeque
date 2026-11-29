
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        VerificadorPalindromo verificador = new VerificadorPalindromo();

        int opcao;
        String texto;

        do {

            System.out.println("\n===== VERIFICADOR DE PALINDROMOS =====");
            System.out.println("1 - Verificar palavra, numero, data ou frase");
            System.out.println("2 - Encerrar programa");
            System.out.print("Escolha uma opcao: ");

            if (!entrada.hasNextInt()) {
                System.out.println("Opcao invalida! Digite um numero.");
                entrada.nextLine();
                opcao = 0;
                continue;
            }

            opcao = entrada.nextInt();
            entrada.nextLine();

            switch (opcao) {

                case 1:
                    System.out.print("Digite o texto para verificacao: ");
                    texto = entrada.nextLine();

                    if (texto.trim().isEmpty()) {
                        System.out.println("Entrada vazia! Digite algum conteudo.");

                    } else if (verificador.verificar(texto)) {
                        System.out.println("Resultado: E um palindromo!");

                    } else {
                        System.out.println("Resultado: Nao e um palindromo!");
                    }
                    break;

                case 2:
                    System.out.println("Encerrando o programa...");
                    break;

                default:
                    System.out.println("Opcao invalida! Escolha 1 ou 2.");
            }

        } while (opcao != 2);

        entrada.close();

        System.out.println("Programa encerrado.");
    }
}
