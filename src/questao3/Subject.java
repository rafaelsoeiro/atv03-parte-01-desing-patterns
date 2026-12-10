package questao3;

public interface Subject {
    void subscribe(Observer observer);

    void notifyObservers();
}
