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

import com.esoft.model.immo.MaterialsFeature;
import com.esoft.service.BaseService;

@RestController
@RequestMapping("/service/immobilisation/materialsFeature")
public class MaterialsFeatureRestService {
	private static final Logger LOGGER = Logger.getLogger(MaterialsFeatureRestService.class);
	
    @Autowired
    BaseService baseService;
    
    @Autowired
    ServletContext context;
    
    @RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody MaterialsFeature save(@RequestBody MaterialsFeature materialsFeature) {
		LOGGER.info("Saving MaterialsFeature:" + materialsFeature); 
		try {
			baseService.save(materialsFeature);
			LOGGER.info("MaterialsFeature saved:" + materialsFeature);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return materialsFeature;
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody MaterialsFeature materialsFeature) {
		LOGGER.info("Deleting MaterialsFeature:" + materialsFeature);
		String ret = "Success";
		try {
			baseService.delete(materialsFeature);
			LOGGER.info("MaterialsFeature deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}
	
	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<MaterialsFeature> getAll() {
		LOGGER.info("MaterialsFeature list Requested");
		List<MaterialsFeature> retList =(List) baseService.loadAll(MaterialsFeature.class); 
		return retList;
	}
}
