package com.example.cubt.web;

import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.example.cubt.service.CoindeskService;
import com.example.cubt.vo.CoindeskVO;

@RestController
@RequestMapping("/api/coindesk")
public class CoindeskController {
	@Autowired
	CoindeskService coindeskService;
	private final RestTemplate restTemplate = new RestTemplate();
	
	@PostMapping("/getCoindeskApi")
    public CoindeskVO callApi() {
		CoindeskVO vo =new CoindeskVO();
		String url = "https://kengp3.github.io/blog/coindesk.json";
		ResponseEntity<CoindeskVO> response = restTemplate.getForEntity(url, CoindeskVO.class);
		vo = response.getBody();
		return vo;
	}
	
	@PostMapping("/trans")
    public CoindeskVO trans(@RequestBody CoindeskVO req) {
		DateTimeFormatter fmt1 = DateTimeFormatter.ofPattern("MMM d, yyyy HH:mm:ss z", Locale.ENGLISH);
		DateTimeFormatter fmt2 = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ssxxx", Locale.ENGLISH);
		DateTimeFormatter fmt3 = DateTimeFormatter.ofPattern("MMM d, yyyy 'at' HH:mm z", Locale.ENGLISH);
		Map<String, String> time = new HashMap<>();
		time.put("updated", fmt1.format(ZonedDateTime.now(ZoneId.of("UTC"))));
		time.put("updatedISO", fmt2.format(ZonedDateTime.now(ZoneId.of("UTC"))));
		time.put("updateduk", fmt3.format(ZonedDateTime.now(ZoneId.of("Europe/London"))));
		Map<String, Map<String, Object>> bpi = coindeskService.transBpi(req.getBpi());
		
		CoindeskVO vo =new CoindeskVO();
		vo.setTime(time);
		vo.setDisclaimer(req.getDisclaimer());
		vo.setChartName(req.getChartName());
		vo.setBpi(bpi);
		return vo;
	}
	
	@PostMapping("/transForApi")
    public CoindeskVO transForApi() {
		CoindeskVO  vo=callApi();
		vo = trans(vo);
		return vo;
	}
}
