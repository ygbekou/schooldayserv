package com.esoft.soutenance.api;

import java.util.Collections;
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

import com.esoft.model.Level;
import com.esoft.model.soutenance.DemandeSoutenance;
import com.esoft.model.soutenance.TitreJury;
import com.esoft.service.BaseService;
import com.esoft.soutenance.service.DemandeSoutenanceService;


@RestController
@RequestMapping("/service/titre-jury")
public class TitreJuryApi {

	private static final Logger LOGGER = Logger.getLogger(TitreJuryApi.class);
	
	
	@Autowired
	BaseService baseService;
	
	
	@Autowired
	ServletContext context;

	
	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody TitreJury save(@RequestBody TitreJury titreJury) {
		LOGGER.info("Saving titre Jury Soutenance:" + titreJury); 
		try {
			baseService.save(titreJury);
			LOGGER.info("titre Jury saved:" + titreJury);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return titreJury;
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody TitreJury titreJury) {
		LOGGER.info("Deleting Titre Jury:" + titreJury);
		String ret = "Success";
		try {
			baseService.delete(titreJury);
			LOGGER.info("Titre Jury deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}

	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<TitreJury> getAll() {
		LOGGER.info("Titre Jury list Requested");
		List<TitreJury> retList =(List) baseService.loadAll(TitreJury.class); 
		Collections.reverse(retList);
		return retList;
	}
	
	
	
	@RequestMapping(value = "/getTitreJury", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody TitreJury getTitreJury(@RequestBody Long titreId) {

		LOGGER.info("Get Titre Jury :" + titreId); 
		TitreJury titreJury=null;
		try {
			titreJury = (TitreJury)baseService.getById(TitreJury.class, titreId);
			LOGGER.info("Get Titre Jury:" + titreJury);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return titreJury;
		}
	}
	
	

}
