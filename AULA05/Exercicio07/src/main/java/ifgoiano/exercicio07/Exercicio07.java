/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ifgoiano.exercicio07;
import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author Mario Henrique
 */
public class Exercicio07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] vetor = new int[5];
        boolean dadosInseridos = false;
        int opcao;

        do {
            System.out.println("\nMENU VETOR - FUNCAO");
            System.out.println("1. Dados do VETOR");
            System.out.println("2. Ordena VETOR");
            System.out.println("3. Imprime VETOR");
            System.out.println("4. Sai do programa");
            System.out.print("OPCAO: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    for (int i = 0; i < vetor.length; i++) {
                        System.out.print("Digite numero " + (i + 1) + ": ");
                        vetor[i] = sc.nextInt();
                    }
                    dadosInseridos = true;
                    break;

                case 2:
                    if (dadosInseridos) {
                        Arrays.sort(vetor);
                        System.out.println("Vetor ordenado com sucesso!");
                    } else {
                        System.out.println("Escolha primeiro opcao 1");
                    }
                    break;

                case 3:
                    if (dadosInseridos) {
                        System.out.println("VETOR:");
                        for (int num : vetor) {
                            System.out.println(num);
                        }
                    } else {
                        System.out.println("Escolha primeiro opcao 1");
                    }
                    break;

                case 4:
                    System.out.println("Saindo do algoritmo");
                    break;

                default:
                    System.out.println("Opcao invalida");
                    break;
            }
        } while (opcao != 4);

        sc.close();
    }
}
