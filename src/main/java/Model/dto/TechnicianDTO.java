package Model.dto;

public class TechnicianDTO {

    private String techId;
    private String name;
    private String contact;
    private String specialization;
    private String status;

    public TechnicianDTO() {
    }

    public TechnicianDTO(String techId, String name, String contact, String specialization, String status) {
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

    @Override
    public String toString() {
        return "TechnicianDTO{" +
                "techId='" + techId + '\'' +
                ", name='" + name + '\'' +
                ", contact='" + contact + '\'' +
                ", specialization='" + specialization + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}