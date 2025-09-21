import java.util.Scanner;

public class ABtroca {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Digite o valor para a variavel A: ");
        float a=sc.nextFloat();
        System.out.print("Digite o valor para a variavel B: ");
        float b=sc.nextFloat();

        System.out.printf("O Valor de A é: %.2f e o Valor de B é: %.2f%n", a, b);

        float reg1=a;
        a=b;
        b=reg1;
        System.out.printf("O Valor de A é: %.2f e o Valor de B é: %.2f%n", a, b);
    }
}
