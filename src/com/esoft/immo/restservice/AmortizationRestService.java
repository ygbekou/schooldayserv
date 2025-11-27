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

import com.esoft.model.immo.Amortization;
import com.esoft.service.BaseService;

@RestController
@RequestMapping("/service/immobilisation/amortization")
public class AmortizationRestService {
	private static final Logger LOGGER = Logger.getLogger(AmortizationRestService.class);
	
    @Autowired
    BaseService baseService;
    
    @Autowired
    ServletContext context;
    
    @RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Amortization save(@RequestBody Amortization amortization) {
		LOGGER.info("Saving Amortization:" + amortization); 
		try {
			baseService.save(amortization);
			LOGGER.info("Amortization saved:" + amortization);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return amortization;
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody Amortization amortization) {
		LOGGER.info("Deleting Amortization:" + amortization);
		String ret = "Success";
		try {
			baseService.delete(amortization);
			LOGGER.info("Amortization deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}
	
	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Amortization> getAll() {
		LOGGER.info("Amortization list Requested");
		List<Amortization> retList =(List) baseService.loadAll(Amortization.class); 
		return retList;
	}
}
