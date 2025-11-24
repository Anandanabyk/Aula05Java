/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ifgoiano.exercicio04;
import java.util.Scanner;

/**
 *
 * @author Mario Henrique
 */
public class Exercicio04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] palavras = new String[10];

        for (int i = 0; i < 10; i++) {
            System.out.print("Digite palavra em letras minusculas " + (i + 1) + ": ");
            palavras[i] = sc.nextLine();
        }

        System.out.print("Digite o caractere a ser retirado: ");
        char c = sc.next().charAt(0);

        for (int i = 0; i < palavras.length; i++) {
            char[] vetor = palavras[i].toCharArray();
            int retirados = retiraCaractere(vetor, vetor.length, c);
            System.out.println((i + 1) + " - " + new String(vetor) + " (retirados: " + retirados + ")");
        }

        sc.close();
    }

    public static int retiraCaractere(char[] vetor, int tamanho, char c) {
        int contador = 0;
        for (int i = 0; i < tamanho; i++) {
            if (vetor[i] == c) {
                vetor[i] = '*';
                contador++;
            }
        }
        return contador;
    }
}
