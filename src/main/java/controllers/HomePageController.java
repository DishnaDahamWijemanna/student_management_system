package controllers;

import data.LibraryData;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class HomePageController {
    @FXML private Label lblTotalBooks;
    @FXML private Label lblTotalMembers;
    @FXML private Label lblBorrowedBooks;
    @FXML private Label lblOverdueBooks;

    @FXML
    public void initialize() {
        lblTotalBooks.setText(String.valueOf(LibraryData.getTotalBooks()));
        lblTotalMembers.setText(String.valueOf(LibraryData.MEMBERS.size()));
        lblBorrowedBooks.setText(String.valueOf(LibraryData.getBorrowedCount()));
        lblOverdueBooks.setText(String.valueOf(LibraryData.getOverdueCount()));
    }
}
