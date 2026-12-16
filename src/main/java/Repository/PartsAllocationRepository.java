package Repository;

import Model.dto.PartsAllocationDTO;
import Model.entity.PartsAllocationEntity;
import Model.entity.SparepartsEntity;
import Util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class PartsAllocationRepository {
    public boolean allocatePart(){
        if (dto == null || dto.getReairId() == null || dto.getPartId()== null || dto.getQuantity() <= 0){
            return false;

        }
        Transaction transaction = null;

        try (Session session1 = HibernateUtil.getSession()){
            transaction = session1.beginTransaction();

            SparepartsEntity spareparts = session1.get(SparepartsEntity.class,dto.getPartId().trim());
            if (spareparts == null || spareparts.getStockQuantity() < dto.getQuantity()){
                return false;
            }
            String allocId = (dto.getAllocationId()== null || dto.getAllocationId().trim());
                    ? generateAllocationId()
                    :dto.getAllocationId().trim();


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
        }catch (Exception e){
            try {
                if (transaction != null && transaction.isActive()){
                    transaction.rollback();
                }
            }catch (Exception rollbackEx){
                rollbackEx.printStackTrace();
            }
            System.err.println("Error allocation part: "+e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    public boolean removeAllocation(){

    }

    public List<PartsAllocationDTO>getAllocationByRepairId(){

    }

    public String generateAllocationId(){

    }
}
