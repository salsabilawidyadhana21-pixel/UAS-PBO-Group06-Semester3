/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uas.pbo.group06.repository;

import uas.pbo.group06.config.IDatabaseConnection;
import uas.pbo.group06.model.Laporan;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LaporanRepositoryImpl implements ILaporanRepository {
    private final IDatabaseConnection db;

    public LaporanRepositoryImpl(IDatabaseConnection db) {
        this.db = db;
    }

    @Override
    public List<Laporan> findByUnit(int idUnit) throws SQLException {
        List<Laporan> list = new ArrayList<>();
        String sql = "SELECT no_tiket, nama_pelapor, nim_pelapor, judul_laporan, tanggal, status FROM pengaduan WHERE id_unit = ?";
        try (Connection conn = db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idUnit);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Laporan(
                        rs.getString("no_tiket"),
                        rs.getString("nama_pelapor"),
                        rs.getString("nim_pelapor"),
                        rs.getString("judul_laporan"),
                        rs.getString("tanggal"),
                        rs.getString("status")
                    ));
                }
            }
        }
        return list;
    }

    @Override
    public void updateStatus(String noTiket, String statusBaru) throws SQLException {
        String sql = "UPDATE pengaduan SET status = ? WHERE no_tiket = ?";
        try (Connection conn = db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, statusBaru);
            ps.setString(2, noTiket);
            ps.executeUpdate();
        }
    }
}