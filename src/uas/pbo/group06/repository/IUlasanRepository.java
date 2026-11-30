/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package uas.pbo.group06.repository;

import uas.pbo.group06.model.Ulasan;
import java.sql.SQLException;
import java.util.List;

public interface IUlasanRepository {
    List<Ulasan> findAllUlasan() throws SQLException;
    void balasUlasan(int idUlasan, String balasan) throws SQLException;
}