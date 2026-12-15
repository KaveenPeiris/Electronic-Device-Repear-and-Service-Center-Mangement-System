package Model.dto;

public class SparepartDTO {
    private String partId;
    private String partName;
    private String category;
    private String compatibleDevice;
    private double unitPrice;
    private int stockQuantity;
    private int reorderLevel;
    private int restockQty;

    public SparepartDTO(){

    }

    public SparepartDTO(String partId, String partName, String category, String compatibleDevice,
                        double unitPrice, int stockQuantity, int reorderLevel, int restockQty) {
        this.partId = partId;
        this.partName = partName;
        this.category = category;
        this.compatibleDevice = compatibleDevice;
        this.unitPrice = unitPrice;
        this.stockQuantity = stockQuantity;
        this.reorderLevel = reorderLevel;
        this.restockQty = restockQty;
    }


    public String getPartId() {
        return partId;
    }

    public void setPartId(String partId) {
        this.partId = partId;
    }

    public String getPartName() {
        return partName;
    }

    public void setPartName(String partName) {
        this.partName = partName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getCompatibleDevice() {
        return compatibleDevice;
    }

    public void setCompatibleDevice(String compatibleDevice) {
        this.compatibleDevice = compatibleDevice;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public int getReorderLevel() {
        return reorderLevel;
    }

    public void setReorderLevel(int reorderLevel) {
        this.reorderLevel = reorderLevel;
    }

    public int getRestockQty() {
        return restockQty;
    }

    public void setRestockQty(int restockQty) {
        this.restockQty = restockQty;
    }

    @Override
    public String toString() {
        return "SparepartsEntity{" +
                "partId='" + partId + '\'' +
                ", partName='" + partName + '\'' +
                ", category='" + category + '\'' +
                ", compatibleDevice='" + compatibleDevice + '\'' +
                ", unitPrice=" + unitPrice +
                ", stockQuantity=" + stockQuantity +
                ", reorderLevel=" + reorderLevel +
                ", restockQty=" + restockQty +
                '}';
    }
}
