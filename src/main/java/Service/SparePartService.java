package Service;
import Model.dto.SparepartDTO;
import Model.entity.SparepartsEntity;

import java.util.List;
public interface SparePartService {
    boolean addSparePart(SparepartDTO dto);
    boolean updateSparePart(SparepartDTO dto);
    boolean deleteSparePart(String partId);
    String genaretePartId();
    List<SparepartsEntity> getAllSpareParts();
}
