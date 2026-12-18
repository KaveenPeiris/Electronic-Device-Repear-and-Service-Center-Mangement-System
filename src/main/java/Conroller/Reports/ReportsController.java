package Conroller.Reports;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import scene.SceneManager;

public class ReportsController {

    @FXML
    private BarChart<?, ?> barChartReport;

    @FXML
    private Button btnCustomers;

    @FXML
    private Button btnDashboard;

    @FXML
    private Button btnDeviceIntake;

    @FXML
    private Button btnExportCsv;

    @FXML
    private Button btnGenerateReport;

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
    private ComboBox<?> cmbReportType;

    @FXML
    private TableColumn<?, ?> colAmountMetric;

    @FXML
    private TableColumn<?, ?> colCategoryOrId;

    @FXML
    private TableColumn<?, ?> colCountMetric;

    @FXML
    private TableColumn<?, ?> colDescription;

    @FXML
    private DatePicker dpFromDate;

    @FXML
    private DatePicker dpToDate;

    @FXML
    private Label lblActiveRepairs;

    @FXML
    private Label lblChartTitle;

    @FXML
    private Label lblCompletedRepairs;

    @FXML
    private Label lblLowStockCount;

    @FXML
    private Label lblReportTitle;

    @FXML
    private Label lblTotalRevenue;

    @FXML
    private TableView<?> tblReportRows;

    @FXML
    private CategoryAxis xAxisReport;

    @FXML
    private NumberAxis yAxisReport;

    @FXML
    void handleExportCsv(ActionEvent event) {

    }

    @FXML
    void handleGenerateReport(ActionEvent event) {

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
}