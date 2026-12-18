package Repository;

import Model.entity.RepairEntity;
import Util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class RepairRepository {

    public static final List<String> ACTIVE_STATUSES = Arrays.asList(
            "Received",
            "Diagnosing",
            "In Progress"
    );

    public List<RepairEntity> getAllRepairs() {
        try (Session session1 = HibernateUtil.getSession()) {
            return session1.createQuery(
                            "FROM RepairEntity r ORDER BY r.repairId DESC",
                            RepairEntity.class
                    )
                    .getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    public List<RepairEntity> getActiveRepairs() {
        try (Session session1 = HibernateUtil.getSession()) {
            return session1.createQuery(
                            "FROM RepairEntity r WHERE r.status IN (:statuses) ORDER BY r.repairId ASC",
                            RepairEntity.class
                    )
                    .setParameter("statuses", ACTIVE_STATUSES)
                    .getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    public RepairEntity getRepairById(String repairId) {
        if (repairId == null || repairId.isBlank()) {
            return null;
        }
        try (Session session1 = HibernateUtil.getSession()) {
            return session1.get(RepairEntity.class, repairId.trim());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public boolean saveRepair(RepairEntity repair) {
        if (repair == null || repair.getRepairId() == null || repair.getRepairId().isBlank()) {
            return false;
        }
        Transaction transaction = null;
        try (Session session1 = HibernateUtil.getSession()) {
            transaction = session1.beginTransaction();
            session1.persist(repair);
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
        if (updatedRepair == null || updatedRepair.getRepairId() == null || updatedRepair.getRepairId().isBlank()) {
            return false;
        }
        Transaction transaction = null;
        try (Session session1 = HibernateUtil.getSession()) {
            transaction = session1.beginTransaction();
            RepairEntity existing = session1.get(RepairEntity.class, updatedRepair.getRepairId().trim());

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

            session1.merge(existing);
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

    public boolean cancelRepair(String repairId) {
        if (repairId == null || repairId.isBlank()) {
            return false;
        }
        Transaction transaction = null;
        try (Session session1 = HibernateUtil.getSession()) {
            transaction = session1.beginTransaction();
            RepairEntity existing = session1.get(RepairEntity.class, repairId.trim());

            if (existing == null) {
                if (transaction.isActive()) {
                    transaction.rollback();
                }
                return false;
            }

            existing.setStatus("Cancelled");
            session1.merge(existing);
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