package com.akilliatik;

import java.sql.Date;

public class ToplamaAraci {

    private int aracId;
    private String plaka;
    private double kapasiteKg;
    private boolean durum;
    private Date sonBakimTarihi;

    public ToplamaAraci() {
    }

    public ToplamaAraci(int aracId, String plaka, double kapasiteKg, boolean durum, Date sonBakimTarihi) {
        this.aracId = aracId;
        this.plaka = plaka;
        this.kapasiteKg = kapasiteKg;
        this.durum = durum;
        this.sonBakimTarihi = sonBakimTarihi;
    }

    public int getAracId() {
        return aracId;
    }

    public void setAracId(int aracId) {
        this.aracId = aracId;
    }

    public String getPlaka() {
        return plaka;
    }

    public void setPlaka(String plaka) {
        this.plaka = plaka;
    }

    public double getKapasiteKg() {
        return kapasiteKg;
    }

    public void setKapasiteKg(double kapasiteKg) {
        this.kapasiteKg = kapasiteKg;
    }

    public boolean isDurum() {
        return durum;
    }

    public void setDurum(boolean durum) {
        this.durum = durum;
    }

    public Date getSonBakimTarihi() {
        return sonBakimTarihi;
    }

    public void setSonBakimTarihi(Date sonBakimTarihi) {
        this.sonBakimTarihi = sonBakimTarihi;
    }
}
