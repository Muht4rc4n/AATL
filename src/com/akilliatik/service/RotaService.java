package com.akilliatik.service;

import com.akilliatik.AtikKutusu;
import com.akilliatik.dao.RotaDAO;
import com.akilliatik.factory.AbstractRotaFactory;
import com.akilliatik.factory.RotaFactory;
import com.akilliatik.factory.RotaSiralamaStratejisi;
import com.akilliatik.model.Rota;

import java.util.List;

public class RotaService {

    private AbstractRotaFactory rotaFactory;
    private RotaDAO rotaDAO;


    public RotaService() {
        this.rotaFactory = new RotaFactory();
        this.rotaDAO = new RotaDAO();
    }


    public Rota rotaOlustur(List<AtikKutusu> toplanacakKutular, int ekipId) {
        return rotaOlustur(toplanacakKutular, ekipId, null);
    }

    public Rota rotaOlustur(List<AtikKutusu> toplanacakKutular, int ekipId, RotaSiralamaStratejisi strateji) {
        if (toplanacakKutular == null || toplanacakKutular.isEmpty()) {
            System.out.println("Uyarı: Toplanacak kutu listesi boş! Rota oluşturulamadı.");
            return null;
        }

        System.out.println("Rota servisi: " + toplanacakKutular.size() + " adet kutu için rota oluşturuluyor...");
        

        Rota yeniRota = rotaFactory.createRota(toplanacakKutular, ekipId, strateji);
        

        try {
            rotaDAO.save(yeniRota);
        } catch (Exception e) {
            System.err.println("Rota oluşturulurken veritabanı hatası meydana geldi: " + e.getMessage());
            return null;
        }
        
        return yeniRota;
    }
}
