package Bagain2.ArrayList;

import java.util.ArrayList;

public class Latihan252 {
    public static void main(String[] args) {
       
        ArrayList<Integer> listAngka = new ArrayList<>();
        listAngka.add(23);
        listAngka.add(87);
        listAngka.add(45);
        listAngka.add(92);
        listAngka.add(61);

      
        int terbesar = listAngka.get(0);

       
        for (int angka : listAngka) {
            if (angka > terbesar) {
                terbesar = angka;
            }
        }

      
        System.out.println("Daftar angka: " + listAngka);
        System.out.println("Nilai terbesar adalah: " + terbesar);
    }
}
     
    

