import java.util.Scanner;

public class Atividade08 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] elementoA = new int[8];
        int[] elementoB = new int[8];

        for(int i = 0; i < elementoA.length; i++){
            System.out.println("Informe o valor" + (i+1) + " do elemento A: ");
            elementoA[i] = input.nextInt();
        }

        for(int i = 0; i < elementoB.length; i++){
        elementoB[i] = elementoA[i] * 3;
        }

        System.out.println("Vetor elemento B (elemento A * 3): ");
        for(int i = 0; i < elementoB.length; i++){
            System.out.print(elementoB[i] + ", ");
        }
        input.close();


    }
}
