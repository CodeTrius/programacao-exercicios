import java.util.Scanner;

public class calcuprestação {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o valor da prestação em atraso: ");
        float valor = sc.nextFloat();
        System.out.print("Digite o tempo da prestação em atraso: ");
        float tempoprest = sc.nextFloat();
        System.out.print("Digite a taxa da prestação: ");
        float taxa = sc.nextFloat();
        float presta=valor+(valor*(taxa/100)*tempoprest);
        System.out.printf("A prestação restante e: %.2f", presta);

    }
}
