package com.akilliatik.facade;

import com.akilliatik.AtikKutusu;
import com.akilliatik.ToplamaAraci;
import com.akilliatik.dao.AtikKutusuDAO;
import com.akilliatik.dao.RotaDAO;
import com.akilliatik.factory.RotaSiralamaStratejisi;
import com.akilliatik.model.Rota;
import com.akilliatik.model.Bolge;
import com.akilliatik.model.AtikTuru;
import com.akilliatik.service.AtikKutusuService;
import com.akilliatik.service.RotaService;
import com.akilliatik.service.ToplamaAraciService;

import java.util.List;

public class SistemYoneticisiFacade {

    private AtikKutusuDAO kutuDAO;
    private RotaDAO rotaDAO;
    private AtikKutusuService kutuService;
    private RotaService rotaService;
    private ToplamaAraciService aracService;

    public SistemYoneticisiFacade() {
        this.kutuDAO = new AtikKutusuDAO();
        this.rotaDAO = new RotaDAO();
        this.kutuService = new AtikKutusuService();
        this.rotaService = new RotaService();
        this.aracService = new ToplamaAraciService();
    }

    // Atık Kutusu Operasyonları
    public List<AtikKutusu> tumKutulariGetir() throws Exception {
        return kutuDAO.getAll();
    }

    public int atikKutusuEkle(AtikKutusu kutu) throws Exception {
        return kutuDAO.save(kutu);
    }

    public void atikKutusuGuncelle(AtikKutusu kutu) throws Exception {
        kutuDAO.update(kutu);
    }

    public void atikKutusuSil(int kutuId) throws Exception {
        kutuDAO.delete(kutuId);
    }

    // Toplama Aracı Operasyonları
    public List<ToplamaAraci> tumAraclariGetir() throws Exception {
        return aracService.tumAraclariGetir();
    }

    public int aracEkle(ToplamaAraci arac) throws Exception {
        return aracService.aracEkle(arac);
    }

    public void aracGuncelle(ToplamaAraci arac) throws Exception {
        aracService.aracGuncelle(arac);
    }

    public void aracSil(int aracId) throws Exception {
        aracService.aracSil(aracId);
    }

    // Yardımcı Metotlar (Bölge ve Atık Türü)
    public List<Bolge> tumBolgeleriGetir() throws Exception {
        return kutuDAO.getAllBolgeler();
    }

    public List<AtikTuru> tumAtikTurleriniGetir() throws Exception {
        return kutuDAO.getAllAtikTurleri();
    }

    // Rota Operasyonları
    public List<Rota> tumRotalariGetir() throws Exception {
        return rotaDAO.getAll();
    }

    public List<AtikKutusu> acilKutulariGetir() {
        return kutuService.alarmGerektirenKutulariGetir();
    }

    public Rota tekTuslaAcilRotaOlustur(int ekipId) {
        return tekTuslaAcilRotaOlustur(ekipId, null);
    }

    public Rota tekTuslaAcilRotaOlustur(int ekipId, RotaSiralamaStratejisi strateji) {
        List<AtikKutusu> toplanacakKutular = acilKutulariGetir();
        if (toplanacakKutular.isEmpty()) {
            return null;
        }
        return rotaService.rotaOlustur(toplanacakKutular, ekipId, strateji);
    }
}
