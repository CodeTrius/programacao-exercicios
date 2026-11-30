import java.util.Scanner;

public class Qtscombustiviagem {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Diga o tempo gasto de viagem (em hora): ");
        float tempoviagem=sc.nextFloat();
        System.out.print("Diga a velocidade media na viagem (km/h): ");
        float velocimedia=sc.nextFloat();
        float distancia=tempoviagem*velocimedia;
        float litrosusado=distancia/12;
        System.out.printf("Tempo gasto de viagem: %.2f h\n", tempoviagem);
        System.out.printf("A velocidade media na viagem: %.2f km/h\n", velocimedia);
        System.out.printf("A distancia na viagem: %.2f km\n", distancia);
        System.out.printf("Quantidade de litros utilizado na viagem: %.2f l\n", litrosusado);

    }
}
