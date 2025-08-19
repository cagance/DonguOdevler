package Odevler2;

import java.util.Scanner;

public class EnKucukVeEnBuyuk {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Kaç tane sayı gireceksiniz: ");
        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("Geçerli bir sayı giriniz!");
            return;
        }

        int number;
        System.out.print("1. Sayıyı giriniz: ");
        number = scanner.nextInt();

        int enBuyuk = number;
        int enKucuk = number;

        for (int i = 2; i <= n; i++) {
            System.out.print(i + ". Sayıyı giriniz: ");
            number = scanner.nextInt();

            if (number > enBuyuk) {
                enBuyuk = number;
            }
            if (number < enKucuk) {
                enKucuk = number;
            }
        }

        System.out.println("En büyük sayı: " + enBuyuk);
        System.out.println("En küçük sayı: " + enKucuk);
    }
}
