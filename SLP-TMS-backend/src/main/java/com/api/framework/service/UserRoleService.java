
package com.api.framework.service;

import com.api.framework.entity.FwUserRole;
import com.api.framework.repository.FwUserRoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserRoleService {

  @Autowired
  FwUserRoleRepository repo;

  public List<FwUserRole> getList(FwUserRole fwUserRole) {
    if(fwUserRole.getUserUid() == null){ return null;}
    return repo.findByUserUidAndHouseCd(fwUserRole.getUserUid(), fwUserRole.getHouseCd());
  }

  @Transactional
  public FwUserRole save(FwUserRole param) {
    if (repo.existsByUserUidAndRoleId(param.getUserUid(), param.getRoleId())) {
      repo.deleteByUserUidAndRoleId(param.getUserUid(), param.getRoleId());
      return null;
    } else {
      return repo.save(param);
    }
  }

  public List<FwUserRole> findByUserUid(Long userId, String houseCd) {
    return repo.findByUserUidAndHouseCd(userId,houseCd);
  }
}
