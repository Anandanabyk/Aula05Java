/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ifgoiano.exercicio08;
import java.util.Scanner;

/**
 *
 * @author Mario Henrique
 */
public class Exercicio08 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] vetorA = new int[5];
        int[] vetorB = new int[5];
        boolean dadosA = false, dadosB = false;
        int opcao;

        do {
            System.out.println("\nVETORES");
            System.out.println("1. Dados do VETOR A");
            System.out.println("2. Dados do VETOR B");
            System.out.println("3. Imprime VETORES");
            System.out.println("4. Soma VETORES");
            System.out.println("5. Subtrai VETORES");
            System.out.println("6. Sai do programa");
            System.out.print("OPCAO: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("Entrada do VETOR A");
                    for (int i = 0; i < 5; i++) {
                        System.out.print("Digite numero " + (i + 1) + ": ");
                        vetorA[i] = sc.nextInt();
                    }
                    dadosA = true;
                    break;

                case 2:
                    System.out.println("Entrada do VETOR B");
                    for (int i = 0; i < 5; i++) {
                        System.out.print("Digite numero " + (i + 1) + ": ");
                        vetorB[i] = sc.nextInt();
                    }
                    dadosB = true;
                    break;

                case 3:
                    if (dadosA && dadosB) {
                        System.out.println("VETOR A:");
                        for (int num : vetorA) {
                            System.out.println(num);
                        }
                        System.out.println("VETOR B:");
                        for (int num : vetorB) {
                            System.out.println(num);
                        }
                    } else {
                        System.out.println("Escolha primeiro opcoes 1 e 2");
                    }
                    break;

                case 4:
                    if (dadosA && dadosB) {
                        System.out.println("SOMA:");
                        for (int i = 0; i < 5; i++) {
                            System.out.println(vetorA[i] + vetorB[i]);
                        }
                    } else {
                        System.out.println("Escolha primeiro opcoes 1 e 2");
                    }
                    break;

                case 5:
                    if (dadosA && dadosB) {
                        System.out.println("DIFERENCA:");
                        for (int i = 0; i < 5; i++) {
                            System.out.println(vetorA[i] - vetorB[i]);
                        }
                    } else {
                        System.out.println("Escolha primeiro opcoes 1 e 2");
                    }
                    break;

                case 6:
                    System.out.println("Saindo do Algoritmo");
                    break;

                default:
                    System.out.println("Opcao invalida");
                    break;
            }
        } while (opcao != 6);

        sc.close();
    }
}
