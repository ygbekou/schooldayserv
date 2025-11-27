package com.esoft.soutenance.api;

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

import com.esoft.model.soutenance.Examinateur;
import com.esoft.service.BaseService;


@RestController
@RequestMapping("/service/examinateur")
public class ExaminateurApi {

	private static final Logger LOGGER = Logger.getLogger(ExaminateurApi.class);
	
	
	@Autowired
	BaseService baseService;
	
	
	@Autowired
	ServletContext context;

	
	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Examinateur save(@RequestBody Examinateur examinateur) {
		LOGGER.info("Saving examinateur:" + examinateur); 
		try {
			baseService.save(examinateur);
			LOGGER.info("Examinateur saved:" + examinateur);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return examinateur;
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody Examinateur examinateur) {
		LOGGER.info("Deleting Examinateur:" + examinateur);
		String ret = "Success";
		try {
			baseService.delete(examinateur);
			LOGGER.info("Examinateur deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}

	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Examinateur> getAll() {
		LOGGER.info("Examinateur list Requested");
		List<Examinateur> retList =(List) baseService.loadAll(Examinateur.class); 
		Collections.reverse(retList);
		return retList;
	}
	
	
	
	@RequestMapping(value = "/getExaminateur", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Examinateur getExaminateur(@RequestBody Long examinateurId) {

		LOGGER.info("Get Titre Jury :" + examinateurId); 
		Examinateur examinateur=null;
		try {
			examinateur = (Examinateur)baseService.getById(Examinateur.class, examinateurId);
			LOGGER.info("Get examinateur to update :" + examinateur);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return examinateur;
		}
	}
	
	

}
