import java.util.Scanner;
public class Atividade6 {
    void main() {
        Scanner scanner = new Scanner(System.in);
        IO.println("Digite um número para tentar acertar o número secreto: ");

        int num = 7;
        int nume = 0;
        IO.println("número" + num + ":");

        while (nume != num) {
            IO.println("Tente acertar o número");

            nume = scanner.nextInt();

            if (nume == num) {
                IO.println("Você achou o número secreto ");
            } else  {
                IO.println("Tente novamente");
            }

        }
    }
}