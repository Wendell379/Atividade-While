import java.util.Scanner;
public class Atividade4 {
    void main() {
        Scanner scanner = new Scanner(System.in);

        IO.println("Digite um número: ");
        int num = scanner.nextInt();
        int resultado = 0;
        int contador = 1;
        while (contador <= num) {
            IO.println(contador);
            resultado = resultado + contador;
            contador++;
        }
    }
}