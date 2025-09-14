package com.example.cubt.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.cubt.service.CrudService;
import com.example.cubt.vo.CrudVO;

@RestController
@RequestMapping("/api/crud")
public class CrudController {
	@Autowired
	CrudService crudService;

    @PostMapping
    public CrudVO getApi(@RequestBody CrudVO req) {
    	String method=req.getMethod();
    	CrudVO vo = new CrudVO();
    	if(method==null||"".equals(method)) {
    		vo.setErrorMessage("method is null;");    		
    	}else if("find".equals(method)) {
    		crudService.find(vo);
    	}else if("add".equals(method)) {
    		vo.setDataList(req.getDataList());
    		crudService.add(vo);
    	}else if("update".equals(method)) {
    		vo.setDataList(req.getDataList());
    		crudService.update(vo);	
    	}else if("delete".equals(method)) {
    		vo.setDataList(req.getDataList());
    		crudService.delete(vo);	
    	}
        return vo;
    }
}
