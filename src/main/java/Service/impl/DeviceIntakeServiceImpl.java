package Service.impl;

import Model.dto.DeviceIntakeDTO;
import Model.entity.CustomerEntity;
import Model.entity.DeviceIntakeEntity;
import Model.entity.RepairEntity;
import Service.DeviceIntakeService;
import Util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.ArrayList;
import java.util.List;

public class DeviceIntakeServiceImpl implements DeviceIntakeService {

    @Override
    public boolean saveDeviceIntake(DeviceIntakeDTO dto) {
        if (dto == null) {
            return false;
        }

        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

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
            session.persist(entity);

            String customerName = dto.getCustomerId();
            if (dto.getCustomerId() != null && !dto.getCustomerId().isBlank()) {
                CustomerEntity customer = session.get(CustomerEntity.class, dto.getCustomerId().trim());
                if (customer != null && customer.getName() != null && !customer.getName().isBlank()) {
                    customerName = customer.getName();
                }
            }

            String repairId = dto.getRepairId() != null ? dto.getRepairId().trim() : null;
            if (repairId != null && !repairId.isBlank()) {
                RepairEntity existingRepair = session.get(RepairEntity.class, repairId);
                if (existingRepair == null) {
                    RepairEntity repair = new RepairEntity();
                    repair.setRepairId(repairId);
                    repair.setCustomerName(customerName);
                    repair.setDeviceInfo(buildDeviceInfo(dto));
                    repair.setReportFault(dto.getReportFalt());
                    repair.setReceiveDate(dto.getRevciveDate());
                    repair.setEstDate(dto.getEstDate());
                    repair.setTechnician(dto.getTechnician());
                    repair.setServiceCharge(dto.getEstLKR());
                    repair.setStatus("Received");
                    repair.setDiagnosisDetails("");
                    repair.setTechnicianNotes("");
                    session.persist(repair);
                }
            }

            transaction.commit();
            System.out.println("[DeviceIntakeServiceImpl] Saved intake & synced RepairEntity: " + repairId);
            return true;
        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                try {
                    transaction.rollback();
                } catch (Exception rollbackEx) {
                    rollbackEx.printStackTrace();
                }
            }
            System.err.println("[DeviceIntakeServiceImpl] saveDeviceIntake failed: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    private String buildDeviceInfo(DeviceIntakeDTO dto) {
        StringBuilder sb = new StringBuilder();
        if (dto.getBrand() != null && !dto.getBrand().isBlank()) {
            sb.append(dto.getBrand().trim());
        }
        if (dto.getModel() != null && !dto.getModel().isBlank()) {
            if (sb.length() > 0) sb.append(" ");
            sb.append(dto.getModel().trim());
        }
        if (sb.length() == 0 && dto.getDeviceType() != null) {
            sb.append(dto.getDeviceType().trim());
        }
        return sb.toString();
    }

    @Override
    public List<DeviceIntakeDTO> getAllDeviceIntakes() {
        List<DeviceIntakeDTO> list = new ArrayList<>();
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            List<DeviceIntakeEntity> entities = session.createQuery("FROM DeviceIntakeEntity", DeviceIntakeEntity.class).list();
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
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String lastId = session.createQuery(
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