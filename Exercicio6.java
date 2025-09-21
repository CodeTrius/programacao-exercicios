import java.util.Scanner;

public class Exercicio6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Informe a quantidade de sanduíches a fazer: ");
        int quantidadeSanduiches = sc.nextInt();
        double pesoQueijoPorFatias = 50.0;
        double pesoPresuntoPorFatias = 50.0;
        double pesoHamburguerPorRodela = 120.0;

        double totalQueijoEmGramas = 2 * pesoQueijoPorFatias * quantidadeSanduiches;
        double totalPresuntoEmGramas = 1 * pesoPresuntoPorFatias * quantidadeSanduiches;
        double totalHamburguerEmGramas = 1 * pesoHamburguerPorRodela * quantidadeSanduiches;
        double totalQueijoEmQuilos = totalQueijoEmGramas / 1000;
        double totalPresuntoEmQuilos = totalPresuntoEmGramas / 1000;
        double totalHamburguerEmQuilos = totalHamburguerEmGramas / 1000;
        System.out.printf("Você vai precisar de %.2f kg de queijo.\n", totalQueijoEmQuilos);
        System.out.printf("Você vai precisar de %.2f kg de presunto.\n", totalPresuntoEmQuilos);
        System.out.printf("Você vai precisar de %.2f kg de carne (hambúrguer).\n", totalHamburguerEmQuilos);

        // Fechando o scanner
        sc.close();
    }
}
