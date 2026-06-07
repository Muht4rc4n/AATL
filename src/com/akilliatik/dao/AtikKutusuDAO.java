package com.akilliatik.dao;

import com.akilliatik.config.DBConnection;
import com.akilliatik.AtikKutusu;

import com.akilliatik.model.Bolge;
import com.akilliatik.model.AtikTuru;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class AtikKutusuDAO {

    public int save(AtikKutusu kutu) throws Exception {
        Connection conn = DBConnection.getInstance().getConnection();
        String sql = "INSERT INTO atik_kutusu (kapasite_kg, doluluk_yuzdesi, konum, durum, bolge_id, tur_id) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
            ps.setDouble(1, kutu.getKapasiteKg());
            ps.setInt(2, kutu.getDolulukYuzdesi());
            ps.setString(3, kutu.getKonum());
            ps.setBoolean(4, kutu.isDurum());
            ps.setInt(5, kutu.getBolgeId());
            ps.setInt(6, kutu.getTurId());
            ps.executeUpdate();
            
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    kutu.setKutuId(id);
                    System.out.println("Atık kutusu kaydedildi! ID: " + id);
                    return id;
                }
            }
        }
        return -1;
    }

    public List<AtikKutusu> getAll() throws Exception {
        List<AtikKutusu> kutular = new ArrayList<>();
        Connection conn = DBConnection.getInstance().getConnection();
        String sql = "SELECT * FROM atik_kutusu";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                AtikKutusu kutu = new AtikKutusu(
                        rs.getInt("kutu_id"),
                        rs.getDouble("kapasite_kg"),
                        rs.getInt("doluluk_yuzdesi"),
                        rs.getString("konum"),
                        rs.getBoolean("durum"),
                        rs.getInt("bolge_id"),
                        rs.getInt("tur_id")
                );
                kutular.add(kutu);
            }
        }
        return kutular;
    }

    public AtikKutusu getById(int kutuId) throws Exception {
        Connection conn = DBConnection.getInstance().getConnection();
        String sql = "SELECT * FROM atik_kutusu WHERE kutu_id = ?";
        AtikKutusu kutu = null;
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, kutuId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    kutu = new AtikKutusu(
                            rs.getInt("kutu_id"),
                            rs.getDouble("kapasite_kg"),
                            rs.getInt("doluluk_yuzdesi"),
                            rs.getString("konum"),
                            rs.getBoolean("durum"),
                            rs.getInt("bolge_id"),
                            rs.getInt("tur_id")
                    );
                }
            }
        }
        return kutu;
    }

    public void update(AtikKutusu kutu) throws Exception {
        Connection conn = DBConnection.getInstance().getConnection();
        String sql = "UPDATE atik_kutusu SET kapasite_kg = ?, doluluk_yuzdesi = ?, konum = ?, durum = ?, bolge_id = ?, tur_id = ? WHERE kutu_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, kutu.getKapasiteKg());
            ps.setInt(2, kutu.getDolulukYuzdesi());
            ps.setString(3, kutu.getKonum());
            ps.setBoolean(4, kutu.isDurum());
            ps.setInt(5, kutu.getBolgeId());
            ps.setInt(6, kutu.getTurId());
            ps.setInt(7, kutu.getKutuId());
            ps.executeUpdate();
            System.out.println("Atık kutusu güncellendi!");
        }
    }

    public void delete(int kutuId) throws Exception {
        Connection conn = DBConnection.getInstance().getConnection();
        String sql = "DELETE FROM atik_kutusu WHERE kutu_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, kutuId);
            ps.executeUpdate();
            System.out.println("Atık kutusu silindi!");
        }
    }

    public List<AtikKutusu> getDolulukUstunde(int oran) throws Exception {
        List<AtikKutusu> kutular = new ArrayList<>();
        Connection conn = DBConnection.getInstance().getConnection();
        String sql = "SELECT * FROM atik_kutusu WHERE doluluk_yuzdesi >= ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, oran);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    AtikKutusu kutu = new AtikKutusu(
                            rs.getInt("kutu_id"),
                            rs.getDouble("kapasite_kg"),
                            rs.getInt("doluluk_yuzdesi"),
                            rs.getString("konum"),
                            rs.getBoolean("durum"),
                            rs.getInt("bolge_id"),
                            rs.getInt("tur_id")
                    );
                    kutular.add(kutu);
                }
            }
        }
        return kutular;
    }

    public List<Bolge> getAllBolgeler() throws Exception {
        List<Bolge> bolgeler = new ArrayList<>();
        Connection conn = DBConnection.getInstance().getConnection();
        String sql = "SELECT * FROM bolge ORDER BY bolge_id";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Bolge b = new Bolge(
                        rs.getInt("bolge_id"),
                        rs.getString("bolge_adi"),
                        rs.getString("ilce"),
                        rs.getString("sehir")
                );
                bolgeler.add(b);
            }
        }
        return bolgeler;
    }

    public List<AtikTuru> getAllAtikTurleri() throws Exception {
        List<AtikTuru> turler = new ArrayList<>();
        Connection conn = DBConnection.getInstance().getConnection();
        String sql = "SELECT * FROM atik_turu ORDER BY tur_id";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                AtikTuru t = new AtikTuru(
                        rs.getInt("tur_id"),
                        rs.getString("tur_adi"),
                        rs.getString("renk_kodu")
                );
                turler.add(t);
            }
        }
        return turler;
    }
}