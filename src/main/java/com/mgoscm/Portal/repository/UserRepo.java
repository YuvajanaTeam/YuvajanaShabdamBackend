package com.mgoscm.Portal.repository;

import com.mgoscm.Portal.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepo extends JpaRepository<User, Long> {
    @Query("from User where userName=?1 and password=?2")
    Optional<User> findUserByUserNameAndPassword(String userName, String password);
}
