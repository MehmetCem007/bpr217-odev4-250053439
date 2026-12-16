package siralama;

import model.Randevu;
import java.util.Comparator;

public class BolumVeSaateGoreKarsilastirici implements Comparator<Randevu> {
    @Override
    public int compare(Randevu birinciRandevu, Randevu ikinciRandevu) {
        int bolumFarki = birinciRandevu.getBolum().compareTo(ikinciRandevu.getBolum());
        if (bolumFarki != 0) {
            return bolumFarki;
        }
        return birinciRandevu.getSaat().compareTo(ikinciRandevu.getSaat());
    }
}