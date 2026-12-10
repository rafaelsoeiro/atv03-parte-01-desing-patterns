package questao1;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Experimento {
    private final List<RoboAction> acoes = new ArrayList<>();

    public void adicionarAcao(RoboAction acao) {
        acoes.add(Objects.requireNonNull(acao));
    }

    public void executarTeste() {
        for (RoboAction acao : acoes) acao.execute();
    }

    // Questão 5(d): duplica a lista e cada robô, não apenas as referências.
    @Override
    public Experimento clone() {
        Experimento copia = new Experimento();
        for (RoboAction acao : acoes) copia.adicionarAcao(acao.clone());
        return copia;
    }
}
