import java.util.Scanner;

public class numintdiff {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Digite A: ");
        int a=sc.nextInt();
        System.out.print("Digite B: ");
        int b=sc.nextInt();
        System.out.println("O Quadrado da Diferença é: "+ Math.pow((a-b),2));
    }
}
