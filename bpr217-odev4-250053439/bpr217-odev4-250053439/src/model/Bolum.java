package model;

public enum Bolum {
    DAHILIYE("Dahiliye", 15),
    GOZ("Göz", 10),
    ORTOPEDI("Ortopedi", 20),
    KBB("Kulak Burun Boğaz", 12);

    private final String gorunenAd;
    private final int muayeneDakikasi;

    Bolum(String gorunenAd, int muayeneDakikasi) {
        this.gorunenAd = gorunenAd;
        this.muayeneDakikasi = muayeneDakikasi;
    }

    public String getGorunenAd() {
        return gorunenAd;
    }

    public int getMuayeneDakikasi() {
        return muayeneDakikasi;
    }

    @Override
    public String toString() {
        return gorunenAd;
    }
}
