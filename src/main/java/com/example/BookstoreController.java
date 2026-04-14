package com.example;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

@WebServlet(name = "BookstoreController", urlPatterns = {"/bookstore"})
public class BookstoreController extends HttpServlet {
    private static final String URL = "jdbc:mysql://localhost:3306/ebookdb";
    private static final String USER = "root";
    private static final String PASSWORD = "password";

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String title = request.getParameter("title");
        String author = request.getParameter("author");

        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement statement = connection.prepareStatement("INSERT INTO books (title, author) VALUES (?, ?)") ) {
            statement.setString(1, title);
            statement.setString(2, author);
            statement.executeUpdate();

            response.setContentType("text/html");
            try (PrintWriter writer = response.getWriter()) {
                writer.println("<p>Book added successfully.</p>");
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}
