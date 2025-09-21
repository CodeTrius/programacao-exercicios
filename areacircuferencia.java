import java.util.Scanner;

public class areacircuferencia {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Digite o raio da Circuferencia: ");
        float raio=sc.nextFloat();
        System.out.println("A Área da Circuferencia é:  "+ Math.PI*Math.pow(raio,2));
    }
}
