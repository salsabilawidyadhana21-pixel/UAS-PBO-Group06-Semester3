/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uas.pbo.group06.service;

import uas.pbo.group06.config.IDatabaseConnection;
import uas.pbo.group06.model.Laporan;
import uas.pbo.group06.model.Ulasan;
import uas.pbo.group06.repository.ILaporanRepository;
import uas.pbo.group06.repository.IUlasanRepository;
import uas.pbo.group06.repository.LaporanRepositoryImpl;
import uas.pbo.group06.repository.UlasanRepositoryImpl;
import java.sql.SQLException;
import java.util.List;

public class DashboardUnitService {
    private final ILaporanRepository laporanRepo;
    private final IUlasanRepository ulasanRepo;

    // Constructor utama (menerapkan Dependency Inversion Principle)
    public DashboardUnitService(ILaporanRepository laporanRepo, IUlasanRepository ulasanRepo) {
        this.laporanRepo = laporanRepo;
        this.ulasanRepo = ulasanRepo;
    }

    // Constructor praktis untuk dipanggil langsung dari GUI
    public DashboardUnitService(IDatabaseConnection db) {
        this.laporanRepo = new LaporanRepositoryImpl(db);
        this.ulasanRepo = new UlasanRepositoryImpl(db);
    }

    public List<Laporan> getDaftarLaporanUnit(int idUnit) throws SQLException {
        return laporanRepo.findByUnit(idUnit);
    }

    public void ubahStatusLaporan(String noTiket, String statusBaru) throws SQLException {
        if (noTiket == null || noTiket.trim().isEmpty()) {
            throw new IllegalArgumentException("Nomor tiket laporan tidak boleh kosong.");
        }
        if (statusBaru == null || statusBaru.trim().isEmpty()) {
            throw new IllegalArgumentException("Status baru harus dipilih.");
        }
        laporanRepo.updateStatus(noTiket, statusBaru);
    }

    public int hitungJumlahByStatus(List<Laporan> daftarLaporan, String status) {
        int count = 0;
        for (Laporan l : daftarLaporan) {
            if (l.getStatus() != null && l.getStatus().equalsIgnoreCase(status)) {
                count++;
            }
        }
        return count;
    }

    public List<Ulasan> getDaftarUlasan() throws SQLException {
        return ulasanRepo.findAllUlasan();
    }

    public void kirimBalasanUlasan(int idUlasan, String balasan) throws SQLException {
        if (balasan == null || balasan.trim().isEmpty()) {
            throw new IllegalArgumentException("Isi balasan tidak boleh kosong.");
        }
        ulasanRepo.balasUlasan(idUlasan, balasan.trim());
    }
}