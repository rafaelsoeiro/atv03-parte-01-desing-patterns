package questao3;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        int totalCartelas = 5;
        int numerosPorCartela = 6;
        int maiorNumero = 50;
        BingoSystem sistema = BingoSystem.getInstance();
        List<BingoCard> cartelas = new ArrayList<>();

        for (int id = 1; id <= totalCartelas; id++) {
            BingoCard cartela;
            do {
                cartela = new BingoCard(sistema, id, numerosPorCartela, maiorNumero);
            } while (cartelas.stream().anyMatch(cartela::temMesmosNumeros));
            cartelas.add(cartela);
            sistema.subscribe(cartela);
            System.out.println(cartela);
        }

        sistema.startBingo(maiorNumero);
    }
}
