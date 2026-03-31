package exercicio2;

import java.util.Arrays;
import java.util.Scanner;

public class AlteraValores {
    public static void main (String[] args){
        Scanner scan = new Scanner(System.in);


        int[] numAleatorios = new int[5];

        for (int i = 0; i < numAleatorios.length; i++) {
            System.out.println("Digite o número da posição " + i + " do seu vetor:");
            numAleatorios [i] = scan.nextInt();
        }

        System.out.println();
        System.out.println("Os números que escolheu foram:");
        exibirVetor(numAleatorios);

        System.out.println("\nAgora os números pares serão multiplicados por 2 e números ímpares elevados a 2!");
        System.out.println("O resultado fica assim: ");
        alterador(numAleatorios);

        scan.close();
    }

    public static void alterador(int[] numAlterados){
        /*Foi solicitado o uso do Math.pow,
        mas coloquei outra forma de uso do calculo de potencia tambem*/


        for (int i = 0; i < numAlterados.length; i++) {
            if (numAlterados[i] % 2 == 0){
                numAlterados[i] *= 2;
            }else {
                //numAlterados[i] *= numAlterados[i];
                numAlterados[i] = (int) Math.pow(numAlterados[i], 2);
            }
        }
        exibirVetor(numAlterados);
    }

    public static void exibirVetor(int[] vetor){
        for (int i = 0; i < vetor.length; i++) {
            System.out.println(vetor[i]);
        }
    }
}
