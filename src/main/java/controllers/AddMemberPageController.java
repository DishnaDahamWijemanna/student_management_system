package controllers;

import data.LibraryData;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import model.Member;
import util.AlertUtil;
import util.Validator;

public class AddMemberPageController {
    @FXML private TextField txtMemberId;
    @FXML private TextField txtName;
    @FXML private TextField txtEmail;
    @FXML private TextField txtPhone;
    @FXML private TextField txtAddress;
    @FXML private Label lblError;

    @FXML
    void btnRegisterMemberOnAction(ActionEvent event) {
        String id = txtMemberId.getText().trim().toUpperCase();
        String name = txtName.getText().trim();
        String email = txtEmail.getText().trim();
        String phone = txtPhone.getText().trim();
        String address = txtAddress.getText().trim();

        String error = Validator.checkMember(id, name, email, phone, address);
        if (error == null && LibraryData.findMember(id) != null) {
            error = "Member ID " + id + " is already used.";
        }
        if (error != null) {
            lblError.setText(error);
            lblError.setVisible(true);
            return;
        }

        LibraryData.MEMBERS.add(new Member(id, name, email, phone, address));
        clearForm();
        AlertUtil.info("Member Registered", name + " was registered as " + id + ".");
    }

    private void clearForm() {
        txtMemberId.clear();
        txtName.clear();
        txtEmail.clear();
        txtPhone.clear();
        txtAddress.clear();
        lblError.setVisible(false);
    }
}
