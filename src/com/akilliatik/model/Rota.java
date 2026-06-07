package com.akilliatik.model;

import java.sql.Date;

public class Rota {
    
    private int rotaId;
    private String rotaAciklamasi;
    private Date tarih;
    private int ekipId;

    public Rota() {
    }

    public Rota(int rotaId, String rotaAciklamasi, Date tarih, int ekipId) {
        this.rotaId = rotaId;
        this.rotaAciklamasi = rotaAciklamasi;
        this.tarih = tarih;
        this.ekipId = ekipId;
    }

    public int getRotaId() {
        return rotaId;
    }

    public void setRotaId(int rotaId) {
        this.rotaId = rotaId;
    }

    public String getRotaAciklamasi() {
        return rotaAciklamasi;
    }

    public void setRotaAciklamasi(String rotaAciklamasi) {
        this.rotaAciklamasi = rotaAciklamasi;
    }

    public Date getTarih() {
        return tarih;
    }

    public void setTarih(Date tarih) {
        this.tarih = tarih;
    }

    public int getEkipId() {
        return ekipId;
    }

    public void setEkipId(int ekipId) {
        this.ekipId = ekipId;
    }
}
