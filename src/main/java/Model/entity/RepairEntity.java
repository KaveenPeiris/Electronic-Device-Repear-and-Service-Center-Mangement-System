package Model.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;

@Entity
@Table(name = "Repair")
public class RepairEntity {

    @Id
    private String repairId;
    private String customerName;
    private String deviceInfo;
    private String reportFault;
    private String technician;
    private LocalDate receiveDate;
    private LocalDate estDate;
    private String status;
    private double serviceCharge;
    private String diagnosisDetails;
    private String technicianNotes;

    public RepairEntity() {
    }

    public RepairEntity(
            String repairId,
            String customerName,
            String deviceInfo,
            String reportFault,
            String technician,
            LocalDate receiveDate,
            LocalDate estDate,
            String status,
            double serviceCharge,
            String diagnosisDetails,
            String technicianNotes
    ) {
        this.repairId = repairId;
        this.customerName = customerName;
        this.deviceInfo = deviceInfo;
        this.reportFault = reportFault;
        this.technician = technician;
        this.receiveDate = receiveDate;
        this.estDate = estDate;
        this.status = status;
        this.serviceCharge = serviceCharge;
        this.diagnosisDetails = diagnosisDetails;
        this.technicianNotes = technicianNotes;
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

    public String getDeviceInfo() {
        return deviceInfo;
    }

    public void setDeviceInfo(String deviceInfo) {
        this.deviceInfo = deviceInfo;
    }

    public String getReportFault() {
        return reportFault;
    }

    public void setReportFault(String reportFault) {
        this.reportFault = reportFault;
    }

    public String getTechnician() {
        return technician;
    }

    public void setTechnician(String technician) {
        this.technician = technician;
    }

    public LocalDate getReceiveDate() {
        return receiveDate;
    }

    public void setReceiveDate(LocalDate receiveDate) {
        this.receiveDate = receiveDate;
    }

    public LocalDate getEstDate() {
        return estDate;
    }

    public void setEstDate(LocalDate estDate) {
        this.estDate = estDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getServiceCharge() {
        return serviceCharge;
    }

    public void setServiceCharge(double serviceCharge) {
        this.serviceCharge = serviceCharge;
    }

    public String getDiagnosisDetails() {
        return diagnosisDetails;
    }

    public void setDiagnosisDetails(String diagnosisDetails) {
        this.diagnosisDetails = diagnosisDetails;
    }

    public String getTechnicianNotes() {
        return technicianNotes;
    }

    public void setTechnicianNotes(String technicianNotes) {
        this.technicianNotes = technicianNotes;
    }

    @Override
    public String toString() {
        return "RepairEntity{" +
                "repairId='" + repairId + '\'' +
                ", customerName='" + customerName + '\'' +
                ", deviceInfo='" + deviceInfo + '\'' +
                ", reportFault='" + reportFault + '\'' +
                ", technician='" + technician + '\'' +
                ", receiveDate=" + receiveDate +
                ", estDate=" + estDate +
                ", status='" + status + '\'' +
                ", serviceCharge=" + serviceCharge +
                ", diagnosisDetails='" + diagnosisDetails + '\'' +
                ", technicianNotes='" + technicianNotes + '\'' +
                '}';
    }
}