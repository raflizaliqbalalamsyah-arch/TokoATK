package dao;

import config.DBConnection;
import model.AlatTulis;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AlatTulisDAO {

    // ══════════════════════════════════════════
    // CREATE — Tambah data baru
    // ══════════════════════════════════════════
    public boolean insert(AlatTulis at) {
        String sql = "INSERT INTO alat_tulis (kode, nama, kategori, stok, harga) "
                   + "VALUES (?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, at.getKode());
            ps.setString(2, at.getNama());
            ps.setString(3, at.getKategori());
            ps.setInt   (4, at.getStok());
            ps.setDouble(5, at.getHarga());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error insert: " + e.getMessage());
            return false;
        }
    }

    // ══════════════════════════════════════════
    // READ — Ambil semua data
    // ══════════════════════════════════════════
    public List<AlatTulis> getAll() {
        List<AlatTulis> list = new ArrayList<>();
        String sql = "SELECT * FROM alat_tulis ORDER BY kode";

        try (Connection con = DBConnection.getConnection();
             Statement st   = con.createStatement();
             ResultSet rs   = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new AlatTulis(
                    rs.getString("kode"),
                    rs.getString("nama"),
                    rs.getString("kategori"),
                    rs.getInt   ("stok"),
                    rs.getDouble("harga")
                ));
            }

        } catch (SQLException e) {
            System.err.println("Error getAll: " + e.getMessage());
        }
        return list;
    }

    // ══════════════════════════════════════════
    // UPDATE — Ubah data
    // ══════════════════════════════════════════
    public boolean update(AlatTulis at) {
        String sql = "UPDATE alat_tulis "
                   + "SET nama=?, kategori=?, stok=?, harga=? "
                   + "WHERE kode=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, at.getNama());
            ps.setString(2, at.getKategori());
            ps.setInt   (3, at.getStok());
            ps.setDouble(4, at.getHarga());
            ps.setString(5, at.getKode());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error update: " + e.getMessage());
            return false;
        }
    }

    // ══════════════════════════════════════════
    // DELETE — Hapus data
    // ══════════════════════════════════════════
    public boolean delete(String kode) {
        String sql = "DELETE FROM alat_tulis WHERE kode=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, kode);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error delete: " + e.getMessage());
            return false;
        }
    }

    // ══════════════════════════════════════════
    // SEARCH — Cari berdasarkan nama / kategori
    // ══════════════════════════════════════════
    public List<AlatTulis> search(String keyword) {
        List<AlatTulis> list = new ArrayList<>();
        String sql = "SELECT * FROM alat_tulis "
                   + "WHERE nama LIKE ? OR kategori LIKE ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            String kw = "%" + keyword + "%";
            ps.setString(1, kw);
            ps.setString(2, kw);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new AlatTulis(
                    rs.getString("kode"),
                    rs.getString("nama"),
                    rs.getString("kategori"),
                    rs.getInt   ("stok"),
                    rs.getDouble("harga")
                ));
            }

        } catch (SQLException e) {
            System.err.println("Error search: " + e.getMessage());
        }
        return list;
    }

    // ══════════════════════════════════════════
    // LOGIN CHECK — Cek username & password
    // ══════════════════════════════════════════
    public boolean checkLogin(String username, String password) {
        String sql = "SELECT * FROM users WHERE username=? AND password=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();
            return rs.next(); // true jika ada data

        } catch (SQLException e) {
            System.err.println("Error login: " + e.getMessage());
            return false;
        }
    }
}
