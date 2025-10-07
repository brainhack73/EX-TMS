package com.api.framework.service;

import com.api.framework.entity.FwMenu;
import com.api.framework.repository.FwMenuRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MenuService {

    private final FwMenuRepository repo;

    public List<FwMenu>  getMenuList(){
        List<FwMenu> list = repo.findAll();
        return list.isEmpty() ? null : list;
    }


    @Transactional
    public List<FwMenu> saveMenu(List<FwMenu> menus, Authentication auth) {
        String userId = auth.getName();

        return menus.stream()
                .map(menu -> {
                    if (menu.getUid() == null) {
                        // 새로 추가된 메뉴인 경우
                        menu.setLstChgUsrId(userId);
                        menu.setProgramInfo(null); // programInfo는 null로 설정
                        return menu;
                    } else {
                        // 기존 메뉴인 경우
                        FwMenu existingMenu = repo.findById(menu.getUid())
                                .orElseThrow(() -> new RuntimeException("메뉴를 찾을 수 없습니다: " + menu.getUid()));

                        // 필요한 필드만 업데이트
                        existingMenu.setTitle(menu.getTitle());
                        existingMenu.setEnTitle(menu.getEnTitle());
                        existingMenu.setCode(menu.getCode());
                        existingMenu.setPCode(menu.getPCode());
                        existingMenu.setSortNo(menu.getSortNo());
                        existingMenu.setLevel(menu.getLevel());
                        existingMenu.setIsActive(menu.getIsActive());
                        existingMenu.setIcon(menu.getIcon());
                        existingMenu.setHouseCd(menu.getHouseCd());
                        existingMenu.setPrgCd(menu.getPrgCd());
                        //existingMenu.setPrgNm(menu.getPrgNm());
                        existingMenu.setLstChgUsrId(userId);
                        existingMenu.setProgramInfo(null); // programInfo는 null로 설정

                        return existingMenu;
                    }
                })
                .map(repo::save)
                .collect(Collectors.toList());
    }

    public void delete(FwMenu param) {
        repo.delete(param);
    }
}