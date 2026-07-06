import javax.swing.*;
import java.awt.*;

public class Tema {

    public static Color koyuArkaPlan = new Color(25, 35, 55);
    public static Color menuArkaPlan = new Color(30, 42, 65);
    public static Color icerikArkaPlan = new Color(245, 247, 250);
    public static Color sari = new Color(255, 193, 7);
    public static Color beyaz = Color.WHITE;
    public static Color koyuYazi = new Color(30, 45, 70);
    public static Color griYazi = new Color(80, 80, 80);

    public static void baslikStil(JLabel label) {
        label.setFont(new Font("Segoe UI", Font.BOLD, 28));
        label.setForeground(Color.WHITE);
    }

    public static void panelStil(JPanel panel) {
        panel.setBackground(koyuArkaPlan);
    }

    public static void icerikStil(JPanel panel) {
        panel.setBackground(icerikArkaPlan);
    }

    public static void butonStil(JButton button) {
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBackground(sari);
        button.setForeground(koyuArkaPlan);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    public static void menuButonStil(JButton button) {
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBackground(new Color(40, 55, 80));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    public static void aktifMenuButonStil(JButton button) {
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBackground(sari);
        button.setForeground(koyuArkaPlan);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    public static void tabloStil(JTable table) {
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setRowHeight(28);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        table.getTableHeader().setBackground(koyuArkaPlan);
        table.getTableHeader().setForeground(Color.WHITE);
    }

    public static void listeStil(JTextArea area) {
        area.setFont(new Font("Consolas", Font.PLAIN, 14));
        area.setForeground(koyuYazi);
        area.setBackground(Color.WHITE);
    }

    public static void inputStil(JTextField field, String baslik) {
        field.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        field.setBorder(BorderFactory.createTitledBorder(baslik));
    }

    public static void sifreInputStil(JPasswordField field, String baslik) {
        field.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        field.setBorder(BorderFactory.createTitledBorder(baslik));
    }
}