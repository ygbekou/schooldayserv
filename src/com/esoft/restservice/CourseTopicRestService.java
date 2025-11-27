package com.esoft.restservice;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
 
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.esoft.model.CourseTopic;
import com.esoft.model.Faq;
import com.esoft.service.BaseService;
import com.esoft.vo.SubjectLevelVO;

@RestController
@RequestMapping("/service/courseTopic")

public class CourseTopicRestService {

	private static final Logger LOGGER = Logger.getLogger(CourseTopicRestService.class); 
	
	@Autowired
	BaseService baseService;

	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody CourseTopic createFaq(@RequestBody CourseTopic courseTopic) {

		LOGGER.info("Saving CourseTopic:" + courseTopic); 
		try {
			
			if (courseTopic.getRank() == 0) {
				int rank = baseService.getMaxRank(courseTopic.getSubject().getId(), 
					courseTopic.getLevel().getId());
				courseTopic.setRank(rank);
			}

			baseService.save(courseTopic);
			LOGGER.info("Course Topic saved:" + courseTopic);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return courseTopic;
		}
	}

	@RequestMapping(value = "/getCourseTopic", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody CourseTopic getFaq(@RequestBody Long courseTopicId) {

		LOGGER.info("Get CourseTopic:" + courseTopicId); 
		CourseTopic courseTopic = null;
		try {
			courseTopic = (CourseTopic)baseService.getById(CourseTopic.class, courseTopicId);
			LOGGER.info("CourseTopic saved:" + courseTopic);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return courseTopic;
		}
	}
	
	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody CourseTopic courseTopic) {
		LOGGER.info("Deleting CourseTopic:" + courseTopic);
		String ret = "Success";
		try {
			baseService.delete(courseTopic);
			LOGGER.info("CourseTopic deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}
	
	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<CourseTopic> getAll() {
		LOGGER.info("CourseTopic list Requested");
		List<CourseTopic> retList =(List) baseService.loadAll(CourseTopic.class);
		return retList;
	}
	
	@RequestMapping(value = "/list/{subjectId}/{levelId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<CourseTopic> getCourseTopics(
			@PathVariable("subjectId") String subjectId,
			@PathVariable("levelId") String levelId) {
		
		LOGGER.info("CourseTopic list Requested");
		List<CourseTopic> retList = (List) baseService.loadByParentsIds(CourseTopic.class, 
				"subject", new Long(subjectId), "level", new Long(levelId));
		Collections.sort(retList);
		return retList == null ? new ArrayList<CourseTopic>() : retList;
	}
 
	@RequestMapping(value = "/getActiveCourseTopics", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<CourseTopic> getActiveCourseTopics() {
		LOGGER.info("CourseTopic list Requested");
		List<CourseTopic> retList =(List) baseService.findByColumn(CourseTopic.class, "status", (short)1);
		return retList;
	}
	
	@RequestMapping(value = "/getSubjectLevels", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<SubjectLevelVO> getSubjectLevels() {
		LOGGER.info("SubjectLevelVO list Requested");
		List<SubjectLevelVO> retList =(List) baseService.getSubjectLevels();
		return retList;
	}
}