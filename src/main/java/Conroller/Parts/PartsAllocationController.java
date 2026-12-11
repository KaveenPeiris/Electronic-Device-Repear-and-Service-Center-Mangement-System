package Conroller.Parts;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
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
    }

    public void handleSelectPart(ActionEvent actionEvent) {
    }

    public void handleAddPartAllocation(ActionEvent actionEvent) {
    }

    public void handleRemoveAllocation(ActionEvent actionEvent) {
    }
}