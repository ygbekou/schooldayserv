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

import com.esoft.model.BaseEntity;
import com.esoft.model.College;
import com.esoft.model.CourseView;
import com.esoft.model.Level;
import com.esoft.model.News;
import com.esoft.model.Video;
import com.esoft.service.BaseService;

@RestController
@RequestMapping("/service/college")
public class CollegeRestService {

private static final Logger LOGGER = Logger.getLogger(CollegeRestService.class);
	
	@Autowired
	BaseService baseService;
	@Autowired
	ServletContext context;
 
	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody College save(@RequestBody College college) {
		LOGGER.info("Saving College:" + college); 
		try {
			baseService.save(college);
			LOGGER.info("College saved:" + college);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return college;
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody College college) {
		LOGGER.info("Deleting College:" + college);
		String ret = "Success";
		try {
			baseService.delete(college);
			LOGGER.info("College deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}
 
	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<College> getAll() {
		LOGGER.info("College list Requested");
		List<College> retList =(List) baseService.loadAll(College.class); 
		return retList;
	}

	@RequestMapping(value = "/getAllWithLevel", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<College> getAllWithLevel() {
		LOGGER.info("College list Requested");
		//List<College> retList =(List) baseService.loadAll(College.class); 
		List<College> retList =(List) baseService.getActiveCollegeFormationsProfessionnelles(); 
		for(College col:retList){
			//col.setLevels((List) baseService.loadAllByColumn(Level.class, "college.id", col.getId()));
			col.setLevels((List) baseService.getActiveLevelsByCollege(col));
		}
		return retList;
	}
	
	@RequestMapping(value = "/getCollege", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody College getCollege(@RequestBody Long collegeId) {

		LOGGER.info("Get getCollege:" + collegeId); 
		College college=null;
		try {
			college = (College)baseService.getById(College.class, collegeId);
			LOGGER.info("Get getCollege::" + college);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return college;
		}
	}
	
	@RequestMapping(value = "/getCollegeCourses", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<CourseView> getCollegeCourses(@RequestBody Long collegeId) {

		LOGGER.info("Get getCourses:" + collegeId); 
		 List<CourseView> courses=null;
		try {
			courses =  baseService.getCollegeCourses(collegeId); 
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return courses;
		}
	}
	
	@RequestMapping(value = "/checkStudentCollege/{userId}/{collegeId}", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody int checkStudentCollege(@PathVariable Long userId, @PathVariable Long collegeId) {

		LOGGER.info("Chek student college:" + collegeId); 
		 int result = 0;
		try {
			result =  baseService.checkStudentCollege(userId, collegeId); 
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return result;
		}
	}
	
	@RequestMapping(value = "/getAllColleges", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<College> getAllColleges() {
		LOGGER.info("College list Requested");
		List<College> retList =(List) baseService.getAllColleges(); 
		return retList;
	}
}