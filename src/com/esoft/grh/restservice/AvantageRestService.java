/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.esoft.grh.restservice;

import com.esoft.grh.service.impl.AvantageServiceImpl;
import com.esoft.model.Book;
import com.esoft.model.grh.Avantage;
import com.esoft.service.BaseService;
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

/**
 *
 * @author kpizia
 */
@RestController
@RequestMapping("/service/avantage")
public class AvantageRestService {
    
    private static final Logger LOGGER = Logger.getLogger(AvantageRestService.class);
	
    @Autowired
    BaseService baseService;
    
    @Autowired
    ServletContext context;
    
    @RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Avantage save(@RequestBody Avantage avantage) {
		LOGGER.info("Saving Avantage:" + avantage); 
		try {
			baseService.save(avantage);
			LOGGER.info("Avantage saved:" + avantage);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return avantage;
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody Avantage avantage) {
		LOGGER.info("Deleting Avantage:" + avantage);
		String ret = "Success";
		try {
			baseService.delete(avantage);
			LOGGER.info("Avantage deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}
	
	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Avantage> getAll() {
		LOGGER.info("Avantage list Requested");
		List<Avantage> retList =(List) baseService.loadAll(Avantage.class); 
		return retList;
	}
	
	@RequestMapping(value = "/getByType/{avantageTypeId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Avantage> getAvantageByType(@PathVariable("avantageTypeId") Long avantageTypeId) {
		LOGGER.info("Avantage Requested for id: " + avantageTypeId);
		 List<Avantage> avantages = null;
		try {
			avantages =  (List)baseService.findByParentsIds(Avantage.class, "avantageType", avantageTypeId);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return avantages;
		}
	}   
}
