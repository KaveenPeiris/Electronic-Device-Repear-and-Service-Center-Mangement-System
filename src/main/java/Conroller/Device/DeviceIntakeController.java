package Conroller.Device;

import Model.dto.DeviceIntakeDTO;
import Model.entity.DeviceIntakeEntity;
import Model.entity.TechnicianEntity;
import Repository.CustomerRepository;
import Repository.DeviceIntakeRepository;
import Repository.TechnicianRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;
import scene.SceneManager;

import java.net.URL;
import java.time.LocalDate;
import java.util.List;
import java.util.ResourceBundle;

public class DeviceIntakeController implements Initializable {

    @FXML
    private Button btnAddTechnician;

    @FXML
    private Button btnClear;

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
    private Button btnRefreshId;

    @FXML
    private Button btnRegisterRepair;

    @FXML
    private Button btnRepairMgmt;

    @FXML
    private Button btnReports;

    @FXML
    private Button btnSpareParts;

    @FXML
    private ComboBox<String> cmbCustomer;

    @FXML
    private ComboBox<String> cmbDeviceType;

    @FXML
    private ComboBox<String> cmbTechnician;

    @FXML
    private TableColumn<DeviceIntakeDTO, Double> colCharge;

    @FXML
    private TableColumn<DeviceIntakeDTO, String> colCustomer;

    @FXML
    private TableColumn<DeviceIntakeDTO, String> colDevice;

    @FXML
    private TableColumn<DeviceIntakeDTO, LocalDate> colEstDate;

    @FXML
    private TableColumn<DeviceIntakeDTO, LocalDate> colReceived;

    @FXML
    private TableColumn<DeviceIntakeDTO, String> colRepairId;

    @FXML
    private TableColumn<DeviceIntakeDTO, String> colStatus;

    @FXML
    private TableColumn<DeviceIntakeDTO, String> colTechnician;

    @FXML
    private DatePicker dpEstCompletionDate;

    @FXML
    private DatePicker dpReceivedDate;

    @FXML
    private Label lblIntakeCount;

    @FXML
    private Label lblRepairIdBadge;

    @FXML
    private TableView<DeviceIntakeDTO> tblRepairs;

    @FXML
    private TextField txtBrand;

    @FXML
    private TextField txtModel;

    @FXML
    private TextField txtRepairId;

    @FXML
    private TextArea txtReportedFault;

    @FXML
    private TextField txtSerialNumber;

    @FXML
    private TextField txtServiceCharge;

    private final DeviceIntakeRepository deviceIntakeRepository = new DeviceIntakeRepository();
    private final CustomerRepository customerRepository = new CustomerRepository();
    private final TechnicianRepository technicianRepository = new TechnicianRepository();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        setupTableColumns();
        loadComboBoxes();
        refrechRepairId();
        loadRepairTable();
        updateIntakeCount();
    }

    private void updateIntakeCount() {
        if (lblIntakeCount != null) {
            lblIntakeCount.setText(String.valueOf(deviceIntakeRepository.deviceIntakeCount()));
        }
    }

    private void loadRepairTable() {
        List<DeviceIntakeEntity> entities = deviceIntakeRepository.getAllDeviceIntake();
        ObservableList<DeviceIntakeDTO> rows = FXCollections.observableArrayList();

        for (DeviceIntakeEntity e : entities) {
            rows.add(new DeviceIntakeDTO(
                    e.getRepairId(),
                    e.getCustomerId(),
                    e.getDeviceType(),
                    e.getBrand(),
                    e.getModel(),
                    e.getSerialNumber(),
                    e.getRevciveDate(),
                    e.getEstDate(),
                    e.getTechnician(),
                    e.getEstLKR(),
                    e.getReportFalt()
            ));
        }

        tblRepairs.setItems(rows);
    }

    private void refrechRepairId() {
        String nextId = deviceIntakeRepository.genareteId();
        if (txtRepairId != null) {
            txtRepairId.setText(nextId);
        }
        if (lblRepairIdBadge != null) {
            lblRepairIdBadge.setText(nextId);
        }
    }

    private void loadComboBoxes() {
        cmbDeviceType.setItems(FXCollections.observableArrayList(
                "Laptop", "Desktop", "Smartphone", "Tablet", "Printer", "Other"
        ));

        loadTechnicians();

        ObservableList<String> customerIds = FXCollections.observableArrayList();
        customerRepository.getAllCustomer().forEach(c -> customerIds.add(c.getId()));
        cmbCustomer.setItems(customerIds);
    }

    private void loadTechnicians() {
        ObservableList<String> techList = FXCollections.observableArrayList();
        for (TechnicianEntity tech : technicianRepository.getAllTechnicians()) {
            techList.add(tech.getTechId() + " - " + tech.getName());
        }
        cmbTechnician.setItems(techList);
    }

    private void setupTableColumns() {
        colRepairId.setCellValueFactory(new PropertyValueFactory<>("repairId"));
        colCustomer.setCellValueFactory(new PropertyValueFactory<>("customerId"));
        colDevice.setCellValueFactory(new PropertyValueFactory<>("deviceType"));
        colReceived.setCellValueFactory(new PropertyValueFactory<>("revciveDate"));
        colEstDate.setCellValueFactory(new PropertyValueFactory<>("estDate"));
        colTechnician.setCellValueFactory(new PropertyValueFactory<>("technician"));
        colCharge.setCellValueFactory(new PropertyValueFactory<>("estLKR"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("reportFalt"));
    }

    @FXML
    void handleClearForm(ActionEvent event) {
        txtBrand.clear();
        txtModel.clear();
        txtSerialNumber.clear();
        txtReportedFault.clear();
        txtServiceCharge.clear();
        dpReceivedDate.setValue(null);
        dpEstCompletionDate.setValue(null);
        cmbCustomer.getSelectionModel().clearSelection();
        cmbDeviceType.getSelectionModel().clearSelection();
        cmbTechnician.getSelectionModel().clearSelection();
        refrechRepairId();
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
        SceneManager.switchPage("/View/maindashbord.fxml");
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
    void handleRefreshRepairId(ActionEvent event) {
        refrechRepairId();
    }

    @FXML
    void handleRegisterRepair(ActionEvent event) {
        String repairId = (txtRepairId != null && txtRepairId.getText() != null)
                ? txtRepairId.getText().trim()
                : "";

        if (repairId.isEmpty()) {
            repairId = deviceIntakeRepository.genareteId();
            if (txtRepairId != null) {
                txtRepairId.setText(repairId);
            }
        }

        String customerId = cmbCustomer.getValue();
        String deviceType = cmbDeviceType.getValue();
        String brand = txtBrand.getText() != null ? txtBrand.getText().trim() : "";
        String model = txtModel.getText() != null ? txtModel.getText().trim() : "";
        String serialNumber = txtSerialNumber.getText() != null ? txtSerialNumber.getText().trim() : "";
        LocalDate receivedDate = dpReceivedDate.getValue();
        LocalDate estDate = dpEstCompletionDate.getValue();
        String technician = cmbTechnician.getValue();
        String chargeText = txtServiceCharge.getText() != null ? txtServiceCharge.getText().trim() : "";
        String reportFault = txtReportedFault.getText() != null ? txtReportedFault.getText().trim() : "";

        if (customerId == null || deviceType == null) {
            showAlert(Alert.AlertType.WARNING, "Customer සහ Device Type අනිවාර්යයි.");
            return;
        }

        double estLkr = 0.0;
        if (!chargeText.isEmpty()) {
            try {
                estLkr = Double.parseDouble(chargeText);
            } catch (NumberFormatException e) {
                showAlert(Alert.AlertType.ERROR, "Service Charge එකට වලංගු number එකක් ඇතුළත් කරන්න.");
                return;
            }
        }

        DeviceIntakeDTO dto = new DeviceIntakeDTO(
                repairId,
                customerId,
                deviceType,
                brand,
                model,
                serialNumber,
                receivedDate,
                estDate,
                technician,
                estLkr,
                reportFault
        );

        boolean isSaved = deviceIntakeRepository.addDeviceIntake(dto);
        if (isSaved) {
            showAlert(Alert.AlertType.INFORMATION, "Repair record එක සාර්ථකව save වුණා.");
            loadRepairTable();
            updateIntakeCount();
            handleClearForm(null);
        } else {
            showAlert(Alert.AlertType.ERROR, "Repair record එක save කරන්න බැරි වුණා.");
        }
    }

    @FXML
    public void handleAddTechnician(ActionEvent actionEvent) {
        try {
            URL fxmlUrl = getClass().getResource("/View/addTechnician.fxml");
            if (fxmlUrl == null) {
                fxmlUrl = getClass().getResource("/View/viewTechnician.fxml");
            }
            if (fxmlUrl == null) {
                showAlert(Alert.AlertType.ERROR, "addTechnician.fxml file එක /View/ folder එකේ හමුවුණේ නැහැ. Project එක Rebuild කරන්න.");
                return;
            }

            FXMLLoader loader = new FXMLLoader(fxmlUrl);
            Parent root = loader.load();

            ViewTechnicianController popupController = loader.getController();

            Stage popupStage = new Stage();
            popupStage.setTitle("Add Technician");
            popupStage.initModality(Modality.APPLICATION_MODAL);
            if (btnAddTechnician != null && btnAddTechnician.getScene() != null) {
                popupStage.initOwner(btnAddTechnician.getScene().getWindow());
            }
            popupStage.setResizable(false);
            popupStage.setScene(new Scene(root));
            popupStage.showAndWait();

            if (popupController != null) {
                String newTech = popupController.getAddedTechnicianDisplay();
                if (newTech != null && !newTech.isBlank()) {
                    loadTechnicians();
                    cmbTechnician.setValue(newTech);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Add Technician window එක open කරන්න බැරි වුණා:\n" + e.getMessage());
        }
    }

    private void showAlert(Alert.AlertType type, String message) {
        Alert alert = new Alert(type);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}