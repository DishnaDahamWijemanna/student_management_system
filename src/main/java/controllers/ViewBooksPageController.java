package controllers;

import data.LibraryData;
import javafx.fxml.FXML;
import javafx.scene.control.TableView;
import model.Book;

public class ViewBooksPageController {
    @FXML private TableView<Book> tblBooks;

    @FXML
    public void initialize() {
        tblBooks.setItems(LibraryData.BOOKS);
    }
}
