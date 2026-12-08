package Model.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "customer")
public class CustomerDTO {

    private String customername;
    private String email;
    private String phoneno;
    private String address;


    public CustomerDTO() {

    }

    public CustomerDTO(String customername) {
        this.customername = customername;
    }

    public CustomerDTO(String customername, String email, String phoneno, String address) {
        this.customername = customername;
        this.email = email;
        this.phoneno = phoneno;
        this.address = address;
    }


    public String getCustomername() {
        return customername;
    }

    public void setCustomername(String customername) {
        this.customername = customername;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneno() {
        return phoneno;
    }

    public void setPhoneno(String phoneno) {
        this.phoneno = phoneno;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }


    @Override
    public String toString() {
        return "CustomerDTO{" +
                "customername='" + customername + '\'' +
                ", email='" + email + '\'' +
                ", phoneno='" + phoneno + '\'' +
                ", address='" + address + '\'' +
                '}';
    }
}
