package com.hospital.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

    String fullname = request.getParameter("fullname");
    String email = request.getParameter("email");
    String password = request.getParameter("password");
    String gender = request.getParameter("gender");
    int age = Integer.parseInt(request.getParameter("age"));
    String phone = request.getParameter("phone");
    String address = request.getParameter("address");

    try {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/hospital_db","root","123456");

        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO patient_registration(fullname,email,password,gender,age,phone,address) VALUES(?,?,?,?,?,?,?)");

        ps.setString(1, fullname);
        ps.setString(2, email);
        ps.setString(3, password);
        ps.setString(4, gender);
        ps.setInt(5, age);
        ps.setString(6, phone);
        ps.setString(7, address);

        ps.executeUpdate();
        response.sendRedirect("login.jsp");

    } catch (Exception e) {
        e.printStackTrace();
        response.getWriter().print("Error : " + e);
    }
}
}