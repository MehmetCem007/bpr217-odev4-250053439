package siralama;

import model.Randevu;
import java.util.Comparator;

public class SaateGoreKarsilastirici implements Comparator<Randevu> {
    @Override
    public int compare(Randevu birinciRandevu, Randevu ikinciRandevu) {
        return birinciRandevu.getSaat().compareTo(ikinciRandevu.getSaat());
    }
}
