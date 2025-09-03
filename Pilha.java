public class Pilha {
    private char[] elementos;
    private int topo;

    public Pilha(int capacidade) {
        elementos = new char[capacidade];
        topo = -1;
    }

    public boolean estaVazia() {
        return topo == -1;
    }

    public boolean estaCheia() {
        return topo == elementos.length - 1;
    }

    public void empilhar(char c) {
        if (!estaCheia()) {
            elementos[++topo] = c;
        }
    }

    public char desempilhar() {
        if (!estaVazia()) {
            return elementos[topo--];
        }
        return '\0'; // caractere nulo se estiver vazia
    }

    public char topo() {
        if (!estaVazia()) {
            return elementos[topo];
        }
        return '\0';
    }
}
