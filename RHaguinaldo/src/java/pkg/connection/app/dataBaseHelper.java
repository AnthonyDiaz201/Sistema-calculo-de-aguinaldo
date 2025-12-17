/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg.connection.app;

import java.sql.Connection;
import java.sql.DriverManager;

public class dataBaseHelper {
    
    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/Aguinaldo",
                "root",
                "admin123"
            );
        } catch (Exception e) {
            System.out.println("Error conexión BD: " + e.getMessage());
            return null;
        }
    }
    
}
