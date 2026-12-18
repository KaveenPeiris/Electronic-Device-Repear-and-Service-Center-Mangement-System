package Service;

import Model.dto.InvoiceDTO;
import Model.entity.InvoiceEntity;

import java.util.List;

public interface InvoiceService {
    String generateNextInvoiceId();
    boolean saveInvoiceAndCompletePayment(InvoiceDTO dto);
    InvoiceEntity getInvoiceByRepairId(String repairId);
    List<InvoiceEntity> getAllInvoices();
    double getTodayRevenue();
}