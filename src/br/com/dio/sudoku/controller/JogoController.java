package br.com.dio.sudoku.controller;

import br.com.dio.sudoku.model.Tabuleiro;
import br.com.dio.sudoku.service.SudokuService;
import br.com.dio.sudoku.util.MensagemUtil;

import java.util.Scanner;

public class JogoController {
    private final Tabuleiro tabuleiro;
    private final SudokuService sudokuService;
    private final Scanner scanner;

    public JogoController() {
        this.tabuleiro = new Tabuleiro();
        this.sudokuService = new SudokuService();
        this.scanner = new Scanner(System.in);
        montarTabuleiroInicial();
    }

    private void montarTabuleiroInicial() {
        // Inicializa o tabuleiro com alguns valores predefinidos para teste (cenário mínimo)
        tabuleiro.getCelula(0, 0).setValor(5); tabuleiro.getCelula(0, 0).setFixo(true);
        tabuleiro.getCelula(0, 1).setValor(3); tabuleiro.getCelula(0, 1).setFixo(true);
        tabuleiro.getCelula(0, 4).setValor(7); tabuleiro.getCelula(0, 4).setFixo(true);
        tabuleiro.getCelula(1, 0).setValor(6); tabuleiro.getCelula(1, 0).setFixo(true);
        tabuleiro.getCelula(1, 3).setValor(1); tabuleiro.getCelula(1, 3).setFixo(true);
        tabuleiro.getCelula(1, 4).setValor(9); tabuleiro.getCelula(1, 4).setFixo(true);
        tabuleiro.getCelula(1, 5).setValor(5); tabuleiro.getCelula(1, 5).setFixo(true);
        tabuleiro.getCelula(2, 1).setValor(9); tabuleiro.getCelula(2, 1).setFixo(true);
        tabuleiro.getCelula(2, 2).setValor(8); tabuleiro.getCelula(2, 2).setFixo(true);
        tabuleiro.getCelula(2, 7).setValor(6); tabuleiro.getCelula(2, 7).setFixo(true);
    }

    public void iniciarJogo() {
        while (true) {
            exibirNoTerminal();

            if (sudokuService.jogoFinalizado(tabuleiro)) {
                System.out.println();
                MensagemUtil.exibirSucesso("🎉 PARABÉNS! Você concluiu o Sudoku com sucesso! 🎉");
                break;
            }

            System.out.println("\n" + MensagemUtil.ANSI_BLUE + "=== Nova Jogada ===" + MensagemUtil.ANSI_RESET);
            System.out.print("Digite a linha (0-8) ou -1 para sair: ");
            int linha = scanner.nextInt();
            
            if (linha == -1) {
                MensagemUtil.exibirInfo("Jogo encerrado pelo usuário. Até a próxima!");
                break;
            }

            System.out.print("Digite a coluna (0-8): ");
            int coluna = scanner.nextInt();

            System.out.print("Digite o valor (1-9) ou 0 para limpar a célula: ");
            int valor = scanner.nextInt();

            inserirNumero(linha, coluna, valor);
        }
    }

    private void inserirNumero(int linha, int coluna, int valor) {
        if (linha < 0 || linha > 8 || coluna < 0 || coluna > 8) {
            MensagemUtil.exibirErro("Linha e coluna devem estar entre 0 e 8!");
            return;
        }

        if (valor < 0 || valor > 9) {
            MensagemUtil.exibirErro("O valor deve estar entre 1 e 9 (ou 0 para limpar)!");
            return;
        }

        if (tabuleiro.getCelula(linha, coluna).isFixo()) {
            MensagemUtil.exibirAviso("Esta célula é fixa e não pode ser alterada!");
            return;
        }

        if (valor == 0) {
            tabuleiro.getCelula(linha, coluna).setValor(0);
            MensagemUtil.exibirSucesso("Célula (" + linha + "," + coluna + ") limpa com sucesso!");
        } else if (sudokuService.validarJogada(tabuleiro, linha, coluna, valor)) {
            tabuleiro.getCelula(linha, coluna).setValor(valor);
            MensagemUtil.exibirSucesso("Jogada registrada: " + valor + " na posição (" + linha + "," + coluna + ")!");
        } else {
            MensagemUtil.exibirErro("Jogada inválida! O número " + valor + " já existe na linha, coluna ou bloco 3x3.");
        }
    }

    private void exibirNoTerminal() {
        System.out.println();
        System.out.println("    0 1 2   3 4 5   6 7 8");
        System.out.println("  ╔═══════╦═══════╦═══════╗");
        for (int i = 0; i < 9; i++) {
            System.out.print(i + " ║ ");
            for (int j = 0; j < 9; j++) {
                int valor = tabuleiro.getCelula(i, j).getValor();
                boolean fixo = tabuleiro.getCelula(i, j).isFixo();
                
                if (valor == 0) {
                    System.out.print(". ");
                } else if (fixo) {
                    // Células fixas em ciano
                    System.out.print(MensagemUtil.ANSI_CYAN + valor + MensagemUtil.ANSI_RESET + " ");
                } else {
                    // Células do jogador em amarelo
                    System.out.print(MensagemUtil.ANSI_YELLOW + valor + MensagemUtil.ANSI_RESET + " ");
                }

                if ((j + 1) % 3 == 0) {
                    System.out.print("║ ");
                }
            }
            System.out.println();
            if ((i + 1) % 3 == 0 && i < 8) {
                System.out.println("  ╠═══════╬═══════╬═══════╣");
            }
        }
        System.out.println("  ╚═══════╩═══════╩═══════╝");
        System.out.println("Legenda: " + MensagemUtil.ANSI_CYAN + "Números Fixos" + MensagemUtil.ANSI_RESET + " | " + MensagemUtil.ANSI_YELLOW + "Suas Jogadas" + MensagemUtil.ANSI_RESET);
    }
}
