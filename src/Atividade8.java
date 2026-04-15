import java.util.Scanner;
public class Atividade8 {
    void main() {
        Scanner scanner = new Scanner(System.in);

        double soma =0;
        int cont = 0;
        IO.println("Digite uma nota (ou -1 para sair):");
        double nota = scanner.nextDouble();

        while (nota != -1) {
            soma += nota;
            cont++;

            IO.println("Digite a próxima nota (ou -1 para sair):");
            nota = scanner.nextDouble();
        }
        if (cont > 0) {
            double media = soma / cont;
            IO.println("Média:" + media);
        } else {
            IO.println("Nenhum número válido foi digitado.");
        }


    }
}
