/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ifgoiano.exercicios01;
import java.util.Scanner;

/**
 *
 * @author Mario Henrique
 */
public class Exercicios01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < 3; i++) {
            System.out.print("Digite numero: ");
            int num = sc.nextInt();
            System.out.println("Dobro: " + dobro(num));
        }

        sc.close();
    }

    public static int dobro(int n) {
        return n * 2;
    }
}