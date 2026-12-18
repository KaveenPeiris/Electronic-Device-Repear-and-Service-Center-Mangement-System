package Conroller.Parts;

import Model.dto.SparepartDTO;
import Model.entity.SparepartsEntity;
import Repository.SparepartRepository;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import scene.SceneManager;

import java.net.URL;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;

public class SperetPartsConroller implements Initializable {

    @FXML
    private Button btnAdd;

    @FXML
    private Button btnClear;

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
    private Button btnNewId;

    @FXML
    private Button btnPartsAllocation;

    @FXML
    private Button btnRepairMgmt;

    @FXML
    private Button btnReports;

    @FXML
    private Button btnRestock;

    @FXML
    private Button btnSpareParts;

    @FXML
    private Button btnUpdate;

    @FXML
    private CheckBox chkLowStockOnly;

    @FXML
    private ComboBox<String> cmbCategory;

    @FXML
    private TableColumn<SparepartDTO, String> colCategory;

    @FXML
    private TableColumn<SparepartDTO, String> colCompatibleDevice;

    @FXML
    private TableColumn<SparepartDTO, String> colPartId;

    @FXML
    private TableColumn<SparepartDTO, String> colPartName;

    @FXML
    private TableColumn<SparepartDTO, Integer> colReorderLevel;

    @FXML
    private TableColumn<SparepartDTO, Integer> colStockQty;

    @FXML
    private TableColumn<SparepartDTO, String> colStockStatus;

    @FXML
    private TableColumn<SparepartDTO, Double> colUnitPrice;

    @FXML
    private Label lblLowStockAlert;

    @FXML
    private Label lblPartBadge;

    @FXML
    private Label lblPartCount;

    @FXML
    private TableView<SparepartDTO> tblSpareParts;

    @FXML
    private TextField txtCompatibleDevice;

    @FXML
    private TextField txtPartId;

    @FXML
    private TextField txtPartName;

    @FXML
    private TextField txtReorderLevel;

    @FXML
    private TextField txtRestockQty;

    @FXML
    private TextField txtSearch;

    @FXML
    private TextField txtStockQty;

    @FXML
    private TextField txtUnitPrice;

    private final SparepartRepository sparepartRepository = new SparepartRepository();
    private final ObservableList<SparepartDTO> masterPartsList = FXCollections.observableArrayList();
    private FilteredList<SparepartDTO> filteredPartsList;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        setupCategoryComboBox();
        setupTableColumns();
        setupTableSelectionListener();
        setupSerchAndFilter();
        loadSparePartsTable();
        handleGeneratePartId(null);
    }

    private void loadSparePartsTable() {
        List<SparepartsEntity> entities = sparepartRepository.getAllSpareParts();
        masterPartsList.clear();

        int lowStockCount = 0;
        for (SparepartsEntity e : entities) {
            SparepartDTO dto = new SparepartDTO(
                    e.getPartId(),
                    e.getPartName(),
                    e.getCategory(),
                    e.getCompatibleDevice(),
                    e.getUnitPrice(),
                    e.getStockQuantity(),
                    e.getReorderLevel(),
                    e.getRestockQty()
            );
            masterPartsList.add(dto);

            if (e.getStockQuantity() <= e.getReorderLevel()) {
                lowStockCount++;
            }
        }

        if (lblPartCount != null) {
            lblPartCount.setText(String.valueOf(masterPartsList.size()));
        }
        if (lblLowStockAlert != null) {
            lblLowStockAlert.setText(lowStockCount + " Low Stock");
        }
        applyFilters();
    }

    private void applyFilters() {
        if (filteredPartsList == null) {
            return;
        }

        String searchText = (txtSearch != null && txtSearch.getText() != null)
                ? txtSearch.getText().trim().toLowerCase()
                : "";
        boolean lowStockOnly = chkLowStockOnly != null && chkLowStockOnly.isSelected();

        filteredPartsList.setPredicate(part -> {
            if (lowStockOnly && part.getStockQuantity() > part.getReorderLevel()) {
                return false;
            }

            if (searchText.isEmpty()) {
                return true;
            }

            return (part.getPartId() != null && part.getPartId().toLowerCase().contains(searchText))
                    || (part.getPartName() != null && part.getPartName().toLowerCase().contains(searchText))
                    || (part.getCategory() != null && part.getCategory().toLowerCase().contains(searchText))
                    || (part.getCompatibleDevice() != null && part.getCompatibleDevice().toLowerCase().contains(searchText));
        });
    }

    private SparepartDTO buildDtoFromForm() {
        String partId = txtPartId.getText() != null ? txtPartId.getText().trim() : "";
        String partName = txtPartName.getText() != null ? txtPartName.getText().trim() : "";
        String category = cmbCategory.getValue();
        String compatibleDevice = txtCompatibleDevice.getText() != null ? txtCompatibleDevice.getText().trim() : "";

        if (partName.isEmpty() || category == null || category.isBlank()) {
            showAlert(Alert.AlertType.WARNING, "Part Name and Category are required fields");
            return null;
        }

        double unitPrice;
        int stockQty;
        int reorderLevel;
        int restockQty = 0;

        try {
            unitPrice = Double.parseDouble(txtUnitPrice.getText().trim());
            stockQty = Integer.parseInt(txtStockQty.getText().trim());
            reorderLevel = Integer.parseInt(txtReorderLevel.getText().trim());
            if (txtRestockQty.getText() != null && !txtRestockQty.getText().trim().isEmpty()) {
                restockQty = Integer.parseInt(txtRestockQty.getText().trim());
            }
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Please enter valid numeric values for Unit Price, Stock Qty, Reorder Level, and Restock Qty.");
            return null;
        }

        if (unitPrice < 0 || stockQty < 0 || reorderLevel < 0 || restockQty < 0) {
            showAlert(Alert.AlertType.ERROR, "Price and quantity values must be 0 or greater.");
            return null;
        }

        return new SparepartDTO(
                partId,
                partName,
                category,
                compatibleDevice,
                unitPrice,
                stockQty,
                reorderLevel,
                restockQty
        );
    }

    private void setupSerchAndFilter() {
        filteredPartsList = new FilteredList<>(masterPartsList, p -> true);
        tblSpareParts.setItems(filteredPartsList);

        if (txtSearch != null) {
            txtSearch.textProperty().addListener((obs, oldVal, newVal) -> applyFilters());
        }
    }

    private void setupTableSelectionListener() {
        tblSpareParts.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, selected) -> {
            if (selected != null) {
                txtPartId.setText(selected.getPartId());
                if (lblPartBadge != null) {
                    lblPartBadge.setText(selected.getPartId());
                }
                txtPartName.setText(selected.getPartName());
                cmbCategory.setValue(selected.getCategory());
                txtCompatibleDevice.setText(selected.getCompatibleDevice());
                txtUnitPrice.setText(String.valueOf(selected.getUnitPrice()));
                txtStockQty.setText(String.valueOf(selected.getStockQuantity()));
                txtReorderLevel.setText(String.valueOf(selected.getReorderLevel()));
                txtRestockQty.setText(String.valueOf(selected.getRestockQty()));
            }
        });
    }

    private void setupTableColumns() {
        colPartId.setCellValueFactory(new PropertyValueFactory<>("partId"));
        colPartName.setCellValueFactory(new PropertyValueFactory<>("partName"));
        colCategory.setCellValueFactory(new PropertyValueFactory<>("category"));
        colCompatibleDevice.setCellValueFactory(new PropertyValueFactory<>("compatibleDevice"));
        colUnitPrice.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));
        colStockQty.setCellValueFactory(new PropertyValueFactory<>("stockQuantity"));
        colReorderLevel.setCellValueFactory(new PropertyValueFactory<>("reorderLevel"));

        colStockStatus.setCellValueFactory(cellData -> {
            SparepartDTO part = cellData.getValue();
            if (part == null) {
                return new SimpleStringProperty("");
            }
            if (part.getStockQuantity() <= 0) {
                return new SimpleStringProperty("Out of Stock");
            } else if (part.getStockQuantity() <= part.getReorderLevel()) {
                return new SimpleStringProperty("Low Stock");
            } else {
                return new SimpleStringProperty("In Stock");
            }
        });
    }

    private void setupCategoryComboBox() {
        cmbCategory.setItems(FXCollections.observableArrayList(
                "Display/Screen",
                "Battery",
                "Charging Port",
                "Motherboard",
                "RAM / Storage",
                "Keybord / Touchpad",
                "Cooling Fan",
                "Camera / Speaker",
                "Other Itmes"
        ));
    }

    @FXML
    void handleAddPart(ActionEvent event) {
        SparepartDTO dto = buildDtoFromForm();
        if (dto == null) {
            return;
        }
        if (dto.getPartId().isEmpty()) {
            dto.setPartId(sparepartRepository.genaretePartId());
        }

        boolean isSaved = sparepartRepository.addSparePart(dto);
        if (isSaved) {
            showAlert(Alert.AlertType.INFORMATION, "Spare part saved successfully.");
            loadSparePartsTable();
            handleClearForm(null);
        } else {
            showAlert(Alert.AlertType.ERROR, "Failed to save spare part. Please check if the Part ID already exists.");
        }
    }

    @FXML
    void handleClearForm(ActionEvent event) {
        txtPartId.clear();
        txtPartName.clear();
        txtCompatibleDevice.clear();
        txtStockQty.clear();
        txtReorderLevel.clear();
        txtUnitPrice.clear();
        txtRestockQty.clear();
        if (txtSearch != null) {
            txtSearch.clear();
        }
        cmbCategory.getSelectionModel().clearSelection();
        tblSpareParts.getSelectionModel().clearSelection();
        handleGeneratePartId(null);
    }

    @FXML
    void handleDeletePart(ActionEvent event) {
        String partId = txtPartId.getText() != null ? txtPartId.getText().trim() : "";
        if (partId.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Please select a spare part from the table to delete.");
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setHeaderText(null);
        confirm.setContentText(partId + " Are you sure you want to delete this spare part?");
        Optional<ButtonType> result = confirm.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            boolean isDeleted = sparepartRepository.deleteSparePart(partId);
            if (isDeleted) {
                showAlert(Alert.AlertType.INFORMATION, "Spare part deleted successfully.");
                loadSparePartsTable();
                handleClearForm(null);
            } else {
                showAlert(Alert.AlertType.ERROR, "Failed to delete spare part.");
            }
        }
    }

    @FXML
    void handleFilterLowStock(ActionEvent event) {
        applyFilters();
    }

    @FXML
    void handleGeneratePartId(ActionEvent event) {
        String nextId = sparepartRepository.genaretePartId();
        if (txtPartId != null) {
            txtPartId.setText(nextId);
        }
        if (lblPartBadge != null) {
            lblPartBadge.setText(nextId);
        }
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

    @FXML
    void handleRestockPart(ActionEvent event) {
        SparepartDTO selected = tblSpareParts.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert(Alert.AlertType.ERROR, "Please select a spare part from the table to restock");
            return;
        }

        int addQty;
        try {
            addQty = Integer.parseInt(txtRestockQty.getText().trim());
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Please enter a valid numeric value for Restock Qty.");
            return;
        }

        if (addQty <= 0) {
            showAlert(Alert.AlertType.WARNING, "Restock Qty must be greater than 0.");
            return;
        }

        selected.setStockQuantity(selected.getStockQuantity() + addQty);
        selected.setRestockQty(addQty);

        boolean isUpdated = sparepartRepository.updateSparePart(selected);
        if (isUpdated) {
            showAlert(Alert.AlertType.INFORMATION, selected.getPartId() + " stock updated by +" + addQty + ".");
            loadSparePartsTable();
            handleClearForm(null);
        } else {
            showAlert(Alert.AlertType.ERROR, "Failed to update stock.");
        }
    }

    @FXML
    void handleUpdatePart(ActionEvent event) {
        SparepartDTO dto = buildDtoFromForm();
        if (dto == null) {
            return;
        }
        if (dto.getPartId().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Please select a spare part from the table to update.");
            return;
        }

        boolean isUpdated = sparepartRepository.updateSparePart(dto);
        if (isUpdated) {
            showAlert(Alert.AlertType.INFORMATION, "Spare part updated successfully.");
            loadSparePartsTable();
            handleClearForm(null);
        } else {
            showAlert(Alert.AlertType.ERROR, "Failed to update spare part.");
        }
    }

    private void showAlert(Alert.AlertType type, String message) {
        Alert alert = new Alert(type);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}