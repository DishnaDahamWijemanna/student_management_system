package controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import util.AlertUtil;
import util.Navigation;

public class LoginPageController {
    // Demo login. There is no database in this coursework.
    private static final String USERNAME = "admin";
    private static final String PASSWORD = "1234";

    @FXML private TextField txtUsername;
    @FXML private PasswordField txtPassword;
    @FXML private Label lblError;

    @FXML
    public void initialize() {
        // Hide the error as soon as the user types again
        txtUsername.textProperty().addListener((observable, oldText, newText) -> clearError());
        txtPassword.textProperty().addListener((observable, oldText, newText) -> clearError());
    }

    // Sign In button, and Enter in the password field
    public void btnSignIn(ActionEvent actionEvent) {
        String username = txtUsername.getText().trim();
        String password = txtPassword.getText();
        clearError();

        if (username.isEmpty()) {
            showError("Please enter your username.", txtUsername);
        } else if (password.isEmpty()) {
            showError("Please enter your password.", txtPassword);
        } else if (!username.equals(USERNAME) || !password.equals(PASSWORD)) {
            txtPassword.clear();
            showError("Incorrect username or password.", txtPassword);
            AlertUtil.error("Login Failed", "Incorrect username or password. Please try again.");
        } else {
            Navigation.openWindow(txtUsername, "dashboard_page.fxml", "Dashboard");
        }
    }

    // Enter in the username field moves to the password
    public void txtUsername(ActionEvent actionEvent) {
        txtPassword.requestFocus();
    }

    public void btnClear(ActionEvent actionEvent) {
        txtUsername.clear();
        txtPassword.clear();
        clearError();
        txtUsername.requestFocus();
    }

    public void lnkForgotPassword(ActionEvent actionEvent) {
        AlertUtil.info("Forgot Password", "Please contact the library administrator to reset your password.");
    }

    private void showError(String message, TextField field) {
        lblError.setText(message);
        lblError.setVisible(true);
        field.getStyleClass().add("error");
        field.requestFocus();
    }

    private void clearError() {
        lblError.setVisible(false);
        txtUsername.getStyleClass().removeAll("error");
        txtPassword.getStyleClass().removeAll("error");
    }
}
