package questao2;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

public class FonteDeNoticias {
    private final Set<Assinante> assinantes = new LinkedHashSet<>();

    public void inscrever(Assinante assinante) {
        assinantes.add(Objects.requireNonNull(assinante));
    }

    public void cancelarInscricao(Assinante assinante) {
        assinantes.remove(assinante);
    }

    public void publicarNoticia(Noticia noticia) {
        Objects.requireNonNull(noticia);
        for (Assinante assinante : List.copyOf(assinantes)) {
            assinante.atualizar(noticia);
        }
    }
}
