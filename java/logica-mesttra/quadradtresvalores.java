import java.util.Scanner;

public class quadradtresvalores {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Digite A: ");
        int a=sc.nextInt();
        System.out.print("Digite B: ");
        int b=sc.nextInt();
        System.out.print("Digite C: ");
        int c=sc.nextInt();
        System.out.println("A Soma dos quadrados é: "+Math.pow((a+b+c),2));
    }
}
