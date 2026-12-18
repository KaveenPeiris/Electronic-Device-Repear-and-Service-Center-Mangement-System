package Repository;

import Model.entity.RepairEntity;
import Util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Collections;
import java.util.List;

public class RepairRepository {

    public List<RepairEntity> getAllRepairs() {
        try (Session session = HibernateUtil.getSession()) {
            return session.createQuery(
                            "FROM RepairEntity r ORDER BY r.repairId DESC",
                            RepairEntity.class
                    )
                    .getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    public List<RepairEntity> getRepairsByStatuses(List<String> statuses) {
        try (Session session = HibernateUtil.getSession()) {
            return session.createQuery(
                            "FROM RepairEntity r WHERE r.status IN (:statuses) ORDER BY r.repairId ASC",
                            RepairEntity.class
                    )
                    .setParameter("statuses", statuses)
                    .getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    public RepairEntity getRepairById(String repairId) {
        try (Session session = HibernateUtil.getSession()) {
            return session.get(RepairEntity.class, repairId);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public boolean saveRepair(RepairEntity repair) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSession()) {
            transaction = session.beginTransaction();
            session.persist(repair);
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

    public boolean updateRepair(RepairEntity updatedRepair) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSession()) {
            transaction = session.beginTransaction();
            RepairEntity existing = session.get(RepairEntity.class, updatedRepair.getRepairId());

            if (existing == null) {
                if (transaction.isActive()) {
                    transaction.rollback();
                }
                return false;
            }

            existing.setStatus(updatedRepair.getStatus());
            existing.setServiceCharge(updatedRepair.getServiceCharge());
            existing.setTechnician(updatedRepair.getTechnician());
            existing.setDiagnosisDetails(updatedRepair.getDiagnosisDetails());
            existing.setTechnicianNotes(updatedRepair.getTechnicianNotes());
            existing.setEstDate(updatedRepair.getEstDate());

            session.merge(existing);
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

    public boolean updateRepairStatus(String repairId, String status) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSession()) {
            transaction = session.beginTransaction();
            RepairEntity existing = session.get(RepairEntity.class, repairId);

            if (existing == null) {
                if (transaction.isActive()) {
                    transaction.rollback();
                }
                return false;
            }

            existing.setStatus(status);
            session.merge(existing);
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
}