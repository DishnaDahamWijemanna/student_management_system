package util;

import java.time.Year;

/** Input checks. Each method returns an error message, or null when the input is correct. */
public class Validator {

    public static String checkBook(String id, String title, String author, String category,
                                   String year, String quantity) {
        if (id.isEmpty()) return "Please enter the book ID / ISBN.";
        if (title.isEmpty()) return "Please enter the book title.";
        if (author.isEmpty()) return "Please enter the author.";
        if (category == null) return "Please select a category.";

        int thisYear = Year.now().getValue();
        if (!year.matches("\\d{4}") || Integer.parseInt(year) < 1000 || Integer.parseInt(year) > thisYear) {
            return "Published year must be between 1000 and " + thisYear + ".";
        }
        if (!quantity.matches("\\d{1,4}") || Integer.parseInt(quantity) < 1) {
            return "Quantity must be a number between 1 and 9999.";
        }
        return null;
    }

    public static String checkMember(String id, String name, String email, String phone, String address) {
        if (!id.matches("M\\d{3,}")) return "Member ID must look like M001.";
        if (name.isEmpty()) return "Please enter the full name.";
        if (!email.matches("[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+")) return "Please enter a valid email address.";
        if (!phone.matches("0\\d{9}")) return "Phone number must have 10 digits and start with 0.";
        if (address.isEmpty()) return "Please enter the address.";
        return null;
    }
}
