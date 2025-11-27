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

import com.esoft.model.immo.Material;
import com.esoft.service.BaseService;

@RestController
@RequestMapping("/service/immobilisation/material")
public class MaterialRestService {
private static final Logger LOGGER = Logger.getLogger(MaterialRestService.class);
	
    @Autowired
    BaseService baseService;
    
    @Autowired
    ServletContext context;
    
    @RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Material save(@RequestBody Material material) {
		LOGGER.info("Saving Material:" + material); 
		try {
			baseService.save(material);
			LOGGER.info("Material saved:" + material);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return material;
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody Material material) {
		LOGGER.info("Deleting Material:" + material);
		String ret = "Success";
		try {
			baseService.delete(material);
			LOGGER.info("Material deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}
	
	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Material> getAll() {
		LOGGER.info("Material list Requested");
		List<Material> retList =(List) baseService.loadAll(Material.class); 
		return retList;
	}
}
