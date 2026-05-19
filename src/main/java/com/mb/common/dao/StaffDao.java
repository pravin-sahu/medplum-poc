
package com.mb.common.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.mb.common.entities.StaffAccount;
import com.mb.common.enums.RoleName;

public interface StaffDao {

    StaffAccount findByEmail(String email);

    StaffAccount findById(Long id);

    StaffAccount save(StaffAccount staffAccount);

    Page<StaffAccount> findAll(Pageable pageable);

    boolean existsByEmail(String email);

    Long countAll();

    Integer countActive();

    Integer countByRole(RoleName roleName);
}