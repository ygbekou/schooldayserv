package com.esoft.grh.restservice;

import java.util.List;

import javax.servlet.ServletContext;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.esoft.model.grh.FiscalYearAvantage;
import com.esoft.service.BaseService;

@RestController
@RequestMapping("/service/fiscalYearAvantage")
public class FiscalYearAvantageRestService {
private static final Logger LOGGER = Logger.getLogger(FiscalYearAvantage.class);
	
    @Autowired
    BaseService baseService;
    
    @Autowired
    ServletContext context;
    
    @RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody FiscalYearAvantage save(@RequestBody FiscalYearAvantage fiscalYearAvantage) {
		LOGGER.info("Saving FiscalYearAvantage :" + fiscalYearAvantage); 
		try {
			baseService.save(fiscalYearAvantage);
			LOGGER.info("FiscalYearAvantage saved:" + fiscalYearAvantage);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return fiscalYearAvantage;
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody FiscalYearAvantage fiscalYearAvantage) {
		LOGGER.info("Deleting FiscalYearAvantage:" + fiscalYearAvantage);
		String ret = "Success";
		try {
			baseService.delete(fiscalYearAvantage);
			LOGGER.info("Avantage deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}
	
	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<FiscalYearAvantage> getAll() {
		LOGGER.info("FiscalYearAvantage list Requested");
		List<FiscalYearAvantage> retList =(List) baseService.loadAll(FiscalYearAvantage.class); 
		return retList;
	}
	
}
