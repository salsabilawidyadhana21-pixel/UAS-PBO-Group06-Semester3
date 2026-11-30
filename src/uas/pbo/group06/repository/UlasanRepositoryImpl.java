/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uas.pbo.group06.repository;

import uas.pbo.group06.config.IDatabaseConnection;
import uas.pbo.group06.model.Ulasan;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class UlasanRepositoryImpl implements IUlasanRepository {
    private final IDatabaseConnection db;

    public UlasanRepositoryImpl(IDatabaseConnection db) {
        this.db = db;
    }

    @Override
    public List<Ulasan> findAllUlasan() throws SQLException {
        List<Ulasan> list = new ArrayList<>();
        String sql = "SELECT id_ulasan, no_tiket, nama_mahasiswa, isi_ulasan, balasan_unit, waktu FROM ulasan";
        try (Connection conn = db.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Ulasan(
                    rs.getInt("id_ulasan"),
                    rs.getString("no_tiket"),
                    rs.getString("nama_mahasiswa"),
                    rs.getString("isi_ulasan"),
                    rs.getString("balasan_unit"),
                    rs.getString("waktu")
                ));
            }
        }
        return list;
    }

    @Override
    public void balasUlasan(int idUlasan, String balasan) throws SQLException {
        String sql = "UPDATE ulasan SET balasan_unit = ? WHERE id_ulasan = ?";
        try (Connection conn = db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, balasan);
            ps.setInt(2, idUlasan);
            ps.executeUpdate();
        }
    }
}