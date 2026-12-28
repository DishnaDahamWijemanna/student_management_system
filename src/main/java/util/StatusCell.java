package util;

import javafx.scene.control.TableCell;
import model.BorrowRecord;

/** Table cell that colours the status: Borrowed, Returned or Overdue. */
public class StatusCell extends TableCell<BorrowRecord, String> {

    @Override
    protected void updateItem(String status, boolean empty) {
        super.updateItem(status, empty);
        getStyleClass().removeAll("status-borrowed", "status-returned", "status-overdue");
        if (empty || status == null) {
            setText(null);
        } else {
            setText(status);
            getStyleClass().add("status-" + status.toLowerCase());
        }
    }
}
