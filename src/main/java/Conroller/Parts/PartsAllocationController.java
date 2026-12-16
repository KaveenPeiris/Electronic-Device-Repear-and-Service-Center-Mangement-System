package Conroller.Parts;

import Model.dto.PartsAllocationDTO;
import Repository.PartsAllocationRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import scene.SceneManager;

import java.net.URL;
import java.util.ResourceBundle;

public class PartsAllocationController implements Initializable {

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
    private ComboBox<String> cmbActiveRepair;

    @FXML
    private ComboBox<String> cmbSparePart;

    @FXML
    private TextField txtRequestedQty;

    @FXML
    private Label lblAvailableStock;

    @FXML
    private Label lblUnitPrice;

    @FXML
    private Label lblLineTotalPreview;

    @FXML
    private Label lblTotalPartsCost;

    @FXML
    private Label lblHeaderTotalCost;

    @FXML
    private Label lblAllocatedCount;

    @FXML
    private TableView<PartsAllocationDTO> tblAllocatedParts;

    @FXML
    private TableColumn<PartsAllocationDTO, String> colAllocationId;

    @FXML
    private TableColumn<PartsAllocationDTO, String> colPartId;

    @FXML
    private TableColumn<PartsAllocationDTO, String> colPartName;

    @FXML
    private TableColumn<PartsAllocationDTO, Double> colUnitPrice;

    @FXML
    private TableColumn<PartsAllocationDTO, Integer> colQuantity;

    @FXML
    private TableColumn<PartsAllocationDTO, Double> colLineTotal;

    private final PartsAllocationRepository partsAllocationRepository = new PartsAllocationRepository();
    private final ObservableList<PartsAllocationDTO> allocationList = FXCollections.observableArrayList();

    private double currentUnitPrice = 0.0;
    private int currentAvailableStock = 0;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        setupTableColumns();
        setupQtyListener();
        loadActiveRepairs();
        loadSpareParts();
    }

    private void setupTableColumns() {
        if (colAllocationId != null) {
            colAllocationId.setCellValueFactory(new PropertyValueFactory<>("allocationId"));
        }
        if (colPartId != null) {
            colPartId.setCellValueFactory(new PropertyValueFactory<>("partId"));
        }
        if (colPartName != null) {
            colPartName.setCellValueFactory(new PropertyValueFactory<>("partName"));
        }
        if (colUnitPrice != null) {
            colUnitPrice.setCellValueFactory(new PropertyValueFactory<>("recordedPrice"));
        }
        if (colQuantity != null) {
            colQuantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        }
        if (colLineTotal != null) {
            colLineTotal.setCellValueFactory(new PropertyValueFactory<>("lineTotal"));
        }
        if (tblAllocatedParts != null) {
            tblAllocatedParts.setItems(allocationList);
        }
    }

    private void setupQtyListener() {
        if (txtRequestedQty != null) {
            txtRequestedQty.textProperty().addListener((obs, oldVal, newVal) -> updateLineTotalPreview());
        }
    }

    private void loadActiveRepairs() {
        if (cmbActiveRepair == null) {
            return;
        }
        ObservableList<String> repairs = FXCollections.observableArrayList();
        cmbActiveRepair.setItems(repairs);
    }

    private void loadSpareParts() {
        if (cmbSparePart == null) {
            return;
        }
        ObservableList<String> parts = FXCollections.observableArrayList();
        cmbSparePart.setItems(parts);
    }

    @FXML
    void handleAddCustomer(ActionEvent event) {
    }

    @FXML
    void handleAutoGenerateId(ActionEvent event) {
    }

    @FXML
    void handleClearForm(ActionEvent event) {
        if (cmbSparePart != null) {
            cmbSparePart.getSelectionModel().clearSelection();
        }
        if (txtRequestedQty != null) {
            txtRequestedQty.clear();
        }
        currentUnitPrice = 0.0;
        currentAvailableStock = 0;

        if (lblAvailableStock != null) {
            lblAvailableStock.setText("0 units");
        }
        if (lblUnitPrice != null) {
            lblUnitPrice.setText("LKR 0.00");
        }
        if (lblLineTotalPreview != null) {
            lblLineTotalPreview.setText("LKR 0.00");
        }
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
        String selectedPart = (cmbSparePart != null) ? cmbSparePart.getValue() : null;
        if (selectedPart == null || selectedPart.isBlank()) {
            currentUnitPrice = 0.0;
            currentAvailableStock = 0;
            if (lblAvailableStock != null) {
                lblAvailableStock.setText("0 units");
            }
            if (lblUnitPrice != null) {
                lblUnitPrice.setText("LKR 0.00");
            }
            updateLineTotalPreview();
            return;
        }
        updateLineTotalPreview();
    }

    public void handleAddPartAllocation(ActionEvent actionEvent) {
        String selectedRepair = (cmbActiveRepair != null) ? cmbActiveRepair.getValue() : null;
        String selectedPart = (cmbSparePart != null) ? cmbSparePart.getValue() : null;

        if (selectedRepair == null || selectedRepair.isBlank()) {
            showAlert(Alert.AlertType.WARNING, "Validation", "Please select an active repair.");
            return;
        }
        if (selectedPart == null || selectedPart.isBlank()) {
            showAlert(Alert.AlertType.WARNING, "Validation", "Please select a spare part.");
            return;
        }

        int requestedQty;
        try {
            if (txtRequestedQty == null || txtRequestedQty.getText() == null) {
                showAlert(Alert.AlertType.WARNING, "Validation", "Please enter a valid number for quantity.");
                return;
            }
            requestedQty = Integer.parseInt(txtRequestedQty.getText().trim());
            if (requestedQty <= 0) {
                showAlert(Alert.AlertType.WARNING, "Validation", "Quantity must be greater than 0.");
                return;
            }
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.WARNING, "Validation", "Please enter a valid number for quantity.");
            return;
        }

        if (requestedQty > currentAvailableStock) {
            showAlert(Alert.AlertType.WARNING, "Insufficient Stock", "Requested quantity exceeds available stock.");
            return;
        }

        String repairId = selectedRepair.split(" ")[0].trim();
        String partId = selectedPart.split(" ")[0].trim();

        PartsAllocationDTO dto = new PartsAllocationDTO();
        dto.setRepairId(repairId);
        dto.setPartId(partId);
        dto.setQuantity(requestedQty);

        boolean success = partsAllocationRepository.allocatePart(dto);
        if (success) {
            showAlert(Alert.AlertType.INFORMATION, "Success", "Spare part allocated and stock updated.");
            loadAllocatedPartsForSelectedRepair();
            loadSpareParts();
            if (txtRequestedQty != null) {
                txtRequestedQty.clear();
            }
            updateLineTotalPreview();
        } else {
            showAlert(Alert.AlertType.ERROR, "Failed", "Could not allocate spare part.");
        }
    }

    public void handleRemoveAllocation(ActionEvent actionEvent) {
        if (tblAllocatedParts == null) {
            return;
        }
        PartsAllocationDTO selected = tblAllocatedParts.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert(Alert.AlertType.WARNING, "Selection Required", "Please select an allocated " +
                    "part row to remove.");
            return;
        }

        boolean removed = partsAllocationRepository.removeAllocation(selected.getAllocationId());
        if (removed) {
            showAlert(Alert.AlertType.INFORMATION, "Removed", "Allocation removed and stock restored.");
            loadAllocatedPartsForSelectedRepair();
            loadSpareParts();
        } else {
            showAlert(Alert.AlertType.ERROR, "Failed", "Could not remove selected allocation.");
        }
    }

    private void loadAllocatedPartsForSelectedRepair() {
        String selectedRepair = (cmbActiveRepair != null) ? cmbActiveRepair.getValue() : null;
        if (selectedRepair == null || selectedRepair.isBlank()) {
            allocationList.clear();
            updateTotals();
            return;
        }
        String repairId = selectedRepair.split(" ")[0].trim();
        allocationList.setAll(partsAllocationRepository.getAllocationByRepairId(repairId));
        updateTotals();
    }

    private void updateLineTotalPreview() {
        if (lblLineTotalPreview == null || txtRequestedQty == null) {
            return;
        }
        try {
            int qty = Integer.parseInt(txtRequestedQty.getText().trim());
            lblLineTotalPreview.setText(qty > 0 ? String.format("LKR %.2f", currentUnitPrice * qty) : "LKR 0.00");
        } catch (NumberFormatException e) {
            lblLineTotalPreview.setText("LKR 0.00");
        }
    }

    private void updateTotals() {
        double total = 0.0;
        for (PartsAllocationDTO item : allocationList) {
            total += item.getLineTotal();
        }
        String formatted = String.format("LKR %.2f", total);
        if (lblTotalPartsCost != null) {
            lblTotalPartsCost.setText(formatted);
        }
        if (lblHeaderTotalCost != null) {
            lblHeaderTotalCost.setText("Parts Total: " + formatted);
        }
        if (lblAllocatedCount != null) {
            lblAllocatedCount.setText(allocationList.size() + " Item(s)");
        }
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}