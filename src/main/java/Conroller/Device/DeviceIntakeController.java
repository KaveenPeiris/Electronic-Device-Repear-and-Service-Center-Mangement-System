package Conroller.Device;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import scene.SceneManager;

public class DeviceIntakeController {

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
    private ComboBox<?> cmbCustomer;

    @FXML
    private ComboBox<?> cmbDeviceType;

    @FXML
    private ComboBox<?> cmbTechnician;

    @FXML
    private TableColumn<?, ?> colCharge;

    @FXML
    private TableColumn<?, ?> colCustomer;

    @FXML
    private TableColumn<?, ?> colDevice;

    @FXML
    private TableColumn<?, ?> colEstDate;

    @FXML
    private TableColumn<?, ?> colReceived;

    @FXML
    private TableColumn<?, ?> colRepairId;

    @FXML
    private TableColumn<?, ?> colStatus;

    @FXML
    private TableColumn<?, ?> colTechnician;

    @FXML
    private DatePicker dpEstCompletionDate;

    @FXML
    private DatePicker dpReceivedDate;

    @FXML
    private Label lblIntakeCount;

    @FXML
    private Label lblRepairIdBadge;

    @FXML
    private TableView<?> tblRepairs;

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

    @FXML
    void handleClearForm(ActionEvent event) {
        txtRepairId.clear();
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
    void handleRefreshRepairId(ActionEvent event) {
    }

    @FXML
    void handleRegisterRepair(ActionEvent event) {
    }
}