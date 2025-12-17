/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import model.salario;
import pkg.connection.app.dataBaseHelper;

public class salarioDAO {
    
    public ArrayList<salario> obtenerSalarios(int idEmpleado, int anio) {

        ArrayList<salario> lista = new ArrayList<>();

        try {
            Connection con = dataBaseHelper.getConnection();
            String sql = """
                SELECT mes, anio, monto
                FROM Salarios
                WHERE id_empleado = ?
                AND (
                    (anio = ? AND mes <= 11)
                    OR
                    (anio = ? - 1 AND mes = 12)
                )
                ORDER BY anio, mes
            """;

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, idEmpleado);
            ps.setInt(2, anio);
            ps.setInt(3, anio);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                salario s = new salario();
                s.setMes(rs.getInt("mes"));
                s.setAnio(rs.getInt("anio"));
                s.setMonto(rs.getDouble("monto"));
                lista.add(s);
            }

        } catch (Exception e) {
            System.out.println("Error salarios: " + e.getMessage());
        }

        return lista;
    }
    
}
