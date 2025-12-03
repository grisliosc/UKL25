package UKL2025;

import java.util.Scanner;

public class mudah2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int bil;

        //MENANYAKAN INPUTAN
        System.out.println("Masukkan sebuah Bilangan: ");
        bil = input.nextInt();

        //FUNGSI HASIL BAGI BILANGAN APAKAH HABIS DIBAGI 2?
        if (bil % 2 == 0){
            System.out.println("Bilangan: "+bil+" adalah bilangan genap.");
        } else { //JIKA TIDAK HABIS = GANJIL
            System.out.println("Bilangan: "+bil+" adalah bilangan ganjil.");
        }
    }
}
