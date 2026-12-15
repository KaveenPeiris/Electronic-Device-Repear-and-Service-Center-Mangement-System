package Repository;

import Model.dto.SparepartDTO;
import Model.entity.SparepartsEntity;
import Util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Collections;
import java.util.List;

public class SparepartRepository {

    public boolean addSparePart(SparepartDTO dto) {
        if (dto == null) {
            return false;
        }

        String partId = dto.getPartId();
        if (partId == null || partId.isBlank()) {
            partId = genaretePartId();
        }

        SparepartsEntity entity = new SparepartsEntity();
        entity.setPartId(partId);
        entity.setPartName(dto.getPartName() != null ? dto.getPartName().trim() : "");
        entity.setCategory(dto.getCategory() != null ? dto.getCategory().trim() : "");
        entity.setCompatibleDevice(dto.getCompatibleDevice() != null ? dto.getCompatibleDevice().trim() : "");
        entity.setUnitPrice(dto.getUnitPrice());
        entity.setStockQuantity(dto.getStockQuantity());
        entity.setReorderLevel(dto.getReorderLevel());
        entity.setRestockQty(dto.getRestockQty());

        Transaction transaction = null;
        try (Session session1 = HibernateUtil.getSession()) {
            transaction = session1.beginTransaction();
            session1.persist(entity);
            transaction.commit();
            return true;
        } catch (Exception e) {
            try {
                if (transaction != null && transaction.isActive()) {
                    transaction.rollback();
                }
            } catch (Exception rollback) {
                rollback.printStackTrace();
            }
            System.err.println("Error Can't saving Spare Part :" + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    public boolean updateSparePart(SparepartDTO dto) {
        if (dto == null || dto.getPartId() == null || dto.getPartId().isBlank()) {
            return false;
        }

        Transaction transaction = null;
        try (Session session1 = HibernateUtil.getSession()) {
            transaction = session1.beginTransaction();
            SparepartsEntity entity = session1.get(SparepartsEntity.class, dto.getPartId().trim());

            if (entity == null) {
                return false;
            }

            entity.setPartName(dto.getPartName() != null ? dto.getPartName().trim() : "");
            entity.setCategory(dto.getCategory() != null ? dto.getCategory().trim() : "");
            entity.setCompatibleDevice(dto.getCompatibleDevice() != null ? dto.getCompatibleDevice().trim() : "");
            entity.setUnitPrice(dto.getUnitPrice());
            entity.setStockQuantity(dto.getStockQuantity());
            entity.setReorderLevel(dto.getReorderLevel());
            entity.setRestockQty(dto.getRestockQty());

            session1.merge(entity);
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
            System.err.println("Can't Update Spare part Error...: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteSparePart(String partId) {
        if (partId == null || partId.isBlank()) {
            return false;
        }

        Transaction transaction = null;
        try (Session session1 = HibernateUtil.getSession()) {
            transaction = session1.beginTransaction();
            SparepartsEntity entity = session1.get(SparepartsEntity.class, partId.trim());

            if (entity == null) {
                return false;
            }
            session1.remove(entity);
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
            System.err.println("Can't Delete Spare part Error...: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    public String genaretePartId() {
        try (Session session1 = HibernateUtil.getSession()) {
            String lastId = session1.createQuery(
                            "SELECT p.partId FROM SparepartsEntity p ORDER BY p.partId DESC",
                            String.class
                    )
                    .setMaxResults(1)
                    .uniqueResult();

            if (lastId == null || !lastId.matches("P\\d+")) {
                return "P001";
            }

            int number = Integer.parseInt(lastId.substring(1));
            return String.format("P%03d", number + 1);
        } catch (Exception e) {
            e.printStackTrace();
            return "P001";
        }
    }

    public List<SparepartsEntity> getAllSpareParts() {
        try (Session session1 = HibernateUtil.getSession()) {
            return session1.createQuery(
                            "FROM SparepartsEntity p ORDER BY p.partId ASC",
                            SparepartsEntity.class
                    )
                    .getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }
}