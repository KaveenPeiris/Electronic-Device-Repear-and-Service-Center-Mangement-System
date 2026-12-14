package Repository;

import Model.dto.DeviceIntakeDTO;
import Model.entity.DeviceIntakeEntity;
import Util.HibernateUtil;
import org.hibernate.Hibernate;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Collections;
import java.util.List;

import static javax.swing.text.html.HTML.Tag.OL;

public class DeviceIntakeRepository {

    public boolean addDeviceIntake(DeviceIntakeDTO) {
        if (dto == null) {
            return false;
        }
        Transaction transaction = null;
        try (Session session1 = HibernateUtil.getSession()) {
            transaction = session1.beginTransaction();

            DeviceIntakeEntity entity = new DeviceIntakeEntity();
            entity.setRepairId(dto.getRepairId());
            entity.setCustomerId(dto.getCustomerId());
            entity.setDeviceType(dto.getDeviceType());
            entity.setBrand(dto.getBrand());
            entity.setModel(dto.getModel());
            entity.setSerialNumber(dto.getSerialNumber());
            entity.setRevciveDate(dto.getRevciveDate());
            entity.setEstDate(dto.getEstDate());
            entity.setTechnician(dto.Technician());
            entity.setEstLKR(dto.EstLKR());
            entity.setReportFalt(dto.getReportFalt());

            session1.persist(entity);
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

    public String genareteId() {
        try (Session session1 = HibernateUtil.getSession()) {
            String lastId = session1.createQuery(
                            "SELECT d.repairId FROM DeviceIntakeEntity d ORDER BY d.repairId DESC",
                            String.class
                    )
                    .setMaxResults(1)
                    .uniqueResult();
            if (lastId == null) {
                return "R001";

            }
            if (!lastId.matches("R\\d+")) {
                throw new IllegalStateException("Invalid Repair Id in the database :" + lastId);

                int number = Integer.parseInt(lastId.substring(1));
                return String.format("R%03d", number + 1);
            }
        }
    }
    public List<DeviceIntakeEntity>getAllDeviceIntake(){
        try (Session session1 = HibernateUtil.getSession()){
            return session1.createQuery("FROM DeviceIntakeEntity d" , DeviceIntakeEntity.class)
                    .getResultList();


        }catch (Exception e){
            e.printStackTrace();
            return Collections.emptyList();
        }
    }
    public Long deviceIntakeCount(){
        try (Session session1 = HibernateUtil.getSession()){
            Long count = session1.createQuery("SELECT COUNT(d) FROM DeviceIntakeEntity d", Long.class)
                    .uniqueResult();
            return count != null ? count : OL;

        }
    }
    public DeviceIntakeEntity updateDeviceIntakeData(String repairId){
        try (Session session1 = HibernateUtil.getSession()){
            return session1.createQuery("FROM DeviceIntakeEntity d WHERE d.repairId = :repairId",DeviceIntakeEntity.class)
                    .setParameter("repairId",repairId)
                    .uniqueResult();

        }
    }
}
