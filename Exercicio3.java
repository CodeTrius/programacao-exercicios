import java.util.Scanner;

public class Exercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite a quantidade de Cavalos: ");
        int qtscav =  sc.nextInt();
        System.out.println("Digite o valor de cada ferradura: ");
        float ferrvalo = sc.nextFloat();
        float ferrqt = qtscav * 4;
        float valortot = ferrqt * ferrvalo;
        System.out.println("Quantidade de ferraduras necessarias:  "  + ferrqt);
        System.out.println("Valor total para a compra das ferraduras: " +  valortot);
        sc.close();
    }
}
