package Conroller.Repaire;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class RepaireManagementController{

    @FXML
    private Button btnAddAllocation;

    @FXML
    private Button btnClearForm;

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
    private Button btnRemoveAllocation;

    @FXML
    private Button btnRepairMgmt;

    @FXML
    private Button btnReports;

    @FXML
    private Button btnSpareParts;

    @FXML
    private ComboBox<?> cmbActiveRepair;

    @FXML
    private ComboBox<?> cmbSparePart;

    @FXML
    private TableColumn<?, ?> colAllocationId;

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
    private Label lblAllocatedCount;

    @FXML
    private Label lblAvailableStock;

    @FXML
    private Label lblHeaderTotalCost;

    @FXML
    private Label lblLineTotalPreview;

    @FXML
    private Label lblRepairDetails;

    @FXML
    private Label lblRepairStatusBadge;

    @FXML
    private Label lblSelectedRepairLabel;

    @FXML
    private Label lblTotalPartsCost;

    @FXML
    private Label lblUnitPrice;

    @FXML
    private TableView<?> tblAllocatedParts;

    @FXML
    private TextField txtRequestedQty;

    @FXML
    void handleAddPartAllocation(ActionEvent event) {

    }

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
    void handleRemoveAllocation(ActionEvent event) {

    }

    @FXML
    void handleSelectPart(ActionEvent event) {

    }

    @FXML
    void handleSelectRepair(ActionEvent event) {

    }

    public void handleCancelRepair(ActionEvent actionEvent) {
    }
}
