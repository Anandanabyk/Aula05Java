/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ifgoiano.exercicio03;
import java.util.Scanner;

/**
 *
 * @author Mario Henrique
 */
public class Exercicio03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite numero: ");
        int num = sc.nextInt();

        int invertido = inverteNumero(num);

        System.out.println(num + " - " + invertido);

        if (num == invertido) {
            System.out.println("É um numero capicua");
        } else {
            System.out.println("Nao é um numero capicua");
        }

        sc.close();
    }

    public static int inverteNumero(int n) {
        int invertido = 0;
        while (n > 0) {
            int digito = n % 10;
            invertido = invertido * 10 + digito;
            n /= 10;
        }
        return invertido;
    }
}
