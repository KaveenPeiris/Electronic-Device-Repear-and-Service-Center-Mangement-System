package Service.impl;

import Model.dto.CustomerDTO;
import Model.entity.CustomerEntity;
import Repository.CustomerRepository;
import Service.CustomerService;

import java.util.ArrayList;
import java.util.List;

public class CustomerServiceImpl implements CustomerService {

    CustomerRepository customerRepository = new CustomerRepository();

    @Override
    public boolean addCustomer(CustomerDTO customerDTO) {
        return customerRepository.addCustomer(customerDTO);
    }

    @Override
    public String genarateId() {
        return customerRepository.genarateId();
    }

    @Override
    public List<CustomerDTO> getAllCustomers() {
        List<CustomerEntity> entities = customerRepository.getAllCustomer();
        return toCustomerDtoList(entities);
    }

    @Override
    public boolean updateCustomer(CustomerDTO customerDTO) {
        return customerRepository.updateCustomer(
                customerDTO.getId(),
                customerDTO.getName(),
                customerDTO.getEmail(),
                customerDTO.getContact(),
                customerDTO.getAddress()
        );
    }

    @Override
    public boolean deleteCustomer(String id) {
        return customerRepository.deleteCustomer(id);
    }

    @Override
    public List<CustomerDTO> searchCustomers(String searchText) {
        List<CustomerEntity> entities = customerRepository.search(searchText);
        return toCustomerDtoList(entities);
    }

    private List<CustomerDTO> toCustomerDtoList(List<CustomerEntity> entities) {
        ArrayList<CustomerDTO> customerList = new ArrayList<>();
        if (entities == null) {
            return customerList;
        }

        entities.forEach(customerEntity -> {
            CustomerDTO customerDTO = new CustomerDTO();
            customerDTO.setId(customerEntity.getId());
            customerDTO.setName(customerEntity.getName());
            customerDTO.setEmail(customerEntity.getEmail());
            customerDTO.setContact(customerEntity.getContact());
            customerDTO.setAddress(customerEntity.getAddress());

            customerList.add(customerDTO);
        });

        return customerList;
    }
}