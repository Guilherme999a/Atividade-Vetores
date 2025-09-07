import java.util.Scanner;

public class Atividade05 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String[] nomes = new String[3];


        for(int i = 0; i < nomes.length; i++){
            System.out.println("Digite um nome: " + (i + 1));
            nomes[i] = input.nextLine();
        }

        System.out.println("Nomes inseridos: " );
        for(String nome : nomes){
            System.out.println(nome);
        }
        input.close();


    }
}
