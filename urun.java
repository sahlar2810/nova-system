import java.util.ArrayList;

// Üst sınıf
abstract class Urun {

    protected String ad;
    protected double fiyat;

    public Urun(String ad, double fiyat) {
        this.ad = ad;
        this.fiyat = fiyat;
    }

    // Alt sınıflar override edecek
    public abstract double fiyatHesapla();

    public String getAd() {
        return ad;
    }
}

// Yemek sınıfı
class Yemek extends Urun {

    public Yemek(String ad, double fiyat) {
        super(ad, fiyat);
    }

    @Override
    public double fiyatHesapla() {
        return fiyat + 50;
    }
}

// İçecek sınıfı
class Icecek extends Urun {

    public Icecek(String ad, double fiyat) {
        super(ad, fiyat);
    }

    @Override
    public double fiyatHesapla() {
        return fiyat + 10;
    }
}

// Tatlı sınıfı
class Tatli extends Urun {

    public Tatli(String ad, double fiyat) {
        super(ad, fiyat);
    }

    @Override
    public double fiyatHesapla() {
        return fiyat * 0.90;
    }
}

// Test sınıfı
public class Main {

    public static void main(String[] args) {

        ArrayList<Urun> urunler = new ArrayList<>();

        // Listeye ürün ekleme
        urunler.add(new Yemek("Kebap", 200));
        urunler.add(new Icecek("Ayran", 40));
        urunler.add(new Tatli("Baklava", 100));

        // Tek döngüyle yazdırma
        for (Urun urun : urunler) {
            System.out.println(
                urun.getAd() + " Fiyatı: " + urun.fiyatHesapla()
            );
        }
    }
}
