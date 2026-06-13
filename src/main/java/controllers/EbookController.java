/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import config.DatabaseConnection;
import models.Ebook;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author Faren'
 */
public class EbookController {

  public List<Ebook> getAllEbooks() {
        List<Ebook> list = new ArrayList<>();

        try {
            DatabaseConnection db = new DatabaseConnection();
            Connection conn = db.getConnection();

            String sql = "SELECT * FROM ebooks";
            PreparedStatement pst = conn.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                Ebook ebook = new Ebook(
                    rs.getInt("id"),
                    rs.getString("judul"),
                    rs.getString("penulis"),
                    rs.getString("kategori"),
                    rs.getInt("tahun"),
                    rs.getString("filepath")
                );
                list.add(ebook);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public boolean tambahEbook(Ebook ebook) {
        try {
            DatabaseConnection db = new DatabaseConnection();
            Connection conn = db.getConnection();

            String sql = "INSERT INTO ebooks (judul, penulis, kategori, tahun, filepath) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, ebook.getJudul());
            pst.setString(2, ebook.getPenulis());
            pst.setString(3, ebook.getKategori());
            pst.setInt(4, ebook.getTahun());
            pst.setString(5, ebook.getFilepath());

            return pst.executeUpdate() > 0;

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            e.printStackTrace();
        }
        return false;
    }
    
    public boolean updateEbook(Ebook ebook) {

    try {
        DatabaseConnection db = new DatabaseConnection();
        Connection conn = db.getConnection();

        String sql = "UPDATE ebooks SET judul=?, penulis=?, kategori=?, tahun=?, filepath=? WHERE id=?";

        PreparedStatement pst = conn.prepareStatement(sql);

        pst.setString(1, ebook.getJudul());
        pst.setString(2, ebook.getPenulis());
        pst.setString(3, ebook.getKategori());
        pst.setInt(4, ebook.getTahun());
        pst.setString(5, ebook.getFilepath());
        pst.setInt(6, ebook.getId());

        return pst.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean hapusEbook(int id) {

        try {

            DatabaseConnection db = new DatabaseConnection();
            Connection conn = db.getConnection();

            String sql = "DELETE FROM ebooks WHERE id=?";

            PreparedStatement pst = conn.prepareStatement(sql);

            pst.setInt(1, id);

            return pst.executeUpdate() > 0;

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            e.printStackTrace();
        }

        return false;
        }
}