package edu.univ.erp.util; 
import edu.univ.erp.data.Connect_DB; 
import org.mindrot.jbcrypt.BCrypt;  

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import java.sql.ResultSet;

public class Seed_Auth {

        
        private static final String ADMIN_USERNAME = "admin";
        private static final String ADMIN_PASSWORD = "admin123";
        private static final String ADMIN_ROLE = "admin";

    public static void main(String[] args) {
        System.out.println("Starting auth data seeder...");

        String insertAuthSql = "INSERT INTO users_auth (username, role, password_hash) VALUES (?, ?, ?)";
        String insertUniSql = "INSERT INTO users (username, password, role) VALUES (?, ?, ?)";

        String hashedPassword = BCrypt.hashpw(ADMIN_PASSWORD, BCrypt.gensalt());

       
        try (Connection connAuth = Connect_DB.getAuthenticationdbConnection()) {
            String checkSql = "SELECT COUNT(*) FROM users_auth WHERE username = ?";
            try (PreparedStatement checkStmt = connAuth.prepareStatement(checkSql)) {
                checkStmt.setString(1, ADMIN_USERNAME);
                ResultSet rs = checkStmt.executeQuery();
                if (rs.next() && rs.getInt(1) == 0) {
                    try (PreparedStatement insertStmt = connAuth.prepareStatement(insertAuthSql)) {
                        insertStmt.setString(1, ADMIN_USERNAME);
                        insertStmt.setString(2, ADMIN_ROLE);
                        insertStmt.setString(3, hashedPassword);
                        int rowsAffected = insertStmt.executeUpdate();
                        if (rowsAffected > 0) {
                            System.out.println("Successfully inserted admin into users_auth.");
                        }
                    }
                } else {String updateSql ="UPDATE users_auth " +"SET password_hash=?, role=? " +"WHERE username=?";

                try (PreparedStatement updateStmt =connAuth.prepareStatement(updateSql)) {
                    updateStmt.setString(1, hashedPassword);
                    updateStmt.setString(2, ADMIN_ROLE);
                    updateStmt.setString(3, ADMIN_USERNAME);

                    updateStmt.executeUpdate();

                System.out.println("Admin password updated in users_auth.");

    }

}
            }
        } catch (SQLException e) {
            System.err.println("Database error during seeding users_auth: " + e.getMessage());
            e.printStackTrace();
        }

        
        try (Connection connUni = Connect_DB.getUniversitydbConnection()) {
            String checkSql = "SELECT COUNT(*) FROM users WHERE username = ?";
            try (PreparedStatement checkStmt = connUni.prepareStatement(checkSql)) {
                checkStmt.setString(1, ADMIN_USERNAME);
                ResultSet rs = checkStmt.executeQuery();
                if (rs.next() && rs.getInt(1) == 0) {
                    try (PreparedStatement insertStmt = connUni.prepareStatement(insertUniSql)) {
                        insertStmt.setString(1, ADMIN_USERNAME);
                        insertStmt.setString(2, hashedPassword);
                        insertStmt.setString(3, ADMIN_ROLE);
                        int rowsAffected = insertStmt.executeUpdate();
                        if (rowsAffected > 0) {
                            System.out.println("Successfully inserted admin into users.");
                        }
                    }
                } else {String updateSql ="UPDATE users " +"SET password=?, role=? " +"WHERE username=?";

    try (PreparedStatement updateStmt =
            connUni.prepareStatement(updateSql)) {

        updateStmt.setString(1, hashedPassword);
        updateStmt.setString(2, ADMIN_ROLE);
        updateStmt.setString(3, ADMIN_USERNAME);

        updateStmt.executeUpdate();

        System.out.println(
                "Admin password updated in users.");

    }

}
            }
        } catch (SQLException e) {
            System.err.println("Database error during seeding users: " + e.getMessage());
            e.printStackTrace();
        }
    }
}