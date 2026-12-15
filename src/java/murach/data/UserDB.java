package murach.data;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.TypedQuery;
import java.util.List;
import murach.bussiness.User;

public class UserDB {

    public static int insert(User user) {
        EntityManager em = DBUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction trans = em.getTransaction();
        trans.begin();
        try {
            em.persist(user);
            trans.commit();
            return 1;
        } catch (Exception e) {
            System.out.println(e);
            if (trans.isActive()) {
                trans.rollback();
            }
            return 0;
        } finally {
            em.close();
        }
    }

    public static int update(User user) {
        EntityManager em = DBUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction trans = em.getTransaction();
        trans.begin();
        try {
            TypedQuery<User> query = em.createQuery(
                    "SELECT u FROM User u WHERE u.email = :email", User.class);
            query.setParameter("email", user.getEmail());
            List<User> users = query.setMaxResults(1).getResultList();
            if (users.isEmpty()) {
                trans.rollback();
                return 0;
            }

            User existingUser = users.get(0);
            existingUser.setFirstName(user.getFirstName());
            existingUser.setLastName(user.getLastName());
            trans.commit();
            return 1;
        } catch (Exception e) {
            System.out.println(e);
            if (trans.isActive()) {
                trans.rollback();
            }
            return 0;
        } finally {
            em.close();
        }
    }

    public static int delete(User user) {
        EntityManager em = DBUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction trans = em.getTransaction();
        trans.begin();
        try {
            TypedQuery<User> query = em.createQuery(
                    "SELECT u FROM User u WHERE u.email = :email", User.class);
            query.setParameter("email", user.getEmail());
            List<User> users = query.setMaxResults(1).getResultList();
            if (users.isEmpty()) {
                trans.rollback();
                return 0;
            }

            em.remove(users.get(0));
            trans.commit();
            return 1;
        } catch (Exception e) {
            System.out.println(e);
            if (trans.isActive()) {
                trans.rollback();
            }
            return 0;
        } finally {
            em.close();
        }
    }

    public static User selectUser(String email) {
        EntityManager em = DBUtil.getEntityManagerFactory().createEntityManager();
        try {
            TypedQuery<User> query = em.createQuery(
                    "SELECT u FROM User u WHERE u.email = :email", User.class);
            query.setParameter("email", email);
            List<User> users = query.setMaxResults(1).getResultList();
            return users.isEmpty() ? null : users.get(0);
        } finally {
            em.close();
        }
    }

    public static boolean emailExists(String email) {
        User user = selectUser(email);
        return user != null;
    }
}
