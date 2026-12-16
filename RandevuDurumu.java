package model;

public enum RandevuDurumu {
    BEKLIYOR,
    MUAYENEDE,
    TAMAMLANDI,
    GELMEDI;

    public boolean kapandiMi() {
        return this == TAMAMLANDI || this == GELMEDI;
    }
}