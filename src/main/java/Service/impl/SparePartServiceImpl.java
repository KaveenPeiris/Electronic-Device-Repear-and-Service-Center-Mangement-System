package Service.impl;

import Model.dto.SparepartDTO;
import Model.entity.SparepartsEntity;
import Repository.SparepartRepository;
import Service.SparePartService;

import java.util.List;

public class SparePartServiceImpl implements SparePartService {

    private final SparepartRepository sparepartRepository = new SparepartRepository();

    @Override
    public boolean addSparePart(SparepartDTO dto) {
        return sparepartRepository.addSparePart(dto);
    }

    @Override
    public boolean updateSparePart(SparepartDTO dto) {
        return sparepartRepository.updateSparePart(dto);
    }

    @Override
    public boolean deleteSparePart(String partId) {
        return sparepartRepository.deleteSparePart(partId);
    }

    @Override
    public String genaretePartId() {
        return sparepartRepository.genaretePartId();
    }

    @Override
    public List<SparepartsEntity> getAllSpareParts() {
        return sparepartRepository.getAllSpareParts();
    }
}