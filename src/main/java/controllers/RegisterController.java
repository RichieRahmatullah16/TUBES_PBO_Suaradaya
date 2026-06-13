/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;
import config.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import models.User;
/**
 *
 * @author Faren'
 */
public class RegisterController {
    public boolean registerUser(User user) {
        try {
            DatabaseConnection db = new DatabaseConnection(); 
            Connection conn = db.getConnection();
            String sql = "INSERT INTO users " + "(nama_lengkap, username, email, password, role)" + "VALUES (?, ?, ?, ?, ?)";
            
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, user.getNamaLengkap());
            pst.setString(2, user.getUsername());
            pst.setString(3, user.getEmail());
            pst.setString(4, user.getPassword());
            pst.setString(5, user.getRole());
            
            int result = pst.executeUpdate();
            
            return result > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
