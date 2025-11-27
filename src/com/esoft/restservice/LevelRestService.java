package com.esoft.restservice;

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

import com.esoft.model.Level;
import com.esoft.model.CourseView;
import com.esoft.service.BaseService;
import com.esoft.vo.AnyVO;

@RestController
@RequestMapping("/service/level")
public class LevelRestService {

	private static final Logger LOGGER = Logger.getLogger(LevelRestService.class);
	
	@Autowired
	BaseService baseService;
	@Autowired
	ServletContext context;

	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Level save(@RequestBody Level level) {
		LOGGER.info("Saving Level:" + level); 
		try {
			baseService.save(level);
			LOGGER.info("Level saved:" + level);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return level;
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody Level level) {
		LOGGER.info("Deleting Level:" + level);
		String ret = "Success";
		try {
			baseService.delete(level);
			LOGGER.info("Level deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}

	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Level> getAll() {
		LOGGER.info("Level list Requested");
		List<Level> retList =(List) baseService.loadAll(Level.class); 
		Collections.reverse(retList);
		return retList;
	}
	

	@RequestMapping(value = "/getAllActiveLevel", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Level> getAllActiveLevel() {
		LOGGER.info("Level list Requested");
		List<Level> retList =(List) baseService.getActiveLevels(); 
		Collections.reverse(retList);
		return retList;
	}

	@RequestMapping(value = "/getLevel", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Level getLevel(@RequestBody Long levelId) {

		LOGGER.info("Get getLevel:" + levelId); 
		Level level=null;
		try {
			level = (Level)baseService.getById(Level.class, levelId);
			LOGGER.info("Get getlevel::" + level);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return level;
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
	
	@RequestMapping(value = "/getLevelCourses", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<CourseView> getLevelCourses(@RequestBody Long levelId) {

		LOGGER.info("Get getCourses:" + levelId); 
		 List<CourseView> courses=null;
		try {
			courses =  baseService.getLevelCourses(levelId); 
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return courses;
		}
	}
	// Sortir la liste des cours des formations professionnelles via la table SUBJECT_LEVEL_PRO
	@RequestMapping(value = "/getLevelCoursesPro", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<CourseView> getLevelCoursesPro(@RequestBody Long levelId) {

		LOGGER.info("Get getCourses:" + levelId); 
		 List<CourseView> courses=null;
		try {
			courses =  baseService.getLeveCoursesPro(levelId); 
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return courses;
		}
	}
	
	@RequestMapping(value = "/searchLevel", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<Level> searchLevel(@RequestBody String searchText) {

		LOGGER.info("Get levels like:" + searchText); 
		 List<Level> levels=null;
		try {
			levels =  baseService.searchLevel(searchText);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return levels;
		}
	}
	
	@RequestMapping(value = "/searchLevelByLicenceOrMaster", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<Level> searchLevelByLicenceOrMaster(@RequestBody Integer number) {

		 List<Level> levels=null;
		try {
			if (number == 1) {
				levels =  baseService.searchLevel("Licence");
			} else if (number == 2) {
				levels =  baseService.searchLevel("Master");
			} else {
				levels =  baseService.searchLevelNotLicenceOrMaster();
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return levels;
		}
	}
	
}