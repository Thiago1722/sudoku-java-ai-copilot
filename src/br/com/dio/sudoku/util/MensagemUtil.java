package br.com.dio.sudoku.util;

public class MensagemUtil {
    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_RED = "\u001B[31m";
    public static final String ANSI_GREEN = "\u001B[32m";
    public static final String ANSI_YELLOW = "\u001B[33m";
    public static final String ANSI_BLUE = "\u001B[34m";
    public static final String ANSI_CYAN = "\u001B[36m";

    public static void exibirErro(String mensagem) {
        System.out.println(ANSI_RED + "❌ " + mensagem + ANSI_RESET);
    }
    
    public static void exibirSucesso(String mensagem) {
        System.out.println(ANSI_GREEN + "✔ " + mensagem + ANSI_RESET);
    }

    public static void exibirInfo(String mensagem) {
        System.out.println(ANSI_CYAN + "ℹ " + mensagem + ANSI_RESET);
    }

    public static void exibirAviso(String mensagem) {
        System.out.println(ANSI_YELLOW + "⚠ " + mensagem + ANSI_RESET);
    }
}
