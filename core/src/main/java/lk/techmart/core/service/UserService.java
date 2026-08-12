package lk.techmart.core.service;

import jakarta.ejb.Remote;
import lk.techmart.core.model.User;

import java.util.List;

@Remote
public interface UserService {

    void addUser(User user);
    User getUserByEmail(String email);

    User getUserById(Long id);
    void updateUser(User user);
    void deleteUser(Long id);
    List<User> getUsers();

}
