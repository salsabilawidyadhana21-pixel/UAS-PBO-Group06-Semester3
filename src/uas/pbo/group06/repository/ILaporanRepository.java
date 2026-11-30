/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package uas.pbo.group06.repository;

import uas.pbo.group06.model.Laporan;
import java.sql.SQLException;
import java.util.List;

public interface ILaporanRepository {
    List<Laporan> findByUnit(int idUnit) throws SQLException;
    void updateStatus(String noTiket, String statusBaru) throws SQLException;
}
