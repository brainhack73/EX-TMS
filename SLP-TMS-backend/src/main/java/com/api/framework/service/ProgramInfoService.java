
package com.api.framework.service;

import com.api.framework.entity.FwProgramInfo;
import com.api.framework.mapper.BoardMapper;
import com.api.framework.repository.FwProgramInfoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProgramInfoService {

    @Autowired
    BoardMapper mapper;

    @Autowired
    FwProgramInfoRepository repo;



    public List<FwProgramInfo> getMenu() {
        return repo.findAll();
    }

    public List<FwProgramInfo> getPrgList(String houseCd) {
        return repo.findByHouseCdOrderByPrgCdDesc(houseCd);
    }

    public FwProgramInfo fwPrgSave(FwProgramInfo param) {
        return repo.save(param);
    }

    public void fwPrgDelete(FwProgramInfo param) {
        repo.delete(param);
    }
}
