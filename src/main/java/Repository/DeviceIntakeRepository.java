package Repository;

import Model.dto.DeviceIntakeDTO;
import Model.entity.DeviceIntakeEntity;
import Util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

public class DeviceIntakeRepository {

    public boolean addDeviceIntake(DeviceIntakeDTO dto) {
        if (dto == null) {
            return false;
        }

        String repairId = dto.getRepairId();
        if (repairId == null || repairId.isBlank()) {
            repairId = genareteId();
        }

        Transaction transaction = null;
        try (Session session = HibernateUtil.getSession()) {
            transaction = session.beginTransaction();

            DeviceIntakeEntity entity = new DeviceIntakeEntity();
            entity.setRepairId(repairId);
            entity.setCustomerId(dto.getCustomerId());
            entity.setDeviceType(dto.getDeviceType());
            entity.setBrand(dto.getBrand() != null ? dto.getBrand() : "");
            entity.setModel(dto.getModel() != null ? dto.getModel() : "");
            entity.setSerialNumber(dto.getSerialNumber() != null ? dto.getSerialNumber() : "");
            entity.setRevciveDate(dto.getRevciveDate() != null ? dto.getRevciveDate() : LocalDate.now());
            entity.setEstDate(dto.getEstDate() != null ? dto.getEstDate() : LocalDate.now().plusDays(3));
            entity.setTechnician(dto.getTechnician() != null ? dto.getTechnician() : "Unassigned");
            entity.setEstLKR(dto.getEstLKR());
            entity.setReportFalt(dto.getReportFalt() != null ? dto.getReportFalt() : "");

            session.persist(entity);
            transaction.commit();
            return true;
        } catch (Exception e) {
            try {
                if (transaction != null && transaction.isActive()) {
                    transaction.rollback();
                }
            } catch (Exception rollbackEx) {
                rollbackEx.printStackTrace();
            }
            System.err.println("Error saving DeviceIntake: " + e.getMessage());
            e.printStackTrace();
            Throwable root = e;
            while (root.getCause() != null) {
                root = root.getCause();
            }
            System.err.println("ROOT CAUSE: " + root.getMessage());
            return false;
        }
    }

    public String genareteId() {
        try (Session session = HibernateUtil.getSession()) {
            String lastId = session.createQuery(
                            "SELECT d.repairId FROM DeviceIntakeEntity d ORDER BY d.repairId DESC",
                            String.class
                    )
                    .setMaxResults(1)
                    .uniqueResult();

            if (lastId == null) {
                return "R001";
            }
            if (!lastId.matches("R\\d+")) {
                throw new IllegalStateException("Invalid Repair Id in the database : " + lastId);
            }
            int number = Integer.parseInt(lastId.substring(1));
            return String.format("R%03d", number + 1);
        }
    }

    public List<DeviceIntakeEntity> getAllDeviceIntake() {
        try (Session session = HibernateUtil.getSession()) {
            return session.createQuery("FROM DeviceIntakeEntity d", DeviceIntakeEntity.class)
                    .getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    public Long deviceIntakeCount() {
        try (Session session = HibernateUtil.getSession()) {
            Long count = session.createQuery("SELECT COUNT(d) FROM DeviceIntakeEntity d", Long.class)
                    .uniqueResult();
            return count != null ? count : 0L;
        }
    }
}