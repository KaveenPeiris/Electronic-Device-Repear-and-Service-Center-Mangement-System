package Conroller.Customer;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import scene.SceneManager;

public class CustomerController {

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
    void btnAddCustomerOnAction(ActionEvent event) {
        String name = txtFullName.getText();
        String email =txtEmail.getText();
        String phoneno = txtPhoneNo.getText();
        String  address = txtAddress.getText();

    }

    @FXML
    void btnAutoGenerateIdOnAction(ActionEvent event) {


    }

    @FXML
    void btnClearFormOnAction(ActionEvent event) {

    }

    @FXML
    void btnDeleteCustomerOnAction(ActionEvent event) {

    }

    @FXML
    void btnDeviceIntakeOnAction(ActionEvent event) {
        SceneManager.switchPage("/View/deviceIntake.fxml");

    }

    @FXML
    void btnHistoryOnAction(ActionEvent event) {
        SceneManager.switchPage("/View/repairehistory.fxml");

    }

    @FXML
    void btnInvoicesOnAction(ActionEvent event) {
        SceneManager.switchPage("/View/inoviceandpayament.fxml");


    }

    @FXML
    void btnLogoutOnAction(ActionEvent event) {
        SceneManager.switchPage("/View/loginpage.fxml");

    }

    @FXML
    void btnPartsAllocationOnAction(ActionEvent event) {
        SceneManager.switchPage("/View/partsallocation.fxml");

    }

    @FXML
    void btnRepairMgmtOnAction(ActionEvent event) {
        SceneManager.switchPage("/View/repairemagement.fxml");
    }

    @FXML
    void btnReportsOnAction(ActionEvent event) {
        SceneManager.switchPage("/View/report.fxml");
    }

    @FXML
    void btnSparePartsOnAction(ActionEvent event) {
        SceneManager.switchPage("/View/spereparts.fxml");
    }

    @FXML
    void btnUpdateCustomerOnAcation(ActionEvent event) {
        SceneManager.switchPage("");

    }

    @FXML
    void handleNavCustomers(ActionEvent event) {

    }

    @FXML
    void handleNavDashboard(ActionEvent event) {

    }

}
