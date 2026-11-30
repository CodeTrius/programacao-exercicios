import java.util.Scanner;

public class ConversaoDinheiro {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o valor da conversão do Real para Dollar e Dolar para Real: ");
        float conversaodinheiro=sc.nextFloat();
        System.out.print("Digite o valor da conversão em Real(R$): ");
        float dinheiroreal=sc.nextFloat();
        float dollar=dinheiroreal/conversaodinheiro;
        System.out.print("Digite o valor da conversão em Dolar($): ");
        float dinheirodolar=sc.nextFloat();
        float real=dinheirodolar*conversaodinheiro;
        System.out.println("A quantidade de Dolar é:  "+ dollar);
        System.out.println("A quantidade de Real é:  "+ real);
    }
}
