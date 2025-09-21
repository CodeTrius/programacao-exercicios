import java.util.Scanner;

public class Exercicio5 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Informe o número de frangos: ");
        int numeroDeFrangos = sc.nextInt();
        double custoAnelChip = 4.00;
        double custoAnelAlimento = 3.50;
        double gastoTotal = (custoAnelChip + 2 * custoAnelAlimento) * numeroDeFrangos;
        System.out.printf("O gasto total para marcar todos os frangos é: R$%.2f\n", gastoTotal);
        sc.close();
    }
}
