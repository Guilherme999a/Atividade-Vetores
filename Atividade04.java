import java.util.Scanner;

public class Atividade04 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int [] numeros = new int[3];
        int soma = 0;

        for (int i = 0; i < numeros.length; i++ ){
            System.out.println("Digite um numero: " + (i + 1));
            numeros[i] = input.nextInt();
            soma += numeros[i];

    }

        System.out.println("Numeros Inseridos");
        for(int numero : numeros){
            System.out.println(numero);
        }

        double media = (double) soma / numeros.length;
        System.out.println("media dos valores Inseridos: " + media);

        input.close();



    }

    }



