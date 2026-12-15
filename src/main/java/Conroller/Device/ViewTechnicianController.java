package Conroller.Device;

import Model.dto.TechnicianDTO;
import Repository.TechnicianRepository;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.net.URL;
import java.util.ResourceBundle;

public class ViewTechnicianController implements Initializable {

    @FXML
    private Button btnCancel;

    @FXML
    private Button btnSaveTechnician;

    @FXML
    private ComboBox<String> cmbSpecialization;

    @FXML
    private ComboBox<String> cmbStatus;

    @FXML
    private Label lblTechId;

    @FXML
    private TextField txtContact;

    @FXML
    private TextField txtTechName;

    private final TechnicianRepository technicianRepository = new TechnicianRepository();
    private String addedTechnicianDisplay;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        cmbSpecialization.setItems(FXCollections.observableArrayList(
                "Laptop & Desktop",
                "Smartphone & Tablet",
                "Printer & Peripherals",
                "Motherboard / Chip-level",
                "General"
        ));

        cmbStatus.setItems(FXCollections.observableArrayList(
                "Available",
                "Busy"
        ));
        cmbStatus.setValue("Available");

        if (lblTechId != null) {
            lblTechId.setText(technicianRepository.generateTechId());
        }
    }

    public String getAddedTechnicianDisplay() {
        return addedTechnicianDisplay;
    }

    @FXML
    void handleSaveTechnician(ActionEvent event) {
        String name = txtTechName.getText() != null ? txtTechName.getText().trim() : "";
        String contact = txtContact.getText() != null ? txtContact.getText().trim() : "";
        String specialization = cmbSpecialization.getValue();
        String status = cmbStatus.getValue() != null ? cmbStatus.getValue() : "Available";

        if (name.isEmpty() || contact.isEmpty() || specialization == null || specialization.isBlank()) {
            showAlert(Alert.AlertType.WARNING, "Full Name, Contact සහ Specialization අනිවාර්යයි.");
            return;
        }

        String techId = (lblTechId != null && lblTechId.getText() != null && !lblTechId.getText().isBlank())
                ? lblTechId.getText().trim()
                : technicianRepository.generateTechId();

        TechnicianDTO dto = new TechnicianDTO(techId, name, contact, specialization, status);
        boolean saved = technicianRepository.addTechnician(dto);

        if (!saved) {
            showAlert(Alert.AlertType.ERROR, "Technician database එකට save කරන්න බැරි වුණා.");
            return;
        }

        this.addedTechnicianDisplay = techId + " - " + name;
        showAlert(Alert.AlertType.INFORMATION, "Technician (" + techId + ") සාර්ථකව save වුණා.");
        closeWindow();
    }

    @FXML
    void handleCancel(ActionEvent event) {
        this.addedTechnicianDisplay = null;
        closeWindow();
    }

    private void closeWindow() {
        if (btnCancel != null && btnCancel.getScene() != null && btnCancel.getScene().getWindow() != null) {
            Stage stage = (Stage) btnCancel.getScene().getWindow();
            stage.close();
        }
    }

    private void showAlert(Alert.AlertType type, String message) {
        Alert alert = new Alert(type);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
