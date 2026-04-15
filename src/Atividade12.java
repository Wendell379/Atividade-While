import java.util.Scanner;
public class Atividade12 {
    void main() {
        Scanner scanner = new Scanner(System.in);
        int positivos = 0;
        int negativos = 0;
        int numero;

        IO.println("Digite um número (ou 0 para sair): ");
        numero = scanner.nextInt();

        while (numero != 0) {
            if (numero > 0) {
                IO.println("Digite outro número (0 para sair): ");
                positivos++;
            } else {
                negativos++;
            }
            numero = scanner.nextInt();
        }
        IO.println("Quantida de positivos: " + positivos);
        IO.println("Quantida de negativos: " + negativos);
    }
}
