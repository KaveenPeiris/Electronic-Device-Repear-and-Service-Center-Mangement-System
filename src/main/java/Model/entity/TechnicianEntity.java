package Model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "technician")
public class TechnicianEntity {

    @Id
    @Column(name = "tech_id", length = 20, nullable = false)
    private String techId;

    @Column(name = "name", length = 100, nullable = false)
    private String name;

    @Column(name = "contact", length = 30)
    private String contact;

    @Column(name = "specialization", length = 100)
    private String specialization;

    @Column(name = "status", length = 30)
    private String status;

    public TechnicianEntity() {
    }

    public TechnicianEntity(String techId, String name, String contact, String specialization, String status) {
        this.techId = techId;
        this.name = name;
        this.contact = contact;
        this.specialization = specialization;
        this.status = status;
    }

    public String getTechId() {
        return techId;
    }

    public void setTechId(String techId) {
        this.techId = techId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}