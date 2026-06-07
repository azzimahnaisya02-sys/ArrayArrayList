// Nama  : Siti Naisya Azzimah
// NPM   : 2410010002
// KELAS : 4a Nonreg BJM

package Tugas;

public class MainTugas {
    public static void main(String[] args) {
        String[] mataKuliah = {"Pemrograman Berbasis Objek 1", "Struktur Data", "Basis Data"};
        
        System.out.println("Daftar Mata Kuliah Semester Ini");
        for (int i = 0; i < mataKuliah.length; i++){
            System.out.println((i + 1) + "." + mataKuliah[i]);
        }
        System.out.println();
        
        KelasKuliah kelas = new KelasKuliah();
        
        kelas.tambahMahasiswa(new Mahasiswa ("Lina", "2410010001", 85.5));
        kelas.tambahMahasiswa(new Mahasiswa ("Naisya", "2410010002", 80.0));
        kelas.tambahMahasiswa(new Mahasiswa ("Farah", "2410010003", 75.0));
        kelas.tambahMahasiswa(new Mahasiswa ("Piah", "2410010004", 70.0));
        kelas.tambahMahasiswa(new Mahasiswa ("Dewi", "2410010005", 65.0));
        
        System.out.printf("Rata-rata Nilai kelas  : %.2f\n", kelas.hitungRataRata());
        System.out.println("Jumlah Mahasiswa Lulus : " + kelas.jumlahLulus());
        System.out.println("Total Data Saat Ini    : Mahasiswa");
        System.out.println();
        
        System.out.println("--- Menambahkan 1 Mahasiswa Baru ---");
        kelas.tambahMahasiswa(new Mahasiswa ("Lolly", "2410010006", 60.0 ));
        
        System.out.println("Data Mahasiswa Terbaru:");
        kelas.tampilkanSemua();
        System.out.println("Total Data Terbaru   : Mahasiswa");
        System.out.printf("Rata-rata Nilai Baru : %.2f\n", kelas.hitungRataRata());
        System.out.println("Jumlah Lulus Terbaru : " + kelas.jumlahLulus());
    }   
}
