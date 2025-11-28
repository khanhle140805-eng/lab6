package poly.dao;


import javax.persistence.EntityManager;

import poly.entity.User;
import poly.util.JpaUtils;

public class UserDAOImpl {
    public User findById(String id) {
        EntityManager em = JpaUtils.getEntityManager();
        try {
            return em.find(User.class, id);
        } finally {
            em.close();
        }
    }
}