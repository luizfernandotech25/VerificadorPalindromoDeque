
public class TesteDeque {

    public static void main(String[] args) {

        DequeDinamico deque = new DequeDinamico();

        System.out.println("===== TESTES DA DEQUE =====");

        deque.inserirInicio('B');
        deque.inserirInicio('A');
        deque.inserirFim('C');

        System.out.println("\nTeste 1 - Insercoes");
        System.out.println("Quantidade esperada: 3");
        System.out.println("Quantidade obtida: " + deque.size());

        char inicio = deque.removerInicio();

        System.out.println("\nTeste 2 - Remocao do inicio");
        System.out.println("Elemento esperado: A");
        System.out.println("Elemento obtido: " + inicio);
        System.out.println("Quantidade esperada: 2");
        System.out.println("Quantidade obtida: " + deque.size());

        char fim = deque.removerFim();

        System.out.println("\nTeste 3 - Remocao do fim");
        System.out.println("Elemento esperado: C");
        System.out.println("Elemento obtido: " + fim);
        System.out.println("Quantidade esperada: 1");
        System.out.println("Quantidade obtida: " + deque.size());

        char unico = deque.removerInicio();

        System.out.println("\nTeste 4 - Remocao do unico elemento");
        System.out.println("Elemento esperado: B");
        System.out.println("Elemento obtido: " + unico);
        System.out.println("Deque vazia esperada: true");
        System.out.println("Deque vazia obtida: " + deque.isEmpty());

        char vazio = deque.removerFim();

        System.out.println("\nTeste 5 - Remocao em deque vazia");
        System.out.println("Retorno esperado: " + (int) '\0');
        System.out.println("Retorno obtido: " + (int) vazio);

        deque.inserirFim('X');
        deque.inserirFim('Y');
        deque.inserirFim('Z');

        deque.limpar();

        System.out.println("\nTeste 6 - Limpar deque");
        System.out.println("Quantidade esperada: 0");
        System.out.println("Quantidade obtida: " + deque.size());
        System.out.println("Deque vazia esperada: true");
        System.out.println("Deque vazia obtida: " + deque.isEmpty());

        System.out.println("\n===== FIM DOS TESTES =====");
    }
}
