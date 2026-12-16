package model;

public class Randevu {
    private final Hasta hasta;
    private final Bolum bolum;
    private final String saat;
    private RandevuDurumu durum;

    public Randevu(Hasta hasta, Bolum bolum, String saat) {
        if (hasta == null) {
            throw new IllegalArgumentException("Randevu için hasta bilgisi boş olamaz.");
        }
        if (bolum == null) {
            throw new IllegalArgumentException("Randevu için bölüm bilgisi boş olamaz.");
        }
        if (!saatGecerliMi(saat)) {
            throw new IllegalArgumentException("Saat 'SS:DD' (ör. 09:30) biçiminde olmalıdır: " + saat);
        }
        this.hasta = hasta;
        this.bolum = bolum;
        this.saat = saat;
        this.durum = RandevuDurumu.BEKLIYOR;
    }

    private boolean saatGecerliMi(String saat) {
        if (saat == null || saat.length() != 5 || saat.charAt(2) != ':') {
            return false;
        }
        char saatOnlar = saat.charAt(0);
        char saatBirler = saat.charAt(1);
        char dakikaOnlar = saat.charAt(3);
        char dakikaBirler = saat.charAt(4);

        if (!Character.isDigit(saatOnlar) || !Character.isDigit(saatBirler)
                || !Character.isDigit(dakikaOnlar) || !Character.isDigit(dakikaBirler)) {
            return false;
        }

        int saatDegeri = Integer.parseInt(saat.substring(0, 2));
        int dakikaDegeri = Integer.parseInt(saat.substring(3, 5));
        return saatDegeri >= 0 && saatDegeri <= 23 && dakikaDegeri >= 0 && dakikaDegeri <= 59;
    }

    public Hasta getHasta() {
        return hasta;
    }

    public Bolum getBolum() {
        return bolum;
    }

    public String getSaat() {
        return saat;
    }

    public RandevuDurumu getDurum() {
        return durum;
    }

    public void durumGuncelle(RandevuDurumu yeniDurum) {
        if (yeniDurum == null) {
            throw new IllegalArgumentException("Yeni randevu durumu null olamaz.");
        }
        if (this.durum.kapandiMi()) {
            throw new IllegalStateException("Kapanmış (" + this.durum + ") bir randevunun durumu değiştirilemez.");
        }
        this.durum = yeniDurum;
    }

    @Override
    public String toString() {
        return saat + " | " + bolum.getGorunenAd() + " | " + hasta.getAdSoyad() + " (" + hasta.getHastaNo() + ") | Durum: " + durum;
    }
}
