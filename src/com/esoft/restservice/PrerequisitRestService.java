package com.esoft.restservice;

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

import com.esoft.model.Prerequisit;
import com.esoft.model.PrerequisitWaiver;
import com.esoft.service.BaseService;

@RestController
@RequestMapping("/service/prerequisit")
public class PrerequisitRestService {

private static final Logger LOGGER = Logger.getLogger(PrerequisitRestService.class);
	
	@Autowired
	BaseService baseService;
	@Autowired
	ServletContext context;

	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Prerequisit save(@RequestBody Prerequisit prerequisit) {
		LOGGER.info("Saving Prerequisit:" + prerequisit); 
		try {
			baseService.save(prerequisit);
			LOGGER.info("Prerequisit saved:" + prerequisit);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return prerequisit;
		}
	}

	
	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody Prerequisit prerequisit) {
		LOGGER.info("Deleting prerequisit:" + prerequisit);
		String ret = "Success";
		try {
			baseService.delete(prerequisit);
			LOGGER.info("Prerequisit deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}

	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Prerequisit> getAll() {
		LOGGER.info("Prerequisit list Requested");
		List<Prerequisit> retList =(List) baseService.loadAll(Prerequisit.class); 
		Collections.reverse(retList);
		return retList;
	}
	
	@RequestMapping(value = "/getPrerequisit", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Prerequisit getSubject(@RequestBody Long prerequisitId) {

		LOGGER.info("Get getPrerequisit:" + prerequisitId); 
		Prerequisit prerequisit = null;
		try {
			prerequisit = (Prerequisit) baseService.getById(Prerequisit.class, prerequisitId);
			LOGGER.info("Get getPrerequisit::" + prerequisit);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return prerequisit;
		}
	}
	
	
	// Manage Prerequisit Waiver 

	@RequestMapping(value = "/waiver/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody PrerequisitWaiver save(@RequestBody PrerequisitWaiver prerequisitWaiver) {
		LOGGER.info("Saving Prerequisit Waiver:" + prerequisitWaiver); 
		try {
			baseService.save(prerequisitWaiver);
			LOGGER.info("Prerequisit Waiver saved:" + prerequisitWaiver);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return prerequisitWaiver;
		}
	}
	
	@RequestMapping(value = "/waiver/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody PrerequisitWaiver prerequisitWaiver) {
		LOGGER.info("Deleting prerequisit waiver:" + prerequisitWaiver);
		String ret = "Success";
		try {
			baseService.delete(prerequisitWaiver);
			LOGGER.info("Prerequisit Waiver deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}

	@RequestMapping(value = "/waiver/getPrerequisitWaiver", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody PrerequisitWaiver getPrerequisitWaiver(@RequestBody Long prerequisitWaiverId) {

		LOGGER.info("Get Prerequisit Waiver:" + prerequisitWaiverId); 
		PrerequisitWaiver prerequisitWaiver = null;
		try {
			prerequisitWaiver = (PrerequisitWaiver) baseService.getById(PrerequisitWaiver.class, prerequisitWaiverId);
			LOGGER.info("Get PrerequisitWaiver::" + prerequisitWaiver);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return prerequisitWaiver;
		}
	}
	
	@RequestMapping(value = "/waiver/getByStudent/{studentId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<PrerequisitWaiver> getWaiverByStudentId(@PathVariable("studentId") Long studentId) {
		LOGGER.info("PrerequisitWaiver list Requested");
		List<PrerequisitWaiver> retList = (List) baseService.loadByParentsIds(PrerequisitWaiver.class, 
					"student", studentId, null, null); 
		Collections.reverse(retList);
		return retList;
	}
	
	@RequestMapping(value = "/savewaiver", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody PrerequisitWaiver saveWaiver(@RequestBody PrerequisitWaiver prerequisitWaiver) {
		LOGGER.info("Saving Prerequisit Waiver:" + prerequisitWaiver); 
		try {
			baseService.save(prerequisitWaiver);
			LOGGER.info("Prerequisit Waiver saved:" + prerequisitWaiver);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return prerequisitWaiver;
		}
	}
}