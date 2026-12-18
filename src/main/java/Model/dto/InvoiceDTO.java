package Model.dto;

import java.time.LocalDateTime;

public class InvoiceDTO {

    private String invoiceId;
    private String repairId;
    private String customerName;
    private String phone;
    private String deviceInfo;
    private String technician;
    private double partsTotal;
    private double serviceCharge;
    private double grandTotal;
    private String paymentMethod;
    private double amountPaid;
    private double balanceChange;
    private String paymentStatus;
    private LocalDateTime createdAt;

    public InvoiceDTO() {
    }

    public InvoiceDTO(
            String invoiceId,
            String repairId,
            String customerName,
            String phone,
            String deviceInfo,
            String technician,
            double partsTotal,
            double serviceCharge,
            double grandTotal,
            String paymentMethod,
            double amountPaid,
            double balanceChange,
            String paymentStatus,
            LocalDateTime createdAt
    ) {
        this.invoiceId = invoiceId;
        this.repairId = repairId;
        this.customerName = customerName;
        this.phone = phone;
        this.deviceInfo = deviceInfo;
        this.technician = technician;
        this.partsTotal = partsTotal;
        this.serviceCharge = serviceCharge;
        this.grandTotal = grandTotal;
        this.paymentMethod = paymentMethod;
        this.amountPaid = amountPaid;
        this.balanceChange = balanceChange;
        this.paymentStatus = paymentStatus;
        this.createdAt = createdAt;
    }

    public String getInvoiceId() {
        return invoiceId;
    }

    public void setInvoiceId(String invoiceId) {
        this.invoiceId = invoiceId;
    }

    public String getRepairId() {
        return repairId;
    }

    public void setRepairId(String repairId) {
        this.repairId = repairId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getDeviceInfo() {
        return deviceInfo;
    }

    public void setDeviceInfo(String deviceInfo) {
        this.deviceInfo = deviceInfo;
    }

    public String getTechnician() {
        return technician;
    }

    public void setTechnician(String technician) {
        this.technician = technician;
    }

    public double getPartsTotal() {
        return partsTotal;
    }

    public void setPartsTotal(double partsTotal) {
        this.partsTotal = partsTotal;
    }

    public double getServiceCharge() {
        return serviceCharge;
    }

    public void setServiceCharge(double serviceCharge) {
        this.serviceCharge = serviceCharge;
    }

    public double getGrandTotal() {
        return grandTotal;
    }

    public void setGrandTotal(double grandTotal) {
        this.grandTotal = grandTotal;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    public void setAmountPaid(double amountPaid) {
        this.amountPaid = amountPaid;
    }

    public double getBalanceChange() {
        return balanceChange;
    }

    public void setBalanceChange(double balanceChange) {
        this.balanceChange = balanceChange;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}