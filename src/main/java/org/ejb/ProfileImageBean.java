package org.ejb;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.util.List;

@Stateless
public class ProfileImageBean {

    @PersistenceContext
    EntityManager entityManager;

    public String getFileNameByEmail(String email) {
        List<?> result = entityManager
                .createNativeQuery("SELECT file_name FROM user_profile_image WHERE email = ?")
                .setParameter(1, email)
                .getResultList();

        if (result == null || result.isEmpty()) {
            return null;
        }
        return (String) result.get(0);
    }

    public String getContentTypeByEmail(String email) {
        List<?> result = entityManager
                .createNativeQuery("SELECT content_type FROM user_profile_image WHERE email = ?")
                .setParameter(1, email)
                .getResultList();

        if (result == null || result.isEmpty()) {
            return null;
        }
        return (String) result.get(0);
    }


    public void upsertProfileImage(String email, String fileName, String contentType) {
        int updated = entityManager
                .createNativeQuery("UPDATE user_profile_image SET file_name = ?, content_type = ? WHERE email = ?")
                .setParameter(1, fileName)
                .setParameter(2, contentType)
                .setParameter(3, email)
                .executeUpdate();

        if (updated == 0) {
            entityManager
                    .createNativeQuery("INSERT INTO user_profile_image (email, file_name, content_type) VALUES (?, ?, ?)")
                    .setParameter(1, email)
                    .setParameter(2, fileName)
                    .setParameter(3, contentType)
                    .executeUpdate();
        }
    }
}