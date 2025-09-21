import java.util.Scanner;

public class Volumelata {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Digite a altura da lata de oleo: ");
        float alturoleo=sc.nextFloat();
        System.out.print("Digite o raio da lata de oleo: ");
        float raiooleo=sc.nextFloat();
        float voluoleo = (float) (Math.PI *Math.pow(raiooleo,2)*alturoleo);
        System.out.printf("O Volume da lata de oleo: %.10f ", voluoleo );

        sc.close();
    }
}
