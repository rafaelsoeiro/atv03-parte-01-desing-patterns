package questao3;

import java.util.Arrays;
import java.util.Random;

public class BingoCard implements Observer {
    private final int cardId;
    private final int[] numbers;
    private final BingoSystem subject;
    private int restantes;

    public BingoCard(BingoSystem subject, int cardId, int numberOfSlots, int maxNumber) {
        if (maxNumber < 0 || maxNumber == Integer.MAX_VALUE
                || numberOfSlots <= 0 || numberOfSlots > maxNumber + 1) {
            throw new IllegalArgumentException("Número de casas incompatível com o intervalo do bingo.");
        }
        this.subject = subject;
        this.cardId = cardId;
        this.numbers = new Random().ints(0, maxNumber + 1)
                .distinct()
                .limit(numberOfSlots)
                .sorted()
                .toArray();
        this.restantes = numberOfSlots;
    }

    @Override
    public void update(int numeroSorteado) {
        if (numeroSorteado < 0) {
            return;
        }
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == numeroSorteado) {
                numbers[i] = -1;
                restantes--;
                if (didIWin()) {
                    subject.bingo("Bingo da cartela " + cardId + "!");
                }
                return;
            }
        }
    }

    public boolean didIWin() {
        return restantes == 0;
    }

    public int getCardId() {
        return cardId;
    }

    boolean temMesmosNumeros(BingoCard outra) {
        return Arrays.equals(numbers, outra.numbers);
    }

    boolean cabeNoSorteio(int maiorNumeroDoSorteio) {
        return numbers[numbers.length - 1] <= maiorNumeroDoSorteio;
    }

    @Override
    public String toString() {
        return "Cartela " + cardId + ": " + Arrays.toString(numbers);
    }
}
