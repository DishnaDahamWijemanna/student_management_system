package util;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

/** Short methods for showing JavaFX Alert dialogs. */
public class AlertUtil {

    public static void info(String title, String message) {
        show(Alert.AlertType.INFORMATION, title, message);
    }

    public static void warning(String title, String message) {
        show(Alert.AlertType.WARNING, title, message);
    }

    public static void error(String title, String message) {
        show(Alert.AlertType.ERROR, title, message);
    }

    /** Returns true only when the user clicks OK. */
    public static boolean confirm(String title, String message) {
        return show(Alert.AlertType.CONFIRMATION, title, message) == ButtonType.OK;
    }

    private static ButtonType show(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(title);
        alert.setContentText(message);
        return alert.showAndWait().orElse(ButtonType.CANCEL);
    }
}
