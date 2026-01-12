package com.mmobile.pos.repo;

import com.mmobile.pos.model.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo  extends JpaRepository<UserModel, Long> {

    @Query(value = "SELECT * FROM t_users WHERE user_email = :email", nativeQuery = true)
    UserModel existsByEmail(@Param("email") String email);
}
