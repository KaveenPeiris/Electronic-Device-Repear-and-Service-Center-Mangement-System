package Model.entity;

public class CustomerDTO {
    private String customername;

    public CustomerDTO(){

    }

    public String getCustomername() {
        return customername;
    }

    public void setCustomername(String customername) {
        this.customername = customername;
    }

    public CustomerDTO(String customername) {
        this.customername = customername;
    }

    @Override
    public String toString() {
        return "CustomerDTO{" +
                "customername='" + customername + '\'' +
                '}';
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    public CustomerDTO(String customername, String email, String phoneno, String address){
        this.customername = customername;
        this.email = email;
        this.phoneno = phoneno;
        this.adrdress = address;
    }

}
