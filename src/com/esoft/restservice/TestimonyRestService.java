package com.esoft.restservice;

import java.util.ArrayList;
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
import com.esoft.model.Testimony;
import com.esoft.service.BaseService;

@RestController
@RequestMapping("/service/testimony")
public class TestimonyRestService {

	private static final Logger LOGGER = Logger.getLogger(TestimonyRestService.class);

	@Autowired
	BaseService baseService;
	@Autowired
	ServletContext context;

	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Testimony save(@RequestBody Testimony testimony) {
		LOGGER.info("Saving Testimony:" + testimony);
		try {
			baseService.save(testimony);
			if(testimony.getRank()==null){
				testimony.setRank(testimony.getId());
				baseService.save(testimony);
			}
			LOGGER.info("Testimony saved:" + testimony);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return testimony;
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody Testimony testimony) {
		LOGGER.info("Deleting Testimony:" + testimony);
		String ret = "Success";
		try {
			baseService.delete(testimony);
			LOGGER.info("Testimony deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}

	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Testimony> getAll() {
		LOGGER.info("Testimony list Requested");
		List<Testimony> ees = (List) baseService.loadAll(Testimony.class);
		return ees;
	}

	@RequestMapping(value = "/getActiveTestimonies", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Testimony> getActiveTestimonies() {
		LOGGER.info("getActiveImages list Requested");
		List<Testimony> retList = (List) baseService.findByColumn(Testimony.class, "status", (short) 1);
		Collections.sort(retList);
		return retList;
	}

	@RequestMapping(value = "/getByUser/{userId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Testimony> getByUser(@PathVariable("userId") Long userId) {
		LOGGER.info("Testimony list Requested for user id: " + userId);
		List<Testimony> ees = (List) baseService.loadByParentsIds(Testimony.class, "user", userId, null, null);
		return ees;
	}

	@RequestMapping(value = "/getByTeacher/{userId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Testimony> getByTeacher(@PathVariable("userId") Long userId) {
		LOGGER.info("Testimony list Requested for user id: " + userId);
		List<Testimony> ees = (List) baseService.loadByParentsIds(Testimony.class, "teacher.user", userId, null, null);
		return ees;
	}
	
	@RequestMapping(value = "/getTestimony", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Testimony getTestimony(@RequestBody Long testimonyId) {

		LOGGER.info("Get getTestimony:" + testimonyId);
		Testimony testimony = null;
		try {
			testimony = (Testimony) baseService.getById(Testimony.class, testimonyId);
			LOGGER.info("Get getTestimony::" + testimony);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return testimony;
		}
	}

}