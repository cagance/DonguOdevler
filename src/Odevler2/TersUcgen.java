package Odevler2;

import java.util.Scanner;

public class TersUcgen {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Basamak Sayısı: ");
        int number = input.nextInt();


        for (int i = number; i >= 1; i--) {
            // Her satırda 2*i - 1 yıldız yaz
            for (int star = 0; star < (2 * i - 1); star++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
