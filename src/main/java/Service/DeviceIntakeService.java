package Service;

import Model.dto.DeviceIntakeDTO;

import java.util.List;

public interface DeviceIntakeService {

    boolean saveDeviceIntake(DeviceIntakeDTO dto);

    List<DeviceIntakeDTO> getAllDeviceIntakes();

    String genarateRepairId();
}
