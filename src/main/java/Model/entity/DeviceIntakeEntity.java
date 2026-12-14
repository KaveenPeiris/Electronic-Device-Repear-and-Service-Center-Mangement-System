package Model.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;

@Entity
@Table(name = "repaire_registation")


public class DeviceIntakeEntity {

    @Id
    private String repairId;
    private String customerId;
    private String deviceType;
    private String brand;
    private String model;
    private String serialNumber;
    private LocalDate revciveDate;
    private LocalDate estDate;
    private String Technician;
    private double estLKR;
    private String reportFalt;

    public DeviceIntakeEntity(String repairId, String customerId, String deviceType, String brand, String model,
                              String serialNumber, LocalDate revciveDate, LocalDate estDate, String technician,
                              double estLKR, String reportFalt) {


        this.repairId = repairId;
        this.customerId = customerId;
        this.deviceType = deviceType;
        this.brand = brand;
        this.model = model;
        this.serialNumber = serialNumber;
        this.revciveDate = revciveDate;
        this.estDate = estDate;
        Technician = technician;
        this.estLKR = estLKR;
        this.reportFalt = reportFalt;
    }

    public DeviceIntakeEntity() {

    }


    public String getRepairId() {
        
        return repairId;
    }

    public void setRepairId(String repairId) {
        this.repairId = repairId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getDeviceType() {
        return deviceType;
    }

    public void setDeviceType(String deviceType) {
        this.deviceType = deviceType;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public LocalDate getRevciveDate() {
        return revciveDate;
    }

    public void setRevciveDate(LocalDate revciveDate) {
        this.revciveDate = revciveDate;
    }

    public LocalDate getEstDate() {
        return estDate;
    }

    public void setEstDate(LocalDate estDate) {
        this.estDate = estDate;
    }

    public String getTechnician() {
        return Technician;
    }

    public void setTechnician(String technician) {
        Technician = technician;
    }

    public double getEstLKR() {
        return estLKR;
    }

    public void setEstLKR(double estLKR) {
        this.estLKR = estLKR;
    }

    public String getReportFalt() {
        return reportFalt;
    }

    public void setReportFalt(String reportFalt) {
        this.reportFalt = reportFalt;
    }

    @Override
    public String toString() {
        return "DeviceIntakeEntity{" +
                "repairId='" + repairId + '\'' +
                ", customerId='" + customerId + '\'' +
                ", deviceType='" + deviceType + '\'' +
                ", brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                ", serialNumber='" + serialNumber + '\'' +
                ", revciveDate=" + revciveDate +
                ", estDate=" + estDate +
                ", Technician='" + Technician + '\'' +
                ", estLKR=" + estLKR +
                ", reportFalt='" + reportFalt + '\'' +
                '}';
    }
}