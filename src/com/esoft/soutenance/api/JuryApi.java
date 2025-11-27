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

import com.esoft.model.soutenance.Jury;
import com.esoft.service.BaseService;
import com.esoft.soutenance.service.JuryService;


@RestController
@RequestMapping("/service/jury")
public class JuryApi {

	private static final Logger LOGGER = Logger.getLogger(JuryApi.class);
	
	
	@Autowired
	BaseService baseService;
	
	@Autowired
	JuryService juryService;
	
	@Autowired
	ServletContext context;

	@SuppressWarnings("finally")
	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Jury save(@RequestBody Jury jury) {
		LOGGER.info("Saving Demande Soutenance:" + jury); 
		try {
			baseService.save(jury);
			LOGGER.info("Demande saved:" + jury);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return jury;
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody Jury jury) {
		LOGGER.info("Deleting jury Soutenance:" + jury);
		String ret = "Success";
		try {
			baseService.delete(jury);
			LOGGER.info("Jury soutenance deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}

	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Jury> getAll() {
		LOGGER.info("Jury Soutenance list Requested");
		List<Jury> retList =(List) baseService.loadAll(Jury.class); 
		Collections.reverse(retList);
		return retList;
	}
	
	@RequestMapping(value = "/getAllBySoutenance/{soutenanceId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Jury> getAllByStudent(@PathVariable("soutenanceId") Long soutenanceId) {
		LOGGER.info("Jury Soutenance list Requested");
		List<Jury> retList = juryService.listBySoutennaceStudent(soutenanceId); 
		Collections.reverse(retList);
		return retList;
	}
	
	
	@RequestMapping(value = "/getJury", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Jury getJury(@RequestBody Long demandeId) {

		LOGGER.info("Get jury Soutenance:" + demandeId); 
		Jury jury=null;
		try {
			jury = (Jury)baseService.getById(Jury.class, demandeId);
			LOGGER.info("Get Jury soutenance :" + jury);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return jury;
		}
	}
	
	

}
