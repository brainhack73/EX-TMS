
package com.api.framework.service;

import com.api.framework.dto.MenuDTO;
import com.api.framework.entity.FwProgramInfo;
import com.api.framework.entity.FwRoleMenu;
import com.api.framework.repository.FwRoleMenuRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class RoleMenuService {

  @Autowired
  FwRoleMenuRepository repo;

  public List<FwRoleMenu> list(Long roleId, String menuLevel) {
    return repo.findByRoleIdAndMenuLevelOrderByMenuOrder(roleId, menuLevel);
  }

  public List<FwRoleMenu> menus(Long roleId) {
    return repo.findByRoleIdAndIsActiveOrderByMenuOrder(roleId, 1);
  }

  public List<FwRoleMenu> menuWithPrgInfo(Long roleId, String houseCd) {
    return repo.findByRoleIdAndIsActiveOrderByMenuOrderWithProgramInfo(roleId, 1,houseCd);
  }


  public List<FwRoleMenu> listSub(Long roleId, String menuLevel, Long pUid) {
    return repo.findByRoleIdAndMenuLevelAndParentUidOrderByMenuOrder(roleId, menuLevel, pUid);
  }


  public FwRoleMenu save(FwRoleMenu param) {
    return repo.save(param);
  }


  @Transactional
  public void actSave(FwRoleMenu param) {
    Optional<FwRoleMenu> frMenu = repo.findById(param.getUid());
    if (frMenu.isPresent()) {
      FwRoleMenu entity = frMenu.get();  // 영속성 컨텍스트에서 관리됨
      entity.setIsActive(param.getIsActive());  // 변경된 상태가 자동으로 감지됨
    }
  }

  public void delete(FwRoleMenu param) {
    repo.delete(param);
  }
}
