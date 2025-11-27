package com.esoft.restservice;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
 
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.esoft.model.Course;
import com.esoft.model.CourseTopic;
import com.esoft.model.Syllabus;
import com.esoft.service.BaseService;
import com.esoft.service.SyllabusService;
import com.esoft.vo.SyllabusVO;

@RestController
@RequestMapping("/service/syllabus")

public class SyllabusRestService {

	private static final Logger LOGGER = Logger.getLogger(SyllabusRestService.class); 
	
	@Autowired
	SyllabusService syllabusService;

	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody SyllabusVO save(@RequestBody SyllabusVO sy) {

		LOGGER.info("Saving Syllabus:" + sy); 
		try {
			Syllabus sb =null;
			if(sy.getId()!=null && sy.getId()>0){
				sb = (Syllabus) syllabusService.getById(Syllabus.class, sy.getId());
			}else{
				sb= new Syllabus();
				CourseTopic ct= (CourseTopic) syllabusService.getById(CourseTopic.class, sy.getCourseTopicId());
				Course c = (Course) syllabusService.getById(Course.class, sy.getCourseId());
				sb.setCourse(c);
				
				sb.setCourseTopic(ct);
				
				sb.setStatus((short)0);
				
			}			
			sb.setComments(sy.getComments());
			Date initDate = new Date();
			Calendar cc = Calendar.getInstance();
			cc.setTime(initDate);
			cc.set(Calendar.YEAR, 1970);
			initDate = cc.getTime();
			sb.setSyllabusDate((sy.getSyllabusDate()==null||sy.getSyllabusDate().before(initDate))?new Date():sy.getSyllabusDate()); 
			syllabusService.save(sb);
			//sy.setSyllabusDate(sb.getSyllabusDate());
			//syllabusService.save(syllabus);
			LOGGER.info("Syllabus saved:" + sy);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return sy;
		}
	}

	

	@RequestMapping(value = "/saveStatus", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody SyllabusVO saveStatus(@RequestBody SyllabusVO sy) {

		LOGGER.info("Saving Syllabus:" + sy); 
		try {
			Syllabus sb =null;
			if(sy.getId()!=null && sy.getId()>0){
				sb = (Syllabus) syllabusService.getById(Syllabus.class, sy.getId());
			}else{
				sb= new Syllabus();
				CourseTopic ct= (CourseTopic) syllabusService.getById(CourseTopic.class, sy.getCourseTopicId());
				Course c = (Course) syllabusService.getById(Course.class, sy.getCourseId());
				sb.setCourse(c);
				
				sb.setCourseTopic(ct);
				sb.setComments(sy.getComments());
				sb.setStatus((short)0);
				Date initDate = new Date();
				Calendar cc = Calendar.getInstance();
				cc.setTime(initDate);
				cc.set(Calendar.YEAR, 1970);
				initDate = cc.getTime();
				sb.setSyllabusDate((sy.getSyllabusDate()==null||sy.getSyllabusDate().before(initDate))?new Date():sy.getSyllabusDate()); 
			}
			if(sb.getStatus()==0){
				sb.setStatus((short)1);
			}else{
				sb.setStatus((short)0);
			}
			syllabusService.save(sb);
			sy.setSyllabusDate(sb.getSyllabusDate());
			//syllabusService.save(syllabus);
			LOGGER.info("Syllabus saved:" + sy);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return sy;
		}
	}
	
	@RequestMapping(value = "/saveDelgStatus", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody SyllabusVO saveDelgStatus(@RequestBody SyllabusVO sy) {

		LOGGER.info("Saving Syllabus:" + sy); 
		try {
			Syllabus sb =null;
			if(sy.getId()!=null && sy.getId()>0){
				sb = (Syllabus) syllabusService.getById(Syllabus.class, sy.getId());
			}else{
				sb= new Syllabus();
				CourseTopic ct= (CourseTopic) syllabusService.getById(CourseTopic.class, sy.getCourseTopicId());
				Course c = (Course) syllabusService.getById(Course.class, sy.getCourseId());
				sb.setCourse(c);
				
				sb.setCourseTopic(ct);
				sb.setComments(sy.getComments());
				sb.setStatus((short)0);
				Date initDate = new Date();
				Calendar cc = Calendar.getInstance();
				cc.setTime(initDate);
				cc.set(Calendar.YEAR, 1970);
				initDate = cc.getTime();
				sb.setSyllabusDate((sy.getSyllabusDate()==null||sy.getSyllabusDate().before(initDate))?new Date():sy.getSyllabusDate()); 
			}
			if(sb.getStatus()==1&& sb.getDelegStatus()==0){
				sb.setDelegStatus((short)1);
			}else if(sb.getStatus()==1 && sb.getDelegStatus()==1){
				sb.setDelegStatus((short)0);
			}
			syllabusService.save(sb);
			sy.setSyllabusDate(sb.getSyllabusDate());
			//syllabusService.save(syllabus);
			LOGGER.info("Syllabus saved:" + sy);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return sy;
		}
	}
	@RequestMapping(value = "/getSyllabus", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Syllabus getSyllabus(@RequestBody Long syllabusId) {

		LOGGER.info("Get Syllabus:" + syllabusId); 
		Syllabus syllabus = null;
		try {
			syllabus = (Syllabus)syllabusService.getById(Syllabus.class, syllabusId);
			LOGGER.info("Syllabus saved:" + syllabus);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return syllabus;
		}
	}
	
	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody Syllabus syllabus) {
		LOGGER.info("Deleting Syllabus:" + syllabus);
		String ret = "Success";
		try {
			syllabusService.delete(syllabus);
			LOGGER.info("Syllabus deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}
	
	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Syllabus> getAll() {
		LOGGER.info("Syllabus list Requested");
		List<Syllabus> retList =(List) syllabusService.loadAll(Syllabus.class);
		return retList;
	}
 
	@RequestMapping(value = "/list/{courseId}/{levelId}/{subjectId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<SyllabusVO> getSyllabuses(
			@PathVariable("courseId") String courseId,
			@PathVariable("levelId") String levelId,
			@PathVariable("subjectId") String subjectId) {
		
		LOGGER.info("Syllabus list Requested");
		List<SyllabusVO> retList = (List) syllabusService.getSyllabuses(new Long(courseId), new Long(levelId), new Long(subjectId));
		return retList == null ? new ArrayList<SyllabusVO>() : retList;
	}
	
	@RequestMapping(value = "/getActiveSyllabuss", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Syllabus> getActiveSyllabuss() {
		LOGGER.info("Syllabus list Requested");
		List<Syllabus> retList =(List) syllabusService.findByColumn(Syllabus.class, "status", (short)1);
		return retList;
	}
	
}