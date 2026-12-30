import java.util.Scanner;

public class Atividade10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] numeros = new int[10];
        int quantidadePrimos = 0;

        System.out.println("Digite 10 números inteiros:");
        for (int i = 0; i < 10; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            while (!scanner.hasNextInt()) {
                if (!scanner.hasNext()) {
                    System.out.println("Entrada encerrada antes dos dez números.");
                    return;
                }
                scanner.next();
                System.out.print("Digite um número inteiro: ");
            }
            numeros[i] = scanner.nextInt();
        }

        for (int i = 0; i < 10; i++) {
            if (ehPrimo(numeros[i])) {
                quantidadePrimos++;
            }
        }

        System.out.println("Quantidade de números primos: " + quantidadePrimos);
    }

    public static boolean ehPrimo(int numero) {
        if (numero <= 1) {
            return false;
        }

        for (int i = 2; i <= Math.sqrt(numero); i++) {
            if (numero % i == 0) {
                return false;
            }
        }

        return true;
    }
}