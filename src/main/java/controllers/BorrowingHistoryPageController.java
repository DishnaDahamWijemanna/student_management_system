package controllers;

import data.LibraryData;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import model.BorrowRecord;
import util.StatusCell;

public class BorrowingHistoryPageController {
    @FXML private TableView<BorrowRecord> tblHistory;
    @FXML private TableColumn<BorrowRecord, String> colStatus;

    @FXML
    public void initialize() {
        tblHistory.setItems(LibraryData.RECORDS);
        colStatus.setCellFactory(column -> new StatusCell());
    }
}
