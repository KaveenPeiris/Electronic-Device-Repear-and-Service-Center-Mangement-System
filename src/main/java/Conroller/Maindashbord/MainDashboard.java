package Conroller.Maindashbord;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import scene.SceneManager;

public class MainDashboard {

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
    private Button btnRefresh;

    @FXML
    private Button btnRepairMgmt;

    @FXML
    private Button btnReports;

    @FXML
    private Button btnSpareParts;

    @FXML
    private BarChart<?, ?> chartRepairBar;

    @FXML
    private PieChart chartRepairStatus;

    @FXML
    private TableColumn<?, ?> colCustomer;

    @FXML
    private TableColumn<?, ?> colDevice;

    @FXML
    private TableColumn<?, ?> colReceivedDate;

    @FXML
    private TableColumn<?, ?> colRepairId;

    @FXML
    private TableColumn<?, ?> colStatus;

    @FXML
    private StackPane contentArea;

    @FXML
    private VBox dashboardHomeView;

    @FXML
    private Label lblActiveRepairs;

    @FXML
    private Label lblCurrentDate;

    @FXML
    private Label lblLowStockParts;

    @FXML
    private Label lblQuickSummary;

    @FXML
    private Label lblReadyCollection;

    @FXML
    private Label lblSummaryBanner;

    @FXML
    private Label lblTodayRevenue;

    @FXML
    private Label lblTotalCustomers;

    @FXML
    private TableView<?> tblRecentRepairs;

    @FXML
    private CategoryAxis xAxisStatus;

    @FXML
    private NumberAxis yAxisCount;

    @FXML
    void btnCustomersOnAction(ActionEvent event) {
        SceneManager.switchPage("/View/customermanagemet.fxml");

    }

    @FXML
    void btnDashboardOnAction(ActionEvent event) {
        SceneManager.switchPage("/View/maindashbord.fxml");

    }

    @FXML
    void btnDeviceIntakeOnAction(ActionEvent event) {
        SceneManager.switchPage("View/deviceIntake.fxml");

    }

    @FXML
    void btnHistoryOn(ActionEvent event) {
        SceneManager.switchPage("/View/repairehistory.fxml");



    }

    @FXML
    void btnInvoicesOnAction(ActionEvent event) {
        SceneManager.switchPage("View/inoviceandpayament.fxml");

    }

    @FXML
    void btnLogoutOnAction(ActionEvent event) {
        SceneManager.switchPage("View/loginpage.fxml");

    }

    @FXML
    void btnPartsAllocationOnAction(ActionEvent event) {
        SceneManager.switchPage("View/partsallocation.fxml");

    }

    @FXML
    void btnRefreshOnAcion(ActionEvent event) {
        SceneManager.switchPage("");

    }

    @FXML
    void btnRepairMgmtOnAction(ActionEvent event) {
        SceneManager.switchPage("View/repairemagement.fxml");

    }

    @FXML
    void btnReportsOnAction(ActionEvent event) {
        SceneManager.switchPage("View/report.fxml");

    }

    @FXML
    void btnSparePartsOnAction(ActionEvent event) {
        SceneManager.switchPage("View/spereparts.fxml");

    }

}
