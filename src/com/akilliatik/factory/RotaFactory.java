package com.akilliatik.factory;

import com.akilliatik.AtikKutusu;
import com.akilliatik.model.Rota;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

public class RotaFactory extends AbstractRotaFactory {


    @Override
    public Rota createRota(List<AtikKutusu> toplanacakKutular, int ekipId) {
        return createRota(toplanacakKutular, ekipId, new BolgeyeGoreSirala());
    }

    @Override
    public Rota createRota(List<AtikKutusu> toplanacakKutular, int ekipId, RotaSiralamaStratejisi strateji) {
        if (strateji != null) {
            strateji.sirala(toplanacakKutular);
        } else {
            new BolgeyeGoreSirala().sirala(toplanacakKutular);
        }

        // Rota açıklamasını  oluştur
        StringBuilder aciklamaBuilder = new StringBuilder();
        for (int i = 0; i < toplanacakKutular.size(); i++) {
            aciklamaBuilder.append(toplanacakKutular.get(i).getKonum());
            

            if (i < toplanacakKutular.size() - 1) {
                aciklamaBuilder.append("-");
            }
        }
        

        String rotaAciklamasi = aciklamaBuilder.length() > 0 
                                ? aciklamaBuilder.toString() 
                                : "Otomatik Rota (Hedef Yok)";


        Date bugun = Date.valueOf(LocalDate.now());

        return new Rota(0, rotaAciklamasi, bugun, ekipId);
    }
}
