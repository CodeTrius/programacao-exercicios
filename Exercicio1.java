import java.util.Scanner;

public class Exercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite a Frente do terreno: ");
        double frente = sc.nextDouble();
        System.out.println("Digite a lateral do terreno: ");
        double lateral = sc.nextDouble();
        System.out.println("Digite o valor do metro Quadrado: ");
        double valor = sc.nextDouble();
        double metro = frente * lateral;
        double preco = valor  * metro;

        System.out.println("Area total do terreno de " + frente + " mts de frente com "+ lateral + " mts de lateral e : " + metro + " mts ");
        System.out.println("O valor deste terreno e: " + " R$ " + preco);
        sc.close();
    }
}
