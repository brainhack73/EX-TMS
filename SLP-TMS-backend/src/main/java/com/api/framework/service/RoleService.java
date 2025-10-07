
package com.api.framework.service;

import com.api.framework.entity.FwRoleGroup;
import com.api.framework.repository.FwRoleGroupRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RoleService {

  @Autowired
  FwRoleGroupRepository repo;

  public List<FwRoleGroup> getList(String houseCd) {
    return repo.findByHouseCd(houseCd);
  }

  public Optional<FwRoleGroup> findByRoleId(Long roleId, String houseCd) {
    return repo.findByIdAndHouseCd(roleId, houseCd);
  }

  public FwRoleGroup save(FwRoleGroup param) {
    return repo.save(param);
  }

  public void delete(FwRoleGroup param) {
    repo.delete(param);
  }
}
