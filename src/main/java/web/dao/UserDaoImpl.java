package web.dao;

import org.hibernate.exception.ConstraintViolationException;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import web.model.User;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.PersistenceException;
import jakarta.persistence.NoResultException;
import java.util.List;

@Repository
@Transactional
public class UserDaoImpl implements UserDao {

    @PersistenceContext
    private EntityManager entityManager;

    // все
    @Override
    public List<User> getAllUsers() {
        return entityManager.createQuery("from User", User.class).getResultList();
    }

    // новый
    @Override
    public void saveUser(User user) {
        try {
            entityManager.persist(user);
        } catch (PersistenceException e) {
            Throwable cause = e.getCause();
            if (cause instanceof ConstraintViolationException) {
                throw new IllegalArgumentException("Email уже существует, введите другой: " + user.getEmail());
            } else {
                throw e;
            }
        }
    }

    // обнов
    @Override
    public void updateUser(User user) {
        entityManager.merge(user);
    }

    // делит
    @Override
    public void deleteUser(Long id) {
        User user = getUserById(id);
        if (user != null) {
            entityManager.remove(user);
        }
    }

    // по id
    @Override
    public User getUserById(Long id) {
        return entityManager.find(User.class, User.class);
    }

    // по эмейл
    @Override
    public User getUserByEmail(String email) {
        try {
            return entityManager.createQuery(
                            "from User where email = :email", User.class)
                    .setParameter("email", email)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }
}