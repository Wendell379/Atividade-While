import java.util.Scanner;
public class Atividade10 {
    void main() {
        Scanner scanner = new Scanner(System.in);

        IO.println("Digite um número: ");
        int lim = scanner.nextInt();

        int soma = 0;
        int i = 1;

        while (i <= lim) {
            if (i % 2 == 0) {
                soma += i;
            }
            i++;
        }
        IO.println("A soma dos números pares até " + lim + " é: " + soma);
    }
}
