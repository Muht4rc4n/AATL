package com.akilliatik.test;

import com.akilliatik.AtikKutusu;
import com.akilliatik.dao.AtikKutusuDAO;
import com.akilliatik.service.AtikKutusuService;
import com.akilliatik.factory.RotaFactory;
import com.akilliatik.model.Rota;
import com.akilliatik.ToplamaAraci;
import com.akilliatik.dao.ToplamaAraciDAO;
import org.junit.jupiter.api.*;

import java.util.List;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TestRunner {

    private AtikKutusuDAO dao;
    private AtikKutusuService service;

    @BeforeEach
    public void setUp() {
        dao = new AtikKutusuDAO();
        service = new AtikKutusuService();
    }

    @Test
    @Order(1)
    @DisplayName("Veritabanı CRUD İşlemleri Testi")
    public void testAtikKutusuIslemleri() throws Exception {
        // 1. Yeni Kayıt Ekleme
        AtikKutusu testKutusu = new AtikKutusu(0, 150.0, 20, "Sunum Test Konumu (A Blok)", true, 1, 1);
        int generatedId = dao.save(testKutusu);
        assertTrue(generatedId > 0, "Kutu eklendiğinde geçerli bir ID dönmelidir.");

        // 2. Okuma (GetById)
        AtikKutusu okunanKutu = dao.getById(generatedId);
        assertNotNull(okunanKutu, "Eklenen kutu veritabanından başarıyla okunabilmelidir.");
        assertEquals("Sunum Test Konumu (A Blok)", okunanKutu.getKonum(), "Konum bilgisi doğru okunmalıdır.");

        // 3. Güncelleme
        okunanKutu.setDolulukYuzdesi(95);
        dao.update(okunanKutu);
        
        AtikKutusu guncellenmisKutu = dao.getById(generatedId);
        assertEquals(95, guncellenmisKutu.getDolulukYuzdesi(), "Doluluk oranı başarıyla güncellenmelidir.");

        // 4. Silme
        dao.delete(generatedId);
        AtikKutusu silinmisKutu = dao.getById(generatedId);
        assertNull(silinmisKutu, "Kutu silindikten sonra veritabanında bulunamamalıdır.");
    }

    @Test
    @Order(2)
    @DisplayName("Doluluk Bildirim (Alarm) Sistemi Testi")
    public void testDolulukBildirimSistemi() throws Exception {
        List<AtikKutusu> acilKutular = service.alarmGerektirenKutulariGetir();
        
        assertNotNull(acilKutular, "Acil kutular listesi null dönmemelidir.");
        
        for (AtikKutusu kutu : acilKutular) {
            assertTrue(kutu.getDolulukYuzdesi() >= 80, 
                "Alarm listesine gelen kutunun doluluk oranı %80 veya üzeri olmalıdır! Hatalı ID: " + kutu.getKutuId());
        }
    }

    @Test
    @Order(3)
    @DisplayName("En İyi Rota Sıralama Doğruluğu Testi")
    public void testEnIyiRotaSiralamaDogrulugu() {

        List<AtikKutusu> testKutular = new ArrayList<>();
        testKutular.add(new AtikKutusu(1, 100.0, 90, "Z Bölgesi", true, 5, 1)); // 5. Bölge
        testKutular.add(new AtikKutusu(2, 100.0, 85, "A Bölgesi", true, 1, 1)); // 1. Bölge
        testKutular.add(new AtikKutusu(3, 100.0, 95, "M Bölgesi", true, 3, 1)); // 3. Bölge


        RotaFactory factory = new RotaFactory();
        Rota olusturulanRota = factory.createRota(testKutular, 1);

        // 3. Kutuların listenin içinde bolgeId'ye göre (1 -> 3 -> 5) sıralandığını doğrula
        assertEquals(1, testKutular.get(0).getBolgeId(), "Rotadaki 1. durak 1. Bölge olmalıdır.");
        assertEquals(3, testKutular.get(1).getBolgeId(), "Rotadaki 2. durak 3. Bölge olmalıdır.");
        assertEquals(5, testKutular.get(2).getBolgeId(), "Rotadaki 3. durak 5. Bölge olmalıdır.");
        
        // 4. Rota açıklamasının da doğru sıralamada (A Bölgesi-M Bölgesi-Z Bölgesi) birleştiğini kontrol et
        assertEquals("A Bölgesi-M Bölgesi-Z Bölgesi", olusturulanRota.getRotaAciklamasi(), "Rota açıklaması sıraya uygun oluşturulmalıdır.");
    }

    @Test
    @Order(4)
    @DisplayName("Toplama Aracı CRUD İşlemleri Testi")
    public void testToplamaAraciIslemleri() throws Exception {
        ToplamaAraciDAO aracDao = new ToplamaAraciDAO();
        java.sql.Date bugun = new java.sql.Date(System.currentTimeMillis());

        // 1. Yeni Araç Ekleme
        ToplamaAraci testAraci = new ToplamaAraci(0, "44 AB 999", 8500.0, true, bugun);
        int generatedId = aracDao.save(testAraci);
        assertTrue(generatedId > 0, "Araç eklendiğinde geçerli bir ID dönmelidir.");

        // 2. Okuma (GetById)
        ToplamaAraci okunanArac = aracDao.getById(generatedId);
        assertNotNull(okunanArac, "Eklenen araç veritabanından başarıyla okunabilmelidir.");
        assertEquals("44 AB 999", okunanArac.getPlaka(), "Plaka bilgisi doğru okunmalıdır.");

        // 3. Güncelleme
        okunanArac.setKapasiteKg(9000.0);
        aracDao.update(okunanArac);

        ToplamaAraci guncellenmisArac = aracDao.getById(generatedId);
        assertEquals(9000.0, guncellenmisArac.getKapasiteKg(), "Araç kapasitesi başarıyla güncellenmelidir.");

        // 4. Silme
        aracDao.delete(generatedId);
        ToplamaAraci silinmisArac = aracDao.getById(generatedId);
        assertNull(silinmisArac, "Araç silindikten sonra veritabanında bulunamamalıdır.");
    }
}
