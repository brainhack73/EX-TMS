package com.api.framework.service;

import com.api.framework.entity.FwMenuRole;
import com.api.framework.mapper.MenuMapper;
import com.api.framework.repository.FwMenuRoleRepository;
import com.api.utils.mybatis.aliases.CHashMap;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MenuRoleService {

    private final FwMenuRoleRepository fwMenuRoleRepository;

    private final MenuMapper menuMapper;

    public List<FwMenuRole>  getList(FwMenuRole fwMenuRole){
        List<FwMenuRole> list = fwMenuRoleRepository.findByHouseCdAndRoleId(fwMenuRole.getHouseCd(),  fwMenuRole.getRoleId());
        return list.isEmpty() ? null : list;
    }

    public FwMenuRole save(FwMenuRole fwMenuRole){
        return fwMenuRoleRepository.save(fwMenuRole);
    }

    public FwMenuRole findByRoleIdAndMenuCodeAndHouseCd(int roleId, String menuCode, String houseCd){
        return fwMenuRoleRepository.findByRoleIdAndMenuCodeAndHouseCd(roleId, menuCode, houseCd);

    }

    public List<CHashMap> getMenu(HashMap<String, Object> param){
        return menuMapper.getMenu(param);
    }


}