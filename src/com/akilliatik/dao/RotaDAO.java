package com.akilliatik.dao;

import com.akilliatik.config.DBConnection;
import com.akilliatik.model.Rota;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class RotaDAO {

    /**
     * Rota nesnesini veritabanına kaydeder ve veritabanı tarafından üretilen rota_id değerini döndürür.
     */
    public int save(Rota rota) throws Exception {
        Connection conn = DBConnection.getInstance().getConnection();
        String sql = "INSERT INTO rota (rota_aciklamasi, tarih, ekip_id) VALUES (?, ?, ?)";
        
        try (PreparedStatement ps = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, rota.getRotaAciklamasi());
            ps.setDate(2, rota.getTarih());
            ps.setInt(3, rota.getEkipId());
            
            ps.executeUpdate();
            
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    rota.setRotaId(id);
                    System.out.println("Rota veritabanına başarıyla kaydedildi! Rota ID: " + id);
                    return id;
                }
            }
        }
        return -1;
    }

    public java.util.List<Rota> getAll() throws Exception {
        java.util.List<Rota> rotalar = new java.util.ArrayList<>();
        Connection conn = DBConnection.getInstance().getConnection();
        String sql = "SELECT * FROM rota";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Rota r = new Rota(
                    rs.getInt("rota_id"),
                    rs.getString("rota_aciklamasi"),
                    rs.getDate("tarih"),
                    rs.getInt("ekip_id")
                );
                rotalar.add(r);
            }
        }
        return rotalar;
    }
}
