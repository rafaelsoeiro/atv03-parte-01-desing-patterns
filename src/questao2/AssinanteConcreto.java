package questao2;

public class AssinanteConcreto implements Assinante {
    private final String nome;

    public AssinanteConcreto(String nome) {
        this.nome = nome;
    }

    @Override
    public void atualizar(Noticia noticia) {
        System.out.printf("%s recebeu a notícia %s. %s%n",
                nome, noticia.titulo(), noticia.conteudo());
    }
}
