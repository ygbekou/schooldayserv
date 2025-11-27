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
import com.esoft.model.soutenance.Salle;
import com.esoft.model.soutenance.TitreJury;
import com.esoft.model.soutenance.TypeDocument;
import com.esoft.service.BaseService;
import com.esoft.soutenance.service.DemandeSoutenanceService;


@RestController
@RequestMapping("/service/salle-soutenance")
public class SalleApi {

	private static final Logger LOGGER = Logger.getLogger(SalleApi.class);
	
	
	@Autowired
	BaseService baseService;
	
	
	@Autowired
	ServletContext context;

	
	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Salle save(@RequestBody Salle salle) {
		LOGGER.info("Saving Salle:" + salle); 
		try {
			baseService.save(salle);
			LOGGER.info("salle saved:" + salle);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return salle;
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody Salle salle) {
		LOGGER.info("Deleting salle:" + salle);
		String ret = "Success";
		try {
			baseService.delete(salle);
			LOGGER.info("salle deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}

	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Salle> getAll() {
		LOGGER.info("Salle list Requested");
		List<Salle> retList =(List) baseService.loadAll(Salle.class); 
		Collections.reverse(retList);
		return retList;
	}
	
	
	
	@RequestMapping(value = "/getSalle", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Salle getSalle(@RequestBody Long salleId) {

		LOGGER.info("Get Salle  :" + salleId); 
		Salle salle=null;
		try {
			salle = (Salle)baseService.getById(Salle.class, salleId);
			LOGGER.info("Get Salle :" + salle);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return salle;
		}
	}
	
	

}
