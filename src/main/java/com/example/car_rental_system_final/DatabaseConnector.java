package com.example.car_rental_system_final;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnector {

    private static final String URL = "jdbc:mysql://localhost:3306/car_rental_system_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USER = "root";
    private static final String PASSWORD = "mnp300921Kiri";

    public static Connection connect() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            System.out.println("Ошибка: не найден драйвер MySQL");
            e.printStackTrace();
            throw new SQLException("Ошибка подключения к базе данных", e);
        }
    }

    public static void main(String[] args) {
        try {
            Connection connection = connect();
            System.out.println("Соединение с базой данных установлено!");
            connection.close();
        } catch (SQLException e) {
            System.out.println("Ошибка подключения к базе данных");
            e.printStackTrace();
        }
    }
}
