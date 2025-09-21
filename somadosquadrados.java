import java.util.Scanner;

public class somadosquadrados {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a,b,c;
        System.out.print("Digite A: ");
        a=sc.nextInt();
        System.out.print("Digite B: ");
        b=sc.nextInt();
        System.out.print("Digite C: ");
        c=sc.nextInt();
        System.out.printf("Numero ao Quadrados é:\nA: %d\nB: %d\nC: %d\n", a*a,b*b,c*c);
        System.out.printf("A soma dos Quadrados é: %d  ", a*a+b*b+c*c);
    }
}
