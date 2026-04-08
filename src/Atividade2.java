import java.util.Scanner;

public class Atividade2 {
    void main() {
        Scanner sc = new Scanner(System.in);
        IO.println("digite um número (ou 0 para sair");
        int numero = sc.nextInt();
        while (numero!= 0) {
            if (numero % 2 ==0) {
                IO.println("o número" + numero + "é par");
            }else {

                IO.println("o número" + numero + "é impar");
            }
                IO.println("Digite outro número (ou 0 para sair): ");
                numero = sc.nextInt();
            }
            IO.println("Você digitou 0. Final do programa");
            }
            }


