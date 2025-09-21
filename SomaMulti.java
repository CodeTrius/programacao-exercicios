import java.util.Scanner;

public class SomaMulti {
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

        int comb1=a+b;
        int comb2=a*b;
        int comb3=a+c;
        int comb4=a*c;
        int comb5=a+d;
        int comb6=a*d;

        int comb7=b+c;
        int comb8=b*c;
        int comb9=b+d;
        int comb10=b*d;

        int comb11=c+d;
        int comb12=c*d;

        System.out.println("A combinação A+B e: "+comb1);
        System.out.println("A combinação A*B e: "+comb2);
        System.out.println("A combinação A+C e: "+comb3);
        System.out.println("A combinação A*C e: "+comb4);
        System.out.println("A combinação A+D e: "+comb5);
        System.out.println("A combinação A*D e: "+comb6);
        System.out.println("A combinação B+C e: "+comb7);
        System.out.println("A combinação B*C e: "+comb8);
        System.out.println("A combinação B+D e: "+comb9);
        System.out.println("A combinação B*D e: "+comb10);
        System.out.println("A combinação C+D e: "+comb11);
        System.out.println("A combinação C*D e: "+comb12);




    }
}
