import java.util.Scanner;

public class Atividade06 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int [] valor = new int[10];

        for(int i = 0; i < valor.length; i++) {
            System.out.println("Digite um valor: " + (i + 1));
            valor[i] = input.nextInt();

        }
        System.out.println("Valores pares:");
        for(int n : valor) {
            if(n % 2 == 0){
                System.out.println(n);
            }
        }

    }
}
