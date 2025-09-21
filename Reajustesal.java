import java.util.Scanner;

public class Reajustesal {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Digite o Salario Mensal: ");
        float salariomensal =sc.nextFloat();
        System.out.print("Percentual de Reajuste: ");
        float percentualreajuste=sc.nextFloat();

        System.out.println("Salario Mensal é: "+ salariomensal);
        System.out.println("Percentual de Reajuste é:  "+ percentualreajuste);
        System.out.println("Novo valor do salario: "+ salariomensal/percentualreajuste);
    }
}
