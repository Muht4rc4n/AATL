package com.akilliatik.model;

public class Bolge {
    private int bolgeId;
    private String bolgeAdi;
    private String ilce;
    private String sehir;

    public Bolge() {
    }

    public Bolge(int bolgeId, String bolgeAdi, String ilce, String sehir) {
        this.bolgeId = bolgeId;
        this.bolgeAdi = bolgeAdi;
        this.ilce = ilce;
        this.sehir = sehir;
    }

    public int getBolgeId() {
        return bolgeId;
    }

    public void setBolgeId(int bolgeId) {
        this.bolgeId = bolgeId;
    }

    public String getBolgeAdi() {
        return bolgeAdi;
    }

    public void setBolgeAdi(String bolgeAdi) {
        this.bolgeAdi = bolgeAdi;
    }

    public String getIlce() {
        return ilce;
    }

    public void setIlce(String ilce) {
        this.ilce = ilce;
    }

    public String getSehir() {
        return sehir;
    }

    public void setSehir(String sehir) {
        this.sehir = sehir;
    }

    @Override
    public String toString() {
        return bolgeAdi + " (" + ilce + ")";
    }
}
