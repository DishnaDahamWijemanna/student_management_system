package data;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.Book;
import model.BorrowRecord;
import model.Member;

import java.time.LocalDate;

/**
 * Keeps all the data in memory while the app is running.
 * There is no database, so the data goes back to these samples after a restart.
 */
public class LibraryData {
    public static final ObservableList<Book> BOOKS = FXCollections.observableArrayList();
    public static final ObservableList<Member> MEMBERS = FXCollections.observableArrayList();
    public static final ObservableList<BorrowRecord> RECORDS = FXCollections.observableArrayList();

    public static final ObservableList<String> CATEGORIES = FXCollections.observableArrayList(
            "Fiction", "Science", "Technology", "History", "Biography", "Children", "Other");

    static {
        Book madolDoova = new Book("B001", "Madol Doova", "Martin Wickramasinghe", "Fiction", 1947, 5);
        Book cleanCode = new Book("B002", "Clean Code", "Robert C. Martin", "Technology", 2008, 3);
        Book briefHistory = new Book("B003", "A Brief History of Time", "Stephen Hawking", "Science", 1988, 4);
        Book effectiveJava = new Book("B004", "Effective Java", "Joshua Bloch", "Technology", 2018, 2);
        BOOKS.addAll(madolDoova, cleanCode, briefHistory, effectiveJava);

        Member nimal = new Member("M001", "Nimal Perera", "nimal@example.com", "0711234567", "Galle");
        Member kamala = new Member("M002", "Kamala Silva", "kamala@example.com", "0779876543", "Colombo");
        Member ruwan = new Member("M003", "Ruwan Fernando", "ruwan@example.com", "0705551234", "Kandy");
        MEMBERS.addAll(nimal, kamala, ruwan);

        LocalDate today = LocalDate.now();
        issueBook(nimal, cleanCode, today.minusDays(5), today.plusDays(9));
        issueBook(kamala, madolDoova, today.minusDays(20), today.minusDays(6));
        issueBook(ruwan, briefHistory, today.minusDays(30), today.minusDays(16));
        returnBook(RECORDS.get(2), today.minusDays(18));
    }

    public static Book findBook(String id) {
        for (Book book : BOOKS) {
            if (book.getId().equalsIgnoreCase(id)) {
                return book;
            }
        }
        return null;
    }

    public static Member findMember(String id) {
        for (Member member : MEMBERS) {
            if (member.getId().equalsIgnoreCase(id)) {
                return member;
            }
        }
        return null;
    }

    public static void issueBook(Member member, Book book, LocalDate issueDate, LocalDate dueDate) {
        book.setAvailable(book.getAvailable() - 1);
        RECORDS.add(new BorrowRecord(member, book, issueDate, dueDate));
    }

    public static void returnBook(BorrowRecord record, LocalDate returnDate) {
        record.setReturnDate(returnDate);
        record.getBook().setAvailable(record.getBook().getAvailable() + 1);
    }

    public static boolean hasBorrowedBooks(Member member) {
        for (BorrowRecord record : RECORDS) {
            if (record.getMember() == member && !record.isReturned()) {
                return true;
            }
        }
        return false;
    }

    // ===== Dashboard totals =====

    public static int getTotalBooks() {
        int total = 0;
        for (Book book : BOOKS) {
            total += book.getQuantity();
        }
        return total;
    }

    public static int getBorrowedCount() {
        int count = 0;
        for (BorrowRecord record : RECORDS) {
            if (!record.isReturned()) {
                count++;
            }
        }
        return count;
    }

    public static int getOverdueCount() {
        int count = 0;
        for (BorrowRecord record : RECORDS) {
            if (record.isOverdue()) {
                count++;
            }
        }
        return count;
    }
}
