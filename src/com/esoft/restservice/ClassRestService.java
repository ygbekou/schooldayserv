package com.esoft.restservice;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import javax.servlet.ServletContext;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.esoft.model.BaseEntity;
import com.esoft.model.Classe;
import com.esoft.model.College;
import com.esoft.model.Level;
import com.esoft.model.Video;
import com.esoft.service.BaseService;

@RestController
@RequestMapping("/service/class")
public class ClassRestService {

private static final Logger LOGGER = Logger.getLogger(ClassRestService.class);
	
	@Autowired
	BaseService baseService;
	@Autowired
	ServletContext context;

	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Classe save(@RequestBody Classe classe) {
		LOGGER.info("Saving Class:" + classe); 
		try {
			baseService.save(classe);
			LOGGER.info("Class saved:" + classe);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return classe;
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody Classe classe) {
		LOGGER.info("Deleting Class:" + classe);
		String ret = "Success";
		try {
			baseService.delete(classe);
			LOGGER.info("Class deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}

	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Classe> getAll() {
		LOGGER.info("Class list Requested");
		List<Classe> retList = loadAllClasses(Classe.class);
		Collections.reverse(retList);
		return retList;
	}


	private List<Classe> loadAllClasses(Class<Classe> class1) {
		List<BaseEntity> ees = baseService.loadAll(Classe.class);
		List<Classe> classes = null;
		if (ees != null) {
			classes = new ArrayList<Classe>();
			for (BaseEntity be : ees) {
				Classe ee = (Classe) be; 
				
				classes.add(ee);
			}

		}
		return classes;
	}

}