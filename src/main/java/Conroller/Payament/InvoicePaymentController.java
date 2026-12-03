package Conroller.Payament;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class InvoicePaymentController {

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
    private Button btnPrintInvoice;

    @FXML
    private Button btnRepairMgmt;

    @FXML
    private Button btnReports;

    @FXML
    private Button btnSaveInvoice;

    @FXML
    private Button btnSpareParts;

    @FXML
    private ComboBox<?> cmbPaymentMethod;

    @FXML
    private ComboBox<?> cmbReadyRepair;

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
    private Label lblChangeAmount;

    @FXML
    private Label lblCustomerInfo;

    @FXML
    private Label lblDeviceRepairInfo;

    @FXML
    private Label lblGrandTotal;

    @FXML
    private Label lblInvoiceBadge;

    @FXML
    private Label lblPartsSubtotalLabel;

    @FXML
    private Label lblPartsTotal;

    @FXML
    private Label lblPaymentStatusBadge;

    @FXML
    private TableView<?> tblInvoiceParts;

    @FXML
    private TextField txtAmountPaid;

    @FXML
    private TextField txtInvoiceId;

    @FXML
    private TextField txtServiceCharge;

    @FXML
    void handleClearForm(ActionEvent event) {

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

    @FXML
    void handlePaymentMethodChange(ActionEvent event) {

    }

    @FXML
    void handlePrintOrExportInvoice(ActionEvent event) {

    }

    @FXML
    void handleSaveInvoiceAndPayment(ActionEvent event) {

    }

    @FXML
    void handleSelectReadyRepair(ActionEvent event) {

    }

}
