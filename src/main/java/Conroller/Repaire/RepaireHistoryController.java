package Conroller.Repaire;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class RepaireHistoryController {

    @FXML
    private Button btnClearSelection;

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
    private Button btnRepairMgmt;

    @FXML
    private Button btnReports;

    @FXML
    private Button btnSpareParts;

    @FXML
    private ComboBox<?> cmbStatusFilter;

    @FXML
    private TableColumn<?, ?> colCustomer;

    @FXML
    private TableColumn<?, ?> colDetailPartName;

    @FXML
    private TableColumn<?, ?> colDetailQty;

    @FXML
    private TableColumn<?, ?> colDetailTotal;

    @FXML
    private TableColumn<?, ?> colDevice;

    @FXML
    private TableColumn<?, ?> colGrandTotal;

    @FXML
    private TableColumn<?, ?> colReceivedDate;

    @FXML
    private TableColumn<?, ?> colRepairId;

    @FXML
    private TableColumn<?, ?> colStatus;

    @FXML
    private TableColumn<?, ?> colTechnician;

    @FXML
    private Label lblDetailBadge;

    @FXML
    private Label lblDetailCustomerDevice;

    @FXML
    private Label lblDetailGrandTotal;

    @FXML
    private Label lblDetailIds;

    @FXML
    private Label lblDetailPayment;

    @FXML
    private Label lblHistoryCount;

    @FXML
    private TableView<?> tblDetailParts;

    @FXML
    private TableView<?> tblHistory;

    @FXML
    private TextArea txtDetailNotes;

    @FXML
    private TextField txtSearch;

    @FXML
    void handleClearSelection(ActionEvent event) {

    }

    @FXML
    void handleLogout(ActionEvent event) {

    }

    @FXML
    void handleNavCustomers(ActionEvent event) {

    }

    @FXML
    void handleNavDashboard(ActionEvent event) {

    }

    @FXML
    void handleNavDeviceIntake(ActionEvent event) {

    }

    @FXML
    void handleNavHistory(ActionEvent event) {

    }

    @FXML
    void handleNavInvoices(ActionEvent event) {

    }

    @FXML
    void handleNavPartsAllocation(ActionEvent event) {

    }

    @FXML
    void handleNavRepairMgmt(ActionEvent event) {

    }

    @FXML
    void handleNavReports(ActionEvent event) {

    }

    @FXML
    void handleNavSpareParts(ActionEvent event) {

    }

}
