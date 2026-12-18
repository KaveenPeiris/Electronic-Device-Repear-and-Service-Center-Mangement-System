package Repository;

import Model.entity.InvoiceEntity;
import Util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

public class InvoiceRepository {

    public boolean save(InvoiceEntity invoice) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSession()) {
            transaction = session.beginTransaction();
            session.persist(invoice);
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                try {
                    transaction.rollback();
                } catch (Exception rollbackEx) {
                    rollbackEx.printStackTrace();
                }
            }
            e.printStackTrace();
            return false;
        }
    }

    public InvoiceEntity findByRepairId(String repairId) {
        try (Session session = HibernateUtil.getSession()) {
            return session.createQuery(
                            "FROM InvoiceEntity i WHERE i.repairId = :repairId ORDER BY i.createdAt DESC",
                            InvoiceEntity.class
                    )
                    .setParameter("repairId", repairId)
                    .setMaxResults(1)
                    .uniqueResult();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<InvoiceEntity> findAll() {
        try (Session session = HibernateUtil.getSession()) {
            return session.createQuery("FROM InvoiceEntity i ORDER BY i.createdAt DESC", InvoiceEntity.class)
                    .getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    public String getLastInvoiceId() {
        try (Session session = HibernateUtil.getSession()) {
            return session.createQuery(
                            "SELECT i.invoiceId FROM InvoiceEntity i ORDER BY i.invoiceId DESC",
                            String.class
                    )
                    .setMaxResults(1)
                    .uniqueResult();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public double sumPaidBetween(LocalDateTime start, LocalDateTime end) {
        try (Session session = HibernateUtil.getSession()) {
            Double total = session.createQuery(
                            "SELECT COALESCE(SUM(i.grandTotal), 0.0) FROM InvoiceEntity i WHERE i.paymentStatus = 'PAID' AND i.createdAt >= :start AND i.createdAt < :end",
                            Double.class
                    )
                    .setParameter("start", start)
                    .setParameter("end", end)
                    .uniqueResult();
            return total == null ? 0.0 : total;
        } catch (Exception e) {
            e.printStackTrace();
            return 0.0;
        }
    }
}