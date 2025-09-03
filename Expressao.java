public class Expressao {
    public static int validarDelimitadores(String expr) {
        Pilha pilha = new Pilha(expr.length());

        for (int i = 0; i < expr.length(); i++) {
            char c = expr.charAt(i);

            // Se for delimitador de abertura, empilha
            if (c == '(' || c == '{' || c == '[') {
                pilha.empilhar(c);
            }
            // Se for delimitador de fechamento, verifica se bate com o topo
            else if (c == ')' || c == '}' || c == ']') {
                if (pilha.estaVazia()) {
                    return 0; // fechamento sem abertura
                }

                char topo = pilha.desempilhar();
                if ((c == ')' && topo != '(') ||
                    (c == '}' && topo != '{') ||
                    (c == ']' && topo != '[')) {
                    return 0; // delimitador incorreto
                }
            }
        }

        // Se ao final a pilha estiver vazia → tudo certo
        return pilha.estaVazia() ? 1 : 0;
    }
}
