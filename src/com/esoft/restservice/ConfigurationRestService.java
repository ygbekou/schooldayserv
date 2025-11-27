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

import com.esoft.model.Configuration;
import com.esoft.service.BaseService;

@RestController
@RequestMapping("/service/configuration")
public class ConfigurationRestService {

private static final Logger LOGGER = Logger.getLogger(ConfigurationRestService.class);
	
	@Autowired
	BaseService baseService;
	@Autowired
	ServletContext context;

	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Configuration save(@RequestBody Configuration onfiguration) {
		LOGGER.info("Saving Configuration:" + onfiguration); 
		try {
			baseService.save(onfiguration);
			LOGGER.info("Configuration saved:" + onfiguration);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return onfiguration;
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody Configuration onfiguration) {
		LOGGER.info("Deleting Configuration:" + onfiguration);
		String ret = "Success";
		try {
			baseService.delete(onfiguration);
			LOGGER.info("Configuration deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}

	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Configuration> getAll() {
		LOGGER.info("Configuration list Requested");
		List<Configuration> retList =(List) baseService.loadAll(Configuration.class);
		Collections.reverse(retList);
		return retList;
	}

	@RequestMapping(value = "/getConfiguration", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Configuration getConfiguration(@RequestBody Long configurationId) {

		LOGGER.info("Get getConfiguration:" + configurationId); 
		Configuration configuration=null;
		try {
			configuration = (Configuration)baseService.getById(Configuration.class, configurationId);
			LOGGER.info("Get getConfiguration::" + configuration);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return configuration;
		}
	}
}