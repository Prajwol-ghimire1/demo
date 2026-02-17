package com.example.demo;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginController {

    @FXML
    private TextField txtUsername;

    @FXML
    private PasswordField txtPassword;

    @FXML
    private Label lblMessage;

    @FXML
    private void handleLogin() {

        String username = txtUsername.getText().trim();
        String password = txtPassword.getText().trim();

        // 1️⃣ Validation
        if (username.isEmpty() || password.isEmpty()) {
            lblMessage.setText("All fields are required!");
            return;
        }
        try (Connection conn = DBConnection.getConnection()) {
            // 2️⃣ Prepared Statement (Prevents SQL Injection)
            String sql = "SELECT * FROM users WHERE username=? AND password=?";
            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, username);
            stmt.setString(2, password);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                lblMessage.setStyle("-fx-text-fill: green;");
                lblMessage.setText("Login Successful!");

                // TODO: Load next scene here

            } else {
                lblMessage.setStyle("-fx-text-fill: red;");
                lblMessage.setText("Invalid Username or Password");
            }

        } catch (Exception e) {
            lblMessage.setText("Database Error!");
            e.printStackTrace();
        }
    }

    @FXML
    private void handleClear() {
        txtUsername.clear();
        txtPassword.clear();
        lblMessage.setText("");
    }
    @FXML
    private void goToRegister(ActionEvent event) throws Exception {

        FXMLLoader loader = new FXMLLoader(getClass().getResource("register.fxml"));
        Scene scene = new Scene(loader.load());

        Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }


}

