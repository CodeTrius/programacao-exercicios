import java.util.Scanner;

public class valorquadrrado {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Digite o valor: ");
        float valor=sc.nextFloat();

        float valor1=valor*valor;

        System.out.println("O valor é: "+ valor1);
    }
}
