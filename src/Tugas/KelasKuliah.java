package Tugas;

import java.util.ArrayList;

public class KelasKuliah {
    private ArrayList<Mahasiswa> daftarMahasiswa = new ArrayList<>();
    
    public void tambahMahasiswa(Mahasiswa mhs) {
        daftarMahasiswa.add(mhs);
    }
    
    public double hitungRataRata(){
        if (daftarMahasiswa.isEmpty()){
            return 0;
        }
        
        double total = 0;
        for (Mahasiswa mhs : daftarMahasiswa){
            total += mhs.getNilai();
        }
        return total / daftarMahasiswa.size();
    }
    
    public int jumlahLulus(){
        int hitung = 0;
        for (Mahasiswa mhs : daftarMahasiswa){
            if (mhs.lulus()){
                hitung++;
            }
        }
        return hitung;
    }
    
    public void tampilkanSemua(){
        System.out.println("==============================================");
        System.out.println("NPM\t\tNama\t\tNilai\tStatus");
        System.out.println("==============================================");
        for (Mahasiswa mhs : daftarMahasiswa){
            String status = mhs.lulus() ? "LULUS" : "TIDAK LULUS";
            System.out.println(mhs.getNpm() + "\t" + mhs.getNama() + "\t\t" + mhs.getNilai() + "\t" + status);
        }
        System.out.println("==============================================");
    }
    
    public int getJumlahMahasiswa(){
        return daftarMahasiswa.size();
    }
}
