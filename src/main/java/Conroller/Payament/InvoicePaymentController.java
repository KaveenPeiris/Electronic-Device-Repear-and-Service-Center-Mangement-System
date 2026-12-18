package Conroller.Payament;

import Model.dto.InvoiceDTO;
import Model.entity.CustomerEntity;
import Model.entity.InvoiceEntity;
import Model.entity.RepairEntity;
import Service.InvoiceService;
import Service.RepairService;
import Service.impl.InvoiceServiceImpl;
import Service.impl.RepairServiceImpl;
import Util.HibernateUtil;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.util.StringConverter;
import org.hibernate.Session;
import scene.SceneManager;

import java.util.List;

public class InvoicePaymentController {

    public static class AllocatedPartRow {
        private final String partId;
        private final String partName;
        private final int qty;
        private final double recordedPrice;

        public AllocatedPartRow(String partId, String partName, int qty, double recordedPrice) {
            this.partId = partId;
            this.partName = partName;
            this.qty = qty;
            this.recordedPrice = recordedPrice;
        }

        public String getPartId() {
            return partId;
        }

        public String getPartName() {
            return partName;
        }

        public int getQty() {
            return qty;
        }

        public double getRecordedPrice() {
            return recordedPrice;
        }

        public double getLineTotal() {
            return qty * recordedPrice;
        }
    }

    private final RepairService repairService = new RepairServiceImpl();
    private final InvoiceService invoiceService = new InvoiceServiceImpl();
    private final ObservableList<AllocatedPartRow> partRows = FXCollections.observableArrayList();

    private RepairEntity selectedRepair;
    private double currentPartsTotal = 0.0;
    private String currentPhone = "-";

    @FXML private Button btnDashboard;
    @FXML private Button btnCustomers;
    @FXML private Button btnDeviceIntake;
    @FXML private Button btnRepairMgmt;
    @FXML private Button btnSpareParts;
    @FXML private Button btnPartsAllocation;
    @FXML private Button btnInvoices;
    @FXML private Button btnHistory;
    @FXML private Button btnReports;
    @FXML private Button btnLogout;

    @FXML private Label lblInvoiceBadge;
    @FXML private ComboBox<RepairEntity> cmbReadyRepair;

    @FXML private Label lblCustomerInfo;
    @FXML private Label lblPaymentStatusBadge;
    @FXML private Label lblDeviceRepairInfo;

    @FXML private Label lblPartsSubtotalLabel;
    @FXML private TableView<AllocatedPartRow> tblInvoiceParts;
    @FXML private TableColumn<AllocatedPartRow, String> colPartId;
    @FXML private TableColumn<AllocatedPartRow, String> colPartName;
    @FXML private TableColumn<AllocatedPartRow, Integer> colQuantity;
    @FXML private TableColumn<AllocatedPartRow, Double> colUnitPrice;
    @FXML private TableColumn<AllocatedPartRow, Double> colLineTotal;

    @FXML private TextField txtInvoiceId;
    @FXML private Label lblPartsTotal;
    @FXML private TextField txtServiceCharge;
    @FXML private Label lblGrandTotal;

    @FXML private ComboBox<String> cmbPaymentMethod;
    @FXML private TextField txtAmountPaid;
    @FXML private Label lblChangeAmount;

    @FXML private Button btnSaveInvoice;
    @FXML private Button btnPrintInvoice;
    @FXML private Button btnClear;

    @FXML
    public void initialize() {
        setupTable();
        setupComboBoxes();
        setupCalculations();
        loadReadyRepairs();
        resetForm();
    }

    private void setupTable() {
        if (colPartId != null) colPartId.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getPartId()));
        if (colPartName != null) colPartName.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getPartName()));
        if (colQuantity != null) colQuantity.setCellValueFactory(c -> new SimpleIntegerProperty(c.getValue().getQty()).asObject());
        if (colUnitPrice != null) {
            colUnitPrice.setCellValueFactory(c -> new SimpleDoubleProperty(c.getValue().getRecordedPrice()).asObject());
        }
        if (colLineTotal != null) {
            colLineTotal.setCellValueFactory(c -> new SimpleDoubleProperty(c.getValue().getLineTotal()).asObject());
        }
        if (tblInvoiceParts != null) {
            tblInvoiceParts.setItems(partRows);
        }
    }

    private void setupComboBoxes() {
        if (cmbPaymentMethod != null) {
            cmbPaymentMethod.setItems(FXCollections.observableArrayList(
                    "Cash",
                    "Card",
                    "Bank Transfer"
            ));
        }

        if (cmbReadyRepair != null) {
            cmbReadyRepair.setEditable(false);
            cmbReadyRepair.setConverter(new StringConverter<>() {
                @Override
                public String toString(RepairEntity r) {
                    if (r == null) return "";
                    return r.getRepairId() + " - " + safe(r.getCustomerName()) + " (" + safe(r.getStatus()) + ")";
                }

                @Override
                public RepairEntity fromString(String string) {
                    return null;
                }
            });

            cmbReadyRepair.valueProperty().addListener((obs, oldVal, newVal) -> onRepairSelected(newVal));
        }
    }

    private void setupCalculations() {
        if (txtServiceCharge != null) {
            txtServiceCharge.textProperty().addListener((obs, oldVal, newVal) -> recalculateTotals());
        }
        if (txtAmountPaid != null) {
            txtAmountPaid.textProperty().addListener((obs, oldVal, newVal) -> recalculateTotals());
        }
    }

    private void loadReadyRepairs() {
        if (cmbReadyRepair == null) return;
        List<RepairEntity> repairs = repairService.getAllRepairs();
        System.out.println("[InvoicePaymentController] repairs loaded = " + repairs.size());

        List<RepairEntity> ready = repairs.stream()
                .filter(r -> r.getStatus() != null && !r.getStatus().isBlank())
                .filter(r -> {
                    String s = r.getStatus().trim().toLowerCase();
                    return s.contains("complete")
                            || s.contains("ready")
                            || s.contains("progress")
                            || s.contains("done");
                })
                .toList();

        List<RepairEntity> items = ready.isEmpty() ? repairs : ready;
        cmbReadyRepair.setItems(FXCollections.observableArrayList(items));
    }

    @FXML
    public void handleSelectReadyRepair(ActionEvent event) {
        if (cmbReadyRepair != null) {
            onRepairSelected(cmbReadyRepair.getValue());
        }
    }

    @FXML
    public void handlePaymentMethodChange(ActionEvent event) {
        recalculateTotals();
    }

    private void onRepairSelected(RepairEntity repair) {
        selectedRepair = repair;
        partRows.clear();
        currentPartsTotal = 0.0;
        currentPhone = "-";

        if (repair == null) {
            return;
        }

        currentPhone = findCustomerPhone(repair.getCustomerName());

        if (lblCustomerInfo != null) {
            lblCustomerInfo.setText("Customer: " + safe(repair.getCustomerName()) + "  |  Phone: " + currentPhone);
        }
        if (lblDeviceRepairInfo != null) {
            lblDeviceRepairInfo.setText(
                    "Device: " + safe(repair.getDeviceInfo())
                            + "  |  Technician: " + safe(repair.getTechnician())
                            + "  |  Status: " + safe(repair.getStatus())
            );
        }

        InvoiceEntity existingInvoice = invoiceService.getInvoiceByRepairId(repair.getRepairId());
        if (lblPaymentStatusBadge != null) {
            lblPaymentStatusBadge.setText(existingInvoice != null ? "PAID" : "UNPAID");
        }

        if (txtServiceCharge != null) {
            txtServiceCharge.setText(String.format("%.2f", repair.getServiceCharge()));
        }

        loadAllocatedPartsForRepair(repair.getRepairId());
        recalculateTotals();
    }

    private void loadAllocatedPartsForRepair(String repairId) {
        try (Session session = HibernateUtil.getSession()) {
            List<Object[]> rows = session.createQuery(
                            "SELECT pa.partId, COALESCE(sp.partName, pa.partId), pa.quantity, pa.recordedPrice " +
                                    "FROM PartsAllocationEntity pa " +
                                    "LEFT JOIN SparepartsEntity sp ON sp.partId = pa.partId " +
                                    "WHERE pa.repairId = :repairId",
                            Object[].class
                    )
                    .setParameter("repairId", repairId)
                    .getResultList();

            for (Object[] row : rows) {
                String partId = row[0] != null ? row[0].toString() : "";
                String partName = row[1] != null ? row[1].toString() : partId;
                int qty = row[2] instanceof Number n ? n.intValue() : 0;
                double price = row[3] instanceof Number n ? n.doubleValue() : 0.0;
                AllocatedPartRow item = new AllocatedPartRow(partId, partName, qty, price);
                partRows.add(item);
                currentPartsTotal += item.getLineTotal();
            }
        } catch (Exception e) {
            e.printStackTrace();
            currentPartsTotal = 0.0;
        }

        if (lblPartsSubtotalLabel != null) {
            lblPartsSubtotalLabel.setText(String.format("Parts Subtotal: LKR %.2f", currentPartsTotal));
        }
        if (lblPartsTotal != null) {
            lblPartsTotal.setText(String.format("LKR %.2f", currentPartsTotal));
        }
    }

    private String findCustomerPhone(String customerName) {
        if (customerName == null || customerName.isBlank()) return "-";
        try (Session session = HibernateUtil.getSession()) {
            CustomerEntity customer = session.createQuery(
                            "FROM CustomerEntity c WHERE c.name = :name",
                            CustomerEntity.class
                    )
                    .setParameter("name", customerName)
                    .setMaxResults(1)
                    .uniqueResult();
            return (customer != null && customer.getContact() != null) ? customer.getContact() : "-";
        } catch (Exception e) {
            e.printStackTrace();
            return "-";
        }
    }

    private void recalculateTotals() {
        double serviceCharge = parseDouble(txtServiceCharge);
        double amountPaid = parseDouble(txtAmountPaid);
        double grandTotal = currentPartsTotal + serviceCharge;
        double balance = Math.max(0.0, amountPaid - grandTotal);

        if (lblPartsTotal != null) lblPartsTotal.setText(String.format("LKR %.2f", currentPartsTotal));
        if (lblGrandTotal != null) lblGrandTotal.setText(String.format("LKR %.2f", grandTotal));
        if (lblChangeAmount != null) lblChangeAmount.setText(String.format("LKR %.2f", balance));
    }

    @FXML
    public void handleSaveInvoiceAndPayment(ActionEvent event) {
        if (selectedRepair == null) {
            showAlert(Alert.AlertType.WARNING, "Missing Repair", "Please select a repair first.");
            return;
        }

        String method = (cmbPaymentMethod != null) ? cmbPaymentMethod.getValue() : null;
        if (method == null || method.isBlank()) {
            showAlert(Alert.AlertType.WARNING, "Missing Payment Method", "Please select a payment method.");
            return;
        }

        double serviceCharge = parseDouble(txtServiceCharge);
        double amountPaid = parseDouble(txtAmountPaid);
        double grandTotal = currentPartsTotal + serviceCharge;

        if (amountPaid < grandTotal) {
            showAlert(Alert.AlertType.WARNING, "Insufficient Payment", "Amount paid cannot be less than grand total.");
            return;
        }

        InvoiceDTO dto = new InvoiceDTO();
        dto.setInvoiceId(txtInvoiceId != null ? txtInvoiceId.getText().trim() : invoiceService.generateNextInvoiceId());
        dto.setRepairId(selectedRepair.getRepairId());
        dto.setCustomerName(selectedRepair.getCustomerName());
        dto.setPhone(currentPhone);
        dto.setDeviceInfo(selectedRepair.getDeviceInfo());
        dto.setTechnician(selectedRepair.getTechnician());
        dto.setPartsTotal(currentPartsTotal);
        dto.setServiceCharge(serviceCharge);
        dto.setGrandTotal(grandTotal);
        dto.setPaymentMethod(method);
        dto.setAmountPaid(amountPaid);
        dto.setBalanceChange(amountPaid - grandTotal);

        if (invoiceService.saveInvoiceAndCompletePayment(dto)) {
            if (lblPaymentStatusBadge != null) lblPaymentStatusBadge.setText("PAID");
            showAlert(Alert.AlertType.INFORMATION, "Saved", "Invoice saved and payment completed.");
            loadReadyRepairs();
            resetForm();
        } else {
            showAlert(Alert.AlertType.ERROR, "Failed", "Could not save invoice.");
        }
    }

    @FXML
    public void handlePrintOrExportInvoice(ActionEvent event) {
        if (selectedRepair == null) {
            showAlert(Alert.AlertType.WARNING, "No Repair", "Please select a repair first.");
            return;
        }
        String invNo = (txtInvoiceId != null) ? txtInvoiceId.getText() : "";
        showAlert(Alert.AlertType.INFORMATION, "Export", "Invoice ready for receipt export: " + invNo);
    }

    @FXML
    public void handleClearForm(ActionEvent event) {
        resetForm();
    }

    private void resetForm() {
        selectedRepair = null;
        currentPartsTotal = 0.0;
        currentPhone = "-";
        partRows.clear();

        String nextId = invoiceService.generateNextInvoiceId();
        if (lblInvoiceBadge != null) lblInvoiceBadge.setText(nextId);
        if (txtInvoiceId != null) txtInvoiceId.setText(nextId);
        if (cmbReadyRepair != null) cmbReadyRepair.getSelectionModel().clearSelection();
        if (lblCustomerInfo != null) lblCustomerInfo.setText("Customer: -  |  Phone: -");
        if (lblPaymentStatusBadge != null) lblPaymentStatusBadge.setText("UNPAID");
        if (lblDeviceRepairInfo != null) lblDeviceRepairInfo.setText("Device: -  |  Technician: -  |  Status: -");
        if (lblPartsSubtotalLabel != null) lblPartsSubtotalLabel.setText("Parts Subtotal: LKR 0.00");
        if (lblPartsTotal != null) lblPartsTotal.setText("LKR 0.00");
        if (txtServiceCharge != null) txtServiceCharge.setText("0.00");
        if (lblGrandTotal != null) lblGrandTotal.setText("LKR 0.00");
        if (cmbPaymentMethod != null) cmbPaymentMethod.getSelectionModel().clearSelection();
        if (txtAmountPaid != null) txtAmountPaid.setText("0.00");
        if (lblChangeAmount != null) lblChangeAmount.setText("LKR 0.00");
    }

    private double parseDouble(TextField field) {
        if (field == null || field.getText() == null || field.getText().isBlank()) return 0.0;
        try {
            return Math.max(0.0, Double.parseDouble(field.getText().trim()));
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }

    private String safe(String value) {
        return value == null ? "-" : value;
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @FXML void handleNavDashboard(ActionEvent event) { SceneManager.switchPage("/View/maindashbord.fxml"); }
    @FXML void handleNavCustomers(ActionEvent event) { SceneManager.switchPage("/View/customermanagemet.fxml"); }
    @FXML void handleNavDeviceIntake(ActionEvent event) { SceneManager.switchPage("/View/deviceIntake.fxml"); }
    @FXML void handleNavRepairMgmt(ActionEvent event) { SceneManager.switchPage("/View/repairemagement.fxml"); }
    @FXML void handleNavSpareParts(ActionEvent event) { SceneManager.switchPage("/View/spereparts.fxml"); }
    @FXML void handleNavPartsAllocation(ActionEvent event) { SceneManager.switchPage("/View/partsallocation.fxml"); }
    @FXML void handleNavInvoices(ActionEvent event) { SceneManager.switchPage("/View/inoviceandpayament.fxml"); }
    @FXML void handleNavHistory(ActionEvent event) { SceneManager.switchPage("/View/repairehistory.fxml"); }
    @FXML void handleNavReports(ActionEvent event) { SceneManager.switchPage("/View/report.fxml"); }
    @FXML void handleLogout(ActionEvent event) { SceneManager.switchPage("/View/loginpage.fxml"); }
}