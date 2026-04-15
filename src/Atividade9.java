import java.util.Scanner;
public class Atividade9 {
    void main() {
        Scanner scanner = new Scanner(System.in);

        IO.println("Digite um número para calcular o fatorial:");
        int num = scanner.nextInt();

        long fatorial = 1;
        int i = num;

        while (i > 1) {
            fatorial *= i;
            i--;

            IO.println("O fatorial de " + num + " é: " + fatorial);
        }
    }
}
