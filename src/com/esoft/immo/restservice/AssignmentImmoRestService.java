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

import com.esoft.model.immo.Assignment;
import com.esoft.model.immo.MaterialAcquired;
import com.esoft.model.immo.Place;
import com.esoft.service.BaseService;

@RestController
@RequestMapping("/service/immobilisation/assignment")
public class AssignmentImmoRestService {
	private static final Logger LOGGER = Logger.getLogger(AssignmentImmoRestService.class);
	
    @Autowired
    BaseService baseService;
    
    @Autowired
    ServletContext context;
    
    @RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Object save(@RequestBody Assignment assignment) throws Exception {
		LOGGER.info("Saving Assignment:" + assignment); 
		int error = 0; //1==> Materiel deja affecté
		try {
			MaterialAcquired m = assignment.getMaterialAcquired();
			if(!m.getIsAffected() && assignment.getId() == null) {//Si le materiel n'est pas affecté et c'est une nouvelle affectation
				baseService.save(assignment);
				LOGGER.info("Assignment saved :" + assignment);
				System.out.println("Assignment saved :" + assignment);
				m.setIsAffected(true);
				m.setLastAssignmentDate(assignment.getAssignmentDate());
				if(m.getFirstReleaseDateInStore() == null) {//Verifier Si c'est la premiere sortie du materiel
					m.setFirstReleaseDateInStore(assignment.getAssignmentDate());
				}
				baseService.save(m);
				System.out.println("MaterialAcquired saved :" + m);
				
			}else if(assignment.getId() != null) {
				
				Assignment assignToUpdate = (Assignment) baseService.findByColumn(Assignment.class, "id", assignment.getId());//Assignment à mettre à jour
				if(!assignToUpdate.getIsUnassign()) {//Si l'affectation est en cours alors on fait sa mis à jour
					baseService.save(assignment);
					LOGGER.info("Assignment updated :" + assignment);
					System.out.println("Assignment updated :" + assignment);
					
					m.setIsAffected(!assignment.getIsUnassign());
					
					if(!assignment.getIsUnassign()) {//Fait la mis a jour de la date de l'affectation du materiel s'il est toujours en affectation et la date de l'affectation est changé
						m.setLastAssignmentDate(assignment.getAssignmentDate());
					}

					baseService.save(m);
					System.out.println("MaterialAcquired saved :" + m);
					
				}else if(assignment.getIsUnassign()) {//Fait la mis a jour du Assignment s'il n'etait actif et est toujours resté inactif apres la mis a jour
					baseService.save(assignment);
					LOGGER.info("Assignment updated :" + assignment);
					
					m.setIsAffected(false);
					baseService.save(m);
					
					//Reaffectement au magasin
					Place placeInitial = null;
					try {
						//Recherche le Lieu "Magasin"
						placeInitial = (Place) baseService.findByColumn(Place.class, "name", "magasin");
						
						if(placeInitial == null) {
							placeInitial = (new Place())
									.setCode("MAGASIN")
									.setName("MAGASIN")
									.setDescription("MAGASIN");
							baseService.save(placeInitial);
						}
					}catch (Exception e) {
						e.printStackTrace();
					}
					try {
						//Mettre le materiel au magasin
						Assignment assignInit = (new Assignment())
								.setAssignmentDate(assignment.getUnassignmentDate())
								.setIsUnassign(true)
								.setMaterialAcquired(m)
								.setPlace(placeInitial);
						baseService.save(assignInit);
					}catch (Exception e) {
						e.printStackTrace();
					}
					
				}else {//Si une affection est deja fait mais on insiste une nouvelle affectation du materiel
					error = 1;
				}
			}else {//Si une affection est deja fait mais on insiste une nouvelle affectation du materiel
				error = 1;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		finally {
			return error == 1 ? "Ce materiel est déja affecté." : assignment;
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody Assignment assignment) {
		LOGGER.info("Deleting Assignment:" + assignment);
		String ret = "Success";
		try {
			baseService.delete(assignment);
			LOGGER.info("Assignment deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}
	
	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Assignment> getAll() {
		LOGGER.info("Assignment list Requested");
		List<Assignment> retList =(List) baseService.loadAll(Assignment.class); 
		return retList;
	}
	
	@RequestMapping(value = "/getAllByiSUnassign/{isUnassign}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Assignment> getAllByiSUnassign(@PathVariable("isUnassign") Boolean isUnassign) {
		LOGGER.info("getAllAssignement list Requested");
//		List<Assignment> retList =(List) baseService.loadAll(Assignment.class); 
		List<Assignment> retList = (List) baseService.findElementsByColumn(Assignment.class,"isUnassign", isUnassign);
		return retList;
	}
	
	
}
