package br.com.dio.sudoku;

import br.com.dio.sudoku.controller.JogoController;

public class Main {
    public static void main(String[] args) {
        System.out.println("====================================");
        System.out.println("Bem-vindo ao Sudoku Java IA Copilot!");
        System.out.println("====================================");
        
        JogoController jogoController = new JogoController();
        jogoController.iniciarJogo();
    }
}
