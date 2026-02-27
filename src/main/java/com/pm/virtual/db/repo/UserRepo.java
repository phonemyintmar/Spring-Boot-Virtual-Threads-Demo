package com.pm.virtual.db.repo;

import com.pm.virtual.db.data.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;


public interface UserRepo extends JpaRepository<User, Long> {

    @Query(value = "SELECT pg_sleep(0.05)",nativeQuery = true)
    void dbSleep50ms();
}
