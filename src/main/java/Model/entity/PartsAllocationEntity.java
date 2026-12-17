package Model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "parts_allocation")
public class PartsAllocationEntity {

    @Id
    @Column(name = "allocation_id", length = 20, nullable = false)
    private String allocationId;

    @Column(name = "repair_id", length = 20, nullable = false)
    private String repairId;

    @Column(name = "part_id", length = 20, nullable = false)
    private String partId;

    @Column(name = "recorded_price", nullable = false)
    private double recordedPrice;

    @Column(name = "quantity", nullable = false)
    private int quantity;

    @Column(name = "line_total", nullable = false)
    private double lineTotal;

    public String getAllocationId() {
        return allocationId;
    }

    public void setAllocationId(String allocationId) {
        this.allocationId = allocationId;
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
                ", repairId='" + repairId + '\'' +
                ", partId='" + partId + '\'' +
                ", recordedPrice=" + recordedPrice +
                ", quantity=" + quantity +
                ", lineTotal=" + lineTotal +
                '}';
    }
}