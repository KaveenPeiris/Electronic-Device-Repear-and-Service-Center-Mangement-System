package Service.impl;

import Model.dto.InvoiceDTO;
import Model.entity.InvoiceEntity;
import Model.entity.RepairEntity;
import Repository.InvoiceRepository;
import Service.InvoiceService;
import Util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class InvoiceServiceImpl implements InvoiceService {

    private final InvoiceRepository invoiceRepository = new InvoiceRepository();

    @Override
    public String generateNextInvoiceId() {
        String lastId = invoiceRepository.getLastInvoiceId();
        if (lastId != null && lastId.startsWith("INV-")) {
            try {
                int next = Integer.parseInt(lastId.replace("INV-", "").trim()) + 1;
                return String.format("INV-%03d", next);
            } catch (NumberFormatException ignored) {
            }
        }
        return "INV-001";
    }

    @Override
    public boolean saveInvoiceAndCompletePayment(InvoiceDTO dto) {
        if (dto == null || dto.getRepairId() == null || dto.getRepairId().isBlank()) {
            return false;
        }
        if (dto.getServiceCharge() < 0 || dto.getAmountPaid() < 0) {
            return false;
        }

        double partsTotal = Math.max(0.0, dto.getPartsTotal());
        double serviceCharge = Math.max(0.0, dto.getServiceCharge());
        double grandTotal = partsTotal + serviceCharge;
        double amountPaid = Math.max(0.0, dto.getAmountPaid());

        if (amountPaid < grandTotal) {
            return false;
        }

        double balanceChange = amountPaid - grandTotal;

        Transaction transaction = null;
        try (Session session = HibernateUtil.getSession()) {
            transaction = session.beginTransaction();

            InvoiceEntity entity = new InvoiceEntity();
            entity.setInvoiceId(
                    (dto.getInvoiceId() == null || dto.getInvoiceId().isBlank())
                            ? generateNextInvoiceId()
                            : dto.getInvoiceId().trim()
            );
            entity.setRepairId(dto.getRepairId().trim());
            entity.setCustomerName(dto.getCustomerName());
            entity.setPhone(dto.getPhone());
            entity.setDeviceInfo(dto.getDeviceInfo());
            entity.setTechnician(dto.getTechnician());
            entity.setPartsTotal(partsTotal);
            entity.setServiceCharge(serviceCharge);
            entity.setGrandTotal(grandTotal);
            entity.setPaymentMethod(dto.getPaymentMethod());
            entity.setAmountPaid(amountPaid);
            entity.setBalanceChange(balanceChange);
            entity.setPaymentStatus("PAID");
            entity.setCreatedAt(LocalDateTime.now());

            session.persist(entity);

            RepairEntity repair = session.get(RepairEntity.class, dto.getRepairId().trim());
            if (repair != null) {
                repair.setServiceCharge(serviceCharge);
                repair.setStatus("Completed");
                session.merge(repair);
            }

            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                try {
                    transaction.rollback();
                } catch (Exception rollbackEx) {
                    rollbackEx.printStackTrace();
                }
            }
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public InvoiceEntity getInvoiceByRepairId(String repairId) {
        if (repairId == null || repairId.isBlank()) {
            return null;
        }
        return invoiceRepository.findByRepairId(repairId.trim());
    }

    @Override
    public List<InvoiceEntity> getAllInvoices() {
        return invoiceRepository.findAll();
    }

    @Override
    public double getTodayRevenue() {
        LocalDateTime startOfDay = LocalDate.now().atStartOfDay();
        LocalDateTime endOfDay = startOfDay.plusDays(1);
        return invoiceRepository.sumPaidBetween(startOfDay, endOfDay);
    }
}