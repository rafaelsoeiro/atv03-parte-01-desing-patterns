package questao4;

import java.util.ArrayList;
import java.util.List;

public class SomadorAdapter implements SomadorEsperado {
    private final SomadorExistente somador;

    public SomadorAdapter(SomadorExistente somador) { this.somador = somador; }

    @Override public int somaVetor(int[] vetor) {
        List<Integer> lista = new ArrayList<>();
        for (int numero : vetor) lista.add(numero);
        return somador.somaLista(lista);
    }
}
