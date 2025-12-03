package UKL2025;

import java.util.Scanner;

// 1. CLASS COOKIE (Sesuai dengan gambar Anda)
class Cookie {
    String nama;
    int hargaProduksi;
    int hargaJual;
    int jumlahTerjual;
    int totalBiaya;
    int totalPendapatan;
    int labaRugi;
    String status;

    // Constructor
    public Cookie(String n, int hP, int hJ) {
        this.nama = n;
        this.hargaProduksi = hP;
        this.hargaJual = hJ;
    }

    // Method hitung (Sesuai gambar)
    public void hitung(int jumlahTerjual) {
        this.jumlahTerjual = jumlahTerjual;
        this.totalBiaya = hargaProduksi * jumlahTerjual;
        this.totalPendapatan = hargaJual * jumlahTerjual;
        this.labaRugi = totalPendapatan - totalBiaya;

        if (labaRugi > 0) {
            status = "Laba";
        } else if (labaRugi < 0) {
            status = "Rugi";
        } else {
            status = "Impas";
        }
    }

    // Tambahan: Method untuk menampilkan hasil ke layar
    public void tampilkanInfo() {
        System.out.println("=================================");
        System.out.println("Nama Cookie     : " + nama);
        System.out.println("Harga Jual      : Rp " + hargaJual);
        System.out.println("Harga Produksi  : Rp " + hargaProduksi);
        System.out.println("Jumlah Terjual  : " + jumlahTerjual + " pcs");
        System.out.println("---------------------------------");
        System.out.println("Total Pendapatan: Rp " + totalPendapatan);
        System.out.println("Total Biaya     : Rp " + totalBiaya);
        System.out.println("Laba/Rugi       : Rp " + labaRugi);
        System.out.println("STATUS          : " + status.toUpperCase());
        System.out.println("=================================\n");
    }
}

// 2. CLASS MAIN (Lanjutan untuk menjalankan program)
public class No7 { // Nama class disesuaikan dengan nama file di gambar (No7.java)
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("=== PROGRAM ANALISIS PENJUALAN COOKIES ===");
        
        // Meminta input jumlah jenis cookies
        System.out.print("Masukkan jumlah jenis cookies yang akan dihitung: ");
        int jumlahData = input.nextInt();
        
        // Membuat Array of Object untuk menyimpan data cookies
        Cookie[] daftarCookie = new Cookie[jumlahData];

        // Loop untuk input data setiap cookie
        for (int i = 0; i < jumlahData; i++) {
            System.out.println("\nData Cookie ke-" + (i + 1));
            System.out.print("Nama Cookie   : ");
            String nama = input.next(); 
            
            System.out.print("Harga Produksi: ");
            int hP = input.nextInt();
            
            System.out.print("Harga Jual    : ");
            int hJ = input.nextInt();
            
            // Membuat objek Cookie baru dan menyimpannya ke array
            daftarCookie[i] = new Cookie(nama, hP, hJ);
            
            System.out.print("Jumlah Terjual: ");
            int jml = input.nextInt();
            
            // Memanggil method hitung dari class Cookie
            daftarCookie[i].hitung(jml);
        }

        System.out.println("\n\n=== LAPORAN HASIL ANALISIS ===");
        
        // Loop untuk menampilkan semua hasil
        for (int i = 0; i < jumlahData; i++) {
            daftarCookie[i].tampilkanInfo();
        }
        
        input.close();
    }
}