package com.akilliatik.factory;

import com.akilliatik.AtikKutusu;
import java.util.List;

public class BolgeyeGoreSirala implements RotaSiralamaStratejisi {
    @Override
    public void sirala(List<AtikKutusu> kutular) {
        kutular.sort((k1, k2) -> Integer.compare(k1.getBolgeId(), k2.getBolgeId()));
    }
}
