package Conroller.Parts;

import Model.dto.PartsAllocationDTO;
import Repository.PartsAllocationRepository;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import scene.SceneManager;

public class PartsAllocationController {

    @FXML
    private Button btnAddCustomer;

    @FXML
    private Button btnAutoId;

    @FXML
    private Button btnClearForm;

    @FXML
    private Button btnCustomers;

    @FXML
    private Button btnDashboard;

    @FXML
    private Button btnDelete;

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
    private Button btnRepairMgmt;

    @FXML
    private Button btnReports;

    @FXML
    private Button btnSpareParts;

    @FXML
    private Button btnUpdate;

    @FXML
    private TableColumn<?, ?> colAddress;

    @FXML
    private TableColumn<?, ?> colCustomerId;

    @FXML
    private TableColumn<?, ?> colEmail;

    @FXML
    private TableColumn<?, ?> colFullName;

    @FXML
    private TableColumn<?, ?> colPhoneNo;

    @FXML
    private Label lblTotalCustomers;

    @FXML
    private TableView<?> tblCustomers;

    @FXML
    private TextArea txtAddress;

    @FXML
    private TextField txtCustomerId;

    @FXML
    private TextField txtEmail;

    @FXML
    private TextField txtFullName;

    @FXML
    private TextField txtPhoneNo;

    @FXML
    private TextField txtSearch;

    @FXML
    void handleAddCustomer(ActionEvent event) {

    }

    @FXML
    void handleAutoGenerateId(ActionEvent event) {

    }

    @FXML
    void handleClearForm(ActionEvent event) {
        if(cmbSparePart != null)cmbSparePart.getSelectionModel().clearSelection();
        if (txtRequestedQty != null) txtRequestedQty.clear();
        crrentUnitPrice = 0.0;
        crrentAvailableStock = 0;

        if (lblAvailableStock !=null) lblAvailbleStock.setText("0 units");
        if(lblUnitPrice !=null) lblUnitPrice.setText("LKR 0.00");
        if (lblLineTotalPreview !=null) lblTotalPreview.setText("LKR 0.00");

    }



    @FXML
    void handleDeleteCustomer(ActionEvent event) {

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
    void handleUpdateCustomer(ActionEvent event) {

    }

    public void handleSelectRepair(ActionEvent actionEvent) {
        loadAllocatedPartsForSelectedRepair();

    }

    public void handleSelectPart(ActionEvent actionEvent) {
    }

    public void handleAddPartAllocation(ActionEvent actionEvent) {
        String selectedRepair = (cmbActiveRepair != null) ? cmbActiveRepair.getValue() : null;
        String selectedPart = (cmbSparePart !=null) ? cmbSparePart.getValue() : null;

        (selectedRepair == null || selectedRepair.isBlank()){
            showAlert(Alert.AlertType.WARNING,"Validation","Please select an active repair.");
            return;
        }
        if (selectedRepair == null || selectedRepair.isBlank()){
            showAlert(Alert.AlertType.WARNING,"Validation","Please select a spare part.");
            return;
        }
        int requestedQty;

        try {
            requestedQty = Integer.parseInt(txtRequestQty.getText().trim());
            if (requestedQty > currentAvailableStock){
                showAlert(Alert.AlertType.WARNING,"Insufficent Stock" , "Requested quantity exceeds available stock.");
                return;
            }
            String repairId = selectedRepair.split("")[0].trim();
            String partId = selectedPart.split("")[0].trim();

            PartsAllocationDTO dto = new PartsAllocationDTO();
            dto.setRepairId(repairId);
            dto.setPartId(partId);
            dto.setQuantity(requestedQty);

            boolean success = PartsAllocationRepository.allocatePart(dto);
            if (success){
                showAlert(Alert.AlertType.INFORMATION,"Success","Spare part allocated and stock updated.");
                loadAllocatedPartsForSelectedRepair();
                loadSpareParts();
                txtRequestQty.clear();
                updateLineTotalPreview();
            }else {
                showAlert(Alert.AlertType.ERROR,"Faild","Could not allocate spare part.");
            }
        }


    }

    public void handleRemoveAllocation(ActionEvent actionEvent) {
        if (tblAllocatedParts == null) return;
        PartsAllocationDTO selected = tblAllocatedParts.getSelectionModel().getSelectedItem();
        return;
    }
    boolean removed = PartsAllocationRepository.removeAllocation(selected.getAllocationId());
        if(removed){
            showAlert(Alert.AlertType.INFORMATION,"Removed","Allocation removed and stock restored.");

    }  else {
            showAlert(Alert.AlertType.ERROR,"Faild","Could not remove selected allocation.");
    }
   private void showAlert(Alert.AlertType,String title,String message){
            Alert alert = new Alert(type);
            alert.setTitle(title);
            alert.setHeaderText(null);
            alert.setContentText(message);
            alert.showAndWait();
   }

}