package Service;

import Model.dto.CustomerDTO;

import java.util.List;

public interface CustomerService {

    boolean addCustomer(CustomerDTO customerDTO);

    List<CustomerDTO> searchCustomers(String trim);

    List<CustomerDTO> getAllCustomers();

    boolean updateCustomer(CustomerDTO customerDTO);

    boolean deleteCustomer(String trim);

    String genarateId();
}
