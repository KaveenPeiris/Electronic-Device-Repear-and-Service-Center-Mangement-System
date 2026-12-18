package Conroller.Maindashbord;

import Model.entity.RepairEntity;
import Service.RepairService;
import Service.impl.RepairServiceImpl;
import Util.HibernateUtil;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import org.hibernate.Session;
import scene.SceneManager;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class MainDashboard {

    private final RepairService repairService = new RepairServiceImpl();
    private final ObservableList<RepairEntity> recentRepairList = FXCollections.observableArrayList();

    @FXML private Button btnCustomers;
    @FXML private Button btnDashboard;
    @FXML private Button btnDeviceIntake;
    @FXML private Button btnHistory;
    @FXML private Button btnInvoices;
    @FXML private Button btnLogout;
    @FXML private Button btnPartsAllocation;
    @FXML private Button btnRefresh;
    @FXML private Button btnRepairMgmt;
    @FXML private Button btnReports;
    @FXML private Button btnSpareParts;

    @FXML private BarChart<String, Number> chartRepairBar;
    @FXML private PieChart chartRepairStatus;

    @FXML private TableColumn<RepairEntity, String> colCustomer;
    @FXML private TableColumn<RepairEntity, String> colDevice;
    @FXML private TableColumn<RepairEntity, LocalDate> colReceivedDate;
    @FXML private TableColumn<RepairEntity, String> colRepairId;
    @FXML private TableColumn<RepairEntity, String> colStatus;

    @FXML private StackPane contentArea;
    @FXML private VBox dashboardHomeView;

    @FXML private Label lblActiveRepairs;
    @FXML private Label lblCurrentDate;
    @FXML private Label lblLowStockParts;
    @FXML private Label lblQuickSummary;
    @FXML private Label lblReadyCollection;
    @FXML private Label lblSummaryBanner;
    @FXML private Label lblTodayRevenue;
    @FXML private Label lblTotalCustomers;

    @FXML private TableView<RepairEntity> tblRecentRepairs;
    @FXML private CategoryAxis xAxisStatus;
    @FXML private NumberAxis yAxisCount;

    @FXML
    public void initialize() {
        setupTableColumns();
        loadDashboardData();
    }

    private void setupTableColumns() {
        if (colRepairId != null) {
            colRepairId.setCellValueFactory(c -> new SimpleStringProperty(safe(c.getValue().getRepairId())));
        }
        if (colCustomer != null) {
            colCustomer.setCellValueFactory(c -> new SimpleStringProperty(safe(c.getValue().getCustomerName())));
        }
        if (colDevice != null) {
            colDevice.setCellValueFactory(c -> new SimpleStringProperty(safe(c.getValue().getDeviceInfo())));
        }
        if (colReceivedDate != null) {
            colReceivedDate.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getReceiveDate()));
        }
        if (colStatus != null) {
            colStatus.setCellValueFactory(c -> new SimpleStringProperty(safe(c.getValue().getStatus())));
        }
        if (tblRecentRepairs != null) {
            tblRecentRepairs.setItems(recentRepairList);
        }
    }

    private void loadDashboardData() {
        long totalCustomers = countQuery("SELECT COUNT(c.id) FROM CustomerEntity c");
        long lowStockParts = countLowStockParts();
        double todayRevenue = loadTodayRevenue();

        List<RepairEntity> allRepairs = repairService.getAllRepairs();

        long activeRepairs = 0;
        long readyCollection = 0;

        Map<String, Integer> statusCounts = new LinkedHashMap<>();
        statusCounts.put("Received", 0);
        statusCounts.put("Diagnosing", 0);
        statusCounts.put("In Progress", 0);
        statusCounts.put("Completed", 0);
        statusCounts.put("Cancelled", 0);

        for (RepairEntity r : allRepairs) {
            String status = r.getStatus() == null ? "Received" : r.getStatus().trim();
            statusCounts.merge(status, 1, Integer::sum);

            if ("Received".equalsIgnoreCase(status)
                    || "Diagnosing".equalsIgnoreCase(status)
                    || "In Progress".equalsIgnoreCase(status)) {
                activeRepairs++;
            } else if ("Completed".equalsIgnoreCase(status)) {
                readyCollection++;
            }
        }

        if (lblTotalCustomers != null) lblTotalCustomers.setText(String.valueOf(totalCustomers));
        if (lblActiveRepairs != null) lblActiveRepairs.setText(String.valueOf(activeRepairs));
        if (lblReadyCollection != null) lblReadyCollection.setText(String.valueOf(readyCollection));
        if (lblLowStockParts != null) lblLowStockParts.setText(String.valueOf(lowStockParts));
        if (lblTodayRevenue != null) lblTodayRevenue.setText(String.format("LKR %.2f", todayRevenue));

        if (lblCurrentDate != null) {
            lblCurrentDate.setText(LocalDate.now().format(DateTimeFormatter.ofPattern("dd MMM yyyy")));
        }

        if (lblSummaryBanner != null) {
            lblSummaryBanner.setText(
                    activeRepairs + " active repairs in progress  •  "
                            + readyCollection + " ready for collection  •  "
                            + lowStockParts + " low-stock alerts  •  "
                            + String.format("Today's revenue: LKR %.2f", todayRevenue)
            );
        }

        if (lblQuickSummary != null) {
            lblQuickSummary.setText(
                    "• Monitor active devices (" + activeRepairs + ") and ready-for-collection units (" + readyCollection + ")."
            );
        }

        int limit = Math.min(allRepairs.size(), 8);
        recentRepairList.setAll(allRepairs.subList(0, limit));

        populatePieChart(statusCounts);
        populateBarChart(statusCounts);
    }

    private void populatePieChart(Map<String, Integer> statusCounts) {
        if (chartRepairStatus == null) return;
        ObservableList<PieChart.Data> pieData = FXCollections.observableArrayList();
        for (Map.Entry<String, Integer> entry : statusCounts.entrySet()) {
            if (entry.getValue() > 0) {
                pieData.add(new PieChart.Data(entry.getKey() + " (" + entry.getValue() + ")", entry.getValue()));
            }
        }
        chartRepairStatus.setData(pieData);
    }

    private void populateBarChart(Map<String, Integer> statusCounts) {
        if (chartRepairBar == null) return;
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Repairs");
        for (Map.Entry<String, Integer> entry : statusCounts.entrySet()) {
            series.getData().add(new XYChart.Data<>(entry.getKey(), entry.getValue()));
        }
        chartRepairBar.getData().setAll(series);
    }

    private long countQuery(String hql) {
        try (Session session = HibernateUtil.getSession()) {
            Long count = session.createQuery(hql, Long.class).uniqueResult();
            return count == null ? 0L : count;
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        }
    }

    private long countLowStockParts() {
        try (Session session = HibernateUtil.getSession()) {
            Long count = session.createQuery(
                    "SELECT COUNT(s) FROM SparepartsEntity s WHERE s.quantity <= s.reorderLevel",
                    Long.class
            ).uniqueResult();
            return count == null ? 0L : count;
        } catch (Exception e) {
            return 0L;
        }
    }

    private double loadTodayRevenue() {
        try (Session session = HibernateUtil.getSession()) {
            Double total = session.createQuery(
                    "SELECT COALESCE(SUM(r.serviceCharge), 0.0) FROM RepairEntity r WHERE UPPER(r.status) = 'COMPLETED'",
                    Double.class
            ).uniqueResult();
            return total == null ? 0.0 : total;
        } catch (Exception e) {
            return 0.0;
        }
    }

    private String safe(String value) {
        return value == null ? "" : value;
    }

    @FXML
    void btnCustomersOnAction(ActionEvent event) {
        SceneManager.switchPage("/View/customermanagemet.fxml");
    }

    @FXML
    void btnDashboardOnAction(ActionEvent event) {
        loadDashboardData();
    }

    @FXML
    void btnDeviceIntakeOnAction(ActionEvent event) {
        SceneManager.switchPage("/View/deviceIntake.fxml");
    }

    @FXML
    void btnHistoryOn(ActionEvent event) {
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
    void btnRefreshOnAcion(ActionEvent event) {
        loadDashboardData();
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
}