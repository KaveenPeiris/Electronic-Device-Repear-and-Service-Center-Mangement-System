package Repository;

import Model.dto.PartsAllocationDTO;
import Model.entity.PartsAllocationEntity;
import Model.entity.SparepartsEntity;
import Util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PartsAllocationRepository {
    public boolean allocatePart(PartsAllocationDTO dto) {
        if (dto == null || dto.getRepairId() == null || dto.getPartId() == null || dto.getQuantity() <= 0) {
            return false;
        }
        Transaction transaction = null;

        try (Session session1 = HibernateUtil.getSession()) {
            transaction = session1.beginTransaction();

            SparepartsEntity spareparts = session1.get(SparepartsEntity.class, dto.getPartId().trim());
            if (spareparts == null || spareparts.getStockQuantity() < dto.getQuantity()) {
                return false;
            }
            String allocId = (dto.getAllocationId() == null || dto.getAllocationId().isBlank())
                    ? generateAllocationId()
                    : dto.getAllocationId().trim();

            double unitPrice = spareparts.getUnitPrice();
            double lineTotal = unitPrice * dto.getQuantity();

            PartsAllocationEntity entity = new PartsAllocationEntity();
            entity.setAllocationId(allocId);
            entity.setRepairId(dto.getRepairId().trim());
            entity.setPartId(spareparts.getPartId());
            entity.setRecordedPrice(unitPrice);
            entity.setQuantity(dto.getQuantity());
            entity.setLineTotal(lineTotal);

            session1.persist(entity);

            spareparts.setStockQuantity(spareparts.getStockQuantity() - dto.getQuantity());
            session1.merge(spareparts);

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
            System.err.println("Error allocation part: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    public boolean removeAllocation(String allocationId) {
        if (allocationId == null || allocationId.isBlank()) {
            return false;
        }
        Transaction transaction = null;

        try (Session session1 = HibernateUtil.getSession()) {
            transaction = session1.beginTransaction();

            PartsAllocationEntity allocation = session1.get(PartsAllocationEntity.class, allocationId.trim());
            if (allocation == null) {
                return false;
            }
            SparepartsEntity spareparts = session1.get(SparepartsEntity.class, allocation.getPartId());
            if (spareparts != null) {
                spareparts.setStockQuantity(spareparts.getStockQuantity() + allocation.getQuantity());
                session1.merge(spareparts);
            }
            session1.remove(allocation);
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
            System.err.println("Error Removing Allocation" + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    public List<PartsAllocationDTO> getAllocationByRepairId(String repairId) {
        if (repairId == null || repairId.isBlank()) {
            return Collections.emptyList();
        }
        try (Session session1 = HibernateUtil.getSession()) {
            List<PartsAllocationEntity> entities = session1.createQuery(
                            "FROM PartsAllocationEntity a WHERE a.repairId = :repairId ORDER BY a.allocationId ASC",
                            PartsAllocationEntity.class
                    )
                    .setParameter("repairId", repairId.trim())
                    .getResultList();

            List<PartsAllocationDTO> list = new ArrayList<>();
            for (PartsAllocationEntity a : entities) {
                SparepartsEntity spareparts = session1.get(SparepartsEntity.class, a.getPartId());
                String partName = (spareparts != null) ? spareparts.getPartName() : "Unknow Part";

                list.add(new PartsAllocationDTO(
                        a.getAllocationId(),
                        a.getRepairId(),
                        a.getPartId(),
                        partName,
                        a.getRecordedPrice(),
                        a.getQuantity(),
                        a.getLineTotal()
                ));
            }
            return list;

        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    public String generateAllocationId() {
        try (Session session1 = HibernateUtil.getSession()) {
            String lastId = session1.createQuery(
                            "SELECT a.allocationId FROM PartsAllocationEntity a ORDER BY a.allocationId DESC",
                            String.class
                    )
                    .setMaxResults(1)
                    .uniqueResult();

            if (lastId == null || !lastId.matches("AL\\d+")) {
                return "AL001";
            }

            int number = Integer.parseInt(lastId.substring(2));
            return String.format("AL%03d", number + 1);
        } catch (Exception e) {
            e.printStackTrace();
            return "AL001";
        }
    }
}