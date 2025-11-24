/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ifgoiano.exercicio06;
import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author Mario Henrique
 */
public class Exercicio06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] vetor = new int[10];

        for (int i = 0; i < 10; i++) {
            System.out.print("Digite numero " + (i + 1) + ": ");
            vetor[i] = sc.nextInt();
        }

        Arrays.sort(vetor);

        System.out.println("VETOR ORDENADO:");
        for (int i = 0; i < vetor.length; i++) {
            System.out.println((i + 1) + "- " + vetor[i]);
        }

        System.out.print("Digite numero de busca: ");
        int chave = sc.nextInt();

        int posicao = buscaBinaria(vetor, chave);

        if (posicao != -1) {
            System.out.println("Posicao no vetor: " + (posicao + 1));
        } else {
            System.out.println("NÃO ENCONTRADO");
        }

        sc.close();
    }

    public static int buscaBinaria(int[] vetor, int chave) {
        int inicio = 0;
        int fim = vetor.length - 1;

        while (inicio <= fim) {
            int meio = (inicio + fim) / 2;

            if (vetor[meio] == chave) {
                return meio;
            } else if (vetor[meio] < chave) {
                inicio = meio + 1;
            } else {
                fim = meio - 1;
            }
        }

        return -1; // Não encontrado
    }
}
