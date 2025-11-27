package com.esoft.grh.restservice;

import java.util.List;

import javax.servlet.ServletContext;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.esoft.grh.service.HourlyCostService;
import com.esoft.grh.service.impl.HourlyCostServiceImpl;
import com.esoft.model.grh.Avantage;
import com.esoft.model.grh.HourlyCost;
import com.esoft.service.BaseService;

@RestController
@RequestMapping("/service/hourlyCost")
public class HourlyCostRestService {
private static final Logger LOGGER = Logger.getLogger(HourlyCostRestService.class);
	
    @Autowired
    BaseService baseService;
    
    @Autowired
    @Qualifier(value = "hourlyCostService")
    HourlyCostServiceImpl service;
    
    @Autowired
    ServletContext context;
    
    @RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody HourlyCost save(@RequestBody HourlyCost hourlyCost) {
		LOGGER.info("Saving HourlyCost :" + hourlyCost); 
		try {
			baseService.save(hourlyCost);
//			service.save(hourlyCost);
			LOGGER.info("HourlyCost saved:" + hourlyCost);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return hourlyCost;
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody HourlyCost hourlyCost) {
		LOGGER.info("Deleting HourlyCost:" + hourlyCost);
		String ret = "Success";
		try {
			baseService.delete(hourlyCost);
			LOGGER.info("HourlyCost deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}
	
	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<HourlyCost> getAll() {
		LOGGER.info("HourlyCost list Requested");
		List<HourlyCost> retList =(List) baseService.loadAll(HourlyCost.class); 
		return retList;
	}
	
	@RequestMapping(value = "/getByTypeByLevelByTimeSheetEntryType/{type}/{level}/{timeSheetEntryTypeId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody HourlyCost getHourlyCostByTypeByLevelByTimeSheetEntryType(@PathVariable("type") String type,@PathVariable("level") String level,@PathVariable("timeSheetEntryTypeId") Long timeSheetEntryTypeId) {
		LOGGER.info("HourlyCost Requested for type: " + type+" level "+level+" timeSheetEntryId "+timeSheetEntryTypeId);
		 HourlyCost hourlyCost = null;
		try {
			hourlyCost = service.getHourlyCostByTypeByLevelByTimeSheetEntryType(type,level,timeSheetEntryTypeId);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return hourlyCost;
		}
	}   
}
