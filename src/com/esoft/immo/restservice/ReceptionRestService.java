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

import com.esoft.model.immo.Reception;
import com.esoft.service.BaseService;

@RestController
@RequestMapping("/service/immobilisation/reception")
public class ReceptionRestService {
	private static final Logger LOGGER = Logger.getLogger(ReceptionRestService.class);
	
    @Autowired
    BaseService baseService;
    
    @Autowired
    ServletContext context;
    
    @RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Reception save(@RequestBody Reception reception) {
		LOGGER.info("Saving Reception:" + reception); 
		try {
			baseService.save(reception);
			LOGGER.info("Reception saved:" + reception);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return reception;
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody Reception reception) {
		LOGGER.info("Deleting Reception:" + reception);
		String ret = "Success";
		try {
			baseService.delete(reception);
			LOGGER.info("Reception deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}
	
	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Reception> getAll() {
		LOGGER.info("Reception list Requested");
		List<Reception> retList =(List) baseService.loadAll(Reception.class); 
		return retList;
	}
}
