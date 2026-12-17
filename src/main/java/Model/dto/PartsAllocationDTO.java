package Model.dto;

public class PartsAllocationDTO {
    private String allocationId;
    private String repairId;
    private String partId;
    private String partName;
    private double recordedPrice;

    public PartsAllocationDTO(String allocationId, String repairId, String partId, String partName,
                              double recordedPrice, int quantity, double lineTotal) {
        this.allocationId = allocationId;
        this.repairId = repairId;
        this.partId = partId;
        this.partName = partName;
        this.recordedPrice = recordedPrice;
        this.quantity = quantity;
        this.lineTotal = lineTotal;
    }

    private int quantity;
    private double lineTotal;

    public PartsAllocationDTO() {

    }


    public String getRepairId() {
        return repairId;
    }

    public void setRepairId(String repairId) {
        this.repairId = repairId;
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
        return "PartsAllocationDTO{" +
                "allocationId='" + allocationId + '\'' +
                ", repairId='" + repairId + '\'' +
                ", partId='" + partId + '\'' +
                ", partName='" + partName + '\'' +
                ", recordedPrice=" + recordedPrice +
                ", quantity=" + quantity +
                ", lineTotal=" + lineTotal +
                '}';
    }
}
