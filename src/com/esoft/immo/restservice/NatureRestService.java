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

import com.esoft.model.immo.Nature;
import com.esoft.service.BaseService;

@RestController
@RequestMapping("/service/immobilisation/nature")
public class NatureRestService {
	private static final Logger LOGGER = Logger.getLogger(NatureRestService.class);
	
    @Autowired
    BaseService baseService;
    
    @Autowired
    ServletContext context;
    
    @RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Nature save(@RequestBody Nature nature) {
		LOGGER.info("Saving Nature:" + nature); 
		try {
			baseService.save(nature);
			LOGGER.info("Nature saved:" + nature);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return nature;
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody Nature nature) {
		LOGGER.info("Deleting Nature:" + nature);
		String ret = "Success";
		try {
			baseService.delete(nature);
			LOGGER.info("Nature deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}
	
	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Nature> getAll() {
		LOGGER.info("Nature list Requested");
		List<Nature> retList =(List) baseService.loadAll(Nature.class); 
		return retList;
	}
}
