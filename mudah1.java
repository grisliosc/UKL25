package UKL2025;

import java.util.Scanner;
public class mudah1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        //INPUT JAWABAN
        System.out.println("=== VOLUME PAKET ===");
        System.out.println("Panjang (cm) : ");
        int p = input.nextInt();
        System.out.println("Lebar (cm) : ");
        int l = input.nextInt();
        System.out.println("Tinggi (cm) : ");
        int t = input.nextInt();
        System.out.println("Masukkan berat barang (kg) : ");
        int b = input.nextInt();
        System.out.println("Masukkan jarak pengiriman (km) : ");
        int j = input.nextInt();

        //RUMUS FUNGSI MENGHITUNG VOLUME PAKET
        int volume = p*l*t;

        //PENGGUNAAN IF UNTUK MENENTUKAN RANGE BIAYA PAKET PER-Kg
        int biayaPerKg;
        if (j <= 10){
            biayaPerKg = 4250;
        } else {
            biayaPerKg = 6000;
        }

        //RUMUS FUNGSI MENGHITUNG KESELURUHAN BIAYA
        int biayaTotal = b*biayaPerKg;

        //PENGGUNAAN IF JIKA, VOLUME LEBIH DARI 100cm AKAN DIKENAKAN BIAYA TAMBAHAN "Rp. 50.000"
        if (volume > 100){
            biayaTotal += 50000;
        }

        System.out.println();
        System.out.println("! INFORMASI PAKET !");
        System.out.println("Volume Paket: "+volume+" cm");
        System.out.println("Biaya volume paket: "+(volume > 100? "RP. 50.000 (biaya tambahan)":"Rp. 0"));
        System.out.println("Berat paket: "+b+" kg");
        System.out.println("Jarak pengiriman: "+j+" km");
        System.out.println("Biaya per-kg: RP. "+biayaPerKg);

        System.out.println("=== HASIL AKHIR BIAYA ===");
        System.out.println("Yang harus dibayarkan: RP. "+biayaTotal);
        System.out.print("Terimakasih sudah menggunakan layanan kami, semoga paketmu selamat sampai tujuan. . . !");
    }
    
}