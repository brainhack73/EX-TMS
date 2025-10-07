package com.api.framework.repository;

import com.api.framework.entity.FwRoleMenu;
import org.apache.ibatis.annotations.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface FwRoleMenuRepository extends JpaRepository<FwRoleMenu, Long> {
    List<FwRoleMenu> findByRoleId(Long roleId);
    List<FwRoleMenu> findByRoleIdAndIsActiveOrderByMenuOrder(Long roleId, int isActive);
    List<FwRoleMenu> findByRoleIdAndMenuLevelOrderByMenuOrder(Long roleId, String menuLevel);
    List<FwRoleMenu> findByRoleIdAndMenuLevelAndParentUidOrderByMenuOrder(Long roleId, String menuLevel, Long pUid);

    @Query("SELECT r FROM FwRoleMenu r " +
            "LEFT JOIN FETCH r.programInfo " +
            "WHERE r.roleId = :roleId " +
            "AND r.isActive = :isActive " +
            "AND r.houseCd = :houseCd " +
            "ORDER BY r.menuOrder")
    List<FwRoleMenu> findByRoleIdAndIsActiveOrderByMenuOrderWithProgramInfo(
            @Param("roleId") Long roleId,
            @Param("isActive") int isActive
            ,@Param("houseCd") String houseCd
    );
    boolean existsByRoleIdAndMenuId(Long roleId, String menuId);


}
