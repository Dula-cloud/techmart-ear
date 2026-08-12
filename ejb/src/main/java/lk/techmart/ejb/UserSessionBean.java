package lk.techmart.ejb;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import lk.techmart.core.model.User;
import lk.techmart.core.service.UserService;

import java.util.List;

@Stateless
public class UserSessionBean implements UserService {

    @PersistenceContext(unitName = "techmartPU")
    EntityManager em;


    @Override
    public User getUserById(Long id) {
        System.out.println("getUserById");
        return null;
    }

    @Override
    public void addUser(User user) {
        em.persist(user);
        em.flush();
    }

    @Override
    public User getUserByEmail(String email) {
        try {

            User user = em.createQuery("SELECT u FROM User u WHERE u.email = :email",User.class)
                    .setParameter("email",email).getSingleResult();
            return user;

        }catch (NoResultException e){
            System.out.println("User not found with email:"+email);
           return null;
        }
    }

    @Override
    public void updateUser(User user) {
        System.out.println("updateUser");
    }

    @Override
    public void deleteUser(Long id) {
        System.out.println("deleteUser");
    }

    @Override
    public List<User> getUsers() {
        return List.of();
    }
}
