package org.ejb;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.common.UserDto;
import org.entities.User;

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
                .map(u -> new UserDto(u.getId(), u.getUsername(), u.getEmail(), u.getDescription(), u.getCvFileName(),
                        u.getMedieAn1(), u.getMedieAn2(), u.getMedieAn3(), u.getMedieAn4()))
                .collect(Collectors.toList());
    }


    public UserDto findByUsername(String username) {
        try {
            org.entities.User user = entityManager.createQuery(
                            "SELECT u FROM User u WHERE u.username = :username", org.entities.User.class)
                    .setParameter("username", username)
                    .getSingleResult();
            return new UserDto(user.getId(), user.getUsername(), user.getEmail(), user.getDescription(), user.getCvFileName(),
                    user.getMedieAn1(), user.getMedieAn2(), user.getMedieAn3(), user.getMedieAn4());
        } catch (Exception e) {
            return null;
        }
    }

    public void updateProfile(String username, String description, String cvFileName,
                              String m1, String m2, String m3, String m4) {
        User user = entityManager.createQuery("SELECT u FROM User u WHERE u.username = :username", User.class)
                .setParameter("username", username)
                .getSingleResult();

        if (user != null) {
            user.setDescription(description);
            if (cvFileName != null) user.setCvFileName(cvFileName);
            user.setMedieAn1(m1);
            user.setMedieAn2(m2);
            user.setMedieAn3(m3);
            user.setMedieAn4(m4);
            entityManager.flush();
        }
    }
}