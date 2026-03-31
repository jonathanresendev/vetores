package exercicio1;

import java.util.Scanner;

public class NumerosVogais {
    public static void main(String[] args){

        Scanner scan = new Scanner(System.in);

        int[] numAleatorios = {14, 23, 4, 55, 11, 27, 31};
        String ordem, nome;
        String ordemCrescente = "Crescente";
        String ordemDecrescente = "Decrescente";

        System.out.println("Os números do vetor são: ");
        exibirVetor(numAleatorios);

        System.out.println("\nAgora vamos ordenar esses números!");

        while (true){
            System.out.println("Digite 'Crescente' ou 'Decrescente' para definir a ordem:");
            ordem = scan.nextLine();
            if (ordem.equalsIgnoreCase(ordemCrescente) || ordem.equalsIgnoreCase(ordemDecrescente)){
                break;
            }else {
                System.out.println("Opção inválida");
            }
        }
        if (ordem.equalsIgnoreCase(ordemCrescente)){
            System.out.println("Os números em ordem crescente ficam assim:");
            ordenacaoVetorCrescente(numAleatorios);

        } else if (ordem.equalsIgnoreCase(ordemDecrescente)) {
            System.out.println("Os números em ordem decrescente ficam assim:");
            ordenacaoVetorDecrescente(numAleatorios);
        }
        System.out.println();

        System.out.println("Agora digite um nome para descobrirmos quantas vogais ele tem: ");
        nome = scan.nextLine();
        char[] letras = nome.toLowerCase().toCharArray();
        contarVogais(letras);

        scan.close();
    }

    public static void ordenacaoVetorCrescente(int[] numAletorios){

        for (int i = 0; i < numAletorios.length; i++) {
            for (int j = i; j < numAletorios.length; j++) {
                if (numAletorios[j] < numAletorios[i]){
                    int aux = numAletorios[i];
                    numAletorios[i] = numAletorios[j];
                    numAletorios[j] = aux;
                }
            }
        }
        exibirVetor(numAletorios);

    }

    public static void ordenacaoVetorDecrescente(int[] numAletorios){

        for (int i = 0; i < numAletorios.length; i++) {
            for (int j = i; j < numAletorios.length; j++) {
                if (numAletorios[j] > numAletorios[i]){
                    int aux = numAletorios[i];
                    numAletorios[i] = numAletorios[j];
                    numAletorios[j] = aux;
                }
            }
        }
        exibirVetor(numAletorios);
    }

    public static void exibirVetor(int[] vetor){
        for (int i = 0; i < vetor.length; i++) {
            System.out.println(vetor[i]);
        }
    }

    public static void contarVogais(char[] letras){
        int contador = 0;

        for (int i = 0; i < letras.length; i++) {
            if (letras[i] == 'a' || letras[i] == 'e' || letras[i] == 'i' ||
                    letras[i] == 'o' || letras[i] == 'u') {
                contador++;
            }
        }
        System.out.println("Quantidade de vogais = " + contador);
    }

}
