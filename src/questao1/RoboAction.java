package questao1;

public interface RoboAction {
    void execute();
    // Cada implementação deve devolver uma cópia independente do robô.
    RoboAction clone();
}
