package view;

import dao.AlatTulisDAO;
import model.AlatTulis;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.awt.print.*;
import java.text.MessageFormat;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class AlatTulisForm extends JFrame {

    private JLabel lblJudul;
    private JLabel lblKode, lblNama, lblKategori, lblStok, lblHarga;
    private JTextField txtKode, txtNama, txtStok, txtHarga;
    private JComboBox<String> cmbKategori;
    private JButton btnSimpan, btnUbah, btnHapus, btnBersihkan, btnCari, btnCetak;
    private JTextField txtCari;
    private JLabel lblCari;
    private JTable tblData;
    private JScrollPane scrollPane;

    private AlatTulisDAO dao = new AlatTulisDAO();
    private DefaultTableModel tableModel;

    public AlatTulisForm() {
        initComponents();
        loadData(dao.getAll());
    }

    private void initComponents() {
        setTitle("Manajemen Alat Tulis — Toko ATK");
        setSize(750, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
        setLayout(null);
        getContentPane().setBackground(new Color(245, 245, 245));

        lblJudul = new JLabel("MANAJEMEN ALAT TULIS");
        lblJudul.setFont(new Font("Arial", Font.BOLD, 16));
        lblJudul.setForeground(new Color(0, 51, 102));
        lblJudul.setHorizontalAlignment(SwingConstants.CENTER);
        lblJudul.setBounds(0, 15, 750, 30);
        add(lblJudul);

        JSeparator sep = new JSeparator();
        sep.setBounds(20, 55, 710, 2);
        add(sep);

        JPanel panelForm = new JPanel();
        panelForm.setLayout(null);
        panelForm.setBackground(Color.WHITE);
        panelForm.setBorder(BorderFactory.createTitledBorder("Data Alat Tulis"));
        panelForm.setBounds(20, 65, 340, 230);
        add(panelForm);

        lblKode = new JLabel("Kode :");
        lblKode.setFont(new Font("Arial", Font.PLAIN, 12));
        lblKode.setBounds(15, 30, 80, 25);
        panelForm.add(lblKode);

        txtKode = new JTextField();
        txtKode.setFont(new Font("Arial", Font.PLAIN, 12));
        txtKode.setBounds(100, 30, 220, 25);
        panelForm.add(txtKode);

        lblNama = new JLabel("Nama :");
        lblNama.setFont(new Font("Arial", Font.PLAIN, 12));
        lblNama.setBounds(15, 65, 80, 25);
        panelForm.add(lblNama);

        txtNama = new JTextField();
        txtNama.setFont(new Font("Arial", Font.PLAIN, 12));
        txtNama.setBounds(100, 65, 220, 25);
        panelForm.add(txtNama);

        lblKategori = new JLabel("Kategori :");
        lblKategori.setFont(new Font("Arial", Font.PLAIN, 12));
        lblKategori.setBounds(15, 100, 80, 25);
        panelForm.add(lblKategori);

        cmbKategori = new JComboBox<>(new String[]{
            "Alat Tulis", "Buku", "Kertas", "Alat Ukur", "Perlengkapan Kantor"
        });
        cmbKategori.setFont(new Font("Arial", Font.PLAIN, 12));
        cmbKategori.setBounds(100, 100, 220, 25);
        panelForm.add(cmbKategori);

        lblStok = new JLabel("Stok :");
        lblStok.setFont(new Font("Arial", Font.PLAIN, 12));
        lblStok.setBounds(15, 135, 80, 25);
        panelForm.add(lblStok);

        txtStok = new JTextField();
        txtStok.setFont(new Font("Arial", Font.PLAIN, 12));
        txtStok.setBounds(100, 135, 220, 25);
        panelForm.add(txtStok);

        lblHarga = new JLabel("Harga :");
        lblHarga.setFont(new Font("Arial", Font.PLAIN, 12));
        lblHarga.setBounds(15, 170, 80, 25);
        panelForm.add(lblHarga);

        txtHarga = new JTextField();
        txtHarga.setFont(new Font("Arial", Font.PLAIN, 12));
        txtHarga.setBounds(100, 170, 220, 25);
        panelForm.add(txtHarga);

        JPanel panelBtn = new JPanel();
        panelBtn.setLayout(new GridLayout(2, 2, 8, 8));
        panelBtn.setBackground(new Color(245, 245, 245));
        panelBtn.setBounds(20, 305, 340, 80);
        add(panelBtn);

        btnSimpan = new JButton("Simpan");
        btnSimpan.setFont(new Font("Arial", Font.BOLD, 12));
        btnSimpan.setBackground(new Color(39, 174, 96));
        btnSimpan.setForeground(Color.WHITE);
        btnSimpan.setFocusPainted(false);
        panelBtn.add(btnSimpan);

        btnUbah = new JButton("Ubah");
        btnUbah.setFont(new Font("Arial", Font.BOLD, 12));
        btnUbah.setBackground(new Color(41, 128, 185));
        btnUbah.setForeground(Color.WHITE);
        btnUbah.setFocusPainted(false);
        panelBtn.add(btnUbah);

        btnHapus = new JButton("Hapus");
        btnHapus.setFont(new Font("Arial", Font.BOLD, 12));
        btnHapus.setBackground(new Color(192, 57, 43));
        btnHapus.setForeground(Color.WHITE);
        btnHapus.setFocusPainted(false);
        panelBtn.add(btnHapus);

        btnBersihkan = new JButton("Bersihkan");
        btnBersihkan.setFont(new Font("Arial", Font.BOLD, 12));
        btnBersihkan.setBackground(new Color(127, 140, 141));
        btnBersihkan.setForeground(Color.WHITE);
        btnBersihkan.setFocusPainted(false);
        panelBtn.add(btnBersihkan);

        JPanel panelCari = new JPanel();
        panelCari.setLayout(null);
        panelCari.setBackground(new Color(245, 245, 245));
        panelCari.setBounds(370, 65, 360, 40);
        add(panelCari);

        lblCari = new JLabel("Cari :");
        lblCari.setFont(new Font("Arial", Font.PLAIN, 12));
        lblCari.setBounds(0, 8, 40, 25);
        panelCari.add(lblCari);

        txtCari = new JTextField();
        txtCari.setFont(new Font("Arial", Font.PLAIN, 12));
        txtCari.setBounds(45, 8, 210, 25);
        panelCari.add(txtCari);

        btnCari = new JButton("Cari");
        btnCari.setFont(new Font("Arial", Font.BOLD, 12));
        btnCari.setBackground(new Color(39, 174, 96));
        btnCari.setForeground(Color.WHITE);
        btnCari.setFocusPainted(false);
        btnCari.setBounds(262, 8, 90, 25);
        panelCari.add(btnCari);

        tableModel = new DefaultTableModel(
            new String[]{"Kode", "Nama", "Kategori", "Stok", "Harga"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };

        tblData = new JTable(tableModel);
        tblData.setFont(new Font("Arial", Font.PLAIN, 12));
        tblData.setRowHeight(25);
        tblData.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        tblData.getTableHeader().setBackground(new Color(0, 51, 102));
        tblData.getTableHeader().setForeground(Color.WHITE);
        tblData.setSelectionBackground(new Color(39, 174, 96));
        tblData.setSelectionForeground(Color.WHITE);

        tblData.getColumnModel().getColumn(0).setPreferredWidth(70);
        tblData.getColumnModel().getColumn(1).setPreferredWidth(150);
        tblData.getColumnModel().getColumn(2).setPreferredWidth(120);
        tblData.getColumnModel().getColumn(3).setPreferredWidth(50);
        tblData.getColumnModel().getColumn(4).setPreferredWidth(100);

        scrollPane = new JScrollPane(tblData);
        scrollPane.setBounds(370, 115, 360, 270);
        add(scrollPane);

        btnCetak = new JButton("Cetak Laporan");
        btnCetak.setFont(new Font("Arial", Font.BOLD, 12));
        btnCetak.setBackground(new Color(142, 68, 173));
        btnCetak.setForeground(Color.WHITE);
        btnCetak.setFocusPainted(false);
        btnCetak.setBounds(370, 400, 360, 35);
        add(btnCetak);

        // ── Action Listeners ──────────────────

        tblData.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = tblData.getSelectedRow();
                if (row >= 0) {
                    txtKode.setText(tableModel.getValueAt(row, 0).toString());
                    txtNama.setText(tableModel.getValueAt(row, 1).toString());
                    cmbKategori.setSelectedItem(tableModel.getValueAt(row, 2).toString());
                    txtStok.setText(tableModel.getValueAt(row, 3).toString());
                    String harga = tableModel.getValueAt(row, 4).toString();
                    harga = harga.replaceAll("[^0-9]", "");
                    txtHarga.setText(harga);
                    txtKode.setEditable(false);
                }
            }
        });

        btnSimpan.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!validasiInput()) return;
                if (dao.insert(getFormData())) {
                    JOptionPane.showMessageDialog(null, "Data berhasil disimpan!");
                    loadData(dao.getAll());
                    bersihkan();
                } else {
                    JOptionPane.showMessageDialog(null,
                        "Gagal menyimpan! Kode mungkin sudah ada.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        btnUbah.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (tblData.getSelectedRow() < 0) {
                    JOptionPane.showMessageDialog(null,
                        "Pilih data di tabel terlebih dahulu!");
                    return;
                }
                if (!validasiInput()) return;
                if (dao.update(getFormData())) {
                    JOptionPane.showMessageDialog(null, "Data berhasil diubah!");
                    loadData(dao.getAll());
                    bersihkan();
                } else {
                    JOptionPane.showMessageDialog(null,
                        "Gagal mengubah data!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        btnHapus.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (tblData.getSelectedRow() < 0) {
                    JOptionPane.showMessageDialog(null,
                        "Pilih data yang ingin dihapus!");
                    return;
                }
                int opt = JOptionPane.showConfirmDialog(null,
                    "Yakin ingin menghapus data ini?",
                    "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
                if (opt == JOptionPane.YES_OPTION) {
                    if (dao.delete(txtKode.getText().trim())) {
                        JOptionPane.showMessageDialog(null, "Data berhasil dihapus!");
                        loadData(dao.getAll());
                        bersihkan();
                    } else {
                        JOptionPane.showMessageDialog(null,
                            "Gagal menghapus data!", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });

        btnBersihkan.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                bersihkan();
                txtCari.setText("");
                loadData(dao.getAll());
            }
        });

        btnCari.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String keyword = txtCari.getText().trim();
                if (keyword.isEmpty()) {
                    loadData(dao.getAll());
                } else {
                    loadData(dao.search(keyword));
                }
            }
        });

        txtCari.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    btnCari.doClick();
                }
            }
        });

        btnCetak.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    boolean done = tblData.print(
                        JTable.PrintMode.FIT_WIDTH,
                        new MessageFormat("LAPORAN STOK ALAT TULIS — TOKO ATK"),
                        new MessageFormat("Halaman {0}")
                    );
                    if (done) {
                        JOptionPane.showMessageDialog(null, "Laporan berhasil dicetak!");
                    }
                } catch (PrinterException ex) {
                    JOptionPane.showMessageDialog(null,
                        "Gagal mencetak: " + ex.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    private void loadData(List<AlatTulis> list) {
        tableModel.setRowCount(0);
        NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
        for (AlatTulis at : list) {
            tableModel.addRow(new Object[]{
                at.getKode(),
                at.getNama(),
                at.getKategori(),
                at.getStok(),
                nf.format(at.getHarga())
            });
        }
    }

    private boolean validasiInput() {
        if (txtKode.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Kode tidak boleh kosong!",
                "Validasi", JOptionPane.WARNING_MESSAGE);
            txtKode.requestFocus();
            return false;
        }
        if (txtNama.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Nama tidak boleh kosong!",
                "Validasi", JOptionPane.WARNING_MESSAGE);
            txtNama.requestFocus();
            return false;
        }
        try {
            int stok = Integer.parseInt(txtStok.getText().trim());
            if (stok < 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Stok harus angka positif!",
                "Validasi", JOptionPane.WARNING_MESSAGE);
            txtStok.requestFocus();
            return false;
        }
        try {
            double harga = Double.parseDouble(txtHarga.getText().trim());
            if (harga < 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Harga harus angka positif!",
                "Validasi", JOptionPane.WARNING_MESSAGE);
            txtHarga.requestFocus();
            return false;
        }
        return true;
    }

    private AlatTulis getFormData() {
        return new AlatTulis(
            txtKode.getText().trim(),
            txtNama.getText().trim(),
            cmbKategori.getSelectedItem().toString(),
            Integer.parseInt(txtStok.getText().trim()),
            Double.parseDouble(txtHarga.getText().trim())
        );
    }

    private void bersihkan() {
        txtKode.setText("");
        txtKode.setEditable(true);
        txtNama.setText("");
        txtStok.setText("");
        txtHarga.setText("");
        cmbKategori.setSelectedIndex(0);
        tblData.clearSelection();
        txtKode.requestFocus();
    }
} 