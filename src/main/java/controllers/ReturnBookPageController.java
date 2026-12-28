package controllers;

import data.LibraryData;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import model.BorrowRecord;
import util.AlertUtil;
import util.StatusCell;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class ReturnBookPageController {
    @FXML private TextField txtSearch;
    @FXML private TableView<BorrowRecord> tblBorrowed;
    @FXML private TableColumn<BorrowRecord, String> colStatus;
    @FXML private Label lblMember;
    @FXML private Label lblContact;
    @FXML private Label lblBook;
    @FXML private Label lblBorrowedDate;
    @FXML private Label lblDueDate;
    @FXML private Label lblStatus;
    @FXML private DatePicker dpReturnDate;

    private FilteredList<BorrowRecord> borrowed;

    @FXML
    public void initialize() {
        borrowed = new FilteredList<>(LibraryData.RECORDS);
        filterTable();
        tblBorrowed.setItems(borrowed);
        colStatus.setCellFactory(column -> new StatusCell());
        dpReturnDate.setValue(LocalDate.now());

        txtSearch.textProperty().addListener((observable, oldText, newText) -> filterTable());
        dpReturnDate.valueProperty().addListener((observable, oldDate, newDate) -> showDetails());
        tblBorrowed.getSelectionModel().selectedItemProperty()
                .addListener((observable, oldRecord, newRecord) -> showDetails());
    }

    @FXML
    void btnReturnBookOnAction(ActionEvent event) {
        BorrowRecord record = tblBorrowed.getSelectionModel().getSelectedItem();
        LocalDate returnDate = dpReturnDate.getValue();

        if (record == null) {
            AlertUtil.warning("No Book Selected", "Please select a borrowed book from the table.");
        } else if (returnDate.isBefore(record.getIssueDate()) || returnDate.isAfter(LocalDate.now())) {
            AlertUtil.error("Invalid Date", "Return date must be between the borrowed date and today.");
        } else if (AlertUtil.confirm("Return Book",
                record.getMemberName() + " is returning " + record.getBookTitle() + ".\n" + lblStatus.getText())) {
            LibraryData.returnBook(record, returnDate);
            tblBorrowed.getSelectionModel().clearSelection();
            filterTable();
            dpReturnDate.setValue(LocalDate.now());
            AlertUtil.info("Book Returned", record.getBookTitle() + " was returned.");
        }
    }

    // Shows only the books that are not returned and match the search text
    private void filterTable() {
        String search = txtSearch.getText().trim().toLowerCase();
        borrowed.setPredicate(record -> !record.isReturned()
                && (record.getMemberId().toLowerCase().contains(search)
                || record.getMemberName().toLowerCase().contains(search)
                || record.getBookTitle().toLowerCase().contains(search)));
    }

    private void showDetails() {
        lblStatus.getStyleClass().removeAll("status-overdue", "status-borrowed");
        BorrowRecord record = tblBorrowed.getSelectionModel().getSelectedItem();
        if (record == null) {
            lblMember.setText("-");
            lblContact.setText("-");
            lblBook.setText("-");
            lblBorrowedDate.setText("-");
            lblDueDate.setText("-");
            lblStatus.setText("-");
            return;
        }

        lblMember.setText(record.getMember().toString());
        lblContact.setText(record.getMember().getPhone());
        lblBook.setText(record.getBookTitle());
        lblBorrowedDate.setText(record.getIssueDate().toString());
        lblDueDate.setText(record.getDueDate().toString());

        // Compare the due date with the selected return date
        long lateDays = ChronoUnit.DAYS.between(record.getDueDate(), dpReturnDate.getValue());
        if (lateDays > 0) {
            lblStatus.setText("Overdue by " + lateDays + " day(s)");
            lblStatus.getStyleClass().add("status-overdue");
        } else {
            lblStatus.setText("On time");
            lblStatus.getStyleClass().add("status-borrowed");
        }
    }
}
