package bagian3.perpustakaan;

import java.util.ArrayList;

public class Perpustakaan {
    private ArrayList<Buku> daftarBuku = new ArrayList<>();

    public void tambahBuku(Buku buku) {
        daftarBuku.add(buku);
    }
    public void kembalikanBuku(String judul) {
        boolean ditemukan = false;
        for (Buku buku : daftarBuku) {
            if (buku.getJudul().equalsIgnoreCase(judul)) {
                ditemukan = true;
                if (buku.isDipinjam()) {
                    buku.setDipinjam(false); 
                    System.out.println("Sukses: Buku '" + judul + "' telah dikembalikan.");
                } else {
                    System.out.println("Info: Buku '" + judul + "' sudah berada di perpustakaan.");
                }
                break;
            }
        }
        if (!ditemukan) {
            System.out.println("Error: Buku '" + judul + "' tidak ditemukan.");
        }
    }

    public void cariPenulis(String penulis) {
        System.out.println("Hasil pencarian buku karya '" + penulis + "':");
        boolean adaBuku = false;
        
        for (Buku buku : daftarBuku) {
            if (buku.getPenulis().equalsIgnoreCase(penulis)) {
                buku.infoBuku(); 
                adaBuku = true;
            }
        }
        
        if (!adaBuku) {
            System.out.println("-> Tidak ada buku yang ditemukan dari penulis tersebut.");
        }
    }
    public void tampilkanSemuaBuku() {
        System.out.println("=== KOLEKSI BUKU PERPUSTAKAAN ===");
        for (Buku buku : daftarBuku) {
            buku.infoBuku();
        }
        System.out.println("=================================");
    }
}
    

