/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package config;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/**
 *
 * @author Faren'
 */
public class DatabaseConnection {
    private Connection conn;
    public DatabaseConnection() {
        try {
            String url = "jdbc:mysql://localhost:3306/suaradaya_db";
            conn = DriverManager.getConnection(url, "root", "");
            System.out.println("Database Sukses");
            
        } catch (SQLException e) {
            System.out.println("Koneksi Gagal");
            e.printStackTrace();
        }
    }
    
    public Connection getConnection() {
        return conn;
    }
}
