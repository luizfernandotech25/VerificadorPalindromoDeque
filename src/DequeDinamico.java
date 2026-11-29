
public class DequeDinamico {

    private NoDeque cabeca;
    private int quantidade;

    public DequeDinamico() {
        this.cabeca = null;
        this.quantidade = 0;
    }

    public boolean isEmpty() {
        return cabeca == null;
    }

    public int size() {
        return quantidade;
    }

    public void inserirInicio(char dado) {

        NoDeque novo = new NoDeque(dado);

        if (isEmpty()) {
            novo.setAnterior(novo);
            novo.setProximo(novo);
            cabeca = novo;

        } else {
            NoDeque cauda = cabeca.getAnterior();

            novo.setAnterior(cauda);
            novo.setProximo(cabeca);

            cauda.setProximo(novo);
            cabeca.setAnterior(novo);

            cabeca = novo;
        }

        quantidade++;
    }

    public void inserirFim(char dado) {

        NoDeque novo = new NoDeque(dado);

        if (isEmpty()) {
            novo.setAnterior(novo);
            novo.setProximo(novo);
            cabeca = novo;

        } else {
            NoDeque cauda = cabeca.getAnterior();

            novo.setAnterior(cauda);
            novo.setProximo(cabeca);

            cauda.setProximo(novo);
            cabeca.setAnterior(novo);
        }

        quantidade++;
    }

    public char removerInicio() {

        if (isEmpty()) {
            return '\0';
        }

        NoDeque removido = cabeca;
        char dado = removido.getDado();

        if (quantidade == 1) {
            cabeca = null;

        } else {
            NoDeque cauda = cabeca.getAnterior();

            cabeca = cabeca.getProximo();

            cabeca.setAnterior(cauda);
            cauda.setProximo(cabeca);
        }

        removido.setAnterior(null);
        removido.setProximo(null);

        quantidade--;

        return dado;
    }

    public char removerFim() {

        if (isEmpty()) {
            return '\0';
        }

        NoDeque removido = cabeca.getAnterior();
        char dado = removido.getDado();

        if (quantidade == 1) {
            cabeca = null;

        } else {
            NoDeque novaCauda = removido.getAnterior();

            novaCauda.setProximo(cabeca);
            cabeca.setAnterior(novaCauda);
        }

        removido.setAnterior(null);
        removido.setProximo(null);

        quantidade--;

        return dado;
    }

    public void limpar() {

        while (!isEmpty()) {
            removerInicio();
        }
    }
}
