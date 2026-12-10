package questao2;

public class Main {
    public static void main(String[] args) {
        FonteDeNoticias campus = new FonteDeNoticias();
        FonteDeNoticias departamento = new FonteDeNoticias();
        Assinante ana = new AssinanteConcreto("Ana");
        Assinante bruno = new AssinanteConcreto("Bruno");

        campus.inscrever(ana);
        campus.inscrever(bruno);
        departamento.inscrever(bruno);
        campus.publicarNoticia(new Noticia("Semana de tecnologia", "As inscrições estão abertas."));

        campus.cancelarInscricao(bruno);
        campus.publicarNoticia(new Noticia("Programação", "O calendário de palestras foi publicado."));
        departamento.publicarNoticia(new Noticia("Monitoria", "Confira os novos horários de atendimento."));
    }
}
