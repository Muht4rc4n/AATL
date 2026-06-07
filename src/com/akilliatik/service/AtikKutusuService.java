package com.akilliatik.service;

import com.akilliatik.AtikKutusu;
import com.akilliatik.dao.AtikKutusuDAO;

import java.util.List;

public class AtikKutusuService {

    private AtikKutusuDAO atikKutusuDAO;
    private RotaService rotaService;

    public AtikKutusuService() {
        this.atikKutusuDAO = new AtikKutusuDAO();
        this.rotaService = new RotaService();
    }

    /**
     * Tüm atık kutularının durumunu kontrol eder 
     * Doluluk oranı %80 ve üzerinde olan kutuları tespit edip Alarm listesi olarak döner.
     */
    public List<AtikKutusu> alarmGerektirenKutulariGetir() {
        System.out.println("Atık Kutusu Servisi: Sensör verileri kontrol ediliyor...");
        
        try {
            // DAO üzerinden %80 ve üzeri doluluk oranına sahip kutuları getir
            List<AtikKutusu> toplanacakKutular = atikKutusuDAO.getDolulukUstunde(80);
            
            if (toplanacakKutular.isEmpty()) {
                System.out.println("Sistem Kontrolü: Şu an toplanması gereken kritik seviyede (%80 ve üzeri) atık kutusu bulunmamaktadır.");
            } else {
                System.out.println("Sistem Bildirisi: Kritik seviyede " + toplanacakKutular.size() + " adet kutu tespit edildi!");
            }
            
            return toplanacakKutular;
            
        } catch (Exception e) {
            System.err.println("Kutular kontrol edilirken bir hata oluştu: " + e.getMessage());
            return new java.util.ArrayList<>();
        }
    }
}
