package br.com.dio.sudoku.model;

public class Tabuleiro {
    private final Celula[][] matriz;

    public Tabuleiro() {
        matriz = new Celula[9][9];
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                matriz[i][j] = new Celula();
            }
        }
    }

    public Celula[][] getMatriz() {
        return matriz;
    }

    public Celula getCelula(int linha, int coluna) {
        return matriz[linha][coluna];
    }
}
