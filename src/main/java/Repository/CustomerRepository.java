package Repository;

import Model.dto.CustomerDTO;
import Model.entity.CustomerEntity;
import Util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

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
    public String genarateId(){

        Session session1 = HibernateUtil.getSession();

        String lastId = session1.createQuery(
                "SELECT c.id FROM CustomerEntity c ORDER BY c.id DESC",
                String.class
        )
                .setMaxResults(1)
                .uniqueResult();

        if (lastId == null){
            return "C001";
        }
        if (!lastId.matches("C\\d+")){
            throw new IllegalStateException("Invalide Customer ! The Customer was Not At the Database: "+lastId);
        }
        int number = Integer.parseInt(lastId.substring(1));
        return String.format("C%03d",number+1);
    }
    public List<CustomerEntity> getAllCustomer(){
        Session session1 = HibernateUtil.getSession();

        String HQL = "FROM CustomerEntity c";


        return session1.createQuery(HQL,Long.class).uniqueResult();
    }
    public Long customerCount(){
        Session session1 = HibernateUtil.getSession();

        String HQL ="SELECT COUNT(c) FROM CustomerEntity c";

        return session1.createQuery(HQL, Long.class).uniqueResult();
    }

    public CustomerEntity updateCustomerData(String id){
        Session session1 = HibernateUtil.getSession();

        String HQL = "FROM CustomerEntity WHERE id= :id";

        return session1.createQuery(HQL,CustomerEntity.class)
                .setParameter("id",id)
                .uniqueResult();
    }


}
