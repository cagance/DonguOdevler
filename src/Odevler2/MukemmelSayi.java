package Odevler2;
import java.util.Scanner;

public class MukemmelSayi {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // input yerine scanner

        System.out.print("Bir sayı giriniz: ");
        int number = scanner.nextInt();

        int bolenToplam = 0;

        // number'ın kendisi hariç bölenlerini bul
        for (int i = 1; i < number; i++) {
            if (number % i == 0) {
                bolenToplam += i; // böleni toplama ekle
            }
        }

        // kontrol et
        if (bolenToplam == number && number != 0) {
            System.out.println(number + " Mükemmel sayıdır.");
        } else {
            System.out.println(number + " Mükemmel sayı değildir.");
        }
    }
}
