package com.esoft.immo.restservice;

import java.util.List;

import javax.servlet.ServletContext;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.esoft.model.immo.StateMaterial;
import com.esoft.service.BaseService;

@RestController
@RequestMapping("/service/immobilisation/stateMaterial")
public class StateMaterialRestService {
	private static final Logger LOGGER = Logger.getLogger(StateMaterialRestService.class);
	
    @Autowired
    BaseService baseService;
    
    @Autowired
    ServletContext context;
    
    @RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody StateMaterial save(@RequestBody StateMaterial stateMaterial) {
		LOGGER.info("Saving StateMaterial:" + stateMaterial); 
		try {
			baseService.save(stateMaterial);
			LOGGER.info("StateMaterial saved:" + stateMaterial);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return stateMaterial;
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody StateMaterial stateMaterial) {
		LOGGER.info("Deleting StateMaterial:" + stateMaterial);
		String ret = "Success";
		try {
			baseService.delete(stateMaterial);
			LOGGER.info("StateMaterial deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}
	
	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<StateMaterial> getAll() {
		LOGGER.info("StateMaterial list Requested");
		List<StateMaterial> retList =(List) baseService.loadAll(StateMaterial.class); 
		return retList;
	}
}
