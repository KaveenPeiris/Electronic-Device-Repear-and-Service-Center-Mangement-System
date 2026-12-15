package Repository;

import Model.dto.TechnicianDTO;
import Model.entity.TechnicianEntity;
import Util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Collections;
import java.util.List;

public class TechnicianRepository {

    public boolean addTechnician(TechnicianDTO dto) {
        if (dto == null) {
            return false;
        }

        String techId = dto.getTechId();
        if (techId == null || techId.isBlank()) {
            techId = generateTechId();
        }

        TechnicianEntity entity = new TechnicianEntity();
        entity.setTechId(techId);
        entity.setName(dto.getName());
        entity.setContact(dto.getContact() != null ? dto.getContact().trim() : "");
        entity.setSpecialization(dto.getSpecialization() != null ? dto.getSpecialization().trim() : "");
        entity.setStatus(dto.getStatus() != null && !dto.getStatus().isBlank()
                ? dto.getStatus().trim()
                : "Available");

        Transaction transaction = null;
        try (Session session = HibernateUtil.getSession()) {
            transaction = session.beginTransaction();
            session.persist(entity);
            transaction.commit();
            return true;
        } catch (Exception e) {
            try {
                if (transaction != null && transaction.isActive()) {
                    transaction.rollback();
                }
            } catch (Exception rollbackEx) {
                rollbackEx.printStackTrace();
            }
            System.err.println("Error saving Technician: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    public String generateTechId() {
        try (Session session = HibernateUtil.getSession()) {
            String lastId = session.createQuery(
                            "SELECT t.techId FROM TechnicianEntity t ORDER BY t.techId DESC",
                            String.class
                    )
                    .setMaxResults(1)
                    .uniqueResult();

            if (lastId == null || !lastId.matches("T\\d+")) {
                return "T001";
            }

            int number = Integer.parseInt(lastId.substring(1));
            return String.format("T%03d", number + 1);
        } catch (Exception e) {
            e.printStackTrace();
            return "T001";
        }
    }

    public List<TechnicianEntity> getAllTechnicians() {
        try (Session session = HibernateUtil.getSession()) {
            return session.createQuery(
                            "FROM TechnicianEntity t ORDER BY t.techId ASC",
                            TechnicianEntity.class
                    )
                    .getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }
}