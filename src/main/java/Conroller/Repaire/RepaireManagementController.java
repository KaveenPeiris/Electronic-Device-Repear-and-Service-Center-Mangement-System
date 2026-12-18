package Conroller.Repaire;

import Model.entity.RepairEntity;
import Service.RepairService;
import Service.impl.RepairServiceImpl;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import scene.SceneManager;

import java.time.LocalDate;
import java.util.List;

public class RepaireManagementController {

    private final RepairService repairService = new RepairServiceImpl();
    private final ObservableList<RepairEntity> masterRepairList = FXCollections.observableArrayList();
    private FilteredList<RepairEntity> filteredRepairs;
    private RepairEntity selectedRepair;

    @FXML private Button btnDashboard;
    @FXML private Button btnCustomers;
    @FXML private Button btnDeviceIntake;
    @FXML private Button btnRepairMgmt;
    @FXML private Button btnSpareParts;
    @FXML private Button btnPartsAllocation;
    @FXML private Button btnInvoices;
    @FXML private Button btnHistory;
    @FXML private Button btnReports;
    @FXML private Button btnLogout;

    @FXML private Label lblRepairCount;
    @FXML private TextField txtSearch;
    @FXML private ComboBox<String> cmbFilterStatus;

    @FXML private TableView<RepairEntity> tblRepairs;
    @FXML private TableColumn<RepairEntity, String> colRepairId;
    @FXML private TableColumn<RepairEntity, String> colCustomer;
    @FXML private TableColumn<RepairEntity, String> colDevice;
    @FXML private TableColumn<RepairEntity, String> colTechnician;
    @FXML private TableColumn<RepairEntity, LocalDate> colReceivedDate;
    @FXML private TableColumn<RepairEntity, LocalDate> colEstDate;
    @FXML private TableColumn<RepairEntity, String> colStatus;

    @FXML private Label lblSelectedRepairId;
    @FXML private Label lblSummaryCustomerDevice;
    @FXML private Label lblSummaryFault;
    @FXML private ComboBox<String> cmbRepairStatus;
    @FXML private TextField txtServiceCharge;
    @FXML private TextField txtTechnician;
    @FXML private TextArea txtDiagnosis;
    @FXML private TextArea txtTechnicianNotes;

    @FXML private Button btnUpdateRepair;
    @FXML private Button btnClearSelection;
    @FXML private Button btnCancelRepair;

    @FXML
    public void initialize() {
        System.out.println("[RepaireManagementController] Initializing controller: " + this.getClass().getName());
        setupTableColumns();
        setupComboBoxes();
        setupFilters();
        setupSelectionListener();
        loadRepairs();
        clearSelectionState();
    }

    private void setupTableColumns() {
        if (colRepairId != null) {
            colRepairId.setCellValueFactory(cell -> new SimpleStringProperty(safeText(cell.getValue().getRepairId())));
        }
        if (colCustomer != null) {
            colCustomer.setCellValueFactory(cell -> new SimpleStringProperty(safeText(cell.getValue().getCustomerName())));
        }
        if (colDevice != null) {
            colDevice.setCellValueFactory(cell -> new SimpleStringProperty(safeText(cell.getValue().getDeviceInfo())));
        }
        if (colTechnician != null) {
            colTechnician.setCellValueFactory(cell -> new SimpleStringProperty(safeText(cell.getValue().getTechnician())));
        }
        if (colReceivedDate != null) {
            colReceivedDate.setCellValueFactory(cell -> new SimpleObjectProperty<>(cell.getValue().getReceiveDate()));
        }
        if (colEstDate != null) {
            colEstDate.setCellValueFactory(cell -> new SimpleObjectProperty<>(cell.getValue().getEstDate()));
        }
        if (colStatus != null) {
            colStatus.setCellValueFactory(cell -> new SimpleStringProperty(safeText(cell.getValue().getStatus())));
        }
    }

    private void setupComboBoxes() {
        ObservableList<String> statuses = FXCollections.observableArrayList(
                "Received",
                "Diagnosing",
                "In Progress",
                "Completed",
                "Cancelled"
        );

        if (cmbRepairStatus != null) {
            cmbRepairStatus.setItems(statuses);
        }

        if (cmbFilterStatus != null) {
            ObservableList<String> filterItems = FXCollections.observableArrayList("All");
            filterItems.addAll(statuses);
            cmbFilterStatus.setItems(filterItems);
            cmbFilterStatus.setValue("All");
        }
    }

    private void setupFilters() {
        filteredRepairs = new FilteredList<>(masterRepairList, p -> true);

        if (txtSearch != null) {
            txtSearch.textProperty().addListener((obs, oldVal, newVal) -> applyFilters());
        }
        if (cmbFilterStatus != null) {
            cmbFilterStatus.valueProperty().addListener((obs, oldVal, newVal) -> applyFilters());
        }
        if (tblRepairs != null) {
            tblRepairs.setItems(filteredRepairs);
        }
    }

    private void applyFilters() {
        String search = (txtSearch != null && txtSearch.getText() != null)
                ? txtSearch.getText().trim().toLowerCase()
                : "";
        String statusFilter = (cmbFilterStatus != null && cmbFilterStatus.getValue() != null)
                ? cmbFilterStatus.getValue()
                : "All";

        filteredRepairs.setPredicate(repair -> {
            if (repair == null) {
                return false;
            }

            boolean matchesStatus = "All".equalsIgnoreCase(statusFilter)
                    || (repair.getStatus() != null && repair.getStatus().equalsIgnoreCase(statusFilter));
            if (!matchesStatus) {
                return false;
            }

            if (search.isEmpty()) {
                return true;
            }

            return safeLower(repair.getRepairId()).contains(search)
                    || safeLower(repair.getCustomerName()).contains(search)
                    || safeLower(repair.getDeviceInfo()).contains(search)
                    || safeLower(repair.getTechnician()).contains(search);
        });

        updateCountLabel(filteredRepairs.size());
    }

    private void setupSelectionListener() {
        if (tblRepairs == null) {
            return;
        }
        tblRepairs.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                populateDetails(newVal);
            }
        });
    }

    private void loadRepairs() {
        try {
            List<RepairEntity> repairs = repairService.getAllRepairs();
            System.out.println("[RepaireManagementController] repairs loaded = " + (repairs == null ? -1 : repairs.size()));
            if (repairs != null) {
                masterRepairList.setAll(repairs);
            } else {
                masterRepairList.clear();
            }
            applyFilters();
        } catch (Exception e) {
            System.err.println("[RepaireManagementController] loadRepairs error: " + e.getMessage());
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Load Error", "Failed to load repairs: " + e.getMessage());
        }
    }

    private void populateDetails(RepairEntity repair) {
        selectedRepair = repair;

        if (lblSelectedRepairId != null) lblSelectedRepairId.setText(safeText(repair.getRepairId()));
        if (lblSummaryCustomerDevice != null) {
            lblSummaryCustomerDevice.setText(
                    "Customer: " + safeText(repair.getCustomerName())
                            + "  |  Device: " + safeText(repair.getDeviceInfo())
            );
        }
        if (lblSummaryFault != null) lblSummaryFault.setText("Reported Fault: " + safeText(repair.getReportFault()));
        if (cmbRepairStatus != null) cmbRepairStatus.setValue(repair.getStatus());
        if (txtServiceCharge != null) txtServiceCharge.setText(String.valueOf(repair.getServiceCharge()));
        if (txtTechnician != null) txtTechnician.setText(safeText(repair.getTechnician()));
        if (txtDiagnosis != null) txtDiagnosis.setText(safeText(repair.getDiagnosisDetails()));
        if (txtTechnicianNotes != null) txtTechnicianNotes.setText(safeText(repair.getTechnicianNotes()));
    }

    @FXML
    public void handleUpdateRepair(ActionEvent actionEvent) {
        if (selectedRepair == null) {
            showAlert(Alert.AlertType.WARNING, "No Selection", "Please select a repair row first.");
            return;
        }

        String status = (cmbRepairStatus != null) ? cmbRepairStatus.getValue() : null;
        if (status == null || status.isBlank()) {
            showAlert(Alert.AlertType.WARNING, "Missing Status", "Please select a Repair Status.");
            return;
        }

        double serviceCharge;
        try {
            String rawCharge = (txtServiceCharge != null && txtServiceCharge.getText() != null)
                    ? txtServiceCharge.getText().trim()
                    : "0";
            serviceCharge = Double.parseDouble(rawCharge);
            if (serviceCharge < 0) {
                showAlert(Alert.AlertType.WARNING, "Invalid Charge", "Service Charge cannot be negative.");
                return;
            }
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Invalid Input", "Service Charge must be a valid number.");
            return;
        }

        RepairEntity updated = new RepairEntity();
        updated.setRepairId(selectedRepair.getRepairId());
        updated.setCustomerName(selectedRepair.getCustomerName());
        updated.setDeviceInfo(selectedRepair.getDeviceInfo());
        updated.setReportFault(selectedRepair.getReportFault());
        updated.setReceiveDate(selectedRepair.getReceiveDate());
        updated.setEstDate(selectedRepair.getEstDate());
        updated.setStatus(status);
        updated.setServiceCharge(serviceCharge);
        updated.setTechnician(txtTechnician != null ? txtTechnician.getText() : "");
        updated.setDiagnosisDetails(txtDiagnosis != null ? txtDiagnosis.getText() : "");
        updated.setTechnicianNotes(txtTechnicianNotes != null ? txtTechnicianNotes.getText() : "");

        if (repairService.updateRepair(updated)) {
            String targetId = selectedRepair.getRepairId();
            showAlert(Alert.AlertType.INFORMATION, "Updated", "Repair " + targetId + " updated successfully.");
            loadRepairs();
            reselectRepairById(targetId);
        } else {
            showAlert(Alert.AlertType.ERROR, "Failed", "Could not update repair.");
        }
    }

    @FXML
    public void handleCancelRepair(ActionEvent actionEvent) {
        if (selectedRepair == null) {
            showAlert(Alert.AlertType.WARNING, "No Selection", "Please select a repair row to cancel.");
            return;
        }

        String targetId = selectedRepair.getRepairId();
        if (repairService.cancelRepair(targetId)) {
            showAlert(Alert.AlertType.INFORMATION, "Cancelled", "Repair " + targetId + " cancelled.");
            loadRepairs();
            clearSelectionState();
        } else {
            showAlert(Alert.AlertType.ERROR, "Failed", "Could not cancel repair " + targetId + ".");
        }
    }

    @FXML
    public void handleClearSelection(ActionEvent actionEvent) {
        clearSelectionState();
    }

    private void clearSelectionState() {
        selectedRepair = null;
        if (tblRepairs != null) tblRepairs.getSelectionModel().clearSelection();
        if (lblSelectedRepairId != null) lblSelectedRepairId.setText("None Selected");
        if (lblSummaryCustomerDevice != null) lblSummaryCustomerDevice.setText("Customer: -  |  Device: -");
        if (lblSummaryFault != null) lblSummaryFault.setText("Reported Fault: Select a repair from the table to view details.");
        if (cmbRepairStatus != null) cmbRepairStatus.getSelectionModel().clearSelection();
        if (txtServiceCharge != null) txtServiceCharge.clear();
        if (txtTechnician != null) txtTechnician.clear();
        if (txtDiagnosis != null) txtDiagnosis.clear();
        if (txtTechnicianNotes != null) txtTechnicianNotes.clear();
    }

    private void reselectRepairById(String repairId) {
        if (tblRepairs == null || repairId == null) {
            return;
        }
        for (RepairEntity repair : filteredRepairs) {
            if (repairId.equals(repair.getRepairId())) {
                tblRepairs.getSelectionModel().select(repair);
                populateDetails(repair);
                return;
            }
        }
    }

    private void updateCountLabel(int count) {
        if (lblRepairCount != null) {
            lblRepairCount.setText("Showing " + count + (count == 1 ? " Repair" : " Repairs"));
        }
    }

    private String safeText(String value) {
        return value == null ? "" : value;
    }

    private String safeLower(String value) {
        return value == null ? "" : value.toLowerCase();
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @FXML void handleLogout(ActionEvent event) { SceneManager.switchPage("/View/loginpage.fxml"); }
    @FXML void handleNavCustomers(ActionEvent event) { SceneManager.switchPage("/View/customermanagemet.fxml"); }
    @FXML void handleNavDashboard(ActionEvent event) { SceneManager.switchPage("/View/maindashbord.fxml"); }
    @FXML void handleNavDeviceIntake(ActionEvent event) { SceneManager.switchPage("/View/deviceIntake.fxml"); }
    @FXML void handleNavHistory(ActionEvent event) { SceneManager.switchPage("/View/repairehistory.fxml"); }
    @FXML void handleNavInvoices(ActionEvent event) { SceneManager.switchPage("/View/inoviceandpayament.fxml"); }
    @FXML void handleNavPartsAllocation(ActionEvent event) { SceneManager.switchPage("/View/partsallocation.fxml"); }
    @FXML void handleNavRepairMgmt(ActionEvent event) { SceneManager.switchPage("/View/repairemagement.fxml"); }
    @FXML void handleNavReports(ActionEvent event) { SceneManager.switchPage("/View/report.fxml"); }
    @FXML void handleNavSpareParts(ActionEvent event) { SceneManager.switchPage("/View/spereparts.fxml"); }
}