package Bagian1.Array;

public class Latihan141 {
    public static void main(String[] args) {
        double[] suhuHarian = {28.5, 31.2, 29.0, 34.7, 26.3, 30.0};

        double tertinggi = suhuHarian[0];
        double terendah = suhuHarian[0];

        for (double suhu : suhuHarian) {
            if (suhu > tertinggi) {
                tertinggi = suhu;
            }
            if (suhu < terendah) {
                terendah = suhu;
            }
        }

        System.out.println("Suhu Tertinggi: " + tertinggi + "°C");
        System.out.println("Suhu Terendah : " + terendah + "°C");
    }
}
    

