package Bagain2.ArrayList;

 import java.util.ArrayList;

public class Latihan253 {
    public static void main(String[] args) {
      
        ArrayList<String> daftarNama = new ArrayList<>();
        daftarNama.add("Andi");
        daftarNama.add("Budi");
        daftarNama.add("Anisa");
        daftarNama.add("Citra");
        daftarNama.add("Ahmad");
        daftarNama.add("Dedi");

        System.out.println("Nama yang diawali dengan huruf A:");
        
      
        for (String nama : daftarNama) {
            if (nama.startsWith("A")) {
                System.out.println("- " + nama);
            }
        }
    }
}
    

