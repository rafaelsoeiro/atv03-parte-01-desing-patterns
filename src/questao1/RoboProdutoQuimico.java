package questao1;

public class RoboProdutoQuimico implements RoboAction {
    @Override public void execute() { System.out.println("Aplicando produto químico."); }
    @Override public RoboProdutoQuimico clone() { return new RoboProdutoQuimico(); }
}
