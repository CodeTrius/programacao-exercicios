import java.util.Scanner;

public class volumcaixa {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Digite o comprimento da caixa: ");
        float comprimento=sc.nextFloat();
        System.out.println("Digite a largura da caixa: ");
        float largura=sc.nextFloat();
        System.out.println("Digite a altura da caixa: ");
        float altura=sc.nextFloat();

        float volumcaixa=comprimento*largura*altura;
        System.out.println("O Volume da caixa é: "+  volumcaixa);

    }
}
