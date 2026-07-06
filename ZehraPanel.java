import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class ZehraPanel {

    static String DB_NAME = "klinik_otomasyon";
    static String SERVER_URL = "jdbc:mysql://localhost:3306/";
    static String DB_URL = "jdbc:mysql://localhost:3306/" + DB_NAME;
    static String USER = "root";
    static String PASSWORD = "Yusuf04akan";

    JFrame frame;

    public ZehraPanel() {
        frame = new JFrame("Klinik Otomasyon Sistemi");
        frame.setSize(1100, 700);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        try {
            veritabaniHazirla();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, "Veritabanı hazırlanamadı: " + e.getMessage());
        }

        loginPanel();
        frame.setVisible(true);
    }

    public static Connection sunucuyaBaglan() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(SERVER_URL, USER, PASSWORD);
    }

    public static Connection baglan() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(DB_URL, USER, PASSWORD);
    }

    public void veritabaniHazirla() throws Exception {
        Connection serverConn = sunucuyaBaglan();
        Statement st = serverConn.createStatement();

        st.executeUpdate("CREATE DATABASE IF NOT EXISTS " + DB_NAME + " CHARACTER SET utf8mb4 COLLATE utf8mb4_turkish_ci");

        serverConn.close();

        Connection conn = baglan();
        Statement tablo = conn.createStatement();

        tablo.executeUpdate(
                "CREATE TABLE IF NOT EXISTS kullanicilar (" +
                        "id INT AUTO_INCREMENT PRIMARY KEY, " +
                        "kullanici_adi VARCHAR(50) UNIQUE NOT NULL, " +
                        "sifre VARCHAR(100) NOT NULL" +
                        ")"
        );

        tablo.executeUpdate(
                "CREATE TABLE IF NOT EXISTS musteriler (" +
                        "id INT AUTO_INCREMENT PRIMARY KEY, " +
                        "ad VARCHAR(50), " +
                        "soyad VARCHAR(50), " +
                        "telefon VARCHAR(30), " +
                        "eposta VARCHAR(100), " +
                        "notlar TEXT" +
                        ")"
        );

        tablo.executeUpdate(
                "CREATE TABLE IF NOT EXISTS randevular (" +
                        "id INT AUTO_INCREMENT PRIMARY KEY, " +
                        "musteri_adi VARCHAR(100), " +
                        "telefon VARCHAR(30), " +
                        "tarih DATE, " +
                        "saat VARCHAR(20), " +
                        "durum VARCHAR(50), " +
                        "notlar TEXT" +
                        ")"
        );

        tablo.executeUpdate(
                "CREATE TABLE IF NOT EXISTS receteler (" +
                        "id INT AUTO_INCREMENT PRIMARY KEY, " +
                        "musteri_adi VARCHAR(100), " +
                        "ilac_adi VARCHAR(100), " +
                        "kullanim_sekli VARCHAR(150), " +
                        "tarih DATE, " +
                        "aciklama TEXT" +
                        ")"
        );

        tablo.executeUpdate(
                "INSERT IGNORE INTO kullanicilar(kullanici_adi, sifre) VALUES ('zehra', '1234')"
        );

        conn.close();
    }
public void loginPanel() {
    JPanel anaPanel = new JPanel();
    anaPanel.setLayout(null);
    anaPanel.setBackground(new Color(15, 23, 42));

    int pencereGenislik = frame.getWidth();
if (pencereGenislik <= 0) {
    pencereGenislik = 1100;
}

    JPanel kart = new JPanel();
    kart.setLayout(null);
    kart.setBackground(new Color(255, 255, 255));
int kartGenislik = 400;
int kartYukseklik = 500;
int kartX = (frame.getWidth() - kartGenislik) / 2;
int kartY = 85;

kart.setBounds(kartX, kartY, kartGenislik, kartYukseklik);
    kart.setBorder(BorderFactory.createLineBorder(new Color(226, 232, 240), 1));

    JLabel logo = new JLabel("Z", SwingConstants.CENTER);
    logo.setOpaque(true);
    logo.setBackground(new Color(37, 99, 235));
    logo.setForeground(Color.WHITE);
    logo.setFont(new Font("Segoe UI", Font.BOLD, 34));
    logo.setBounds(165, 30, 70, 70);



    JLabel altBaslik = new JLabel("Klinik Otomasyon Sistemi", SwingConstants.CENTER);
    altBaslik.setFont(new Font("Segoe UI", Font.PLAIN, 15));
    altBaslik.setForeground(new Color(100, 116, 139));
    altBaslik.setBounds(50, 155, 300, 25);

    JLabel kullaniciLabel = new JLabel("Kullanıcı Adı");
    kullaniciLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
    kullaniciLabel.setForeground(new Color(51, 65, 85));
    kullaniciLabel.setBounds(50, 205, 300, 25);

    JTextField kullaniciAdi = new JTextField();
    kullaniciAdi.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    kullaniciAdi.setBounds(50, 230, 300, 42);
    kullaniciAdi.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(203, 213, 225), 1),
            BorderFactory.createEmptyBorder(5, 12, 5, 12)
    ));

    JLabel sifreLabel = new JLabel("Şifre");
    sifreLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
    sifreLabel.setForeground(new Color(51, 65, 85));
    sifreLabel.setBounds(50, 285, 300, 25);

    JPasswordField sifre = new JPasswordField();
    sifre.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    sifre.setBounds(50, 310, 300, 42);
    sifre.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(203, 213, 225), 1),
            BorderFactory.createEmptyBorder(5, 12, 5, 12)
    ));

    JButton girisBtn = new JButton("Giriş Yap");
    girisBtn.setFont(new Font("Segoe UI", Font.BOLD, 15));
    girisBtn.setBackground(new Color(37, 99, 235));
    girisBtn.setForeground(Color.WHITE);
    girisBtn.setFocusPainted(false);
    girisBtn.setBorderPainted(false);
    girisBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    girisBtn.setBounds(50, 380, 300, 45);

    JButton kayitBtn = new JButton("Yeni Hesap Oluştur");
    kayitBtn.setFont(new Font("Segoe UI", Font.BOLD, 13));
    kayitBtn.setBackground(Color.WHITE);
    kayitBtn.setForeground(new Color(37, 99, 235));
    kayitBtn.setFocusPainted(false);
    kayitBtn.setBorderPainted(false);
    kayitBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    kayitBtn.setBounds(50, 435, 300, 35);




    girisBtn.addActionListener(e -> {
        try {
            Connection conn = baglan();

            String sql = "SELECT * FROM kullanicilar WHERE kullanici_adi = ? AND sifre = ?";
            PreparedStatement pst = conn.prepareStatement(sql);

            pst.setString(1, kullaniciAdi.getText());
            pst.setString(2, new String(sifre.getPassword()));

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(frame, "Giriş başarılı.");
                gostergePaneli();
            } else {
                JOptionPane.showMessageDialog(frame, "Kullanıcı adı veya şifre hatalı!");
            }

            conn.close();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame, "Giriş hatası: " + ex.getMessage());
        }
    });

    kayitBtn.addActionListener(e -> kayitPanel());

    kart.add(logo);
    kart.add(altBaslik);
    kart.add(kullaniciLabel);
    kart.add(kullaniciAdi);
    kart.add(sifreLabel);
    kart.add(sifre);
    kart.add(girisBtn);
    kart.add(kayitBtn);

    anaPanel.add(kart);

    frame.setContentPane(anaPanel);
    frame.revalidate();
    frame.repaint();
}
public void kayitPanel() {
    JPanel anaPanel = new JPanel(new GridBagLayout());
    anaPanel.setBackground(new Color(15, 23, 42));

    JPanel kart = new JPanel();
    kart.setLayout(null);
    kart.setBackground(Color.WHITE);
    kart.setPreferredSize(new Dimension(390, 550));
    kart.setBorder(BorderFactory.createLineBorder(new Color(226, 232, 240), 1));

    JLabel logo = new JLabel("+", SwingConstants.CENTER);
    logo.setOpaque(true);
    logo.setBackground(new Color(37, 99, 235));
    logo.setForeground(Color.WHITE);
    logo.setFont(new Font("Segoe UI", Font.BOLD, 36));
    logo.setBounds(160, 30, 70, 70);

    JLabel baslik = new JLabel("Hesap Oluştur", SwingConstants.CENTER);
    baslik.setFont(new Font("Segoe UI", Font.BOLD, 28));
    baslik.setForeground(new Color(15, 23, 42));
    baslik.setBounds(45, 115, 300, 38);

    JLabel altBaslik = new JLabel("Yeni kullanıcı bilgilerini girin", SwingConstants.CENTER);
    altBaslik.setFont(new Font("Segoe UI", Font.PLAIN, 15));
    altBaslik.setForeground(new Color(100, 116, 139));
    altBaslik.setBounds(45, 153, 300, 25);

    JLabel kullaniciLabel = new JLabel("Yeni Kullanıcı Adı");
    kullaniciLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
    kullaniciLabel.setForeground(new Color(51, 65, 85));
    kullaniciLabel.setBounds(45, 200, 300, 22);

    JTextField kullaniciAdi = new JTextField();
    kullaniciAdi.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    kullaniciAdi.setBounds(45, 225, 300, 44);
    kullaniciAdi.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(203, 213, 225), 1),
            BorderFactory.createEmptyBorder(5, 12, 5, 12)
    ));

    JLabel sifreLabel = new JLabel("Yeni Şifre");
    sifreLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
    sifreLabel.setForeground(new Color(51, 65, 85));
    sifreLabel.setBounds(45, 285, 300, 22);

    JPasswordField sifre = new JPasswordField();
    sifre.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    sifre.setBounds(45, 310, 300, 44);
    sifre.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(203, 213, 225), 1),
            BorderFactory.createEmptyBorder(5, 12, 5, 12)
    ));

    JLabel referansLabel = new JLabel("Referans Kodu");
    referansLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
    referansLabel.setForeground(new Color(51, 65, 85));
    referansLabel.setBounds(45, 370, 300, 22);

    JTextField referans = new JTextField();
    referans.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    referans.setBounds(45, 395, 300, 44);
    referans.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(203, 213, 225), 1),
            BorderFactory.createEmptyBorder(5, 12, 5, 12)
    ));

    JButton kayitOlBtn = new JButton("Kaydı Tamamla");
    kayitOlBtn.setFont(new Font("Segoe UI", Font.BOLD, 15));
    kayitOlBtn.setBackground(new Color(37, 99, 235));
    kayitOlBtn.setForeground(Color.WHITE);
    kayitOlBtn.setFocusPainted(false);
    kayitOlBtn.setBorderPainted(false);
    kayitOlBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    kayitOlBtn.setBounds(45, 465, 300, 45);

    JButton geriBtn = new JButton("Giriş ekranına dön");
    geriBtn.setFont(new Font("Segoe UI", Font.BOLD, 13));
    geriBtn.setBackground(Color.WHITE);
    geriBtn.setForeground(new Color(37, 99, 235));
    geriBtn.setFocusPainted(false);
    geriBtn.setBorderPainted(false);
    geriBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    geriBtn.setBounds(45, 515, 300, 25);

    kayitOlBtn.addActionListener(e -> {
        String kullanici = kullaniciAdi.getText().trim();
        String parola = new String(sifre.getPassword()).trim();
        String referansKodu = referans.getText().trim();

        String dogruReferans = "Zehra2026"; // Referans kodunu burada belirle

        if (kullanici.isEmpty() || parola.isEmpty() || referansKodu.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Lütfen tüm alanları doldur.");
            return;
        }

        if (parola.length() < 4) {
            JOptionPane.showMessageDialog(frame, "Şifre en az 4 karakter olmalı.");
            return;
        }

        if (!referansKodu.equals(dogruReferans)) {
            JOptionPane.showMessageDialog(frame, "Referans kodu hatalı!");
            return;
        }

        try {
            Connection conn = baglan();

            String sql = "INSERT INTO kullanicilar(kullanici_adi, sifre) VALUES (?, ?)";
            PreparedStatement pst = conn.prepareStatement(sql);

            pst.setString(1, kullanici);
            pst.setString(2, parola);

            pst.executeUpdate();
            conn.close();

            JOptionPane.showMessageDialog(frame, "Kayıt başarılı. Şimdi giriş yapabilirsin.");
            loginPanel();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame, "Kayıt hatası: Kullanıcı adı daha önce alınmış olabilir.");
        }
    });

    referans.addActionListener(e -> kayitOlBtn.doClick());
    geriBtn.addActionListener(e -> loginPanel());

    kart.add(logo);
    kart.add(baslik);
    kart.add(altBaslik);
    kart.add(kullaniciLabel);
    kart.add(kullaniciAdi);
    kart.add(sifreLabel);
    kart.add(sifre);
    kart.add(referansLabel);
    kart.add(referans);
    kart.add(kayitOlBtn);
    kart.add(geriBtn);

    anaPanel.add(kart);

    frame.setContentPane(anaPanel);
    frame.revalidate();
    frame.repaint();
}
    public JPanel sayfaHazirla(String baslikYazisi, String aktifSayfa) {
        JPanel anaPanel = new JPanel(new BorderLayout());

        JPanel solMenu = solMenuOlustur(aktifSayfa);
        JPanel icerik = new JPanel();
        icerik.setLayout(null);
        Tema.icerikStil(icerik);

        JLabel baslik = new JLabel(baslikYazisi, SwingConstants.LEFT);
        baslik.setFont(new Font("Segoe UI", Font.BOLD, 26));
        baslik.setForeground(new Color(30, 45, 70));
        baslik.setBounds(35, 25, 750, 45);

        icerik.add(baslik);

        anaPanel.add(solMenu, BorderLayout.WEST);
        anaPanel.add(icerik, BorderLayout.CENTER);

        frame.setContentPane(anaPanel);
        frame.revalidate();
        frame.repaint();

        return icerik;
    }

    public JPanel solMenuOlustur(String aktifSayfa) {
        JPanel menu = new JPanel();
        menu.setLayout(null);
        menu.setPreferredSize(new Dimension(230, 700));
        menu.setBackground(new Color(25, 35, 55));

        JLabel logo = new JLabel("<html><center>KLİNİK<br>OTOMASYON</center></html>", SwingConstants.CENTER);
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        logo.setBounds(20, 25, 190, 70);
        menu.add(logo);

        JButton dashboardBtn = menuButonu("Gösterge Paneli", aktifSayfa.equals("dashboard"));
        JButton musterilerBtn = menuButonu("Müşteriler", aktifSayfa.equals("musteriler"));
        JButton randevularBtn = menuButonu("Randevular", aktifSayfa.equals("randevular"));
        JButton recetelerBtn = menuButonu("Reçeteler", aktifSayfa.equals("receteler"));
        JButton raporlarBtn = menuButonu("Raporlar", aktifSayfa.equals("raporlar"));
        JButton ayarlarBtn = menuButonu("Ayarlar", aktifSayfa.equals("ayarlar"));
        JButton cikisBtn = menuButonu("Çıkış Yap", false);

        dashboardBtn.setBounds(20, 130, 190, 42);
        musterilerBtn.setBounds(20, 185, 190, 42);
        randevularBtn.setBounds(20, 240, 190, 42);
        recetelerBtn.setBounds(20, 295, 190, 42);
        raporlarBtn.setBounds(20, 350, 190, 42);
        ayarlarBtn.setBounds(20, 405, 190, 42);
        cikisBtn.setBounds(20, 560, 190, 42);

        dashboardBtn.addActionListener(e -> gostergePaneli());
        musterilerBtn.addActionListener(e -> musterilerPanel());
        randevularBtn.addActionListener(e -> randevularPanel());
        recetelerBtn.addActionListener(e -> recetelerPanel());
        raporlarBtn.addActionListener(e -> raporlarPanel());
        ayarlarBtn.addActionListener(e -> ayarlarPanel());
        cikisBtn.addActionListener(e -> loginPanel());

        menu.add(dashboardBtn);
        menu.add(musterilerBtn);
        menu.add(randevularBtn);
        menu.add(recetelerBtn);
        menu.add(raporlarBtn);
        menu.add(ayarlarBtn);
        menu.add(cikisBtn);

        return menu;
    }

    public JButton menuButonu(String yazi, boolean aktif) {
        JButton btn = new JButton(yazi);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        if (aktif) {
            btn.setBackground(new Color(255, 193, 7));
            btn.setForeground(new Color(25, 35, 55));
        } else {
            btn.setBackground(new Color(40, 55, 80));
            btn.setForeground(Color.WHITE);
        }

        return btn;
    }

    public void gostergePaneli() {
        JPanel panel = sayfaHazirla("Gösterge Paneli", "dashboard");

        JLabel musteriKart = kartOlustur("Toplam Müşteri", toplamKayit("musteriler") + "");
        musteriKart.setBounds(35, 100, 190, 100);

        JLabel randevuKart = kartOlustur("Toplam Randevu", toplamKayit("randevular") + "");
        randevuKart.setBounds(255, 100, 190, 100);

        JLabel receteKart = kartOlustur("Toplam Reçete", toplamKayit("receteler") + "");
        receteKart.setBounds(475, 100, 190, 100);

        JLabel bugunKart = kartOlustur("Bugünkü Randevu", bugunkuRandevuSayisi() + "");
        bugunKart.setBounds(695, 100, 190, 100);

        JLabel aciklama = new JLabel("<html>Hoş geldin. Sol menüden müşteriler, randevular, reçeteler, raporlar ve ayarlar sayfalarına geçebilirsin.</html>");
        aciklama.setFont(new Font("Segoe UI", Font.PLAIN, 17));
        aciklama.setForeground(new Color(50, 50, 50));
        aciklama.setBounds(35, 240, 750, 60);

        String[] kolonlar = {"ID", "Müşteri", "Telefon", "Tarih", "Saat", "Durum"};
        DefaultTableModel model = new DefaultTableModel(kolonlar, 0);
        JTable tablo = new JTable(model);
        JScrollPane scroll = new JScrollPane(tablo);
        scroll.setBounds(35, 330, 850, 260);

        randevulariTabloyaListele(model);

        panel.add(musteriKart);
        panel.add(randevuKart);
        panel.add(receteKart);
        panel.add(bugunKart);
        panel.add(aciklama);
        panel.add(scroll);

        frame.revalidate();
        frame.repaint();
    }

    public void musterilerPanel() {
        JPanel panel = sayfaHazirla("Müşteriler", "musteriler");

        JTextField ad = new JTextField();
        ad.setBorder(BorderFactory.createTitledBorder("Ad"));
        ad.setBounds(35, 90, 160, 45);

        JTextField soyad = new JTextField();
        soyad.setBorder(BorderFactory.createTitledBorder("Soyad"));
        soyad.setBounds(210, 90, 160, 45);

        JTextField telefon = new JTextField();
        telefon.setBorder(BorderFactory.createTitledBorder("Telefon"));
        telefon.setBounds(385, 90, 160, 45);

        JTextField eposta = new JTextField();
        eposta.setBorder(BorderFactory.createTitledBorder("E-posta"));
        eposta.setBounds(560, 90, 180, 45);

        JTextField notlar = new JTextField();
        notlar.setBorder(BorderFactory.createTitledBorder("Notlar"));
        notlar.setBounds(755, 90, 150, 45);

        JButton ekle = new JButton("Müşteri Ekle");
        Tema.butonStil(ekle);
        ekle.setBounds(35, 155, 180, 40);

        JButton sil = new JButton("Seçili Müşteriyi Sil");
        Tema.butonStil(sil);
        sil.setBounds(230, 155, 210, 40);

        JButton temizle = new JButton("Alanları Temizle");
        Tema.butonStil(temizle);
        temizle.setBounds(455, 155, 180, 40);

        String[] kolonlar = {"ID", "Ad", "Soyad", "Telefon", "E-posta", "Notlar"};
        DefaultTableModel model = new DefaultTableModel(kolonlar, 0);
        JTable tablo = new JTable(model);
        JScrollPane scroll = new JScrollPane(tablo);
        scroll.setBounds(35, 220, 870, 380);

        musterileriTabloyaListele(model);

        ekle.addActionListener(e -> {
            try {
                Connection conn = baglan();

                String sql = "INSERT INTO musteriler(ad, soyad, telefon, eposta, notlar) VALUES (?, ?, ?, ?, ?)";
                PreparedStatement pst = conn.prepareStatement(sql);

                pst.setString(1, ad.getText());
                pst.setString(2, soyad.getText());
                pst.setString(3, telefon.getText());
                pst.setString(4, eposta.getText());
                pst.setString(5, notlar.getText());

                pst.executeUpdate();
                conn.close();

                JOptionPane.showMessageDialog(frame, "Müşteri kaydedildi.");
                musterileriTabloyaListele(model);

                ad.setText("");
                soyad.setText("");
                telefon.setText("");
                eposta.setText("");
                notlar.setText("");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Müşteri ekleme hatası: " + ex.getMessage());
            }
        });

        sil.addActionListener(e -> {
            int seciliSatir = tablo.getSelectedRow();

            if (seciliSatir == -1) {
                JOptionPane.showMessageDialog(frame, "Lütfen silmek için tablodan bir müşteri seç.");
                return;
            }

            try {
                int id = Integer.parseInt(model.getValueAt(seciliSatir, 0).toString());

                Connection conn = baglan();
                String sql = "DELETE FROM musteriler WHERE id = ?";
                PreparedStatement pst = conn.prepareStatement(sql);

                pst.setInt(1, id);
                pst.executeUpdate();
                conn.close();

                JOptionPane.showMessageDialog(frame, "Seçili müşteri silindi.");
                musterileriTabloyaListele(model);

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Silme hatası: " + ex.getMessage());
            }
        });

        temizle.addActionListener(e -> {
            ad.setText("");
            soyad.setText("");
            telefon.setText("");
            eposta.setText("");
            notlar.setText("");
        });

        panel.add(ad);
        panel.add(soyad);
        panel.add(telefon);
        panel.add(eposta);
        panel.add(notlar);
        panel.add(ekle);
        panel.add(sil);
        panel.add(temizle);
        panel.add(scroll);

        frame.revalidate();
        frame.repaint();
    }

    public void randevularPanel() {
        JPanel panel = sayfaHazirla("Randevular", "randevular");

        JTextField musteriAdi = new JTextField();
        musteriAdi.setBorder(BorderFactory.createTitledBorder("Müşteri Adı"));
        musteriAdi.setBounds(35, 90, 180, 45);

        JTextField telefon = new JTextField();
        telefon.setBorder(BorderFactory.createTitledBorder("Telefon"));
        telefon.setBounds(230, 90, 160, 45);

        JTextField tarih = new JTextField();
        tarih.setBorder(BorderFactory.createTitledBorder("Tarih: 2026-06-16"));
        tarih.setBounds(405, 90, 170, 45);

        JTextField saat = new JTextField();
        saat.setBorder(BorderFactory.createTitledBorder("Saat: 14:30"));
        saat.setBounds(590, 90, 130, 45);

        JTextField durum = new JTextField();
        durum.setBorder(BorderFactory.createTitledBorder("Durum"));
        durum.setBounds(735, 90, 170, 45);

        JTextField notlar = new JTextField();
        notlar.setBorder(BorderFactory.createTitledBorder("Notlar"));
        notlar.setBounds(35, 150, 370, 45);

        JButton ekle = new JButton("Randevu Ekle");
        Tema.butonStil(ekle);
        ekle.setBounds(425, 155, 180, 40);

        JButton sil = new JButton("Seçili Randevuyu Sil");
        Tema.butonStil(sil);
        sil.setBounds(620, 155, 220, 40);

        String[] kolonlar = {"ID", "Müşteri", "Telefon", "Tarih", "Saat", "Durum", "Notlar"};
        DefaultTableModel model = new DefaultTableModel(kolonlar, 0);
        JTable tablo = new JTable(model);
        JScrollPane scroll = new JScrollPane(tablo);
        scroll.setBounds(35, 220, 870, 380);

        randevulariTabloyaListele(model);

        ekle.addActionListener(e -> {
            try {
                Connection conn = baglan();

                String sql = "INSERT INTO randevular(musteri_adi, telefon, tarih, saat, durum, notlar) VALUES (?, ?, ?, ?, ?, ?)";
                PreparedStatement pst = conn.prepareStatement(sql);

                pst.setString(1, musteriAdi.getText());
                pst.setString(2, telefon.getText());
                pst.setDate(3, Date.valueOf(tarih.getText()));
                pst.setString(4, saat.getText());
                pst.setString(5, durum.getText());
                pst.setString(6, notlar.getText());

                pst.executeUpdate();
                conn.close();

                JOptionPane.showMessageDialog(frame, "Randevu kaydedildi.");
                randevulariTabloyaListele(model);

                musteriAdi.setText("");
                telefon.setText("");
                tarih.setText("");
                saat.setText("");
                durum.setText("");
                notlar.setText("");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Tarih 2026-06-16 şeklinde olmalı.");
            }
        });

        sil.addActionListener(e -> {
            int seciliSatir = tablo.getSelectedRow();

            if (seciliSatir == -1) {
                JOptionPane.showMessageDialog(frame, "Lütfen silmek için tablodan bir randevu seç.");
                return;
            }

            try {
                int id = Integer.parseInt(model.getValueAt(seciliSatir, 0).toString());

                Connection conn = baglan();
                String sql = "DELETE FROM randevular WHERE id = ?";
                PreparedStatement pst = conn.prepareStatement(sql);

                pst.setInt(1, id);
                pst.executeUpdate();
                conn.close();

                JOptionPane.showMessageDialog(frame, "Seçili randevu silindi.");
                randevulariTabloyaListele(model);

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Silme hatası: " + ex.getMessage());
            }
        });

        panel.add(musteriAdi);
        panel.add(telefon);
        panel.add(tarih);
        panel.add(saat);
        panel.add(durum);
        panel.add(notlar);
        panel.add(ekle);
        panel.add(sil);
        panel.add(scroll);

        frame.revalidate();
        frame.repaint();
    }

    public void recetelerPanel() {
        JPanel panel = sayfaHazirla("Reçeteler", "receteler");

        JTextField musteriAdi = new JTextField();
        musteriAdi.setBorder(BorderFactory.createTitledBorder("Müşteri Adı"));
        musteriAdi.setBounds(35, 90, 180, 45);

        JTextField ilacAdi = new JTextField();
        ilacAdi.setBorder(BorderFactory.createTitledBorder("İlaç Adı"));
        ilacAdi.setBounds(230, 90, 180, 45);

        JTextField kullanim = new JTextField();
        kullanim.setBorder(BorderFactory.createTitledBorder("Kullanım Şekli"));
        kullanim.setBounds(425, 90, 210, 45);

        JTextField tarih = new JTextField();
        tarih.setBorder(BorderFactory.createTitledBorder("Tarih: 2026-06-16"));
        tarih.setBounds(650, 90, 180, 45);

        JTextField aciklama = new JTextField();
        aciklama.setBorder(BorderFactory.createTitledBorder("Açıklama"));
        aciklama.setBounds(35, 150, 370, 45);

        JButton ekle = new JButton("Reçete Ekle");
        Tema.butonStil(ekle);
        ekle.setBounds(425, 155, 180, 40);

        JButton sil = new JButton("Seçili Reçeteyi Sil");
        Tema.butonStil(sil);
        sil.setBounds(620, 155, 220, 40);

        String[] kolonlar = {"ID", "Müşteri", "İlaç", "Kullanım", "Tarih", "Açıklama"};
        DefaultTableModel model = new DefaultTableModel(kolonlar, 0);
        JTable tablo = new JTable(model);
        JScrollPane scroll = new JScrollPane(tablo);
        scroll.setBounds(35, 220, 870, 380);

        receteleriTabloyaListele(model);

        ekle.addActionListener(e -> {
            try {
                Connection conn = baglan();

                String sql = "INSERT INTO receteler(musteri_adi, ilac_adi, kullanim_sekli, tarih, aciklama) VALUES (?, ?, ?, ?, ?)";
                PreparedStatement pst = conn.prepareStatement(sql);

                pst.setString(1, musteriAdi.getText());
                pst.setString(2, ilacAdi.getText());
                pst.setString(3, kullanim.getText());
                pst.setDate(4, Date.valueOf(tarih.getText()));
                pst.setString(5, aciklama.getText());

                pst.executeUpdate();
                conn.close();

                JOptionPane.showMessageDialog(frame, "Reçete kaydedildi.");
                receteleriTabloyaListele(model);

                musteriAdi.setText("");
                ilacAdi.setText("");
                kullanim.setText("");
                tarih.setText("");
                aciklama.setText("");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Tarih 2026-06-16 şeklinde olmalı.");
            }
        });

        sil.addActionListener(e -> {
            int seciliSatir = tablo.getSelectedRow();

            if (seciliSatir == -1) {
                JOptionPane.showMessageDialog(frame, "Lütfen silmek için tablodan bir reçete seç.");
                return;
            }

            try {
                int id = Integer.parseInt(model.getValueAt(seciliSatir, 0).toString());

                Connection conn = baglan();
                String sql = "DELETE FROM receteler WHERE id = ?";
                PreparedStatement pst = conn.prepareStatement(sql);

                pst.setInt(1, id);
                pst.executeUpdate();
                conn.close();

                JOptionPane.showMessageDialog(frame, "Seçili reçete silindi.");
                receteleriTabloyaListele(model);

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Silme hatası: " + ex.getMessage());
            }
        });

        panel.add(musteriAdi);
        panel.add(ilacAdi);
        panel.add(kullanim);
        panel.add(tarih);
        panel.add(aciklama);
        panel.add(ekle);
        panel.add(sil);
        panel.add(scroll);

        frame.revalidate();
        frame.repaint();
    }

    public void raporlarPanel() {
        JPanel panel = sayfaHazirla("Raporlar", "raporlar");

        JTextArea rapor = new JTextArea();
        rapor.setEditable(false);
        rapor.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        rapor.setText(
                "SİSTEM RAPORU\n\n" +
                        "Toplam Müşteri: " + toplamKayit("musteriler") + "\n" +
                        "Toplam Randevu: " + toplamKayit("randevular") + "\n" +
                        "Toplam Reçete: " + toplamKayit("receteler") + "\n" +
                        "Bugünkü Randevu: " + bugunkuRandevuSayisi() + "\n\n" +
                        "Bu sayfadan genel sistem durumunu takip edebilirsin."
        );

        JScrollPane raporScroll = new JScrollPane(rapor);
        raporScroll.setBounds(35, 95, 400, 240);

        String[] kolonlar = {"ID", "Müşteri", "Telefon", "Tarih", "Saat", "Durum"};
        DefaultTableModel model = new DefaultTableModel(kolonlar, 0);
        JTable tablo = new JTable(model);
        JScrollPane scroll = new JScrollPane(tablo);
        scroll.setBounds(35, 370, 870, 230);

        randevulariTabloyaListele(model);

        JLabel tabloBaslik = new JLabel("Randevu Listesi");
        tabloBaslik.setFont(new Font("Segoe UI", Font.BOLD, 18));
        tabloBaslik.setForeground(new Color(30, 45, 70));
        tabloBaslik.setBounds(35, 335, 300, 30);

        panel.add(raporScroll);
        panel.add(tabloBaslik);
        panel.add(scroll);

        frame.revalidate();
        frame.repaint();
    }

    public void ayarlarPanel() {
        JPanel panel = sayfaHazirla("Ayarlar", "ayarlar");

        JLabel bilgi = new JLabel("<html><b>Sistem Ayarları</b><br><br>" +
                "Veritabanı Adı: " + DB_NAME + "<br>" +
                "Kullanıcı: " + USER + "<br>" +
                "Panel: Klinik Otomasyon Sistemi<br><br>" +
                "Adminden Kodu alınız</html>");

        bilgi.setFont(new Font("Segoe UI", Font.PLAIN, 17));
        bilgi.setForeground(new Color(50, 50, 50));
        bilgi.setBounds(35, 100, 500, 230);

        JButton yenile = new JButton("Dashboard Yenile");
        Tema.butonStil(yenile);
        yenile.setBounds(35, 360, 220, 45);

        JButton cikis = new JButton("Çıkış Yap");
        Tema.butonStil(cikis);
        cikis.setBounds(275, 360, 180, 45);

        yenile.addActionListener(e -> gostergePaneli());
        cikis.addActionListener(e -> loginPanel());

        panel.add(bilgi);
        panel.add(yenile);
        panel.add(cikis);

        frame.revalidate();
        frame.repaint();
    }

    public void musterileriTabloyaListele(DefaultTableModel model) {
        try {
            model.setRowCount(0);

            Connection conn = baglan();
            PreparedStatement pst = conn.prepareStatement("SELECT * FROM musteriler ORDER BY id DESC");
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("ad"),
                        rs.getString("soyad"),
                        rs.getString("telefon"),
                        rs.getString("eposta"),
                        rs.getString("notlar")
                });
            }

            conn.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, "Müşteriler listelenemedi: " + e.getMessage());
        }
    }

    public void randevulariTabloyaListele(DefaultTableModel model) {
        try {
            model.setRowCount(0);

            Connection conn = baglan();
            PreparedStatement pst = conn.prepareStatement("SELECT * FROM randevular ORDER BY tarih DESC, id DESC");
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("musteri_adi"),
                        rs.getString("telefon"),
                        rs.getDate("tarih"),
                        rs.getString("saat"),
                        rs.getString("durum"),
                        rs.getString("notlar")
                });
            }

            conn.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, "Randevular listelenemedi: " + e.getMessage());
        }
    }

    public void receteleriTabloyaListele(DefaultTableModel model) {
        try {
            model.setRowCount(0);

            Connection conn = baglan();
            PreparedStatement pst = conn.prepareStatement("SELECT * FROM receteler ORDER BY id DESC");
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("musteri_adi"),
                        rs.getString("ilac_adi"),
                        rs.getString("kullanim_sekli"),
                        rs.getDate("tarih"),
                        rs.getString("aciklama")
                });
            }

            conn.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, "Reçeteler listelenemedi: " + e.getMessage());
        }
    }

    public int toplamKayit(String tabloAdi) {
        try {
            Connection conn = baglan();

            String sql = "SELECT COUNT(*) FROM " + tabloAdi;
            PreparedStatement pst = conn.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                int toplam = rs.getInt(1);
                conn.close();
                return toplam;
            }

            conn.close();

        } catch (Exception e) {
            System.out.println("Sayım hatası: " + e.getMessage());
        }

        return 0;
    }

    public int bugunkuRandevuSayisi() {
        try {
            Connection conn = baglan();

            PreparedStatement pst = conn.prepareStatement("SELECT COUNT(*) FROM randevular WHERE tarih = CURDATE()");
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                int toplam = rs.getInt(1);
                conn.close();
                return toplam;
            }

            conn.close();

        } catch (Exception e) {
            System.out.println("Bugünkü randevu sayım hatası: " + e.getMessage());
        }

        return 0;
    }

    public JLabel kartOlustur(String baslik, String sayi) {
        JLabel kart = new JLabel("<html><center>" + baslik + "<br><br><span style='font-size:24px;'>" + sayi + "</span></center></html>", SwingConstants.CENTER);
        kart.setOpaque(true);
        kart.setBackground(new Color(40, 55, 80));
        kart.setForeground(Color.WHITE);
        kart.setFont(new Font("Segoe UI", Font.BOLD, 16));
        kart.setBorder(BorderFactory.createLineBorder(new Color(255, 193, 7), 2));
        return kart;
    }

    public static void main(String[] args) {
        new ZehraPanel();
    }
}