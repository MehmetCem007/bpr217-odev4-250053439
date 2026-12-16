package yapi;

import java.util.List;

public class Yardimci {
    public static <T> void listeyiYazdir(String baslik, List<T> liste) {
        System.out.println("=== " + baslik + " ===");
        if (liste == null || liste.isEmpty()) {
            System.out.println("  Liste boş.");
            return;
        }
        for (int indeks = 0; indeks < liste.size(); indeks++) {
            System.out.println("  " + (indeks + 1) + ". " + liste.get(indeks));
        }
    }
}
