package Repository;

import Model.entity.RepairEntity;
import Util.HibernateUtil;
import org.hibernate.Session;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class RepairRepository {

    public static final List<String> ACTIVE_STATUSES = Arrays.asList(
            "Received",
            "Diagnosing",
            "In Progress"
    );

    public List<RepairEntity>getAllRepairs(){
        try(Session session1 = HibernateUtil.getSession()) {
            return session1.createQuery(
                    "FROM RepairEntity r ODER BY r.repairId DESC",
                    RepairEntity.class
            )
                    .getResultList();
        }catch (Exception e){
            e.printStackTrace();
            return Collections.emptyList();
        }
    }
public
}
