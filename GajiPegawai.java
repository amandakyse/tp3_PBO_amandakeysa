package tugas_pbo_3;

public class GajiPegawai {
    public static void main(String[] args) {
    String nik = "5520124003";
    String nama = "Amanda Keysa";
    String alamat ="JL.lorem ipsum,Kecamatan Cianjur, Jawa Barat";
    String jbt ="Manager";
    //untuk menghitung nilai aku pake long 
    long gajipokok_p1 = 2000000;
    long tunjanganjabatan_p2 = 300000;
    long tunjanganistri_p3 = 200000;
    long tunjangananak_p4 = 150000;
    //nilai untuk pajak (0.10 = 10%)
    double pajakpersen = 0.10;
    //total gaji 
    long total_gaji = gajipokok_p1 + tunjanganjabatan_p2 + tunjanganistri_p3 + tunjangananak_p4;
    //rumus pajak penghasilan = pajakpenghasilan * totalgaji
    //hasil perhitungan double di cast ke long 
    long pajakpenghasilan =(long)(total_gaji * pajakpersen);
    //gaji bersih = gajipokok * pajakpenghasilan
    long gajibersih = gajipokok_p1 - pajakpenghasilan;
    
        System.out.println("=====================================");
        System.out.println("[             GAJI PEGAWAI           ]");
        System.out.println("=====================================");
        System.out.println("Nomor Induk Karyawan : "+ nik);
        System.out.println("Nama: "+ nama);
        System.out.println("Alamat : "+ alamat);
        System.out.println("Jabatan : "+ jbt);
        System.out.println("=====================================");
        System.out.println("Gaji Pokok : "+ gajipokok_p1);
        System.out.println("Tujangan Jabatan : "+ tunjanganjabatan_p2);
        System.out.println("Tujangan Istri : "+ tunjanganistri_p3);
        System.out.println("Tunjangan Anak : "+ tunjangananak_p4);
        System.out.println("======================================");
        System.out.println("Total Gaji : "+ total_gaji);
        System.out.println("Pajak Penghasila : "+pajakpenghasilan);
        System.out.println("Gaji Bersih : "+gajibersih);
        System.out.println("======================================");
        
    }
}