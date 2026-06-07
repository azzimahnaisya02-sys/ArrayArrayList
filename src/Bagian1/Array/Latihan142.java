package Bagian1.Array;

public class Latihan142 {
    public static void main(String[] args) {
        String[] namaHari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat"};

        System.out.println("Hari yang memiliki lebih dari 5 huruf:");
        
        for (String hari : namaHari) {
            if (hari.length() > 5) {
                System.out.println("- " + hari);
            }
        }
    }
}
   
