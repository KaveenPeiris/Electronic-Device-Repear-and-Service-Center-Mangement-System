package Model.entity;

public class PartsAllocationEntity {
    private String allocationId;
    private double recordedPrice;
    private int quantity;
    private double lineTotal;

    public String getAllocationId() {
        return allocationId;
    }

    public void setAllocationId(String allocationId) {
        this.allocationId = allocationId;
    }

    public double getRecordedPrice() {
        return recordedPrice;
    }

    public void setRecordedPrice(double recordedPrice) {
        this.recordedPrice = recordedPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getLineTotal() {
        return lineTotal;
    }

    public void setLineTotal(double lineTotal) {
        this.lineTotal = lineTotal;
    }

    @Override
    public String toString() {
        return "PartsAllocationEntity{" +
                "allocationId='" + allocationId + '\'' +
                ", recordedPrice=" + recordedPrice +
                ", quantity=" + quantity +
                ", lineTotal=" + lineTotal +
                '}';
    }

    public void setPartId(String partId) {
    }

    public void setRepairId(String trim) {
    }
}
