package edu.univ.erp.data;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class Connect_DB {

    private static final String urlUniversitydb = "jdbc:mysql://127.0.0.1:3306/erp_university";
    private static final String urlAuthdb = "jdbc:mysql://127.0.0.1:3306/erp_auth";
    private static final String username = "root";
    private static final String password = "Selection@575";


    public static Connection getUniversitydbConnection() throws SQLException {
        return DriverManager.getConnection(urlUniversitydb, username, password);
    }


    public static Connection getAuthenticationdbConnection() throws SQLException {
        return DriverManager.getConnection(urlAuthdb, username, password);
    }
}