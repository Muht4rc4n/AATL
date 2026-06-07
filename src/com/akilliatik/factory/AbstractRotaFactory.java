package com.akilliatik.factory;

import com.akilliatik.AtikKutusu;
import com.akilliatik.model.Rota;

import java.util.List;

public abstract class AbstractRotaFactory {

    public abstract Rota createRota(List<AtikKutusu> toplanacakKutular, int ekipId);
    public abstract Rota createRota(List<AtikKutusu> toplanacakKutular, int ekipId, RotaSiralamaStratejisi strateji);

}
