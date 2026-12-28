package controllers;

import data.LibraryData;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import model.Book;
import util.AlertUtil;
import util.Validator;

public class AddBookPageController {
    @FXML private TextField txtBookId;
    @FXML private TextField txtTitle;
    @FXML private TextField txtAuthor;
    @FXML private ComboBox<String> cmbCategory;
    @FXML private TextField txtYear;
    @FXML private TextField txtQuantity;
    @FXML private Label lblError;

    @FXML
    public void initialize() {
        cmbCategory.setItems(LibraryData.CATEGORIES);
    }

    @FXML
    void btnAddBookOnAction(ActionEvent event) {
        String id = txtBookId.getText().trim();
        String title = txtTitle.getText().trim();
        String author = txtAuthor.getText().trim();
        String category = cmbCategory.getValue();
        String year = txtYear.getText().trim();
        String quantity = txtQuantity.getText().trim();

        String error = Validator.checkBook(id, title, author, category, year, quantity);
        if (error == null && LibraryData.findBook(id) != null) {
            error = "Book ID " + id + " is already used.";
        }
        if (error != null) {
            lblError.setText(error);
            lblError.setVisible(true);
            return;
        }

        LibraryData.BOOKS.add(new Book(id, title, author, category,
                Integer.parseInt(year), Integer.parseInt(quantity)));
        clearForm();
        AlertUtil.info("Book Added", title + " was added to the library.");
    }

    @FXML
    void btnClearOnAction(ActionEvent event) {
        clearForm();
    }

    private void clearForm() {
        txtBookId.clear();
        txtTitle.clear();
        txtAuthor.clear();
        cmbCategory.setValue(null);
        txtYear.clear();
        txtQuantity.clear();
        lblError.setVisible(false);
    }
}
