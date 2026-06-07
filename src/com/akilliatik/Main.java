package com.akilliatik;

import com.akilliatik.view.AnaEkran;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {
    public static void main(String[] args) {
        
        // İşletim sisteminin kendi görünüm temasını (Windows ise Windows gibi görünsün) uygulamaya çalış
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Arayüzü güvenli bir thread içinde başlat
        SwingUtilities.invokeLater(() -> {
            AnaEkran ekran = new AnaEkran();
            ekran.setVisible(true);
        });
    }
}
