
package com.mb.common.dao;

import com.mb.common.entities.Role;
import com.mb.common.enums.RoleName;

public interface RoleDao {

    Role findByName(RoleName name);

}