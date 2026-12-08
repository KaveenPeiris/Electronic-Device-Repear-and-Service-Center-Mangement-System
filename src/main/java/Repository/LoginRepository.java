package Repository;

import Model.entity.UserEntity;
import Util.HibernateUtil;
import org.hibernate.Session;

public class LoginRepository {

    public UserEntity checkUserNameandPassword(String userName, String password) {
        try (Session session = HibernateUtil.getSession()) {
            String HQL = "FROM UserEntity WHERE username = :userName_1 AND password = :password_1";

            UserEntity userEntity = session.createQuery(HQL, UserEntity.class)
                    .setParameter("userName_1", userName)
                    .setParameter("password_1", password)
                    .uniqueResult();

            return userEntity;
        }
    }
}