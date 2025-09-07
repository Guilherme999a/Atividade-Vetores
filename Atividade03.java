public class Atividade03 {
    int[] posicao = {5 , 10};


    public static void main(String[] args) {
        int[] posicoes = new int[2];
        posicoes[0] = 5;
        posicoes[1] = 10;

        System.out.println("Vetor inicial " + posicoes[0] + " e " + posicoes[1]);

        int auxiliar = posicoes[0];

        posicoes[0] = posicoes[1];
        posicoes[1] = auxiliar ;

        System.out.println("Vetor final " + posicoes[0] + " e " + posicoes[1]);
    }

}
