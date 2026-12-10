package questao3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class BingoSystem implements Subject {
    private static final BingoSystem UNIQUE_INSTANCE = new BingoSystem();
    private final List<Observer> bingoCards = new ArrayList<>();
    private int numberDrawn = -1;
    private boolean jogoIniciado;
    private boolean gameEnded;

    private BingoSystem() {}

    public static BingoSystem getInstance() {
        return UNIQUE_INSTANCE;
    }

    @Override
    public void subscribe(Observer observer) {
        if (jogoIniciado) {
            throw new IllegalStateException("O bingo já começou.");
        }
        Objects.requireNonNull(observer);
        if (bingoCards.contains(observer)) {
            throw new IllegalArgumentException("Observador já cadastrado.");
        }
        if (observer instanceof BingoCard nova && bingoCards.stream().anyMatch(existente ->
                existente instanceof BingoCard cartela
                        && (cartela.getCardId() == nova.getCardId() || cartela.temMesmosNumeros(nova)))) {
            throw new IllegalArgumentException("Identificador ou combinação de números já cadastrados.");
        }
        bingoCards.add(observer);
    }

    @Override
    public void notifyObservers() {
        if (numberDrawn < 0) {
            throw new IllegalStateException("Nenhum número foi sorteado.");
        }
        for (Observer cartela : bingoCards) {
            cartela.update(numberDrawn);
        }
    }

    public void startBingo(int maxNumber) {
        if (jogoIniciado || bingoCards.isEmpty()) {
            throw new IllegalStateException("O bingo precisa de observadores e só pode começar uma vez.");
        }
        if (maxNumber < 0 || maxNumber == Integer.MAX_VALUE) {
            throw new IllegalArgumentException("Limite de sorteio inválido.");
        }
        for (Observer observador : bingoCards) {
            if (observador instanceof BingoCard cartela && !cartela.cabeNoSorteio(maxNumber)) {
                throw new IllegalArgumentException("Há números em cartelas fora do intervalo de sorteio.");
            }
        }

        List<Integer> numeros = new ArrayList<>();
        for (int numero = 0; numero <= maxNumber; numero++) {
            numeros.add(numero);
        }
        Collections.shuffle(numeros);

        jogoIniciado = true;
        for (int numero : numeros) {
            numberDrawn = numero;
            System.out.println("Número sorteado: " + numero);
            notifyObservers();
            if (gameEnded) {
                break;
            }
        }
    }

    public void bingo(String message) {
        if (!jogoIniciado) {
            throw new IllegalStateException("O bingo ainda não começou.");
        }
        System.out.println(message);
        gameEnded = true;
    }
}
