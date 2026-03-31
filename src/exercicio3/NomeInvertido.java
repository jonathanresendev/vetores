package exercicio3;

import java.util.Scanner;

public class NomeInvertido {
    public static void main (String[] args){
        Scanner scan = new Scanner(System.in);

        System.out.println("Digite um nome: ");

        String nome = scan.nextLine();
        char[] letrasNome = nome.toCharArray();

        System.out.println("Agora vamos exibir o nome de trás para frente");
        InverterNome(letrasNome);

        scan.close();
    }

    public static void InverterNome(char[] letras){
        /*for (int i = letras.length - 1; i >= 0; i--) {
            System.out.print(letras[i]);
        }*/
        for (int i = 0; i < letras.length / 2; i++) {
            char aux = letras[i];
            letras[i] = letras[letras.length - 1 - i];
            letras[letras.length - 1 - i] = aux;
        }
        ExibirVetor(letras);
    }

    public static void ExibirVetor(char[] vetorLetras){
        for (int i = 0; i < vetorLetras.length; i++) {
            System.out.print(vetorLetras[i]);
        }
    }
}
