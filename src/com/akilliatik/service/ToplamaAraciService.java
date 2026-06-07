package com.akilliatik.service;

import com.akilliatik.ToplamaAraci;
import com.akilliatik.dao.ToplamaAraciDAO;

import java.util.List;

public class ToplamaAraciService {

    private ToplamaAraciDAO aracDAO;

    public ToplamaAraciService() {
        this.aracDAO = new ToplamaAraciDAO();
    }

    public List<ToplamaAraci> tumAraclariGetir() throws Exception {
        return aracDAO.getAll();
    }

    public int aracEkle(ToplamaAraci arac) throws Exception {
        // İş mantığı doğrulamaları
        if (arac.getPlaka() == null || arac.getPlaka().trim().isEmpty()) {
            throw new IllegalArgumentException("Araç plakası boş bırakılamaz!");
        }
        if (arac.getKapasiteKg() < 0) {
            throw new IllegalArgumentException("Araç kapasitesi sıfırdan küçük olamaz!");
        }
        
        arac.setPlaka(arac.getPlaka().trim().toUpperCase());
        return aracDAO.save(arac);
    }

    public void aracGuncelle(ToplamaAraci arac) throws Exception {
        if (arac.getPlaka() == null || arac.getPlaka().trim().isEmpty()) {
            throw new IllegalArgumentException("Araç plakası boş bırakılamaz!");
        }
        if (arac.getKapasiteKg() < 0) {
            throw new IllegalArgumentException("Araç kapasitesi sıfırdan küçük olamaz!");
        }

        arac.setPlaka(arac.getPlaka().trim().toUpperCase());
        aracDAO.update(arac);
    }

    public void aracSil(int aracId) throws Exception {
        if (aracId <= 0) {
            throw new IllegalArgumentException("Geçersiz araç ID!");
        }
        aracDAO.delete(aracId);
    }
}
