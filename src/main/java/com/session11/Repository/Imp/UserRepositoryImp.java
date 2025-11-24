package com.session11.Repository.Imp;

import com.session11.Model.User;
import com.session11.Repository.UserRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.GetMapping;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;
import java.util.List;
@Repository
public class UserRepositoryImp implements UserRepository {
    @PersistenceContext
    private EntityManager entityManager;
    @Override
    public List<User> findAll() {
        return entityManager.createQuery("from User", User.class).getResultList();
    }
    @Transactional
    @Override
    public boolean add(User user) {
        try {
            entityManager.merge(user);
            return true;
        }catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public User findById(int id) {
        return entityManager.createQuery("from User where id=:id", User.class).setParameter("id", id).getSingleResult();
    }

    @Transactional
    @Override
    public boolean delete(int id) {
        try {
            entityManager.remove(findById(id));
            return true;
        }catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }

    @Transactional
    @Override
    public boolean update(User user) {
        try {
            entityManager.merge(user);
            return true;
        }catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }
}
