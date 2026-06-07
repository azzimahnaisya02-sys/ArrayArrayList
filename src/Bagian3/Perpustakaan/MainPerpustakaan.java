package bagian3.perpustakaan;

public class MainPerpustakaan {
    public static void main(String[] args) {
        Perpustakaan perpus = new Perpustakaan();
        perpus.tambahBuku(new Buku("Java Fundamental", "Andi Prasetyo", 2021));
        perpus.tambahBuku(new Buku("Struktur Data", "Budi Raharjo", 2019));
        perpus.tambahBuku(new Buku("Pemrograman Object Oriented", "Andi Prasetyo", 2023));
        perpus.tampilkanSemuaBuku();
        
        System.out.println();
        System.out.println("[UJI COBA SOAL 1: KEMBALIKAN BUKU]");
        perpus.kembalikanBuku("Java Fundamental");
        System.out.println();

        perpus.tampilkanSemuaBuku();
        System.out.println();
        System.out.println("[UJI COBA SOAL 3: CARI PENULIS]");
        perpus.cariPenulis("Andi Prasetyo");
    }
}
    

