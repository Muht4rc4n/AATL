package com.akilliatik.model;

public class AtikTuru {
    private int turId;
    private String turAdi;
    private String renkKodu;

    public AtikTuru() {
    }

    public AtikTuru(int turId, String turAdi, String renkKodu) {
        this.turId = turId;
        this.turAdi = turAdi;
        this.renkKodu = renkKodu;
    }

    public int getTurId() {
        return turId;
    }

    public void setTurId(int turId) {
        this.turId = turId;
    }

    public String getTurAdi() {
        return turAdi;
    }

    public void setTurAdi(String turAdi) {
        this.turAdi = turAdi;
    }

    public String getRenkKodu() {
        return renkKodu;
    }

    public void setRenkKodu(String renkKodu) {
        this.renkKodu = renkKodu;
    }

    @Override
    public String toString() {
        return turAdi + " (" + renkKodu + ")";
    }
}
