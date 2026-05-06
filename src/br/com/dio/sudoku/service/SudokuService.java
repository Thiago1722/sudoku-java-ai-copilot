package br.com.dio.sudoku.service;

import br.com.dio.sudoku.model.Tabuleiro;

public class SudokuService {
    
    // Método criado com auxílio de IA (Copilot)
    // Valida se a jogada respeita as regras do Sudoku (linha, coluna e bloco)
    public boolean validarJogada(Tabuleiro tabuleiro, int linha, int coluna, int valor) {
        // Valida linha
        for (int i = 0; i < 9; i++) {
            if (i != coluna && tabuleiro.getCelula(linha, i).getValor() == valor) {
                return false; // Encontrou valor repetido na linha
            }
        }

        // Valida coluna
        for (int i = 0; i < 9; i++) {
            if (i != linha && tabuleiro.getCelula(i, coluna).getValor() == valor) {
                return false; // Encontrou valor repetido na coluna
            }
        }

        // Valida bloco 3x3
        int inicioLinha = (linha / 3) * 3;
        int inicioColuna = (coluna / 3) * 3;
        for (int i = inicioLinha; i < inicioLinha + 3; i++) {
            for (int j = inicioColuna; j < inicioColuna + 3; j++) {
                if ((i != linha || j != coluna) && tabuleiro.getCelula(i, j).getValor() == valor) {
                    return false; // Encontrou valor repetido no bloco 3x3
                }
            }
        }

        return true; // A jogada é válida
    }

    // Verifica se o jogo foi concluído com sucesso
    public boolean jogoFinalizado(Tabuleiro tabuleiro) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (tabuleiro.getCelula(i, j).getValor() == 0) {
                    return false; // Ainda tem células vazias
                }
                if (!validarJogada(tabuleiro, i, j, tabuleiro.getCelula(i, j).getValor())) {
                    return false; // Tabuleiro completo, mas com erros
                }
            }
        }
        return true; // Jogo concluído
    }
}
