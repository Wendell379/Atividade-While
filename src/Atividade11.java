import java.util.Scanner;
public class Atividade11 {
    void main() {
        Scanner scanner = new Scanner(System.in);

        IO.println("Digite um número (0 para sair): ");

        int num = scanner.nextInt();
        int maior = num;

        while (num != 0) {
            if (num > maior) {
                maior = num;
            }
            IO.println("Digite outro número (0 para sair): ");
            num = scanner.nextInt();
        }
            if (maior == 0) {
                IO.println("Nennhum número valido foi digitado.");
            } else {
                IO.println("O maior número digitado foi: " + maior);
            }
        }
    }
