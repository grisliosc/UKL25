package UKL2025;
import java.util.Scanner;

public class CekPrimaSimpel {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("=== Cek Bilangan Prima Sederhana ===");
        System.out.print("Masukkan angka (n): ");
        int n = input.nextInt();
        
        boolean prima = true; // Asumsi awal n adalah bilangan prima

        if (n < 2){
            prima = false; //Bilangan kurang dari 2 bukan bilangan prima
        } else {
            for (int i = 2; i < n; i++){ //Cek pembagi dari 2 sampai n-1
                if (n % i == 0){ //Jika n habis dibagi i, maka bukan prima
                    prima = false;
                    break;
                }
            }
        }

        // Menampilkan hasil
        if (prima){
            System.out.println(n + " adalah bilangan prima.");
        } else {
            System.out.println(n + " bukan bilangan prima.");
        }
    }
}