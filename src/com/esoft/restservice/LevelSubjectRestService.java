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
import com.esoft.model.LevelSubject;
import com.esoft.model.Course;
import com.esoft.model.CourseView;
import com.esoft.service.BaseService;

@RestController
@RequestMapping("/service/levelSubject")
public class LevelSubjectRestService {

	private static final Logger LOGGER = Logger.getLogger(LevelSubjectRestService.class);
	
	@Autowired
	BaseService baseService;
	@Autowired
	ServletContext context;

	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody LevelSubject save(@RequestBody LevelSubject levelSubject) {
		LOGGER.info("Saving LevelSubject:" + levelSubject); 
		try {
			baseService.save(levelSubject);
			LOGGER.info("LevelSubject saved:" + levelSubject);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return levelSubject;
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody LevelSubject levelSubject) {
		LOGGER.info("Deleting Level Subject:" + levelSubject);
		String ret = "Success";
		try {
			baseService.delete(levelSubject);
			LOGGER.info("LevelSubject deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}

	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<LevelSubject> getAll() {
		LOGGER.info("LevelSubject list Requested");
		List<LevelSubject> retList =(List) baseService.loadAll(LevelSubject.class); 
		Collections.reverse(retList);
		return retList;
	}
	
	@RequestMapping(value = "/search", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<LevelSubject> search(@RequestBody String searchText) {
		LOGGER.info("LevelSubject list Requested : " + searchText);
		return baseService.searchLevelSubject(searchText);
	}

	@RequestMapping(value = "/getLevelSubject", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody LevelSubject getLevelSubject(@RequestBody Long levelSubjectId) {

		LOGGER.info("Get getLevelSubject:" + levelSubjectId); 
		LevelSubject levelSubject = null;
		try {
			levelSubject = (LevelSubject) baseService.getById(LevelSubject.class, levelSubjectId);
			LOGGER.info("Get getlevelSubject::" + levelSubject);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return levelSubject;
		}
	}
}