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

import com.esoft.model.immo.CategoryMaterial;
import com.esoft.service.BaseService;

@RestController
@RequestMapping("/service/immobilisation/categoryMaterial")
public class CategoryMaterialRestService {
	private static final Logger LOGGER = Logger.getLogger(CategoryMaterialRestService.class);
	
    @Autowired
    BaseService baseService;
    
    @Autowired
    ServletContext context;
    
    @RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody CategoryMaterial save(@RequestBody CategoryMaterial categoryMaterial) {
		LOGGER.info("Saving CategoryMaterial:" + categoryMaterial); 
		try {
			baseService.save(categoryMaterial);
			LOGGER.info("CategoryMaterial saved:" + categoryMaterial);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return categoryMaterial;
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody CategoryMaterial categoryMaterial) {
		LOGGER.info("Deleting CategoryMaterial:" + categoryMaterial);
		String ret = "Success";
		try {
			baseService.delete(categoryMaterial);
			LOGGER.info("CategoryMaterial deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}
	
	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<CategoryMaterial> getAll() {
		LOGGER.info("CategoryMaterial list Requested");
		List<CategoryMaterial> retList =(List) baseService.loadAll(CategoryMaterial.class); 
		return retList;
	}
}
