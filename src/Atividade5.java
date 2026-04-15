import java.util.Scanner;
public class Atividade5 {
    void main() {
        Scanner scanner = new Scanner(System.in);

        IO.println("Digite um número para ver a tabuada: ");
        int num = scanner.nextInt();

        int i = 1;
        IO.println("Tabuada de " + num + ":");


        while (i <= 10) {
            IO.println(num + " x " + i + " = " + (num * i));
            i++;
        }
    }
}
