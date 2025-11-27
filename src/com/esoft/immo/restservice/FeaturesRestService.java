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

import com.esoft.model.immo.Features;
import com.esoft.service.BaseService;

@RestController
@RequestMapping("/service/immobilisation/features")
public class FeaturesRestService {
	private static final Logger LOGGER = Logger.getLogger(FeaturesRestService.class);
	
    @Autowired
    BaseService baseService;
    
    @Autowired
    ServletContext context;
    
    @RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Features save(@RequestBody Features features) {
		LOGGER.info("Saving Features:" + features); 
		try {
			baseService.save(features);
			LOGGER.info("Features saved:" + features);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return features;
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody Features features) {
		LOGGER.info("Deleting Features:" + features);
		String ret = "Success";
		try {
			baseService.delete(features);
			LOGGER.info("Features deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}
	
	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Features> getAll() {
		LOGGER.info("Features list Requested");
		List<Features> retList =(List) baseService.loadAll(Features.class); 
		return retList;
	}
}
