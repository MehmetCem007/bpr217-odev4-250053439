import model.Bolum;
import model.Hasta;
import model.Randevu;
import model.RandevuDurumu;
import yapi.Kuyruk;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Poliklinik {
    private Set<Hasta> kayitliHastalar = new HashSet<>();
    private List<Randevu> randevular = new ArrayList<>();
    private Map<Bolum, Kuyruk<Randevu>> bekleyenler = new HashMap<>();

    public boolean hastaKaydet(Hasta hasta) {
        if (hasta == null) {
            throw new IllegalArgumentException("Kaydedilecek hasta null olamaz.");
        }
        return kayitliHastalar.add(hasta);
    }

    public Randevu randevuOlustur(Hasta hasta, Bolum bolum, String saat) {
        if (hasta == null || !kayitliHastalar.contains(hasta)) {
            throw new IllegalArgumentException("Randevu oluşturulamadı: Hasta polikliniğe kayıtlı değil.");
        }
        Randevu yeniRandevu = new Randevu(hasta, bolum, saat);
        randevular.add(yeniRandevu);

        if (!bekleyenler.containsKey(bolum)) {
            bekleyenler.put(bolum, new Kuyruk<Randevu>());
        }
        bekleyenler.get(bolum).ekle(yeniRandevu);

        return yeniRandevu;
    }

    public Randevu siradakiniCagir(Bolum bolum) {
        if (!bekleyenler.containsKey(bolum) || bekleyenler.get(bolum).bosMu()) {
            System.out.println("  " + bolum.getGorunenAd() + " bölümünde bekleyen hasta yok.");
            return null;
        }
        Randevu siradakiRandevu = bekleyenler.get(bolum).siradakiniAl();
        siradakiRandevu.durumGuncelle(RandevuDurumu.MUAYENEDE);
        System.out.println("  " + bolum.getGorunenAd() + " bölümü sıradaki hastayı çağırdı: " + siradakiRandevu.getHasta().getAdSoyad());
        return siradakiRandevu;
    }

    public Map<Bolum, Integer> bolumBazindaBekleyenSayisi() {
        Map<Bolum, Integer> sonucHaritasi = new HashMap<>();
        for (Bolum bolum : Bolum.values()) {
            if (bekleyenler.containsKey(bolum)) {
                sonucHaritasi.put(bolum, bekleyenler.get(bolum).boyut());
            } else {
                sonucHaritasi.put(bolum, 0);
            }
        }
        return sonucHaritasi;
    }

    public Bolum enKalabalikBolum() {
        Bolum secilenBolum = null;
        int enYuksekSayi = 0;

        for (Bolum bolum : Bolum.values()) {
            int bekleyenSayisi = 0;
            if (bekleyenler.containsKey(bolum)) {
                bekleyenSayisi = bekleyenler.get(bolum).boyut();
            }
            if (bekleyenSayisi > enYuksekSayi) {
                enYuksekSayi = bekleyenSayisi;
                secilenBolum = bolum;
            }
        }
        return secilenBolum;
    }

    public int tahminiBeklemeDakikasi(Bolum bolum) {
        if (!bekleyenler.containsKey(bolum)) {
            return 0;
        }
        return bekleyenler.get(bolum).boyut() * bolum.getMuayeneDakikasi();
    }

    public void randevulariSiraliYazdir(Comparator<Randevu> karsilastirici) {
        List<Randevu> siraliKopya = new ArrayList<>(randevular);
        siraliKopya.sort(karsilastirici);
        for (Randevu randevu : siraliKopya) {
            System.out.println("  " + randevu);
        }
    }

    public Set<Hasta> getKayitliHastalar() {
        return kayitliHastalar;
    }

    public List<Randevu> getRandevular() {
        return randevular;
    }
}
