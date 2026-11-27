
package com.example;

import java.sql.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {

    private static final String URL =
        "jdbc:mysql://localhost:3306/company_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";

    private static final String USER = "root";
    private static final String PASSWORD = "admin#1234javac";
    private Connection getConnection() throws SQLException {
    try {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
        System.out.println("DATABASE CONNECTED SUCCESSFULLY!");
        return con;
    } catch (Exception e) {
        e.printStackTrace();
        throw new SQLException("Database connection failed", e);
    }
}
    }

    // Add employee
    public void addEmployee(int id, String name,
                            String department, BigDecimal salary)
                            throws SQLException {

        String sql = "INSERT INTO employees VALUES (?, ?, ?, ?)";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, department);
            ps.setBigDecimal(4, salary);

            ps.executeUpdate();
        }
    }

    // View all employees
    public List<Object[]> getAllEmployees() throws SQLException {

        List<Object[]> employees = new ArrayList<>();

        String sql = "SELECT * FROM employees ORDER BY emp_id";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Object[] row = {
                    rs.getInt("emp_id"),
                    rs.getString("name"),
                    rs.getString("department"),
                    rs.getBigDecimal("salary")
                };

                employees.add(row);
            }
        }

        return employees;
    }
}
