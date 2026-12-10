package questao4;

public class Cliente {
    private final SomadorEsperado somador;
    public Cliente(SomadorEsperado somador) { this.somador = somador; }
    public void executar() {
        int[] vetor = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        System.out.println("Resultado: " + somador.somaVetor(vetor));
    }
    public static void main(String[] args) {
        new Cliente(new SomadorAdapter(new SomadorExistente())).executar();
    }
}
