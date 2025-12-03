package UKL2025;
import java.util.Scanner;

public class UbahkePositif {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Masukkan suatu bilangan: ");
        int bil = input.nextInt();

        int positif = Math.abs(bil); // Mengubah bilangan menjadi positif, Math.abs digunakan untuk nilai absolut
        System.out.println("Nilai positifnya adalah: " + positif);
    }
    
}
