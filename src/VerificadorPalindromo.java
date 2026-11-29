
import java.text.Normalizer;

public class VerificadorPalindromo {

    public boolean verificar(String texto) {

        if (texto == null || texto.isEmpty()) {
            return false;
        }

        DequeDinamico deque = new DequeDinamico();

        String normalizado = Normalizer.normalize(
                texto, Normalizer.Form.NFD
        );

        for (int i = 0; i < normalizado.length(); i++) {

            char caractere = normalizado.charAt(i);

            int tipo = Character.getType(caractere);

            if (tipo != Character.NON_SPACING_MARK
                    && Character.isLetterOrDigit(caractere)) {

                deque.inserirFim(Character.toLowerCase(caractere));
            }
        }

        if (deque.isEmpty()) {
            return false;
        }

        while (deque.size() > 1) {

            char inicio = deque.removerInicio();
            char fim = deque.removerFim();

            if (inicio != fim) {
                deque.limpar();
                return false;
            }
        }

        return true;
    }
}
