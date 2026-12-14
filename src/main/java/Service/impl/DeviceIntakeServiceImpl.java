package Service.impl;

import Model.dto.DeviceIntakeDTO;
import Model.entity.DeviceIntakeEntity;
import Service.DeviceIntakeService;
import Util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class DeviceIntakeServiceImpl implements DeviceIntakeService {

    public boolean saveDeviceIntake(DeviceIntakeDTO dto){
        Transaction transaction = null;
        try (Session session1 = HibernateUtil.getSessionFactory().openSession()){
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
        }catch (Exception e){
            if (transaction !=null) transaction.rollback();
            e.printStackTrace();
            return false;
        }

    }
    public List<DeviceIntakeDTO>getAllDeviceIntakes(){

    }
}
