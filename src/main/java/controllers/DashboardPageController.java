package controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import util.AlertUtil;
import util.Navigation;

public class DashboardPageController {
    @FXML private AnchorPane contentPane;
    @FXML private Button btnDashboard;
    @FXML private Button btnAddBook;
    @FXML private Button btnViewBooks;
    @FXML private Button btnAddMember;
    @FXML private Button btnManageMembers;
    @FXML private Button btnIssueBook;
    @FXML private Button btnReturnBook;
    @FXML private Button btnHistory;

    private Button activeButton;

    @FXML
    public void initialize() {
        openPage(btnDashboard, "home_page.fxml");
    }

    @FXML
    void btnDashboardOnAction(ActionEvent event) {
        openPage(btnDashboard, "home_page.fxml");
    }

    @FXML
    void btnAddBookOnAction(ActionEvent event) {
        openPage(btnAddBook, "add_book_page.fxml");
    }

    @FXML
    void btnViewBooksOnAction(ActionEvent event) {
        openPage(btnViewBooks, "view_books_page.fxml");
    }

    @FXML
    void btnAddMemberOnAction(ActionEvent event) {
        openPage(btnAddMember, "add_member_page.fxml");
    }

    @FXML
    void btnManageMembersOnAction(ActionEvent event) {
        openPage(btnManageMembers, "manage_members_page.fxml");
    }

    @FXML
    void btnIssueBookOnAction(ActionEvent event) {
        openPage(btnIssueBook, "issue_book_page.fxml");
    }

    @FXML
    void btnReturnBookOnAction(ActionEvent event) {
        openPage(btnReturnBook, "return_book_page.fxml");
    }

    @FXML
    void btnHistoryOnAction(ActionEvent event) {
        openPage(btnHistory, "borrowing_history_page.fxml");
    }

    @FXML
    void btnLogoutOnAction(ActionEvent event) {
        if (AlertUtil.confirm("Logout", "Are you sure you want to log out?")) {
            Navigation.openWindow(contentPane, "login_page.fxml", "Login");
        }
    }

    private void openPage(Button button, String fxmlFile) {
        // Highlight only the button of the open page
        if (activeButton != null) {
            activeButton.getStyleClass().remove("active");
        }
        button.getStyleClass().add("active");
        activeButton = button;

        Navigation.openPage(contentPane, fxmlFile);
    }
}
