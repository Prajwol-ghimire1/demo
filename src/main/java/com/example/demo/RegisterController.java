package com.example.demo;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Node;
import javafx.event.ActionEvent;
import javafx.scene.control.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class RegisterController {

    @FXML private TextField txtUsername;
    @FXML private PasswordField txtPassword;
    @FXML private PasswordField txtConfirmPassword;
    @FXML private Label lblMessage;

    @FXML
    private void handleRegister() {

        String username = txtUsername.getText().trim();
        String password = txtPassword.getText().trim();
        String confirm = txtConfirmPassword.getText().trim();

        // Validation
        if (username.isEmpty() || password.isEmpty() || confirm.isEmpty()) {
            lblMessage.setText("All fields are required!");
            return;
        }

        if (!password.equals(confirm)) {
            lblMessage.setText("Passwords do not match!");
            return;
        }

        try (Connection conn = DBConnection.getConnection()) {

            // Check if user already exists
            String checkSql = "SELECT * FROM users WHERE username=?";
            PreparedStatement checkStmt = conn.prepareStatement(checkSql);
            checkStmt.setString(1, username);
            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {
                lblMessage.setText("Username already exists!");
                return;
            }

            // Insert new user
            String insertSql = "INSERT INTO users(username, password) VALUES (?,?)";
            PreparedStatement insertStmt = conn.prepareStatement(insertSql);
            insertStmt.setString(1, username);
            insertStmt.setString(2, password);

            insertStmt.executeUpdate();

            lblMessage.setStyle("-fx-text-fill: green;");
            lblMessage.setText("Registration Successful!");

        } catch (Exception e) {
            lblMessage.setText("Database Error!");
            e.printStackTrace();
        }
    }

    @FXML
    private void goToLogin(ActionEvent event) throws Exception {

        FXMLLoader loader = new FXMLLoader(getClass().getResource("login.fxml"));
        Scene scene = new Scene(loader.load());

        Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }
}
