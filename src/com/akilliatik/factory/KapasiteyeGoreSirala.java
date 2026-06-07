package com.akilliatik.factory;

import com.akilliatik.AtikKutusu;
import java.util.List;

public class KapasiteyeGoreSirala implements RotaSiralamaStratejisi {
    @Override
    public void sirala(List<AtikKutusu> kutular) {
        // En yüksek kapasiteli kutu ilk sırada (azalan sıralama)
        kutular.sort((k1, k2) -> Double.compare(k2.getKapasiteKg(), k1.getKapasiteKg()));
    }
}
