import java.util.Scanner;
public class Atividade4 {
    void main() {
        Scanner scanner = new Scanner(System.in);

        IO.println("Digite um número: ");
        int num = scanner.nextInt();

        int soma = 0;


        for (int seunumero = 1; seunumero <= num; seunumero++) {
            soma += seunumero;
        }

        IO.println("A soma de 1 até " + num + " é: " + soma);
    }
}