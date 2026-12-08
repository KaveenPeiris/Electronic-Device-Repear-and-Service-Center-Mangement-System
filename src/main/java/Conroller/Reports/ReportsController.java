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
