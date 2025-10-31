/*
Java ile basamak sayısının kullanıcıdan alınan ve döngüler kullanılarak,
yıldızlar(*) ile ekrana ters üçgen çizen programı yazın.
*/

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Basamak Sayisi : ");
        int basamak = input.nextInt();

        for (int i = basamak; i >= 1; i--) {

            // Boşluk yazdır
            for (int j = 1; j <= basamak - i; j++) {
                System.out.print(" ");
            }

            // Yıldız yazdır
            for (int k = 1; k <= (2 * i - 1); k++) {
                System.out.print("*");
            }

            System.out.println(); // satır sonu
        }
    }
}
