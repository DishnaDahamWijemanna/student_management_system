package model;

import java.time.LocalDate;

public class BorrowRecord {
    private final Member member;
    private final Book book;
    private final LocalDate issueDate;
    private final LocalDate dueDate;
    private LocalDate returnDate;   // null until the book is returned

    public BorrowRecord(Member member, Book book, LocalDate issueDate, LocalDate dueDate) {
        this.member = member;
        this.book = book;
        this.issueDate = issueDate;
        this.dueDate = dueDate;
    }

    public Member getMember() { return member; }
    public Book getBook() { return book; }
    public LocalDate getIssueDate() { return issueDate; }
    public LocalDate getDueDate() { return dueDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }

    public boolean isReturned() {
        return returnDate != null;
    }

    public boolean isOverdue() {
        return !isReturned() && LocalDate.now().isAfter(dueDate);
    }

    // The getters below are used by the table columns
    public String getMemberId() { return member.getId(); }
    public String getMemberName() { return member.getName(); }
    public String getBookTitle() { return book.getTitle(); }
    public String getReturnDateText() { return isReturned() ? returnDate.toString() : "-"; }

    public String getStatus() {
        if (isReturned()) {
            return "Returned";
        }
        return isOverdue() ? "Overdue" : "Borrowed";
    }
}
