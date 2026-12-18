package Conroller.Repaire;

import Model.entity.RepairEntity;
import Service.RepairService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import scene.SceneManager;

import java.util.List;

public class RepaireManagementController {

    @FXML
    private Button btnAddAllocation;

    @FXML
    private Button btnClearForm;

    @FXML
    private Button btnCustomers;

    @FXML
    private Button btnDashboard;

    @FXML
    private Button btnDeviceIntake;

    @FXML
    private Button btnHistory;

    @FXML
    private Button btnInvoices;

    @FXML
    private Button btnLogout;

    @FXML
    private Button btnPartsAllocation;

    @FXML
    private Button btnRemoveAllocation;

    @FXML
    private Button btnRepairMgmt;

    @FXML
    private Button btnReports;

    @FXML
    private Button btnSpareParts;

    @FXML
    private ComboBox<?> cmbActiveRepair;

    @FXML
    private ComboBox<?> cmbSparePart;

    @FXML
    private TableColumn<?, ?> colAllocationId;

    @FXML
    private TableColumn<?, ?> colLineTotal;

    @FXML
    private TableColumn<?, ?> colPartId;

    @FXML
    private TableColumn<?, ?> colPartName;

    @FXML
    private TableColumn<?, ?> colQuantity;

    @FXML
    private TableColumn<?, ?> colUnitPrice;

    @FXML
    private Label lblAllocatedCount;

    @FXML
    private Label lblAvailableStock;

    @FXML
    private Label lblHeaderTotalCost;

    @FXML
    private Label lblLineTotalPreview;

    @FXML
    private Label lblRepairDetails;

    @FXML
    private Label lblRepairStatusBadge;

    @FXML
    private Label lblSelectedRepairLabel;

    @FXML
    private Label lblTotalPartsCost;

    @FXML
    private Label lblUnitPrice;

    @FXML
    private TableView<?> tblAllocatedParts;

    @FXML
    private TextField txtRequestedQty;

    private void initalize(){
        loadActiveRepairs();
        clearRepairDetails();
    }

    private void loadActiveRepairs(){
        List<RepairEntity> activeRepairs = RepairService.getActiveRepairs();
        ObservableList<String> items = FXCollections.observableArrayList();

        for (RepairEntity repair : activeRepairs){
            items.add(repair.getRepairId()+"-"+repair.getCustomerName()+"("+repair.getDeviceInfo() +")");
        }
        cmbActiveRepair.setItems(items);
    }

    private String extractRepairId(String comboValue){
        if (comboValue == null || comboValue.isBlank()){
            return null;
        }
        return comboValue.contains("-") ? comboValue.split("-")[0].trim() : comboValue.trim();
    }




    @FXML
    void handleAddPartAllocation(ActionEvent event) {
        if (selectedRepair == null) {
            showAlert(Alert.AlertType.WARNING, "No Repair Selected", "Please select an active repair first.");
            return;
        }

        if (cmbSparePart.getValue() == null || cmbSparePart.getValue().isBlank()) {
            showAlert(Alert.AlertType.WARNING, "No Part Selected", "Please select a spare part.");
            return;
        }

        try {
            int qty = Integer.parseInt(txtRequestedQty.getText().trim());
            if (qty <= 0) {
                showAlert(Alert.AlertType.WARNING, "Invalid Quantity", "Quantity must be greater than 0.");
                return;
            }

        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Invalid Input", "Requested quantity must be a valid whole number.");
        }
    }

    @FXML
    void handleClearForm(ActionEvent event) {
        cmbSparePart.getSelectionModel().clearSelection();
        txtRequestedQty.clear();
        lblAvailableStock.setText("-");
        lblUnitPrice.setText("0.00");
        lblLineTotalPreview.setText("0.00");
    }

    @FXML
    void handleLogout(ActionEvent event) {
        SceneManager.switchPage("/View/loginpage.fxml");
    }

    @FXML
    void handleNavCustomers(ActionEvent event) {
        SceneManager.switchPage("/View/customermanagemet.fxml");
    }

    @FXML
    void handleNavDashboard(ActionEvent event) {
        SceneManager.switchPage("/View/dashboard.fxml");
    }

    @FXML
    void handleNavDeviceIntake(ActionEvent event) {
        SceneManager.switchPage("/View/deviceIntake.fxml");
    }

    @FXML
    void handleNavHistory(ActionEvent event) {
        SceneManager.switchPage("/View/repairehistory.fxml");
    }

    @FXML
    void handleNavInvoices(ActionEvent event) {
        SceneManager.switchPage("/View/inoviceandpayament.fxml");
    }

    @FXML
    void handleNavPartsAllocation(ActionEvent event) {
        SceneManager.switchPage("/View/partsallocation.fxml");
    }

    @FXML
    void handleNavRepairMgmt(ActionEvent event) {
        SceneManager.switchPage("/View/repairemagement.fxml");
    }

    @FXML
    void handleNavReports(ActionEvent event) {
        SceneManager.switchPage("/View/report.fxml");
    }

    @FXML
    void handleNavSpareParts(ActionEvent event) {
        SceneManager.switchPage("/View/spereparts.fxml");
    }

    @FXML
    void handleRemoveAllocation(ActionEvent event) {

    }

    @FXML
    void handleSelectPart(ActionEvent event) {
        String repairId = extractRepairId(cmbActiveRepair.getValue());
        if (repairId == null) {
            clearRepairDetails();
            return;
        }

        selectedRepair = repairService.getRepairById(repairId);
        if (selectedRepair != null) {
            lblSelectedRepairLabel.setText(selectedRepair.getRepairId());
            lblRepairDetails.setText("Customer: " + selectedRepair.getCustomerName()
                    + " | Device: " + selectedRepair.getDeviceInfo()
                    + " | Fault: " + selectedRepair.getReportFault());
            lblRepairStatusBadge.setText(selectedRepair.getStatus());
        } else {
            clearRepairDetails();
        }
    }

    }

    @FXML
    void handleSelectRepair(ActionEvent event) {

    }

    public void handleCancelRepair(ActionEvent actionEvent) {

    }

    public void handleUpdateRepair(ActionEvent actionEvent) {
    }

    public void handleClearSelection(ActionEvent actionEvent) {
    }

private void showAlert(Alert.AlertType type, String title, String message) {
    Alert alert = new Alert(type);
    alert.setTitle(title);
    alert.setHeaderText(null);
    alert.setContentText(message);
    alert.showAndWait();
}
}