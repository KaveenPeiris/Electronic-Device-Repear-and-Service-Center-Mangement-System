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
            entity.setTechnician(dto.getTechnician());
            entity.setEstLKR(dto.getEstLKR());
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
                throw new IllegalStateException("Invalid Repair Id in the database : " + lastId);
            }
            int number = Integer.parseInt(lastId.substring(1));
            return String.format("R%03d", number + 1);
        }
    }

    public List<DeviceIntakeEntity> getAllDeviceIntake() {
        try (Session session1 = HibernateUtil.getSession()) {
            return session1.createQuery("FROM DeviceIntakeEntity d", DeviceIntakeEntity.class)
                    .getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    public Long deviceIntakeCount() {
        try (Session session1 = HibernateUtil.getSession()) {
            Long count = session1.createQuery("SELECT COUNT(d) FROM DeviceIntakeEntity d", Long.class)
                    .uniqueResult();
            return count != null ? count : 0L;
        }
    }

    public DeviceIntakeEntity updateDeviceIntakeData(String repairId) {
        try (Session session1 = HibernateUtil.getSession()) {
            return session1.createQuery("FROM DeviceIntakeEntity d WHERE d.repairId = :repairId", DeviceIntakeEntity.class)
                    .setParameter("repairId", repairId)
                    .uniqueResult();
        }
    }

    public boolean updateDeviceIntake(String repairId, String customerId, String deviceType, String brand,
                                      String model, String serialNumber, LocalDate revciveDate, LocalDate estDate,
                                      String technician, double estLKR, String reportFalt) {
        Transaction transaction = null;
        try (Session session1 = HibernateUtil.getSession()) {
            transaction = session1.beginTransaction();

            String hql = "UPDATE DeviceIntakeEntity d SET " +
                    "d.customerId = :customerId, " +
                    "d.deviceType = :deviceType, " +
                    "d.brand = :brand, " +
                    "d.model = :model, " +
                    "d.serialNumber = :serialNumber, " +
                    "d.revciveDate = :revciveDate, " +
                    "d.estDate = :estDate, " +
                    "d.Technician = :technician, " +
                    "d.estLKR = :estLKR, " +
                    "d.reportFalt = :reportFalt " +
                    "WHERE d.repairId = :repairId";

            int rows = session1.createMutationQuery(hql)
                    .setParameter("repairId", repairId)
                    .setParameter("customerId", customerId)
                    .setParameter("deviceType", deviceType)
                    .setParameter("brand", brand)
                    .setParameter("model", model)
                    .setParameter("serialNumber", serialNumber)
                    .setParameter("revciveDate", revciveDate)
                    .setParameter("estDate", estDate)
                    .setParameter("technician", technician)
                    .setParameter("estLKR", estLKR)
                    .setParameter("reportFalt", reportFalt)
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

    public boolean isDeviceIntake(String repairId) {
        try (Session session1 = HibernateUtil.getSession()) {
            DeviceIntakeEntity entity = session1.find(DeviceIntakeEntity.class, repairId);
            return entity != null;
        }
    }

    public boolean deleteDeviceIntake(String repairId) {
        Transaction transaction = null;
        try (Session session1 = HibernateUtil.getSession()) {
            transaction = session1.beginTransaction();

            String hql = "DELETE FROM DeviceIntakeEntity d WHERE d.repairId = :repairId";
            int rows = session1.createMutationQuery(hql)
                    .setParameter("repairId", repairId)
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

    public static DeviceIntakeEntity getDeleteDeviceIntakeDetails(String repairId) {
        try (Session session1 = HibernateUtil.getSession()) {
            return session1.createQuery("FROM DeviceIntakeEntity d WHERE d.repairId = :repairId", DeviceIntakeEntity.class)
                    .setParameter("repairId", repairId)
                    .uniqueResult();
        }
    }

    public List<DeviceIntakeEntity> search(String searchText) {
        String pattern = "%" + (searchText == null ? "" : searchText.trim().toLowerCase()) + "%";
        try (Session session1 = HibernateUtil.getSession()) {
            return session1.createQuery(
                            "FROM DeviceIntakeEntity d WHERE " +
                                    "LOWER(d.repairId) LIKE :search OR " +
                                    "LOWER(d.customerId) LIKE :search OR " +
                                    "LOWER(d.deviceType) LIKE :search OR " +
                                    "LOWER(d.brand) LIKE :search OR " +
                                    "LOWER(d.model) LIKE :search OR " +
                                    "LOWER(d.serialNumber) LIKE :search OR " +
                                    "LOWER(d.Technician) LIKE :search OR " +
                                    "LOWER(d.reportFalt) LIKE :search",
                            DeviceIntakeEntity.class
                    )
                    .setParameter("search", pattern)
                    .getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }
}