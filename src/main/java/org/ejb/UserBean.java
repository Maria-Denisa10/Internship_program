package org.ejb;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.common.UserDto;
import java.util.stream.Collectors;
import java.util.List;

@Stateless
public class UserBean {

    @PersistenceContext
    EntityManager entityManager;

    public List<UserDto> findAllUsers() {
        TypedQuery<org.entities.User> query = entityManager.createQuery("SELECT u FROM User u", org.entities.User.class);
        List<org.entities.User> users = query.getResultList();
        return users.stream()
                .map(u -> new UserDto(u.getId(), u.getUsername(), u.getEmail()))
                .collect(Collectors.toList());
    }
    public UserDto findByUsername(String username) {
        try {
            org.entities.User user = entityManager.createQuery(
                            "SELECT u FROM User u WHERE u.username = :username", org.entities.User.class)
                    .setParameter("username", username)
                    .getSingleResult();
            return new UserDto(user.getId(), user.getUsername(), user.getEmail());
        } catch (Exception e) {
            return null;
        }
    }
}