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

import com.esoft.model.immo.Vendor;
import com.esoft.service.BaseService;

@RestController
@RequestMapping("/service/immobilisation/vendor")
public class VendorRestService {
	private static final Logger LOGGER = Logger.getLogger(VendorRestService.class);
	
    @Autowired
    BaseService baseService;
    
    @Autowired
    ServletContext context;
    
    @RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Vendor save(@RequestBody Vendor vendor) {
		LOGGER.info("Saving Vendor:" + vendor); 
		try {
			baseService.save(vendor);
			LOGGER.info("Vendor saved:" + vendor);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return vendor;
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody Vendor vendor) {
		LOGGER.info("Deleting Vendor:" + vendor);
		String ret = "Success";
		try {
			baseService.delete(vendor);
			LOGGER.info("Vendor deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}
	
	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Vendor> getAll() {
		LOGGER.info("Vendor list Requested");
		List<Vendor> retList =(List) baseService.loadAll(Vendor.class); 
		return retList;
	}
}
