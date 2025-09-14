package com.example.cubt.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.cubt.domain.MstCurrency;
import com.example.cubt.repository.MstCurrencyRepository;

@Service
public class CoindeskService {
	@Autowired
	private MstCurrencyRepository repo;
	public Map<String, Map<String, Object>> transBpi(Map<String, Map<String, Object>> bpi) {
		
		Set<String> codes = bpi.keySet();
		List<MstCurrency> currencies = repo.findAllById(codes);
		Map<String, String> dict = new HashMap<>();
	    for (MstCurrency c : currencies) {
	        dict.put(c.getId(), c.getChName());
	    }
	    
	    for (Map.Entry<String, Map<String, Object>> e : bpi.entrySet()) {
	        String code = e.getKey();
	        Map<String, Object> inner = e.getValue();
	        String chName = dict.get(code);
	        if (chName != null) {
	            inner.put("chName", chName);
	        }
	    }
		
		return bpi;
	}
}
