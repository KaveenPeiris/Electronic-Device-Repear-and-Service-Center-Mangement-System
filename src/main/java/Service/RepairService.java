package Service;

import Model.entity.RepairEntity;
import java.util.List;

public interface RepairService {
    List<RepairEntity> getAllRepairs();
    List<RepairEntity> getActiveRepairs();
    RepairEntity getRepairById(String repairId);
    boolean saveRepair(RepairEntity repair);
    boolean updateRepair(RepairEntity updatedRepair);
    boolean cancelRepair(String repairId);
}