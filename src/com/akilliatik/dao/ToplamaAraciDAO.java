package com.akilliatik.dao;

import com.akilliatik.config.DBConnection;
import com.akilliatik.ToplamaAraci;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

public class ToplamaAraciDAO {

    public int save(ToplamaAraci arac) throws Exception {
        Connection conn = DBConnection.getInstance().getConnection();
        String sql = "INSERT INTO toplama_araci (plaka, kapasite_kg, durum, son_bakim_tarihi) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, arac.getPlaka());
            ps.setDouble(2, arac.getKapasiteKg());
            ps.setBoolean(3, arac.isDurum());
            ps.setDate(4, arac.getSonBakimTarihi());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    arac.setAracId(id);
                    System.out.println("Toplama aracı kaydedildi! ID: " + id);
                    return id;
                }
            }
        }
        return -1;
    }

    public List<ToplamaAraci> getAll() throws Exception {
        List<ToplamaAraci> araclar = new ArrayList<>();
        Connection conn = DBConnection.getInstance().getConnection();
        String sql = "SELECT * FROM toplama_araci ORDER BY arac_id";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                ToplamaAraci arac = new ToplamaAraci(
                        rs.getInt("arac_id"),
                        rs.getString("plaka"),
                        rs.getDouble("kapasite_kg"),
                        rs.getBoolean("durum"),
                        rs.getDate("son_bakim_tarihi")
                );
                araclar.add(arac);
            }
        }
        return araclar;
    }

    public ToplamaAraci getById(int aracId) throws Exception {
        Connection conn = DBConnection.getInstance().getConnection();
        String sql = "SELECT * FROM toplama_araci WHERE arac_id = ?";
        ToplamaAraci arac = null;
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, aracId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    arac = new ToplamaAraci(
                            rs.getInt("arac_id"),
                            rs.getString("plaka"),
                            rs.getDouble("kapasite_kg"),
                            rs.getBoolean("durum"),
                            rs.getDate("son_bakim_tarihi")
                    );
                }
            }
        }
        return arac;
    }

    public void update(ToplamaAraci arac) throws Exception {
        Connection conn = DBConnection.getInstance().getConnection();
        String sql = "UPDATE toplama_araci SET plaka = ?, kapasite_kg = ?, durum = ?, son_bakim_tarihi = ? WHERE arac_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, arac.getPlaka());
            ps.setDouble(2, arac.getKapasiteKg());
            ps.setBoolean(3, arac.isDurum());
            ps.setDate(4, arac.getSonBakimTarihi());
            ps.setInt(5, arac.getAracId());
            ps.executeUpdate();
            System.out.println("Toplama aracı güncellendi!");
        }
    }

    public void delete(int aracId) throws Exception {
        Connection conn = DBConnection.getInstance().getConnection();
        String sql = "DELETE FROM toplama_araci WHERE arac_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, aracId);
            ps.executeUpdate();
            System.out.println("Toplama aracı silindi!");
        }
    }
}
