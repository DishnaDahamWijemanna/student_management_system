package controllers;

import data.LibraryData;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import model.Book;
import model.Member;
import util.AlertUtil;

import java.time.LocalDate;

public class IssueBookPageController {
    private static final int LOAN_DAYS = 14;

    @FXML private ComboBox<Member> cmbMember;
    @FXML private ComboBox<Book> cmbBook;
    @FXML private DatePicker dpIssueDate;
    @FXML private DatePicker dpDueDate;
    @FXML private Label lblError;

    @FXML
    public void initialize() {
        cmbMember.setItems(LibraryData.MEMBERS);
        clearForm();
    }

    @FXML
    void btnIssueBookOnAction(ActionEvent event) {
        Member member = cmbMember.getValue();
        Book book = cmbBook.getValue();
        LocalDate issueDate = dpIssueDate.getValue();
        LocalDate dueDate = dpDueDate.getValue();

        String error = null;
        if (member == null) {
            error = "Please select a member.";
        } else if (book == null) {
            error = "Please select a book.";
        } else if (issueDate.isAfter(LocalDate.now())) {
            error = "Issue date cannot be in the future.";
        } else if (!dueDate.isAfter(issueDate)) {
            error = "Due date must be after the issue date.";
        }
        if (error != null) {
            lblError.setText(error);
            lblError.setVisible(true);
            return;
        }

        LibraryData.issueBook(member, book, issueDate, dueDate);
        clearForm();
        AlertUtil.info("Book Issued", book.getTitle() + " was issued to " + member.getName()
                + ".\nDue date: " + dueDate);
    }

    private void clearForm() {
        cmbMember.setValue(null);
        cmbBook.setValue(null);
        // Only books with a free copy can be issued
        cmbBook.setItems(LibraryData.BOOKS.filtered(book -> book.getAvailable() > 0));
        dpIssueDate.setValue(LocalDate.now());
        dpDueDate.setValue(LocalDate.now().plusDays(LOAN_DAYS));
        lblError.setVisible(false);
    }
}
