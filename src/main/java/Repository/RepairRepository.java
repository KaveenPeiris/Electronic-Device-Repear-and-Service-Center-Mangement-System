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

    public List<RepairEntity>getAllRepairs(){
        try(Session session1 = HibernateUtil.getSession()) {
            return session1.createQuery(
                    "FROM RepairEntity r ODER BY r.repairId DESC",
                    RepairEntity.class
            )
                    .getResultList();
        }catch (Exception e){
            e.printStackTrace();
            return Collections.emptyList();
        }
    }
public RepairEntity getRepairById(){
  if (repairId == null || repairId.isBlank()){
      return null;
  }
  try (Session session1 = HibernateUtil.getSession()){
      return session1.get(RepairEntity.class,repairId.trim());
  }catch (Exception e){
      e.printStackTrace();
      return null;
  }
}
public boolean saveRepair() {
    if (repair == null || getRepairById() == null || getRepairById().isBlank()) {
        return false;
    }
    Transaction transaction = null;
    try (Session session1 = HibernateUtil.getSession()){
        transaction = session1.beginTransaction();
        session1.persist(repair);
        transaction.commit();
        return true;
    }catch (Exception e){
        if (transaction != null && transaction.isActive()){
            try {
                transaction.rollback();
            }catch (Exception rollbackEx){
                rollbackEx.printStackTrace();
            }
        }
        e.printStackTrace();
        return false;
    }
    existing.setStatus(updateRepair.getStatus());
    existing.setServiceCharge(updateRepair.getServiceCharge());
    existing.setStatusTechnician(updateRepair.getTechnician());
    existing.setStatusDiganosisDetails(updateRepair.getDiganosisDetails());
    existing.setStatusTechnicainNots(updateRepair.getTechnicainNots());
    existing.setStatusEstDate(updateRepair.getEstDate());

    session.merge(existing);
    transaction.commit();

}catch(Exception e){
        if (transaction != null && transaction.isActive()){
            try {
                transaction.rollback();
            }catch (Exception rollbackEx){
                rollbackEx.printStackTrace();
            }

        }
        e.printStackTrace();
        return false;
    }

    public boolean cancleRepair(String repairId){
        if (repairId == null || repairId.isBlank()){
            return false;
        }
        Transaction transaction = null;
        try (Session session1 = HibernateUtil.getSession()){
            transaction =- session1.beginTransaction();
            RepairEntity existing = session1.get(RepairEntity.class,repairId.trim())

            if (existing == null) {
                try {
                    transaction.rollback();
                }catch (Exception rollbackEx){
                    rollbackEx.printStackTrace();
                }

            }
        }
            e.printStackTrace();
            return false;
    }
}

