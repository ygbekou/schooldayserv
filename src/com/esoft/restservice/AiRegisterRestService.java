package com.esoft.restservice;

import java.util.Collections;
import java.util.List;

import javax.servlet.ServletContext;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.esoft.model.AiRegister;
import com.esoft.model.Classe;
import com.esoft.model.College;
import com.esoft.service.BaseService;

@RestController
@RequestMapping("/service/aiRegister")
public class AiRegisterRestService {
	private static final Logger LOGGER = Logger.getLogger(AiRegisterRestService.class);
	
	@Autowired
	BaseService baseService;
	@Autowired
	ServletContext context;
 
	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody AiRegister save(@RequestBody AiRegister register) {
		LOGGER.info("Saving Register:" + register); 
		try {
			baseService.save(register);
			LOGGER.info("Register saved:" + register);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return register;
		}
	}
	
	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<AiRegister> getAll() {
		LOGGER.info("AIRegister list Requested");
		List<AiRegister> retList =(List) baseService.loadAll(AiRegister.class);
		Collections.reverse(retList);
		return retList;
	}
}
