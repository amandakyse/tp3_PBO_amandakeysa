import java.util.Scanner;

public class HitungWaktuCetak {

    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
       
        long jumlahNovel;       
        long lembarPerNovel;     
        
        long totalLembar;      
        long totalDetik;         
        
        long hari;
        long jam;
        long menit;
        long detik;

        System.out.println("=============================================");
        System.out.println("  PROGRAM HITUNG WAKTU CETAK NOVEL LENGKAP ");
        System.out.println("      Kecepatan Mesin: 1 lembar/detik ");
        System.out.println("=============================================");
        
        // 1. Input Banyaknya Novel
        System.out.print("Masukkan Banyaknya Novel yang akan dicetak: ");
        jumlahNovel = input.nextLong(); 
        
        // 2. Input Tebalnya Lembar per Novel
        System.out.print("Masukkan Tebalnya Lembar per Novel: ");
        lembarPerNovel = input.nextLong(); 
        
        // 1. Hitung Total Lembar Keseluruhan
        totalLembar = jumlahNovel * lembarPerNovel;
        
        // 2. Tentukan Total Waktu (Detik)
        // Kecepatan 1 lembar/detik, maka totalDetik = totalLembar
        totalDetik = totalLembar;
        
        // 3. Konversi Total Detik ke Hari, Jam, Menit, Detik
        
        // Nilai konstanta
        final int DETIK_PER_HARI = 86400; // 24 * 60 * 60
        final int DETIK_PER_JAM = 3600;   // 60 * 60
        final int DETIK_PER_MENIT = 60;   // 60
        
        // Hitung HARI
        hari = totalDetik / DETIK_PER_HARI;
        
        // Sisa detik setelah diambil hari
        long sisaDetikSetelahHari = totalDetik % DETIK_PER_HARI;
        
        // Hitung JAM
        jam = sisaDetikSetelahHari / DETIK_PER_JAM;
        
        // Sisa detik setelah diambil jam
        long sisaDetikSetelahJam = sisaDetikSetelahHari % DETIK_PER_JAM;
        
        // Hitung MENIT
        menit = sisaDetikSetelahJam / DETIK_PER_MENIT;
        
        // Hitung DETIK (sisanya)
        detik = sisaDetikSetelahJam % DETIK_PER_MENIT;
         
        System.out.println("\n=============================================");
        System.out.println("           WAKTU YANG DIPERLUKAN             ");
        System.out.println("=============================================");
        
        System.out.println("Banyaknya Novel        : " + jumlahNovel);
        System.out.println("Lembar per Novel       : " + lembarPerNovel + " lembar");
        System.out.println("---------------------------------------------");
        System.out.println("TOTAL LEMBAR CETAK     : " + totalLembar + " lembar");
        System.out.println("TOTAL WAKTU CETAK      : " + totalDetik + " detik");
        System.out.println("---------------------------------------------");
        
        System.out.println("Waktu Cetak yang Dibutuhkan:");
        System.out.println("  Hari   : " + hari);
        System.out.println("  Jam    : " + jam);
        System.out.println("  Menit  : " + menit);
        System.out.println("  Detik  : " + detik);
       
    }
}