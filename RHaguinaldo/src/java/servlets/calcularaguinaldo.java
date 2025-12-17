/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servlets;

import dao.salarioDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import model.salario;

@WebServlet("/calcularaguinaldo")
public class calcularaguinaldo extends HttpServlet {
    
     @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int idEmpleado = Integer.parseInt(request.getParameter("idEmpleado"));
        int anio = Integer.parseInt(request.getParameter("anio"));

        salarioDAO dao = new salarioDAO();
        ArrayList<salario> salarios = dao.obtenerSalarios(idEmpleado, anio);

        double aguinaldo = 0;
        if (!salarios.isEmpty()) {
            double suma = 0;
            for (salario s : salarios) {
                suma += s.getMonto();
            }
            aguinaldo = suma / 12;
        }

        request.setAttribute("salarios", salarios);
        request.setAttribute("aguinaldo", aguinaldo);

        request.getRequestDispatcher("resultado.jsp").forward(request, response);
    }
    
}
