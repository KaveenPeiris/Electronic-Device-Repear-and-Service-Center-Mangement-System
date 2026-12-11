package Repository;

import Model.dto.CustomerDTO;
import Model.entity.CustomerEntity;
import Util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Collections;
import java.util.List;

public class CustomerRepository {

    public boolean addCustomer(CustomerDTO customerDTO) {
        if (customerDTO == null) {
            return false;
        }

        Transaction transaction = null;
        try (Session session = HibernateUtil.getSession()) {
            transaction = session.beginTransaction();

            CustomerEntity customer = new CustomerEntity();
            customer.setId(customerDTO.getId());
            customer.setName(customerDTO.getName());
            customer.setEmail(customerDTO.getEmail());
            customer.setContact(customerDTO.getContact());
            customer.setAddress(customerDTO.getAddress());

            session.persist(customer);
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null && transaction.getStatus().canRollback()) {
                transaction.rollback();
            }
            e.printStackTrace();
            return false;
        }
    }

    public String genarateId() {
        try (Session session = HibernateUtil.getSession()) {
            String lastId = session.createQuery(
                            "SELECT c.id FROM CustomerEntity c ORDER BY c.id DESC",
                            String.class
                    )
                    .setMaxResults(1)
                    .uniqueResult();

            if (lastId == null) {
                return "C001";
            }
            if (!lastId.matches("C\\d+")) {
                throw new IllegalStateException("Invalid Customer ID in database: " + lastId);
            }
            int number = Integer.parseInt(lastId.substring(1));
            return String.format("C%03d", number + 1);
        }
    }

    public List<CustomerEntity> getAllCustomer() {
        try (Session session = HibernateUtil.getSession()) {
            return session.createQuery("FROM CustomerEntity c", CustomerEntity.class)
                    .getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    public Long customerCount() {
        try (Session session = HibernateUtil.getSession()) {
            Long count = session.createQuery("SELECT COUNT(c) FROM CustomerEntity c", Long.class)
                    .uniqueResult();
            return count != null ? count : 0L;
        }
    }

    public CustomerEntity updateCustomerData(String id) {
        try (Session session = HibernateUtil.getSession()) {
            return session.createQuery("FROM CustomerEntity c WHERE c.id = :id", CustomerEntity.class)
                    .setParameter("id", id)
                    .uniqueResult();
        }
    }

    public boolean updateCustomer(String id, String name, String email, String contact, String address) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSession()) {
            transaction = session.beginTransaction();

            String hql = "UPDATE CustomerEntity c SET " +
                    "c.name = :name, " +
                    "c.email = :email, " +
                    "c.contact = :contact, " +
                    "c.address = :address " +
                    "WHERE c.id = :id";

            int rows = session.createMutationQuery(hql)
                    .setParameter("id", id)
                    .setParameter("name", name)
                    .setParameter("email", email)
                    .setParameter("contact", contact)
                    .setParameter("address", address)
                    .executeUpdate();

            transaction.commit();
            return rows > 0;
        } catch (Exception e) {
            if (transaction != null && transaction.getStatus().canRollback()) {
                transaction.rollback();
            }
            e.printStackTrace();
            return false;
        }
    }

    public boolean isCustomerExists(String id) {
        try (Session session = HibernateUtil.getSession()) {
            CustomerEntity customer = session.find(CustomerEntity.class, id);
            return customer != null;
        }
    }

    public boolean deleteCustomer(String id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSession()) {
            transaction = session.beginTransaction();

            String hql = "DELETE FROM CustomerEntity c WHERE c.id = :id";
            int rows = session.createMutationQuery(hql)
                    .setParameter("id", id)
                    .executeUpdate();

            transaction.commit();
            return rows > 0;
        } catch (Exception e) {
            if (transaction != null && transaction.getStatus().canRollback()) {
                transaction.rollback();
            }
            e.printStackTrace();
            return false;
        }
    }

    public static CustomerEntity getDeleteCustomerDetails(String id) {
        try (Session session = HibernateUtil.getSession()) {
            return session.createQuery("FROM CustomerEntity c WHERE c.id = :id", CustomerEntity.class)
                    .setParameter("id", id)
                    .uniqueResult();
        }
    }

    public List<CustomerEntity> search(String searchText) {
        String pattern = "%" + (searchText == null ? "" : searchText.trim().toLowerCase()) + "%";
        try (Session session = HibernateUtil.getSession()) {
            return session.createQuery(
                            "FROM CustomerEntity c WHERE " +
                                    "LOWER(c.id) LIKE :search OR " +
                                    "LOWER(c.name) LIKE :search OR " +
                                    "LOWER(c.email) LIKE :search OR " +
                                    "LOWER(c.contact) LIKE :search OR " +
                                    "LOWER(c.address) LIKE :search",
                            CustomerEntity.class
                    )
                    .setParameter("search", pattern)
                    .getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }
}