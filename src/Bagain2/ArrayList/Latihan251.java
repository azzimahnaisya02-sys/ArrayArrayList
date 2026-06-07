package Bagain2.ArrayList;

 import java.util.ArrayList;

public class Latihan251 {
    public static void main(String[] args) {
       
        ArrayList<String> daftarBelanja = new ArrayList<>();

       
        daftarBelanja.add("Minyak Goreng"); 
        daftarBelanja.add("Beras");         
        daftarBelanja.add("Gula");         
        daftarBelanja.add("Telur");        

        daftarBelanja.remove(1);

        System.out.println("Isi daftar belanja akhir: " + daftarBelanja);
        System.out.println("Jumlah akhir item: " + daftarBelanja.size());
    }
}

