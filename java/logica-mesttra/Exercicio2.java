import java.util.Scanner;

public class Exercicio2 {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Digite o valor do Salario Minimo: ");
    float SalMin =  sc.nextFloat();
    System.out.println("Digite o valor do Salario Funcionario: ");
    float SalF = sc.nextFloat();
    float MinF = SalF / SalMin;
    System.out.println("O Funcionario recebe " + MinF + " salarios minimos! ");
sc.close();
    }
}
