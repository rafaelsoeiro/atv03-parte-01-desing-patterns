package questao1;

public class RoboTemperatura implements RoboAction {
    @Override public void execute() { System.out.println("Elevando a temperatura."); }
    @Override public RoboTemperatura clone() { return new RoboTemperatura(); }
}
