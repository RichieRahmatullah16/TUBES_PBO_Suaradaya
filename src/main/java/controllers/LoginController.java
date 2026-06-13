/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;
import config.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import models.User;
/**
 *
 * @author Faren'
 */
public class LoginController {
    public User login(String username, String password) {
        
        try {
            DatabaseConnection db = new DatabaseConnection();
            Connection conn = db.getConnection();
            
            String sql = "SELECT * FROM users WHERE username=? AND password=?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, username);
            pst.setString(2, password);
            
            ResultSet rs = pst.executeQuery();
            
            if(rs.next()) {
                return new User (
                rs.getInt("id"),
                rs.getString("nama_lengkap"),
                rs.getString("username"),
                rs.getString("email"),
                rs.getString("password"),
                rs.getString("role")
                );
            }
        }catch(SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
