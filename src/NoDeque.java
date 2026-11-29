
public class NoDeque {

    private char dado;
    private NoDeque anterior;
    private NoDeque proximo;

    public NoDeque(char dado) {
        this.dado = dado;
        this.anterior = null;
        this.proximo = null;
    }

    public char getDado() {
        return dado;
    }

    public void setDado(char dado) {
        this.dado = dado;
    }

    public NoDeque getAnterior() {
        return anterior;
    }

    public void setAnterior(NoDeque anterior) {
        this.anterior = anterior;
    }

    public NoDeque getProximo() {
        return proximo;
    }

    public void setProximo(NoDeque proximo) {
        this.proximo = proximo;
    }
}
