import java.util.Scanner;

public class Atividade07 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String [] nome = new String [15];

        for(int i = 0; i < nome.length; i++){
            System.out.println("Informe nomes " + (i+1) );
            nome[i] = input.nextLine();
        }
        // Valores ao contrario
        for(int i = nome.length-1; i >= 0; i--){
            System.out.println(nome[i] + " ");
        }
    }
}
