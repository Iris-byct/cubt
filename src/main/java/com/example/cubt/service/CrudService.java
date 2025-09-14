package com.example.cubt.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.cubt.domain.MstCurrency;
import com.example.cubt.repository.MstCurrencyRepository;
import com.example.cubt.vo.CrudVO;

@Service
public class CrudService {
	
	@Autowired
	private MstCurrencyRepository repo;

	public CrudVO find(CrudVO vo) {
		List<MstCurrency> all = repo.findAll();
        List<CrudVO> dataList = new ArrayList<>(all.size());
        for (MstCurrency c : all) {
            CrudVO it = new CrudVO();
            it.setId(c.getId());
            it.setChName(c.getChName());
            dataList.add(it);
        }
        vo.setDataList(dataList);
        return vo;
	}
	public CrudVO add(CrudVO vo) {
		List<CrudVO> reqList = vo.getDataList();
	    if (reqList == null || reqList.isEmpty()) {
	        vo.setErrorMessage("dataList is empty");
	    }else {
	    	List<MstCurrency> toSave = new ArrayList<>();
	    	List<CrudVO> errorList = new ArrayList<CrudVO>();
    	    for (CrudVO it : reqList) {
    	        if (it.getId() == null || it.getId().trim().isEmpty()) {
    	            continue; // 忽略沒有 ID 的
    	        }
    	        // 如果已存在就跳過並記錄到errorList
    	        if (repo.existsById(it.getId())) {
    	        	it.setErrorMessage(it.getId()+"已存在");
    	        	errorList.add(it);
    	            continue;
    	        }
    	        MstCurrency c = new MstCurrency();
    	        c.setId(it.getId());
    	        c.setChName(it.getChName());
    	        toSave.add(c);
    	    }

    	    List<MstCurrency> saved = repo.saveAll(toSave);

    	    // 回傳實際存進去的資料
    	    List<CrudVO> resList = new ArrayList<>();
    	    for (MstCurrency c : saved) {
    	        CrudVO voItem = new CrudVO();
    	        voItem.setId(c.getId());
    	        voItem.setChName(c.getChName());
    	        resList.add(voItem);
    	    }	    	    
    	    vo.setDataList(resList);
    	    if(errorList.size()>0) {
    	    	vo.setErrorList(errorList);
    	    }
	    }	    	  
        return vo;
	}
	public CrudVO update(CrudVO vo) {
		List<CrudVO> reqList = vo.getDataList();
	    if (reqList == null || reqList.isEmpty()) {
	        vo.setErrorMessage("dataList is empty");
	    }else {
	    	//收集要更新的 ID
	        Set<String> ids = new java.util.HashSet<>();
	        for (CrudVO it : reqList) {
	            if (it.getId() != null && !it.getId().trim().isEmpty()) {
	                ids.add(it.getId().trim());
	            }
	        }
	        if (ids.isEmpty()) {
	            vo.setErrorMessage("no valid id in dataList");
	            return vo;
	        }

	        //查出已存在的資料
	        List<MstCurrency> found = repo.findAllById(ids);

	        //建立 id -> 請求項目 的對照
	        Map<String, CrudVO> map =
	                new java.util.HashMap<>();
	        for (CrudVO it : reqList) {
	            if (it.getId() != null) map.put(it.getId().trim(), it);
	        }

	        //對已存在的逐一套用更新
	        for (MstCurrency c : found) {
	            CrudVO in = map.get(c.getId());
	            if (in != null && in.getChName() != null) {
	                c.setChName(in.getChName());
	            }
	        }

	        //寫回 DB
	        List<MstCurrency> saved = repo.saveAll(found);

	        //建立回應：成功更新的清單 + 不存在的存進errorList
	        Set<String> foundIds = new java.util.HashSet<>();
	        for (MstCurrency c : found) foundIds.add(c.getId());

	        List<CrudVO> errorList = new java.util.ArrayList<>();
	        for (String id : ids) {
	        	if (!foundIds.contains(id)) {
	        		CrudVO tempVO = new CrudVO();
	        		tempVO.setId(id);
	        		tempVO.setErrorMessage("不存在此幣別");
	        		errorList.add(tempVO);
	        	}
	        }

	        //回傳成功更新的資料
	        java.util.List<CrudVO> resList = new java.util.ArrayList<>();
	        for (MstCurrency c : saved) {
	            CrudVO out = new CrudVO();
	            out.setId(c.getId());
	            out.setChName(c.getChName());
	            resList.add(out);
	        }
	        vo.setDataList(resList);
	        //如果有無法更新的，記在errorList裡面
	        if(errorList.size()>0) {
    	    	vo.setErrorList(errorList);
    	    }
	    }	    
        return vo;
	}
	public CrudVO delete(CrudVO vo) {
		List<CrudVO> reqList = vo.getDataList();
	    if (reqList == null || reqList.isEmpty()) {
	        vo.setErrorMessage("dataList is empty");
	    }else {
	    	//收集要刪除的 ID
	        Set<String> ids = new java.util.HashSet<>();
	        for (CrudVO it : reqList) {
	            if (it.getId() != null && !it.getId().trim().isEmpty()) {
	                ids.add(it.getId().trim());
	            }
	        }
	        if (ids.isEmpty()) {
	            vo.setErrorMessage("no valid id in dataList");
	            return vo;
	        }

	        //查出已存在的資料
	        List<MstCurrency> found = repo.findAllById(ids);

	        //寫回 DB
	        repo.deleteAll(found);

	        //建立回應：回傳實際刪除的資料 + 不存在的存進errorList
	        Set<String> foundIds = new java.util.HashSet<>();
	        for (MstCurrency c : found) foundIds.add(c.getId());

	        List<CrudVO> errorList = new java.util.ArrayList<>();
	        for (String id : ids) {
	        	if (!foundIds.contains(id)) {
	        		CrudVO tempVO = new CrudVO();
	        		tempVO.setId(id);
	        		tempVO.setErrorMessage("不存在此幣別");
	        		errorList.add(tempVO);
	        	}
	        }

	        java.util.List<CrudVO> resList = new java.util.ArrayList<>();
	        for (MstCurrency c : found) {
	            CrudVO out = new CrudVO();
	            out.setId(c.getId());
	            out.setChName(c.getChName());
	            resList.add(out);
	        }
	        vo.setDataList(resList);
	        //如果有無法刪除的，記在errorList裡面
	        if(errorList.size()>0) {
    	    	vo.setErrorList(errorList);
    	    }
	    }
		return vo;
	}
}
