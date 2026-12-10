package questao1;

public class Main {
    public static void main(String[] args) {
        Experimento experimento = new Experimento();
        experimento.adicionarAcao(new RoboTemperatura());
        experimento.adicionarAcao(new RoboProdutoQuimico());
        System.out.println("Experimento original:");
        experimento.executarTeste();
        System.out.println("Experimento clonado:");
        experimento.clone().executarTeste();
    }
}
