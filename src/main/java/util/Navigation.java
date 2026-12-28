package util;

import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;

/** Moves between the screens in resources/view. */
public class Navigation {

    /** Replaces the whole window, e.g. Login -> Dashboard. The node can be anything in the current window. */
    public static void openWindow(Node node, String fxmlFile, String title) {
        try {
            Parent root = load(fxmlFile);
            Stage stage = (Stage) node.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Library Management System - " + title);
            stage.sizeToScene();
            stage.centerOnScreen();
        } catch (IOException e) {
            showLoadError(fxmlFile, e);
        }
    }

    /** Shows a page inside the dashboard, next to the sidebar. */
    public static void openPage(AnchorPane contentPane, String fxmlFile) {
        try {
            contentPane.getChildren().setAll(load(fxmlFile));
        } catch (IOException e) {
            showLoadError(fxmlFile, e);
        }
    }

    private static Parent load(String fxmlFile) throws IOException {
        return FXMLLoader.load(Navigation.class.getResource("/view/" + fxmlFile));
    }

    private static void showLoadError(String fxmlFile, IOException e) {
        e.printStackTrace();
        AlertUtil.error("Page Error", "Could not open " + fxmlFile);
    }
}
