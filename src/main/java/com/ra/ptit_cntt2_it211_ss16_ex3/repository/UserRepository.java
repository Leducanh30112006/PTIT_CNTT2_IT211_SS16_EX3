package com.ra.ptit_cntt2_it211_ss16_ex3.repository;

import com.ra.ptit_cntt2_it211_ss16_ex3.model.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}