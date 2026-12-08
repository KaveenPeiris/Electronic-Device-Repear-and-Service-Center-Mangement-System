package Repository;

import Model.dto.CustomerDTO;
import Model.entity.CustomerEntity;
import Util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class CustomerRepository {

    CustomerEntity customer = new CustomerEntity();

    public boolean addCustomer(CustomerDTO customerDTO){
        Session session1 = HibernateUtil.getSession();

        Transaction transaction = session1.beginTransaction();

        customer.setId(customer.getId());
        customer.setName(customer.getName());
        customer.setEmail(customer.getEmail());
        customer.setContact(customerDTO.getContact());
        customer.setAddress(customer.getAddress());

        session1.persist(customer);
        transaction.commit();

        return true;
    }
}
