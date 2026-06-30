package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MainMenu extends JFrame {

    private JLabel lblJudul;
    private JLabel lblSelamat;
    private JButton btnAlatTulis;
    private JButton btnLaporan;
    private JButton btnLogout;

    public MainMenu() {
        initComponents();
    }

    private void initComponents() {
        // ── Setting JFrame ──────────────────────
        setTitle("Menu Utama — Toko ATK");
        setSize(450, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLayout(null);

        // ── Background panel ────────────────────
        getContentPane().setBackground(new Color(245, 245, 245));

        // ── lblJudul ────────────────────────────
        lblJudul = new JLabel("TOKO ALAT TULIS KANTOR");
        lblJudul.setFont(new Font("Arial", Font.BOLD, 18));
        lblJudul.setForeground(new Color(0, 51, 102));
        lblJudul.setHorizontalAlignment(SwingConstants.CENTER);
        lblJudul.setBounds(50, 30, 350, 35);
        add(lblJudul);

        // ── lblSelamat ──────────────────────────
        lblSelamat = new JLabel("Selamat datang, Admin!");
        lblSelamat.setFont(new Font("Arial", Font.PLAIN, 13));
        lblSelamat.setForeground(new Color(100, 100, 100));
        lblSelamat.setHorizontalAlignment(SwingConstants.CENTER);
        lblSelamat.setBounds(50, 70, 350, 25);
        add(lblSelamat);

        // ── Garis pemisah ───────────────────────
        JSeparator sep = new JSeparator();
        sep.setBounds(30, 110, 390, 2);
        add(sep);

        // ── btnAlatTulis ────────────────────────
        btnAlatTulis = new JButton("Manajemen Alat Tulis");
        btnAlatTulis.setFont(new Font("Arial", Font.BOLD, 14));
        btnAlatTulis.setBackground(new Color(39, 174, 96));
        btnAlatTulis.setForeground(Color.WHITE);
        btnAlatTulis.setBounds(100, 140, 250, 50);
        btnAlatTulis.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnAlatTulis.setFocusPainted(false);
        add(btnAlatTulis);

        // ── btnLaporan ──────────────────────────
        btnLaporan = new JButton("Laporan Stok");
        btnLaporan.setFont(new Font("Arial", Font.BOLD, 14));
        btnLaporan.setBackground(new Color(41, 128, 185));
        btnLaporan.setForeground(Color.WHITE);
        btnLaporan.setBounds(100, 210, 250, 50);
        btnLaporan.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLaporan.setFocusPainted(false);
        add(btnLaporan);

        // ── btnLogout ───────────────────────────
        btnLogout = new JButton("Logout");
        btnLogout.setFont(new Font("Arial", Font.BOLD, 14));
        btnLogout.setBackground(new Color(192, 57, 43));
        btnLogout.setForeground(Color.WHITE);
        btnLogout.setBounds(100, 280, 250, 50);
        btnLogout.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLogout.setFocusPainted(false);
        add(btnLogout);

        // ── Action btnAlatTulis ──────────────────
        btnAlatTulis.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new AlatTulisForm().setVisible(true);
            }
        });

        // ── Action btnLaporan ────────────────────
        btnLaporan.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new AlatTulisForm().setVisible(true);
            }
        });

        // ── Action btnLogout ─────────────────────
        btnLogout.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int opt = JOptionPane.showConfirmDialog(
                    null,
                    "Yakin ingin logout?",
                    "Konfirmasi Logout",
                    JOptionPane.YES_NO_OPTION
                );
                if (opt == JOptionPane.YES_OPTION) {
                    new LoginForm().setVisible(true);
                    dispose();
                }
            }
        });
    }
}