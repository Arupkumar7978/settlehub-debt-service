package com.settlehub.debtservice.repositories;

import com.settlehub.debtservice.entities.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class UserRepository extends AbstractRepository<User, Long>{


    @PersistenceContext
    private EntityManager entityManager;

    public UserRepository(){
        super(User.class);
    }

    public Optional<User> getUserById(Long id){
        try {
            String query = "SELECT u FROM User u where u.pkUserId= :id";
           return  Optional.ofNullable(entityManager.createQuery(query, User.class).setParameter("id", id).getSingleResult());
        }catch (Exception e){
            System.err.println("Error wile fetching user" +e.getMessage());
            return Optional.empty();
        }
    }
}
