
package com.mb.common.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mb.common.entities.StaffAccount;



public interface StaffAccountRepository
        extends JpaRepository<StaffAccount, Long> {

    Optional<StaffAccount> findByEmail(String email);

    boolean existsByEmail(String email);
}