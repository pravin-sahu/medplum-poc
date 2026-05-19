
package com.mb.common.dao;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import com.mb.common.entities.StaffAccount;
import com.mb.common.enums.RoleName;
import com.mb.common.exception.ResourceNotFound;
import com.mb.common.repository.StaffAccountRepository;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class StaffDaoImpl implements StaffDao {

    private final StaffAccountRepository staffRepository;

    public StaffAccount findByEmail(String email) {
        return staffRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFound("User with " + email + " doesn't exist!"));
    }

    public StaffAccount findById(Long id) {
        return staffRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("User with" + id + "doesn't exist!"));
    }

    public StaffAccount save(StaffAccount staffAccount) {
        return staffRepository.save(staffAccount);
    }

    public Page<StaffAccount> findAll(Pageable pageable) {
        return staffRepository.findAll(pageable);
    }

    public boolean existsByEmail(String email) {
        return staffRepository.existsByEmail(email);
    }

    public Long countAll() {
        return staffRepository.count();
    }

    public Integer countActive() {
        return staffRepository.countByActiveTrue();
    }

    public Integer countByRole(RoleName roleName) {
        return staffRepository.countByRole_Name(roleName);
    }

}