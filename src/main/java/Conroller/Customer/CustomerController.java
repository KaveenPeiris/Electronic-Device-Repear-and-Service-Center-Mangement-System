package Conroller.Customer;

import Model.dto.CustomerDTO;
import Service.CustomerService;
import Service.impl.CustomerServiceImpl;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import scene.SceneManager;

import java.net.URL;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;

public class CustomerController implements Initializable {

    CustomerService customerService = new CustomerServiceImpl();
    ObservableList<CustomerDTO> customerList = FXCollections.observableArrayList();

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
    private TableColumn<CustomerDTO, String> colAddress;

    @FXML
    private TableColumn<CustomerDTO, String> colCustomerId;

    @FXML
    private TableColumn<CustomerDTO, String> colEmail;

    @FXML
    private TableColumn<CustomerDTO, String> colFullName;

    @FXML
    private TableColumn<CustomerDTO, String> colPhoneNo;

    @FXML
    private Label lblTotalCustomers;

    @FXML
    private TableView<CustomerDTO> tblCustomers;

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

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        colCustomerId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colFullName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colPhoneNo.setCellValueFactory(new PropertyValueFactory<>("contact"));
        colAddress.setCellValueFactory(new PropertyValueFactory<>("address"));

        tblCustomers.setItems(customerList);

        loadCustomerTable();
        setNextCustomerId();

        tblCustomers.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, selectedCustomer) -> {
            if (selectedCustomer != null) {
                txtCustomerId.setText(selectedCustomer.getId());
                txtFullName.setText(selectedCustomer.getName());
                txtEmail.setText(selectedCustomer.getEmail());
                txtPhoneNo.setText(selectedCustomer.getContact());
                txtAddress.setText(selectedCustomer.getAddress());
            }
        });

        if (txtSearch != null) {
            txtSearch.textProperty().addListener((obs, oldText, newText) -> handleSearch(newText));
        }
    }

    @FXML
    void btnAddCustomerOnAction(ActionEvent event) {
        String id = txtCustomerId.getText();
        String name = txtFullName.getText();
        String email = txtEmail.getText();
        String contact = txtPhoneNo.getText();
        String address = txtAddress.getText();

        if (isBlank(id) || isBlank(name) || isBlank(email) || isBlank(contact) || isBlank(address)) {
            new Alert(Alert.AlertType.WARNING, "Fill the Required Fields").show();
            return;
        }

        CustomerDTO customerDTO = new CustomerDTO(
                id.trim(),
                name.trim(),
                email.trim(),
                contact.trim(),
                address.trim()
        );

        boolean isAdded = customerService.addCustomer(customerDTO);

        if (isAdded) {
            new Alert(Alert.AlertType.INFORMATION, "Customer Add Successfully....!").show();
            clearFormFields();
            loadCustomerTable();
            setNextCustomerId();
        } else {
            new Alert(Alert.AlertType.ERROR, "Customer Not Add Error..!").show();
        }
    }

    @FXML
    void btnUpdateCustomerOnAcation(ActionEvent event) {
        String id = txtCustomerId.getText();
        String name = txtFullName.getText();
        String email = txtEmail.getText();
        String contact = txtPhoneNo.getText();
        String address = txtAddress.getText();

        if (isBlank(id) || isBlank(name) || isBlank(email) || isBlank(contact) || isBlank(address)) {
            new Alert(Alert.AlertType.WARNING, "Select a customer or fill all required fields to update").show();
            return;
        }

        CustomerDTO customerDTO = new CustomerDTO(
                id.trim(),
                name.trim(),
                email.trim(),
                contact.trim(),
                address.trim()
        );

        boolean isUpdated = customerService.updateCustomer(customerDTO);

        if (isUpdated) {
            new Alert(Alert.AlertType.INFORMATION, "Customer Updated Successfully....!").show();
            clearFormFields();
            loadCustomerTable();
            setNextCustomerId();
        } else {
            new Alert(Alert.AlertType.ERROR, "Customer Not Updated Error..!").show();
        }
    }

    @FXML
    void btnDeleteCustomerOnAction(ActionEvent event) {
        String id = txtCustomerId.getText();
        if (isBlank(id)) {
            new Alert(Alert.AlertType.WARNING, "Select or enter a Customer ID to delete").show();
            return;
        }

        Alert confirmAlert = new Alert(
                Alert.AlertType.CONFIRMATION,
                "Are you sure you want to delete customer " + id.trim() + "?"
        );
        Optional<ButtonType> result = confirmAlert.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.OK) {
            boolean isDeleted = customerService.deleteCustomer(id.trim());

            if (isDeleted) {
                new Alert(Alert.AlertType.INFORMATION, "Customer Deleted Successfully....!").show();
                clearFormFields();
                loadCustomerTable();
                setNextCustomerId();
            } else {
                new Alert(Alert.AlertType.ERROR, "Customer Not Deleted Error..!").show();
            }
        }
    }

    @FXML
    void btnAutoGenerateIdOnAction(ActionEvent event) {
        setNextCustomerId();
    }

    @FXML
    void btnClearFormOnAction(ActionEvent event) {
        clearFormFields();
        setNextCustomerId();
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
    void handleNavCustomers(ActionEvent event) {
        loadCustomerTable();
    }

    @FXML
    void handleNavDashboard(ActionEvent event) {
        SceneManager.switchPage("/View/maindashbord.fxml");
    }

    private void handleSearch(String query) {
        customerList.clear();
        if (isBlank(query)) {
            loadCustomerTable();
            return;
        }
        List<CustomerDTO> results = customerService.searchCustomers(query.trim());
        if (results != null) {
            customerList.addAll(results);
        }
        updateCustomerCountLabel();
    }

    private void loadCustomerTable() {
        customerList.clear();
        List<CustomerDTO> all = customerService.getAllCustomers();
        if (all != null) {
            customerList.addAll(all);
        }
        updateCustomerCountLabel();
    }

    private void setNextCustomerId() {
        String nextId = customerService.genarateId();
        if (nextId != null && !nextId.isEmpty()) {
            txtCustomerId.setText(nextId);
        }
    }

    private void updateCustomerCountLabel() {
        if (lblTotalCustomers != null) {
            lblTotalCustomers.setText(String.valueOf(customerList.size()));
        }
    }

    private void clearFormFields() {
        txtFullName.clear();
        txtEmail.clear();
        txtPhoneNo.clear();
        txtAddress.clear();
        tblCustomers.getSelectionModel().clearSelection();
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}