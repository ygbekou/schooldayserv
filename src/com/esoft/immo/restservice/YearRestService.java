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

import com.esoft.model.immo.Year;
import com.esoft.service.BaseService;

@RestController
@RequestMapping("/service/immobilisation/year")
public class YearRestService {
	private static final Logger LOGGER = Logger.getLogger(YearRestService.class);
	
    @Autowired
    BaseService baseService;
    
    @Autowired
    ServletContext context;
    
    @RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Year save(@RequestBody Year year) {
		LOGGER.info("Saving Year:" + year); 
		try {
			baseService.save(year);
			LOGGER.info("Year saved:" + year);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return year;
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody Year year) {
		LOGGER.info("Deleting Year:" + year);
		String ret = "Success";
		try {
			baseService.delete(year);
			LOGGER.info("Year deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}
	
	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Year> getAll() {
		LOGGER.info("Year list Requested");
		List<Year> retList =(List) baseService.loadAll(Year.class); 
		return retList;
	}
}
