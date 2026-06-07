package com.akilliatik.view;

import com.akilliatik.AtikKutusu;
import com.akilliatik.ToplamaAraci;
import com.akilliatik.facade.SistemYoneticisiFacade;
import com.akilliatik.model.Rota;
import com.akilliatik.model.Bolge;
import com.akilliatik.model.AtikTuru;
import com.akilliatik.factory.RotaSiralamaStratejisi;
import com.akilliatik.factory.BolgeyeGoreSirala;
import com.akilliatik.factory.DolulugaGoreSirala;
import com.akilliatik.factory.KapasiteyeGoreSirala;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.List;

public class AnaEkran extends JFrame {

    private JTable kutuTablosu;
    private JTable rotaTablosu;
    private DefaultTableModel kutuTableModel;
    private DefaultTableModel rotaTableModel;

    // Envanter Tabloları
    private JTable envKutuTablosu;
    private JTable envAracTablosu;
    private DefaultTableModel envKutuTableModel;
    private DefaultTableModel envAracTableModel;

    private SistemYoneticisiFacade sistemFacade;

    public AnaEkran() {
        sistemFacade = new SistemYoneticisiFacade();

        // Pencere ayarları
        setTitle("Akıllı Atık Toplama Sistemi - Premium Kontrol Paneli");
        setSize(1100, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Ana Sekmeli Yapı
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Segoe UI", Font.BOLD, 13));

        // 1. SEKME: Genel İzleme & Rotalar
        JPanel panelIzleme = olusturIzlemePaneli();
        tabbedPane.addTab(" Genel İzleme & Rotalar", panelIzleme);

        // 2. SEKME: Envanter Kayıt Kontrol Paneli
        JPanel panelEnvanter = olusturEnvanterPaneli();
        tabbedPane.addTab(" Envanter Kayıt Kontrol Paneli", panelEnvanter);

        add(tabbedPane);

        // İlk veri yüklemesi
        tablolariGuncelle();
    }

    private JPanel olusturIzlemePaneli() {
        JPanel panel = new JPanel(new BorderLayout());

        // Üst panel - Aksiyon Butonları
        JPanel ustPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        ustPanel.setBackground(new Color(245, 245, 245));
        
        JButton btnYenile = new JButton("Tabloları Yenile");
        JButton btnAlarmTara = new JButton("Sistemi Tara & Alarmları Göster");
        
        JLabel lblStrateji = new JLabel("Sıralama Stratejisi:");
        lblStrateji.setFont(new Font("Segoe UI", Font.BOLD, 12));
        
        JComboBox<String> comboStrateji = new JComboBox<>(new String[]{
            "Bölgeye Göre (Mesafe)",
            "Doluluğa Göre (Aciliyet)",
            "Kapasiteye Göre (Hacim)"
        });
        comboStrateji.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        
        JButton btnRotaOlustur = new JButton("Acil Olanlar İçin Rota Oluştur");

        // Standart Okunaklı Buton Stilleri
        Font btnFont = new Font("Segoe UI", Font.BOLD, 12);
        btnYenile.setFont(btnFont);
        btnAlarmTara.setFont(btnFont);
        btnRotaOlustur.setFont(btnFont);

        ustPanel.add(btnYenile);
        ustPanel.add(btnAlarmTara);
        ustPanel.add(lblStrateji);
        ustPanel.add(comboStrateji);
        ustPanel.add(btnRotaOlustur);
        panel.add(ustPanel, BorderLayout.NORTH);

        // Orta panel (Tablolar)
        JPanel ortaPanel = new JPanel(new GridLayout(2, 1, 10, 10));
        ortaPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // 1. Tablo: Atık Kutuları
        kutuTableModel = new DefaultTableModel(new String[]{"ID", "Konum", "Kapasite(kg)", "Doluluk(%)", "Durum", "Sinyal"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        kutuTablosu = new JTable(kutuTableModel);
        kutuTablosu.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        kutuTablosu.setRowHeight(22);

        // Atık Kutusu Sinyal Renklendirmesi (Geri Yüklendi)
        kutuTablosu.getColumnModel().getColumn(5).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                Object dolulukObj = table.getValueAt(row, 3);
                if (dolulukObj != null) {
                    try {
                        int doluluk = Integer.parseInt(dolulukObj.toString());
                        c.setFont(c.getFont().deriveFont(Font.BOLD));
                        if (doluluk >= 80) {
                            c.setForeground(Color.WHITE);
                            c.setBackground(new Color(220, 53, 69)); // Kırmızı arka plan
                        } else {
                            c.setForeground(Color.WHITE);
                            c.setBackground(new Color(40, 167, 69)); // Yeşil arka plan
                        }
                    } catch (NumberFormatException ignored) {}
                }
                if (isSelected) {
                    c.setBackground(table.getSelectionBackground());
                    c.setForeground(table.getSelectionForeground());
                }
                return c;
            }
        });



        JScrollPane kutuScroll = new JScrollPane(kutuTablosu);
        kutuScroll.setBorder(BorderFactory.createTitledBorder("Mevcut Atık Kutuları Genel Durumu"));
        ortaPanel.add(kutuScroll);

        // 2. Tablo: Rotalar
        rotaTableModel = new DefaultTableModel(new String[]{"Rota ID", "Tarih", "Açıklama (Güzergah)", "Ekip ID"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        rotaTablosu = new JTable(rotaTableModel);
        rotaTablosu.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        rotaTablosu.setRowHeight(22);
        
        JScrollPane rotaScroll = new JScrollPane(rotaTablosu);
        rotaScroll.setBorder(BorderFactory.createTitledBorder("Oluşturulan Toplama Rotaları"));
        ortaPanel.add(rotaScroll);

        panel.add(ortaPanel, BorderLayout.CENTER);

        // Aksiyon Dinleyicileri
        btnYenile.addActionListener(e -> tablolariGuncelle());

        btnAlarmTara.addActionListener(e -> {
            List<AtikKutusu> acilKutular = sistemFacade.acilKutulariGetir();
            if (acilKutular.isEmpty()) {
                JOptionPane.showMessageDialog(AnaEkran.this, "Sistem tarandı. Kritik seviyede (%80+) kutu bulunamadı.", "Sistem Durumu", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(AnaEkran.this, "ALARM: " + acilKutular.size() + " adet kutu acil olarak toplanmalı!\n(Lütfen tabloda kırmızı ile işaretlenmiş alanları inceleyiniz.)", "Doluluk Uyarısı", JOptionPane.WARNING_MESSAGE);
            }
            tablolariGuncelle();
        });

        btnRotaOlustur.addActionListener(e -> {
            int selectedIndex = comboStrateji.getSelectedIndex();
            RotaSiralamaStratejisi strateji;
            switch (selectedIndex) {
                case 1:
                    strateji = new DolulugaGoreSirala();
                    break;
                case 2:
                    strateji = new KapasiteyeGoreSirala();
                    break;
                case 0:
                default:
                    strateji = new BolgeyeGoreSirala();
                    break;
            }

            Rota yeniRota = sistemFacade.tekTuslaAcilRotaOlustur(1, strateji);
            if (yeniRota == null) {
                JOptionPane.showMessageDialog(AnaEkran.this, "Şu an rota oluşturulacak acil bir kutu bulunmamaktadır.", "Bilgi", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(AnaEkran.this, "Başarılı! Acil kutular için yeni rota oluşturuldu:\n" + yeniRota.getRotaAciklamasi(), "Rota Oluşturuldu", JOptionPane.INFORMATION_MESSAGE);
                tablolariGuncelle();
            }
        });

        return panel;
    }

    private JPanel olusturEnvanterPaneli() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Bölünmüş Ekran (Kutular Sol, Araçlar Sağ)
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        splitPane.setDividerLocation(540);
        splitPane.setResizeWeight(0.5);

        // 1. SOL TARAF: Atık Kutusu Yönetimi
        JPanel kutuPanel = new JPanel(new BorderLayout());
        kutuPanel.setBorder(BorderFactory.createTitledBorder("Atık Kutusu Yönetimi"));

        envKutuTableModel = new DefaultTableModel(new String[]{"ID", "Konum", "Kapasite(kg)", "Doluluk(%)", "Durum", "Bölge ID", "Tür ID"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        envKutuTablosu = new JTable(envKutuTableModel);
        envKutuTablosu.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        envKutuTablosu.setRowHeight(20);
        JScrollPane envKutuScroll = new JScrollPane(envKutuTablosu);
        kutuPanel.add(envKutuScroll, BorderLayout.CENTER);

        // Butonlar
        JPanel kutuButonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton btnKutuEkle = new JButton("Yeni Kutu Ekle");
        JButton btnKutuDuzenle = new JButton("Kutuyu Düzenle");
        JButton btnKutuSil = new JButton("Kutuyu Sil");
        kutuButonPanel.add(btnKutuEkle);
        kutuButonPanel.add(btnKutuDuzenle);
        kutuButonPanel.add(btnKutuSil);
        kutuPanel.add(kutuButonPanel, BorderLayout.SOUTH);

        // 2. SAĞ TARAF: Araç Yönetimi
        JPanel aracPanel = new JPanel(new BorderLayout());
        aracPanel.setBorder(BorderFactory.createTitledBorder("Toplama Aracı Yönetimi"));

        envAracTableModel = new DefaultTableModel(new String[]{"ID", "Plaka", "Kapasite(kg)", "Durum", "Son Bakım Tarihi"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        envAracTablosu = new JTable(envAracTableModel);
        envAracTablosu.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        envAracTablosu.setRowHeight(20);
        JScrollPane envAracScroll = new JScrollPane(envAracTablosu);
        aracPanel.add(envAracScroll, BorderLayout.CENTER);

        // Butonlar
        JPanel aracButonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton btnAracEkle = new JButton("Yeni Araç Ekle");
        JButton btnAracDuzenle = new JButton("Aracı Düzenle");
        JButton btnAracSil = new JButton("Aracı Sil");
        aracButonPanel.add(btnAracEkle);
        aracButonPanel.add(btnAracDuzenle);
        aracButonPanel.add(btnAracSil);
        aracPanel.add(aracButonPanel, BorderLayout.SOUTH);

        splitPane.setLeftComponent(kutuPanel);
        splitPane.setRightComponent(aracPanel);
        panel.add(splitPane, BorderLayout.CENTER);

        // AKSİYONLAR - ATIK KUTUSU
        btnKutuEkle.addActionListener(e -> acKutuFormu(null));
        btnKutuDuzenle.addActionListener(e -> {
            int selectedRow = envKutuTablosu.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Lütfen düzenlemek istediğiniz kutuyu seçin.", "Seçim Uyarısı", JOptionPane.WARNING_MESSAGE);
                return;
            }
            try {
                int id = (int) envKutuTableModel.getValueAt(selectedRow, 0);
                AtikKutusu kutu = sistemFacade.tumKutulariGetir().stream().filter(k -> k.getKutuId() == id).findFirst().orElse(null);
                if (kutu != null) {
                    acKutuFormu(kutu);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Hata: " + ex.getMessage(), "Hata", JOptionPane.ERROR_MESSAGE);
            }
        });
        btnKutuSil.addActionListener(e -> {
            int selectedRow = envKutuTablosu.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Lütfen silmek istediğiniz kutuyu seçin.", "Seçim Uyarısı", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int id = (int) envKutuTableModel.getValueAt(selectedRow, 0);
            int onay = JOptionPane.showConfirmDialog(this, id + " ID'li kutuyu silmek istediğinize emin misiniz?", "Kutu Silme Onayı", JOptionPane.YES_NO_OPTION);
            if (onay == JOptionPane.YES_OPTION) {
                try {
                    sistemFacade.atikKutusuSil(id);
                    JOptionPane.showMessageDialog(this, "Atık kutusu başarıyla silindi.", "Bilgi", JOptionPane.INFORMATION_MESSAGE);
                    tablolariGuncelle();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Kutu silinirken hata oluştu! Bu kutu diğer kayıtlarda (sensör vb.) kullanılıyor olabilir.\nHata: " + ex.getMessage(), "Hata", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // AKSİYONLAR - ARAÇ
        btnAracEkle.addActionListener(e -> acAracFormu(null));
        btnAracDuzenle.addActionListener(e -> {
            int selectedRow = envAracTablosu.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Lütfen düzenlemek istediğiniz aracı seçin.", "Seçim Uyarısı", JOptionPane.WARNING_MESSAGE);
                return;
            }
            try {
                int id = (int) envAracTableModel.getValueAt(selectedRow, 0);
                ToplamaAraci arac = sistemFacade.tumAraclariGetir().stream().filter(a -> a.getAracId() == id).findFirst().orElse(null);
                if (arac != null) {
                    acAracFormu(arac);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Hata: " + ex.getMessage(), "Hata", JOptionPane.ERROR_MESSAGE);
            }
        });
        btnAracSil.addActionListener(e -> {
            int selectedRow = envAracTablosu.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Lütfen silmek istediğiniz aracı seçin.", "Seçim Uyarısı", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int id = (int) envAracTableModel.getValueAt(selectedRow, 0);
            String plaka = envAracTableModel.getValueAt(selectedRow, 1).toString();
            int onay = JOptionPane.showConfirmDialog(this, plaka + " plakalı aracı silmek istediğinize emin misiniz?", "Araç Silme Onayı", JOptionPane.YES_NO_OPTION);
            if (onay == JOptionPane.YES_OPTION) {
                try {
                    sistemFacade.aracSil(id);
                    JOptionPane.showMessageDialog(this, "Araç başarıyla silindi.", "Bilgi", JOptionPane.INFORMATION_MESSAGE);
                    tablolariGuncelle();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Araç silinirken hata oluştu! Bu araç ekiplerde veya kayıtlarda kullanılıyor olabilir.\nHata: " + ex.getMessage(), "Hata", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        return panel;
    }

    private void acKutuFormu(AtikKutusu kutu) {
        JDialog dialog = new JDialog(this, kutu == null ? "Yeni Atık Kutusu Ekle" : "Kutuyu Düzenle (ID: " + kutu.getKutuId() + ")", true);
        dialog.setSize(400, 350);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Form Elemanları
        JTextField txtKonum = new JTextField(15);
        JTextField txtKapasite = new JTextField(15);
        JTextField txtDoluluk = new JTextField(15);
        JCheckBox chkDurum = new JCheckBox("Aktif Durumda", true);

        JComboBox<Bolge> comboBolge = new JComboBox<>();
        JComboBox<AtikTuru> comboTur = new JComboBox<>();

        // Veritabanından bölgeleri ve türleri yükle
        try {
            List<Bolge> bolgeler = sistemFacade.tumBolgeleriGetir();
            for (Bolge b : bolgeler) comboBolge.addItem(b);

            List<AtikTuru> turler = sistemFacade.tumAtikTurleriniGetir();
            for (AtikTuru t : turler) comboTur.addItem(t);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(dialog, "Bölgeler ve atık türleri yüklenemedi: " + ex.getMessage(), "Hata", JOptionPane.ERROR_MESSAGE);
        }

        // Güncelleme modunda alanları doldur
        if (kutu != null) {
            txtKonum.setText(kutu.getKonum());
            txtKapasite.setText(String.valueOf(kutu.getKapasiteKg()));
            txtDoluluk.setText(String.valueOf(kutu.getDolulukYuzdesi()));
            chkDurum.setSelected(kutu.isDurum());

            // Bölge ComboBox seçimi
            for (int i = 0; i < comboBolge.getItemCount(); i++) {
                if (comboBolge.getItemAt(i).getBolgeId() == kutu.getBolgeId()) {
                    comboBolge.setSelectedIndex(i);
                    break;
                }
            }

            // Atık Türü ComboBox seçimi
            for (int i = 0; i < comboTur.getItemCount(); i++) {
                if (comboTur.getItemAt(i).getTurId() == kutu.getTurId()) {
                    comboTur.setSelectedIndex(i);
                    break;
                }
            }
        } else {
            txtDoluluk.setText("0"); // Yeni kutuda varsayılan doluluk 0
        }

        // Formu Yerleştir
        gbc.gridx = 0; gbc.gridy = 0; dialog.add(new JLabel("Konum:"), gbc);
        gbc.gridx = 1; dialog.add(txtKonum, gbc);

        gbc.gridx = 0; gbc.gridy = 1; dialog.add(new JLabel("Kapasite (kg):"), gbc);
        gbc.gridx = 1; dialog.add(txtKapasite, gbc);

        gbc.gridx = 0; gbc.gridy = 2; dialog.add(new JLabel("Doluluk (%):"), gbc);
        gbc.gridx = 1; dialog.add(txtDoluluk, gbc);

        gbc.gridx = 0; gbc.gridy = 3; dialog.add(new JLabel("Bölge Seçimi:"), gbc);
        gbc.gridx = 1; dialog.add(comboBolge, gbc);

        gbc.gridx = 0; gbc.gridy = 4; dialog.add(new JLabel("Atık Türü Seçimi:"), gbc);
        gbc.gridx = 1; dialog.add(comboTur, gbc);

        gbc.gridx = 1; gbc.gridy = 5; dialog.add(chkDurum, gbc);

        // Kaydet Butonu
        JButton btnKaydet = new JButton(kutu == null ? "Ekle" : "Değişiklikleri Kaydet");
        btnKaydet.setBackground(new java.awt.Color(40, 167, 69));
        btnKaydet.setForeground(Color.WHITE);
        btnKaydet.setFont(new Font("Segoe UI", Font.BOLD, 12));

        gbc.gridx = 1; gbc.gridy = 6;
        gbc.anchor = GridBagConstraints.EAST;
        dialog.add(btnKaydet, gbc);

        btnKaydet.addActionListener(e -> {
            try {
                String konum = txtKonum.getText().trim();
                double kapasite = Double.parseDouble(txtKapasite.getText().trim());
                int doluluk = Integer.parseInt(txtDoluluk.getText().trim());
                boolean durum = chkDurum.isSelected();
                Bolge secilenBolge = (Bolge) comboBolge.getSelectedItem();
                AtikTuru secilenTur = (AtikTuru) comboTur.getSelectedItem();

                if (konum.isEmpty()) throw new IllegalArgumentException("Konum bilgisi boş olamaz!");
                if (secilenBolge == null) throw new IllegalArgumentException("Lütfen geçerli bir bölge seçiniz!");
                if (secilenTur == null) throw new IllegalArgumentException("Lütfen geçerli bir atık türü seçiniz!");
                if (doluluk < 0 || doluluk > 100) throw new IllegalArgumentException("Doluluk oranı 0 ile 100 arasında olmalıdır!");

                if (kutu == null) {
                    // Yeni Ekleme
                    AtikKutusu yeniKutu = new AtikKutusu(0, kapasite, doluluk, konum, durum, secilenBolge.getBolgeId(), secilenTur.getTurId());
                    sistemFacade.atikKutusuEkle(yeniKutu);
                    JOptionPane.showMessageDialog(dialog, "Yeni atık kutusu başarıyla eklendi.", "Başarılı", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    // Güncelleme
                    kutu.setKonum(konum);
                    kutu.setKapasiteKg(kapasite);
                    kutu.setDolulukYuzdesi(doluluk);
                    kutu.setDurum(durum);
                    kutu.setBolgeId(secilenBolge.getBolgeId());
                    kutu.setTurId(secilenTur.getTurId());
                    sistemFacade.atikKutusuGuncelle(kutu);
                    JOptionPane.showMessageDialog(dialog, "Atık kutusu başarıyla güncellendi.", "Başarılı", JOptionPane.INFORMATION_MESSAGE);
                }

                dialog.dispose();
                tablolariGuncelle();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Kapasite veya doluluk oranı sayısal bir değer olmalıdır!", "Hata", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "İşlem başarısız: " + ex.getMessage(), "Hata", JOptionPane.ERROR_MESSAGE);
            }
        });

        dialog.setVisible(true);
    }

    private void acAracFormu(ToplamaAraci arac) {
        JDialog dialog = new JDialog(this, arac == null ? "Yeni Toplama Aracı Ekle" : "Aracı Düzenle (ID: " + arac.getAracId() + ")", true);
        dialog.setSize(400, 300);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Form Elemanları
        JTextField txtPlaka = new JTextField(15);
        JTextField txtKapasite = new JTextField(15);
        JTextField txtTarih = new JTextField(15);
        JCheckBox chkDurum = new JCheckBox("Aktif / Çalışıyor", true);

        // Güncelleme modunda alanları doldur
        if (arac != null) {
            txtPlaka.setText(arac.getPlaka());
            txtKapasite.setText(String.valueOf(arac.getKapasiteKg()));
            chkDurum.setSelected(arac.isDurum());
            
            if (arac.getSonBakimTarihi() != null) {
                txtTarih.setText(new SimpleDateFormat("yyyy-MM-dd").format(arac.getSonBakimTarihi()));
            }
        } else {
            // Yeni eklendiğinde varsayılan son bakım tarihi bugün
            txtTarih.setText(new SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date()));
        }

        // Formu Yerleştir
        gbc.gridx = 0; gbc.gridy = 0; dialog.add(new JLabel("Plaka:"), gbc);
        gbc.gridx = 1; dialog.add(txtPlaka, gbc);

        gbc.gridx = 0; gbc.gridy = 1; dialog.add(new JLabel("Kapasite (kg):"), gbc);
        gbc.gridx = 1; dialog.add(txtKapasite, gbc);

        gbc.gridx = 0; gbc.gridy = 2; dialog.add(new JLabel("Son Bakım (YYYY-MM-DD):"), gbc);
        gbc.gridx = 1; dialog.add(txtTarih, gbc);

        gbc.gridx = 1; gbc.gridy = 3; dialog.add(chkDurum, gbc);

        // Kaydet Butonu
        JButton btnKaydet = new JButton(arac == null ? "Ekle" : "Değişiklikleri Kaydet");
        btnKaydet.setBackground(new java.awt.Color(40, 167, 69));
        btnKaydet.setForeground(Color.WHITE);
        btnKaydet.setFont(new Font("Segoe UI", Font.BOLD, 12));

        gbc.gridx = 1; gbc.gridy = 4;
        gbc.anchor = GridBagConstraints.EAST;
        dialog.add(btnKaydet, gbc);

        btnKaydet.addActionListener(e -> {
            try {
                String plaka = txtPlaka.getText().trim();
                double kapasite = Double.parseDouble(txtKapasite.getText().trim());
                String tarihStr = txtTarih.getText().trim();
                boolean durum = chkDurum.isSelected();

                if (plaka.isEmpty()) throw new IllegalArgumentException("Plaka alanı boş olamaz!");
                if (tarihStr.isEmpty()) throw new IllegalArgumentException("Son bakım tarihi belirtilmelidir!");

                Date sonBakim = Date.valueOf(tarihStr); // Parse "YYYY-MM-DD" format

                if (arac == null) {
                    // Yeni Ekleme
                    ToplamaAraci yeniArac = new ToplamaAraci(0, plaka, kapasite, durum, sonBakim);
                    sistemFacade.aracEkle(yeniArac);
                    JOptionPane.showMessageDialog(dialog, "Yeni toplama aracı başarıyla eklendi.", "Başarılı", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    // Güncelleme
                    arac.setPlaka(plaka);
                    arac.setKapasiteKg(kapasite);
                    arac.setDurum(durum);
                    arac.setSonBakimTarihi(sonBakim);
                    sistemFacade.aracGuncelle(arac);
                    JOptionPane.showMessageDialog(dialog, "Toplama aracı başarıyla güncellendi.", "Başarılı", JOptionPane.INFORMATION_MESSAGE);
                }

                dialog.dispose();
                tablolariGuncelle();

            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(dialog, "İşlem başarısız! Lütfen bilgileri kontrol ediniz.\nTarih formatı YYYY-MM-DD olmalıdır.\nHata: " + ex.getMessage(), "Hata", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "İşlem başarısız! Bu plaka veritabanında zaten kayıtlı olabilir.\nHata: " + ex.getMessage(), "Hata", JOptionPane.ERROR_MESSAGE);
            }
        });

        dialog.setVisible(true);
    }

    private void tablolariGuncelle() {
        try {
            // 1. Sekmedeki Atık Kutuları Tablosu Güncellemesi
            kutuTableModel.setRowCount(0);
            List<AtikKutusu> kutular = sistemFacade.tumKutulariGetir();
            for (AtikKutusu k : kutular) {
                String sinyal = k.getDolulukYuzdesi() >= 80 ? "ACİL TOPLANMALI" : "UYGUN";
                kutuTableModel.addRow(new Object[]{
                        k.getKutuId(), k.getKonum(), k.getKapasiteKg(), k.getDolulukYuzdesi(), k.isDurum() ? "Aktif" : "Pasif", sinyal
                });
            }

            // 1. Sekmedeki Rotalar Tablosu Güncellemesi
            rotaTableModel.setRowCount(0);
            List<Rota> rotalar = sistemFacade.tumRotalariGetir();
            for (Rota r : rotalar) {
                rotaTableModel.addRow(new Object[]{
                        r.getRotaId(), r.getTarih(), r.getRotaAciklamasi(), r.getEkipId()
                });
            }

            // 2. Sekmedeki Envanter Atık Kutusu Tablosu Güncellemesi
            envKutuTableModel.setRowCount(0);
            for (AtikKutusu k : kutular) {
                envKutuTableModel.addRow(new Object[]{
                        k.getKutuId(), k.getKonum(), k.getKapasiteKg(), k.getDolulukYuzdesi(), k.isDurum() ? "Aktif" : "Pasif", k.getBolgeId(), k.getTurId()
                });
            }

            // 2. Sekmedeki Envanter Araç Tablosu Güncellemesi
            envAracTableModel.setRowCount(0);
            List<ToplamaAraci> araclar = sistemFacade.tumAraclariGetir();
            for (ToplamaAraci a : araclar) {
                envAracTableModel.addRow(new Object[]{
                        a.getAracId(), a.getPlaka(), a.getKapasiteKg(), a.isDurum() ? "Aktif" : "Pasif", a.getSonBakimTarihi()
                });
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Veriler yüklenirken hata oluştu: " + ex.getMessage(), "Hata", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }
}
