import java.util.Scanner;

public class OgrenciNotAnalizSistemi {
    public static void notlariAl(int[] notlar) {
        Scanner klavye = new Scanner(System.in);
        for (int i = 0; i < notlar.length; i++) {
            System.out.print((i + 1) + ". ogrencinin notu: ");
            notlar[i] = klavye.nextInt();
        }
    }

    public static double ortalamaHesapla(int[] notlar) {
        double toplam = 0;
        for (int i = 0; i < notlar.length; i++) {
            toplam = toplam + notlar[i];
        }
        return toplam / notlar.length;
    }

    public static int enYuksekNot(int[] notlar) {
        int enYuksek = notlar[0];
        for (int i = 1; i < notlar.length; i++) {
            if (notlar[i] > enYuksek) {
                enYuksek = notlar[i];
            }
        }
        return enYuksek;
    }

    public static int basariliSayisi(int[] notlar) {
        int sayac = 0;
        for (int i = 0; i < notlar.length; i++) {
            if (notlar[i] >= 50) {
                sayac++;
            }
        }
        return sayac;
    }

    public static void sonuclariYazdir(double ortalama, int enYuksek, int basarili) {
        System.out.println("\n===== ANALIZ SONUCLARI =====");
        System.out.println("Sinif ortalamasi: " + ortalama);
        System.out.println("En yuksek not: " + enYuksek);
        System.out.println("Basarili ogrenci sayisi: " + basarili);
    }

    public static void main(String[] args) {
        int[] notlar = new int[5];
        System.out.println("===== OGRENCI NOT ANALIZ SISTEMI =====");
        notlariAl(notlar);
        double ortalama = ortalamaHesapla(notlar);
        int enYuksek = enYuksekNot(notlar);
        int basarili = basariliSayisi(notlar);
        sonuclariYazdir(ortalama, enYuksek, basarili);
    }
}
