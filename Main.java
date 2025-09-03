import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite a expressão:");
        String expr = sc.nextLine();

        int resultado = Expressao.validarDelimitadores(expr);

        if (resultado == 1) {
            System.out.println("Expressão válida!");
        } else {
            System.out.println("Expressão inválida!");
        }

        sc.close();
    }
}
