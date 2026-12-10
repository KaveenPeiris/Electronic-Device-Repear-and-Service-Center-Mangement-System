package Service.impl;

import Model.dto.CustomerDTO;
import Service.CustomerService;

import java.util.List;

public class CustomerServiceImpl implements CustomerService {
    @Override
    public boolean addCustomer(CustomerDTO customerDTO) {
        return false;
    }

    @Override
    public List<CustomerDTO> searchCustomers(String trim) {
        return List.of();
    }

    @Override
    public List<CustomerDTO> getAllCustomers() {
        return List.of();
    }

    @Override
    public boolean updateCustomer(CustomerDTO customerDTO) {
        return false;
    }

    @Override
    public boolean deleteCustomer(String trim) {
        return false;
    }

    @Override
    public String genarateId() {
        return "";
    }
}
