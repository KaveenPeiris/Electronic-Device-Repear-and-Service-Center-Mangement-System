package Repository;

import Model.dto.SparepartDTO;
import Model.entity.SparepartsEntity;
import Util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class SparepartRepository {
    public boolean addSparePart(SparepartDTO dto){
        if (dto==null){
            return false;
        }
        String partId = dto.getPartId();
        if (partId == null || partId.isBlank()){
            partId = genaretePartId();
        }
        SparepartsEntity entity = new SparepartsEntity();
        entity.setPartId(partId);
        entity.setPartName(dto.getPartName() != null ? dto.getPartName().trim() :"");
        entity.setCategory(dto.getCategory() ! = null ? dto.getCategory().trim() :"");
        entity.setCompatibleDevice(dto.getCompatibleDevice() !=null ? dto.getCompatibleDevice().trim() :"");
        entity.setUnitPrice(dto.getUnitPrice());
        entity.setStockQuantity(dto.getStockQuantity());
        entity.setRestockQty(dto.getRestockQty());

        Transaction transaction =null;
        try (Session session1 = HibernateUtil.getSession()){
            transaction = session1.beginTransaction();
            session1.persist(entity);
            transaction.commit();
            return true;

        }catch (Exception e){
            try {
                if (transaction !=null && transaction.isActive() ){
                    transaction.rollback();
                }
            }catch (Exception rollback){
                rollbackEx.printStackTrace();
            }
            System.err.println("Erro Can't saving Spare Part :"+e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    private String genaretePartId() {
    }
}
