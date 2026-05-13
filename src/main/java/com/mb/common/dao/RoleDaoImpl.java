
package com.mb.common.dao;

import org.springframework.stereotype.Repository;

import com.mb.common.entities.Role;
import com.mb.common.enums.RoleName;
import com.mb.common.exception.ResourceNotFound;
import com.mb.common.repository.RoleRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
@Transactional
public class RoleDaoImpl implements RoleDao {

    private final RoleRepository roleRepository;

    @Override
    public Role findByName(RoleName name) {

        return roleRepository.findByName(name).orElseThrow(() -> new ResourceNotFound("Role not exist1"));

    }
}