import model.Bolum;
import model.Hasta;
import model.Randevu;
import model.RandevuDurumu;
import siralama.BolumVeSaateGoreKarsilastirici;
import siralama.SaateGoreKarsilastirici;
import yapi.Yardimci;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {

        System.out.println("BPR217 Ödev 4 | Mehmet Cem Erkan | 250053439");
        System.out.println("------------------------------------------------------------");

        //  bölümleri ve muayene sürelerini yazdırma
        System.out.println("[Adım 2] Poliklinik Bölümleri ve Muayene Süreleri:");
        for (Bolum bolum : Bolum.values()) {
            System.out.println("  " + bolum.name() + " -> " + bolum + " (Muayene Süresi: " + bolum.getMuayeneDakikasi() + " dk)");
        }

        //  hasta kaydetme
        System.out.println("\n[Adım 3] Hasta Kayıtları ve Tekrar Kayıt Kontrolü:");
        Poliklinik poliklinik = new Poliklinik();

        Hasta hastaAhmet = new Hasta(100101, "Ahmet Yılmaz", 1985);
        Hasta hastaAyse = new Hasta(100102, "Ayşe Demir", 1992);
        Hasta hastaMehmet = new Hasta(100103, "Mehmet Kaya", 1978);
        Hasta hastaZeynep = new Hasta(100104, "Zeynep Çelik", 2001);
        Hasta hastaMustafa = new Hasta(100105, "Mustafa Şahin", 1969);
        Hasta hastaElif = new Hasta(100106, "Elif Arslan", 1996);

        poliklinik.hastaKaydet(hastaAhmet);
        poliklinik.hastaKaydet(hastaAyse);
        poliklinik.hastaKaydet(hastaMehmet);
        poliklinik.hastaKaydet(hastaZeynep);
        poliklinik.hastaKaydet(hastaMustafa);
        poliklinik.hastaKaydet(hastaElif);

        Hasta ayniNumaraliHasta = new Hasta(100101, "Ahmet Yılmaz (Tekrar)", 1985);
        boolean tekrarKayitSonucu = poliklinik.hastaKaydet(ayniNumaraliHasta);
        System.out.println("  Aynı hasta no (100101) ile kayıt sonucu: " + tekrarKayitSonucu);
        System.out.println("  Kayıtlı hasta kümesinin boyutu: " + poliklinik.getKayitliHastalar().size());

        //  randevu oluşturma
        System.out.println("\n[Adım 4] Randevu Oluşturma ve Kayıtsız Hasta Kontrolü:");
        poliklinik.randevuOlustur(hastaAhmet, Bolum.DAHILIYE, "09:30");
        poliklinik.randevuOlustur(hastaAyse, Bolum.DAHILIYE, "10:15");
        poliklinik.randevuOlustur(hastaMehmet, Bolum.DAHILIYE, "08:45");
        poliklinik.randevuOlustur(hastaZeynep, Bolum.DAHILIYE, "11:00");

        poliklinik.randevuOlustur(hastaMustafa, Bolum.GOZ, "09:00");
        poliklinik.randevuOlustur(hastaElif, Bolum.GOZ, "10:30");
        poliklinik.randevuOlustur(hastaAhmet, Bolum.GOZ, "14:00");

        poliklinik.randevuOlustur(hastaAyse, Bolum.ORTOPEDI, "09:15");
        poliklinik.randevuOlustur(hastaMehmet, Bolum.ORTOPEDI, "13:30");
        poliklinik.randevuOlustur(hastaZeynep, Bolum.KBB, "10:00");

        System.out.println("  Toplam oluşturulan randevu sayısı: " + poliklinik.getRandevular().size());

        Hasta kayitsizHasta = new Hasta(999888, "Caner Özkan", 1990);
        try {
            poliklinik.randevuOlustur(kayitsizHasta, Bolum.DAHILIYE, "15:00");
        } catch (IllegalArgumentException hata) {
            System.out.println("  Yakalanan Hata: " + hata.getMessage());
        }

        //  tahmini bekleme süresi
        System.out.println("\n[Adım 5] Bölüm Bazında Bekleyenler ve Tahmini Süreler:");
        yazdirPoliklinikDurumu(poliklinik);

        System.out.println("\n[Adım 6] Sıradaki Hastaları Çağırma ve Durum Güncelleme:");
        Randevu dahiliyeRandevusu = poliklinik.siradakiniCagir(Bolum.DAHILIYE);
        Randevu gozRandevusu = poliklinik.siradakiniCagir(Bolum.GOZ);

        if (dahiliyeRandevusu != null) {
            dahiliyeRandevusu.durumGuncelle(RandevuDurumu.TAMAMLANDI);
            System.out.println("  Dahiliye randevusu güncellendi -> " + dahiliyeRandevusu);
        }
        if (gozRandevusu != null) {
            gozRandevusu.durumGuncelle(RandevuDurumu.GELMEDI);
            System.out.println("  Göz randevusu güncellendi -> " + gozRandevusu);
        }

        try {
            if (dahiliyeRandevusu != null) {
                dahiliyeRandevusu.durumGuncelle(RandevuDurumu.BEKLIYOR);
            }
        } catch (IllegalStateException hata) {
            System.out.println("  Yakalanan Hata: " + hata.getMessage());
        }

        System.out.println("\n  [Güncel Durum] Çağırmalar sonrası bölüm istatistikleri:");
        yazdirPoliklinikDurumu(poliklinik);

        System.out.println("\n[Adım 7a] Saate Göre Sıralı Randevular:");
        poliklinik.randevulariSiraliYazdir(new SaateGoreKarsilastirici());

        System.out.println("\n[Adım 7b] Bölüm ve Saate Göre Sıralı Randevular:");
        poliklinik.randevulariSiraliYazdir(new BolumVeSaateGoreKarsilastirici());


        System.out.println("\n[Adım 8] Generic Yardimci.listeyiYazdir Çıktıları:");
        List<Hasta> hastaListesi = new ArrayList<>(poliklinik.getKayitliHastalar());
        Yardimci.listeyiYazdir("Kayıtlı Hastalar Listesi", hastaListesi);
        Yardimci.listeyiYazdir("Tüm Randevular (Oluşturulma Sırası)", poliklinik.getRandevular());
    }

    private static void yazdirPoliklinikDurumu(Poliklinik poliklinik) {
        Map<Bolum, Integer> bekleyenHaritasi = poliklinik.bolumBazindaBekleyenSayisi();
        for (Bolum bolum : Bolum.values()) {
            int bekleyenSayisi = bekleyenHaritasi.get(bolum);
            int beklemeSuresi = poliklinik.tahminiBeklemeDakikasi(bolum);
            System.out.println("  " + bolum.getGorunenAd() + ": " + bekleyenSayisi + " bekleyen | Tahmini süre: " + beklemeSuresi + " dk");
        }
        Bolum enKalabalik = poliklinik.enKalabalikBolum();
        System.out.println("  En kalabalık bölüm: " + (enKalabalik != null ? enKalabalik.getGorunenAd() : "Yok"));
    }
}

