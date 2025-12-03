package UKL2025;

import java.util.Scanner;

public class sedang1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Masukkan bilangan Faktorial: ");
        int bil = input.nextInt();
        long temp = 1;

        for (int i = bil; i > 0; i--){
            System.out.println(i+"x");
            temp *= i;
        }
        System.out.println();
        System.out.println("Hasil Faktorial: "+temp);
    }
    
    
}
