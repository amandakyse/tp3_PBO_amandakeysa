import java.util.Scanner;

public class HitungSelisihWaktu {

    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
       
        int jam1, menit1, detik1;
        int jam2, menit2, detik2;
        
        int totalDetik1, totalDetik2, selisihTotalDetik;
        
        int selisihJam, selisihMenit, selisihDetik;

        System.out.println("==========================================");
        System.out.println("     PROGRAM HITUNG SELISIH WAKTU ");
        System.out.println("==========================================");
       
        System.out.println("\nMasukkan Waktu Pertama (Waktu Awal):");
        System.out.print("Jam   : ");
        jam1 = input.nextInt();
        System.out.print("Menit : ");
        menit1 = input.nextInt();
        System.out.print("Detik : ");
        detik1 = input.nextInt();
        
        System.out.println("\nMasukkan Waktu Kedua (Waktu Akhir):");
        System.out.print("Jam   : ");
        jam2 = input.nextInt();
        System.out.print("Menit : ");
        menit2 = input.nextInt();
        System.out.print("Detik : ");
        detik2 = input.nextInt();
        
        // Rumus: Total Detik = (Jam * 3600) + (Menit * 60) + Detik
        totalDetik1 = (jam1 * 3600) + (menit1 * 60) + detik1;
        totalDetik2 = (jam2 * 3600) + (menit2 * 60) + detik2;
        
        // 2. Hitung selisih total detik
        selisihTotalDetik = Math.abs(totalDetik2 - totalDetik1);
        
        // 3. Konversi kembali selisih total detik ke format Jam:Menit:Detik
        
        // Hitung Jam: bagi total detik dengan 3600 (detik dalam 1 jam)
        selisihJam = selisihTotalDetik / 3600;
        
        // Sisa Detik setelah diambil jam
        int sisaDetik = selisihTotalDetik % 3600;
        
        // Hitung Menit: bagi sisa detik dengan 60
        selisihMenit = sisaDetik / 60;
        
        // Hitung Detik: sisa detik setelah diambil menit
        selisihDetik = sisaDetik % 60;
       
        System.out.println("\n==========================================");
        System.out.println("          HASIL SELISIH WAKTU             ");
        System.out.println("==========================================");
        
        System.out.println("Waktu 1 (Detik) : " + totalDetik1 + " detik");
        System.out.println("Waktu 2 (Detik) : " + totalDetik2 + " detik");
        System.out.println("------------------------------------------");
        
        System.out.println("Selisih Total Detik : " + selisihTotalDetik + " detik");
        
        System.out.printf("Selisih Waktu: %d Jam, %d Menit, %d Detik\n", 
                          selisihJam, selisihMenit, selisihDetik);
                         

    }
}