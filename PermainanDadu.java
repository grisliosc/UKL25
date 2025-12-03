//IMPORT DAN DEKLARASI CLASS
package UKL2025;
//LIBRARY
import java.util.Scanner;
import java.util.ArrayList;

public class PermainanDadu {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("=== Permainan Lempar Dadu ===");
        
        // INIALISASI VARIABEL YANG DIBUTUHKAN
        int komputerMenang = 0;
        int pemainMenang = 0;
        int ronde = 1;
        int seri = 0;
        
        // List untuk menyimpan riwayat angka dadu yang keluar
        ArrayList<Integer> riwayatKomputer = new ArrayList<>();
        ArrayList<Integer> riwayatPemain = new ArrayList<>();
        
        // Loop berjalan selama belum ada yang mencapai 5 kemenangan
        // (Sesuai baris "while (komputerMenang < 5 && pemainMenang < 5)" di gambar)
        while (komputerMenang < 5 && pemainMenang < 5) {
            
            System.out.print("Ronde " + ronde + " : Tekan Enter untuk melempar dadu...");
            input.nextLine(); // Menunggu user menekan Enter
            
            // Mengacak angka 1-6 menggunakan Math.random() sesuai gambar
            int daduKomputer = (int)(Math.random() * 6) + 1; //*6 untuk range 0-5, +1 untuk range 1-6
            int daduPemain = (int)(Math.random() * 6) + 1;
            
            // Menyimpan hasil lemparan ke dalam ArrayList
            riwayatKomputer.add(daduKomputer);
            riwayatPemain.add(daduPemain);
            
            // Menampilkan hasil lemparan
            System.out.println("Dadu Komputer : " + daduKomputer);
            System.out.println("Dadu Pemain   : " + daduPemain);
            
            // Logika Penentuan Pemenang Ronde
            if (daduKomputer > daduPemain) {
                komputerMenang++;
                System.out.println("Komputer menang di ronde ini!");
            } else if (daduPemain > daduKomputer) {
                pemainMenang++;
                System.out.println("Pemain menang di ronde ini!");
            } else {
                seri++;
                System.out.println("Seri!");
            }
            
            ronde++;
            System.out.println(); // Baris kosong agar rapi
        }

        // Bagian Akhir (Summary) sesuai bagian bawah gambar
        System.out.println("=== Permainan Selesai ===");
        
        if (komputerMenang == 5) {
            System.out.println("Pemenangnya adalah Komputer!");
        } else {
            System.out.println("Pemenangnya adalah Pemain!");
        }
        
        System.out.println("Riwayat lemparan Komputer : " + riwayatKomputer);
        System.out.println("Riwayat lemparan Pemain   : " + riwayatPemain);
        System.out.println("Total kemenangan Komputer : " + komputerMenang);
        System.out.println("Total kemenangan Pemain   : " + pemainMenang);
        System.out.println("Total ronde seri          : " + seri);
    }
}