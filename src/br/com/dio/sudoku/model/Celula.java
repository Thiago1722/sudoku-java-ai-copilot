package br.com.dio.sudoku.model;

public class Celula {
    private int valor;
    private boolean fixo;

    public Celula() {
        this.valor = 0;
        this.fixo = false;
    }

    public Celula(int valor, boolean fixo) {
        this.valor = valor;
        this.fixo = fixo;
    }

    public int getValor() {
        return valor;
    }

    public void setValor(int valor) {
        if (!fixo) {
            this.valor = valor;
        }
    }

    public boolean isFixo() {
        return fixo;
    }

    public void setFixo(boolean fixo) {
        this.fixo = fixo;
    }
}
