package Service.impl;

import Model.dto.DeviceIntakeDTO;
import Model.entity.DeviceIntakeEntity;
import Service.DeviceIntakeService;
import Util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.ArrayList;
import java.util.List;

public class DeviceIntakeServiceImpl implements DeviceIntakeService {



    @Override
    public boolean saveDeviceIntake(DeviceIntakeDTO dto) {
        Transaction transaction = null;
        try (Session session1 = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session1.beginTransaction();

            DeviceIntakeEntity entity = new DeviceIntakeEntity(
                    dto.getRepairId(),
                    dto.getCustomerId(),
                    dto.getDeviceType(),
                    dto.getBrand(),
                    dto.getModel(),
                    dto.getSerialNumber(),
                    dto.getRevciveDate(),
                    dto.getEstDate(),
                    dto.getTechnician(),
                    dto.getEstLKR(),
                    dto.getReportFalt()
            );
            session1.persist(entity);
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List<DeviceIntakeDTO> getAllDeviceIntakes() {
        List<DeviceIntakeDTO> list = new ArrayList<>();
        try (Session session1 = HibernateUtil.getSessionFactory().openSession()) {
            List<DeviceIntakeEntity> entities = session1.createQuery("FROM DeviceIntakeEntity", DeviceIntakeEntity.class).list();
            for (DeviceIntakeEntity e : entities) {
                list.add(new DeviceIntakeDTO(
                        e.getRepairId(),
                        e.getCustomerId(),
                        e.getDeviceType(),
                        e.getBrand(),
                        e.getModel(),
                        e.getSerialNumber(),
                        e.getRevciveDate(),
                        e.getEstDate(),
                        e.getTechnician(),
                        e.getEstLKR(),
                        e.getReportFalt()
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public String genarateRepairId() {
        try (Session session1 = HibernateUtil.getSessionFactory().openSession()) {
            String lastId = session1.createQuery(
                            "SELECT d.repairId FROM DeviceIntakeEntity d ORDER BY d.repairId DESC", String.class)
                    .setMaxResults(1)
                    .uniqueResult();

            if (lastId != null && lastId.startsWith("REP-")) {
                int num = Integer.parseInt(lastId.replace("REP-", "")) + 1;
                return String.format("REP-%03d", num);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "REP-001";
    }
}