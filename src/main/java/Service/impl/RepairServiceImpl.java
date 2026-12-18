package Service.impl;

import Model.entity.RepairEntity;
import Repository.RepairRepository;
import Service.RepairService;

import java.util.Arrays;
import java.util.List;

public class RepairServiceImpl implements RepairService {

    private static final List<String> ACTIVE_STATUSES = Arrays.asList(
            "Received",
            "Diagnosing",
            "In Progress"
    );

    private static final String CANCELLED_STATUS = "Cancelled";

    private final RepairRepository repairRepository = new RepairRepository();

    @Override
    public List<RepairEntity> getAllRepairs() {
        return repairRepository.getAllRepairs();
    }

    @Override
    public List<RepairEntity> getActiveRepairs() {
        return repairRepository.getRepairsByStatuses(ACTIVE_STATUSES);
    }

    @Override
    public RepairEntity getRepairById(String repairId) {
        if (repairId == null || repairId.isBlank()) {
            return null;
        }
        return repairRepository.getRepairById(repairId.trim());
    }

    @Override
    public boolean saveRepair(RepairEntity repair) {
        if (repair == null || repair.getRepairId() == null || repair.getRepairId().isBlank()) {
            return false;
        }
        repair.setRepairId(repair.getRepairId().trim());
        return repairRepository.saveRepair(repair);
    }

    @Override
    public boolean updateRepair(RepairEntity updatedRepair) {
        if (updatedRepair == null || updatedRepair.getRepairId() == null || updatedRepair.getRepairId().isBlank()) {
            return false;
        }
        if (updatedRepair.getServiceCharge() < 0) {
            return false;
        }

        updatedRepair.setRepairId(updatedRepair.getRepairId().trim());
        if (updatedRepair.getTechnician() != null) {
            updatedRepair.setTechnician(updatedRepair.getTechnician().trim());
        }
        if (updatedRepair.getDiagnosisDetails() != null) {
            updatedRepair.setDiagnosisDetails(updatedRepair.getDiagnosisDetails().trim());
        }
        if (updatedRepair.getTechnicianNotes() != null) {
            updatedRepair.setTechnicianNotes(updatedRepair.getTechnicianNotes().trim());
        }

        return repairRepository.updateRepair(updatedRepair);
    }

    @Override
    public boolean cancelRepair(String repairId) {
        if (repairId == null || repairId.isBlank()) {
            return false;
        }
        return repairRepository.updateRepairStatus(repairId.trim(), CANCELLED_STATUS);
    }
}