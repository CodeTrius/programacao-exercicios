import java.util.Scanner;

public class ProdutoSoma {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Digite A: ");
        int a=sc.nextInt();
        System.out.print("Digite B: ");
        int b=sc.nextInt();
        System.out.print("Digite C: ");
        int c=sc.nextInt();
        System.out.print("Digite D: ");
        int d=sc.nextInt();

        System.out.println("Produto: "+ (a*c));
        System.out.println("Soma: "+ (b+d));
    }
}
