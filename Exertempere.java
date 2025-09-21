import java.util.Scanner;

public class Exertempere {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Digite a temperatura de conversão em Celsius:");
        float cel =sc.nextFloat();
        float Fahr= (9* cel +160)/5f;
        System.out.printf("Fahrenheit: %.3f\n", Fahr);
        System.out.print("Digite a temperatura de conversão em Fahrenheit:");
        float fahr =sc.nextFloat();
        float celsius=((fahr-32)*5)/9f;
        System.out.printf("Celsius: %.3f ", celsius);
    }
}
