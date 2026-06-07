package com.akilliatik;

public class AtikKutusu {

    private int kutuId;
    private double kapasiteKg;
    private int dolulukYuzdesi;
    private String konum;
    private boolean durum;
    private int bolgeId;
    private int turId;

    public AtikKutusu() {
    }

    public AtikKutusu(int kutuId, double kapasiteKg, int dolulukYuzdesi, String konum, boolean durum, int bolgeId, int turId) {
        this.kutuId = kutuId;
        this.kapasiteKg = kapasiteKg;
        this.dolulukYuzdesi = dolulukYuzdesi;
        this.konum = konum;
        this.durum = durum;
        this.bolgeId = bolgeId;
        this.turId = turId;
    }

    public int getKutuId() {
        return kutuId;
    }

    public void setKutuId(int kutuId) {
        this.kutuId = kutuId;
    }

    public double getKapasiteKg() {
        return kapasiteKg;
    }

    public void setKapasiteKg(double kapasiteKg) {
        this.kapasiteKg = kapasiteKg;
    }

    public int getDolulukYuzdesi() {
        return dolulukYuzdesi;
    }

    public void setDolulukYuzdesi(int dolulukYuzdesi) {
        this.dolulukYuzdesi = dolulukYuzdesi;
    }

    public String getKonum() {
        return konum;
    }

    public void setKonum(String konum) {
        this.konum = konum;
    }

    public boolean isDurum() {
        return durum;
    }

    public void setDurum(boolean durum) {
        this.durum = durum;
    }

    public int getBolgeId() {
        return bolgeId;
    }

    public void setBolgeId(int bolgeId) {
        this.bolgeId = bolgeId;
    }

    public int getTurId() {
        return turId;
    }

    public void setTurId(int turId) {
        this.turId = turId;
    }
}