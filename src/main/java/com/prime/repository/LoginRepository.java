package com.prime.repository;

import com.prime.entity.LoginTable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LoginRepository extends JpaRepository<LoginTable, Long> {
    boolean existsByUsername(String userName);

    LoginTable findByUsername(String userName);
}
