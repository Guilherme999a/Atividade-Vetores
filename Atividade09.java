import java.util.Scanner;

public class Atividade09 {

        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);

            String[] modelos = new String[5];
            double[] consumo = new double[5];


            for (int i = 0; i < modelos.length; i++) {
                System.out.print("Digite o modelo do carro " + (i + 1) + ": ");
                modelos[i] = input.nextLine();

                System.out.print("Digite o consumo do " + modelos[i] + ": ");
                consumo[i] = input.nextDouble();
                input.nextLine();
            }


            int indiceMaisEconomico = 0;
            for (int i = 1; i < consumo.length; i++) {
                if (consumo[i] > consumo[indiceMaisEconomico]) {
                    indiceMaisEconomico = i;
                }
            }


            System.out.println("O carro mais econômico é: " + modelos[indiceMaisEconomico]
                    + " (" + consumo[indiceMaisEconomico] + " km/l)");


            System.out.println("Consumo de combustível para 1000 km:");
            for (int i = 0; i < modelos.length; i++) {
                double litros = 1000 / consumo[i];
                System.out.println(modelos[i] + " consome " + litros + " litros.");
            }

            input.close();
        }
    }
