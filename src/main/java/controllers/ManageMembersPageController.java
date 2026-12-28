package controllers;

import data.LibraryData;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import model.Member;
import util.AlertUtil;
import util.Validator;

public class ManageMembersPageController {
    @FXML private TextField txtSearch;
    @FXML private TableView<Member> tblMembers;
    @FXML private TextField txtMemberId;
    @FXML private TextField txtName;
    @FXML private TextField txtEmail;
    @FXML private TextField txtPhone;
    @FXML private TextField txtAddress;

    @FXML
    public void initialize() {
        FilteredList<Member> members = new FilteredList<>(LibraryData.MEMBERS);
        txtSearch.textProperty().addListener((observable, oldText, newText) -> {
            String search = newText.trim().toLowerCase();
            members.setPredicate(member -> member.getId().toLowerCase().contains(search)
                    || member.getName().toLowerCase().contains(search)
                    || member.getEmail().toLowerCase().contains(search)
                    || member.getPhone().contains(search));
        });

        // SortedList keeps sorting by column header working
        SortedList<Member> sortedMembers = new SortedList<>(members);
        sortedMembers.comparatorProperty().bind(tblMembers.comparatorProperty());
        tblMembers.setItems(sortedMembers);

        // Show the selected member in the form below the table
        tblMembers.getSelectionModel().selectedItemProperty()
                .addListener((observable, oldMember, newMember) -> showMember(newMember));
    }

    @FXML
    void btnUpdateMemberOnAction(ActionEvent event) {
        Member member = tblMembers.getSelectionModel().getSelectedItem();
        if (member == null) {
            AlertUtil.warning("No Member Selected", "Please select a member from the table.");
            return;
        }

        String name = txtName.getText().trim();
        String email = txtEmail.getText().trim();
        String phone = txtPhone.getText().trim();
        String address = txtAddress.getText().trim();

        String error = Validator.checkMember(member.getId(), name, email, phone, address);
        if (error != null) {
            AlertUtil.error("Invalid Details", error);
            return;
        }

        member.setName(name);
        member.setEmail(email);
        member.setPhone(phone);
        member.setAddress(address);
        tblMembers.refresh();
        AlertUtil.info("Member Updated", "The details of " + member.getId() + " were updated.");
    }

    @FXML
    void btnDeleteMemberOnAction(ActionEvent event) {
        Member member = tblMembers.getSelectionModel().getSelectedItem();
        if (member == null) {
            AlertUtil.warning("No Member Selected", "Please select a member from the table.");
        } else if (LibraryData.hasBorrowedBooks(member)) {
            AlertUtil.warning("Cannot Delete", member.getName() + " still has borrowed books.");
        } else if (AlertUtil.confirm("Delete Member", "Delete " + member.getName() + "?")) {
            LibraryData.MEMBERS.remove(member);
        }
    }

    private void showMember(Member member) {
        txtMemberId.setText(member == null ? "" : member.getId());
        txtName.setText(member == null ? "" : member.getName());
        txtEmail.setText(member == null ? "" : member.getEmail());
        txtPhone.setText(member == null ? "" : member.getPhone());
        txtAddress.setText(member == null ? "" : member.getAddress());
    }
}
