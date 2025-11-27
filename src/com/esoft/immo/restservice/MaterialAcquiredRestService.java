package com.esoft.immo.restservice;

import java.util.List;

import javax.servlet.ServletContext;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.esoft.model.immo.MaterialAcquired;
import com.esoft.model.immo.MaterialsAcquired;
import com.esoft.service.BaseService;

@RestController
@RequestMapping("/service/immobilisation/materialAcquired")
public class MaterialAcquiredRestService {
	private static final Logger LOGGER = Logger.getLogger(MaterialAcquiredRestService.class);
	
    @Autowired
    BaseService baseService;
    
    @Autowired
    ServletContext context;
    
    @RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody MaterialAcquired save(@RequestBody MaterialAcquired materialAcquired) {
		LOGGER.info("Saving MaterialAcquired:" + materialAcquired); 
		try {
			baseService.save(materialAcquired);
			LOGGER.info("MaterialAcquired saved:" + materialAcquired);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return materialAcquired;
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody MaterialAcquired materialAcquired) {
		LOGGER.info("Deleting MaterialAcquired:" + materialAcquired);
		String ret = "Success";
		try {
			baseService.delete(materialAcquired);
			LOGGER.info("MaterialAcquired deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}
	
	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<MaterialAcquired> getAll() {
		LOGGER.info("MaterialAcquired list Requested");
		List<MaterialAcquired> retList =(List) baseService.loadAll(MaterialAcquired.class); 
		return retList;
	}
	
	@RequestMapping(value = "/getByIdMaterialsAcquired/{IdMaterialsAcquired}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<MaterialAcquired> getByIdMaterialsAcquired(@PathVariable("IdMaterialsAcquired") Long IdMaterialsAcquired) {
		LOGGER.info("MaterialAcquired list Requested");
		List<MaterialAcquired> retList = (List) baseService.findByParentsIds(MaterialAcquired.class,"materialsAcquired", IdMaterialsAcquired);
		
		return retList;
	}
	
}
