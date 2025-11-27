package com.esoft.soutenance.api;

import java.time.LocalDate;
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

import com.esoft.model.soutenance.DemandeSoutenance;
import com.esoft.model.soutenance.Statut;
import com.esoft.service.BaseService;
import com.esoft.soutenance.service.DemandeSoutenanceService;


@RestController
@RequestMapping("/service/demande-soutenace")
public class DemandeSoutenanceApi {

	private static final Logger LOGGER = Logger.getLogger(DemandeSoutenanceApi.class);
	
	
	@Autowired
	BaseService baseService;
	
	@Autowired
	DemandeSoutenanceService demandeSoutenanceService;
	
	@Autowired
	ServletContext context;

	@SuppressWarnings("finally")
	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody DemandeSoutenance save(@RequestBody DemandeSoutenance demandeSoutenance) {
		
		LOGGER.info("Saving Demande Soutenance:" + demandeSoutenance); 
		try {
			List<DemandeSoutenance> demandeSoutenances = demandeSoutenanceService.
					listDemandeByStudentEndParcours(demandeSoutenance.getUser().getId(),demandeSoutenance.getParcours());
			if (demandeSoutenances.size()>=1) {
				System.out.println("On fait rien car une seul demande possible ");
			}else {
				demandeSoutenance.setStatut(Statut.EN_TRAITEMENT);
				if(demandeSoutenance.getParcours().equals(null)) {
					demandeSoutenance.setParcours("LICENCE");
				}
				demandeSoutenance.setCode("S-"+demandeSoutenance.getUser().getId());
				baseService.save(demandeSoutenance);
			}
			
			LOGGER.info("Demande saved:" + demandeSoutenance);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return demandeSoutenance;
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody DemandeSoutenance demandeSoutenance) {
		LOGGER.info("Deleting Demande Soutenance:" + demandeSoutenance);
		String ret = "Success";
		try {
			baseService.delete(demandeSoutenance);
			LOGGER.info("Demande soutenance deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}

	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<DemandeSoutenance> getAll() {
		LOGGER.info("Demande Soutenance list Requested");
		List<DemandeSoutenance> retList =(List) baseService.loadAll(DemandeSoutenance.class); 
		Collections.reverse(retList);
		return retList;
	}
	
	@RequestMapping(value = "/getAllByStudent/{userId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<DemandeSoutenance> getAllByStudent(@PathVariable("userId") Long userId) {
		LOGGER.info("Demande Soutenance list Requested");
		List<DemandeSoutenance> retList = demandeSoutenanceService.listDemandeByStudent(userId); 
		Collections.reverse(retList);
		return retList;
	}
	
	
	@RequestMapping(value = "/getDemandeSoutenance", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody DemandeSoutenance getDemandeSoutenance(@RequestBody Long demandeId) {

		LOGGER.info("Get Demande Soutenance:" + demandeId); 
		DemandeSoutenance demandeSoutenance=null;
		try {
			demandeSoutenance = (DemandeSoutenance)baseService.getById(DemandeSoutenance.class, demandeId);
			LOGGER.info("Get DemandeSoutenance:" + demandeSoutenance);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return demandeSoutenance;
		}
	}
	
	

}
