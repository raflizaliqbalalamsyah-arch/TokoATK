package view;

import dao.AlatTulisDAO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginForm extends JFrame {

    private JLabel lblJudul;
    private JLabel lblUsername;
    private JLabel lblPassword;
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;

    private AlatTulisDAO dao = new AlatTulisDAO();

    public LoginForm() {
        initComponents();
    }

    private void initComponents() {
        // ── Setting JFrame ──────────────────────
        setTitle("Login — Toko ATK");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLayout(null);

        // ── lblJudul ────────────────────────────
        lblJudul = new JLabel("TOKO ALAT TULIS KANTOR");
        lblJudul.setFont(new Font("Arial", Font.BOLD, 16));
        lblJudul.setForeground(new Color(0, 51, 102));
        lblJudul.setHorizontalAlignment(SwingConstants.CENTER);
        lblJudul.setBounds(50, 30, 300, 30);
        add(lblJudul);

        // ── lblUsername ─────────────────────────
        lblUsername = new JLabel("Username :");
        lblUsername.setFont(new Font("Arial", Font.PLAIN, 13));
        lblUsername.setBounds(60, 100, 90, 25);
        add(lblUsername);

        // ── txtUsername ─────────────────────────
        txtUsername = new JTextField();
        txtUsername.setFont(new Font("Arial", Font.PLAIN, 13));
        txtUsername.setBounds(155, 100, 170, 25);
        add(txtUsername);

        // ── lblPassword ─────────────────────────
        lblPassword = new JLabel("Password :");
        lblPassword.setFont(new Font("Arial", Font.PLAIN, 13));
        lblPassword.setBounds(60, 145, 90, 25);
        add(lblPassword);

        // ── txtPassword ─────────────────────────
        txtPassword = new JPasswordField();
        txtPassword.setFont(new Font("Arial", Font.PLAIN, 13));
        txtPassword.setBounds(155, 145, 170, 25);
        add(txtPassword);

        // ── btnLogin ────────────────────────────
        btnLogin = new JButton("LOGIN");
        btnLogin.setFont(new Font("Arial", Font.BOLD, 13));
        btnLogin.setBackground(new Color(39, 174, 96));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setBounds(140, 200, 120, 35);
        btnLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        add(btnLogin);

        // ── Action btnLogin ──────────────────────
        btnLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                btnLoginClick();
            }
        });

        // ── Enter di txtPassword juga trigger login
        txtPassword.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    btnLoginClick();
                }
            }
        });
    }

    private void btnLoginClick() {
        String user = txtUsername.getText().trim();
        String pass = new String(txtPassword.getPassword()).trim();

        // Validasi tidak boleh kosong
        if (user.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Username dan Password tidak boleh kosong!",
                "Peringatan",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Cek login ke database
        if (dao.checkLogin(user, pass)) {
            JOptionPane.showMessageDialog(this,
                "Login berhasil! Selamat datang, " + user + "!",
                "Sukses",
                JOptionPane.INFORMATION_MESSAGE);
            new MainMenu().setVisible(true);
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this,
                "Username atau Password salah!",
                "Login Gagal",
                JOptionPane.ERROR_MESSAGE);
            txtPassword.setText("");
            txtUsername.requestFocus();
        }
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new LoginForm().setVisible(true);
            }
        });
    }
}
