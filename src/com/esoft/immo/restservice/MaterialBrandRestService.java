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

import com.esoft.model.immo.MaterialBrand;
import com.esoft.service.BaseService;

@RestController
@RequestMapping("/service/immobilisation/materialBrand")
public class MaterialBrandRestService {
	private static final Logger LOGGER = Logger.getLogger(MaterialBrandRestService.class);
	
    @Autowired
    BaseService baseService;
    
    @Autowired
    ServletContext context;
    
    @RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody MaterialBrand save(@RequestBody MaterialBrand materialBrand) {
		LOGGER.info("Saving MaterialBrand:" + materialBrand); 
		try {
			baseService.save(materialBrand);
			LOGGER.info("MaterialBrand saved:" + materialBrand);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return materialBrand;
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody MaterialBrand materialBrand) {
		LOGGER.info("Deleting MaterialBrand:" + materialBrand);
		String ret = "Success";
		try {
			baseService.delete(materialBrand);
			LOGGER.info("MaterialBrand deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}
	
	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<MaterialBrand> getAll() {
		LOGGER.info("MaterialBrand list Requested");
		List<MaterialBrand> retList =(List) baseService.loadAll(MaterialBrand.class); 
		return retList;
	}
}
