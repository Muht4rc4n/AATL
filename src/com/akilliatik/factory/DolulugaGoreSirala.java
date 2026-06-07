package com.akilliatik.factory;

import com.akilliatik.AtikKutusu;
import java.util.List;

public class DolulugaGoreSirala implements RotaSiralamaStratejisi {
    @Override
    public void sirala(List<AtikKutusu> kutular) {
        // En dolu olan kutu ilk sırada (azalan sıralama)
        kutular.sort((k1, k2) -> Integer.compare(k2.getDolulukYuzdesi(), k1.getDolulukYuzdesi()));
    }
}
