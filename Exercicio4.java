import java.util.Scanner;

public class Exercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Informe o salario: ");
        int salario=  sc.nextInt();

        float salariorej =  salario * 1.15f;
        float inssdesc =  salariorej * 0.11f;
        float fgtsdesc =  salariorej * 0.08f;
        float totaldesc = inssdesc+fgtsdesc;
        float salafin = salariorej-totaldesc;

        System.out.println("Salario Inicial: " +  salario);
        System.out.println("Salario Reajustado: " +  salariorej);
        System.out.println("Desconto 11% INSS: " +  inssdesc);
        System.out.println("Desconto 8% FGTS: " +  fgtsdesc);
        System.out.println("Total Desconto INSS+FGTS: " +  totaldesc);
        System.out.println("Salario Final: " +  salafin);
        sc.close();
}
}