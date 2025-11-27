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
import com.esoft.model.Course;
import com.esoft.model.CourseView;
import com.esoft.model.Prerequisit;
import com.esoft.model.Search;
import com.esoft.model.SearchInvoice;
import com.esoft.model.Subject;
import com.esoft.model.SubjectViewInvoice;
import com.esoft.model.User;
import com.esoft.model.UserSubject;
import com.esoft.service.BaseService;
import com.esoft.vo.SubjectInvoiceVO;
import com.esoft.vo.UserEnrollmentVO;
import com.esoft.vo.UserSubjectVO;

@RestController
@RequestMapping("/service/subject")
public class SubjectRestService {

private static final Logger LOGGER = Logger.getLogger(SubjectRestService.class);
	
	@Autowired
	BaseService baseService;
	@Autowired
	ServletContext context;

	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Subject save(@RequestBody Subject subject) {
		LOGGER.info("Saving subject:" + subject); 
		try {
			baseService.save(subject);
			LOGGER.info("Subject saved:" + subject);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return subject;
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody Subject subject) {
		LOGGER.info("Deleting subject:" + subject);
		String ret = "Success";
		try {
			baseService.delete(subject);
			LOGGER.info("Subject deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}

	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Subject> getAll() {
		LOGGER.info("Subject list Requested");
		List<Subject> retList =(List) baseService.loadAll(Subject.class); 
		Collections.reverse(retList);
		return retList;
	}
	
	// Ferdinand
	@RequestMapping(value = "/searchSubjectView", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<SubjectInvoiceVO> searchSubjectView(@RequestBody String searchText) {
		List<Subject> subjects = new ArrayList<Subject>();
		List<SubjectInvoiceVO> subjectViewInvoices = new ArrayList<SubjectInvoiceVO>();
		LOGGER.info("Course list Requested : " + searchText);
		 subjects= baseService.searchSubject(searchText);
		if(subjects!=null && subjects.size()>0){
			 for(Subject su:subjects){
				 SubjectInvoiceVO sv = new SubjectInvoiceVO();
				 sv.setId(su.getId());
				 sv.setCode(su.getCode() !=null? su.getCode():null );
				 sv.setName(su.getName());
				 sv.setExam(su.getExam() != null? su.getExam(): null);
				 sv.setDuration(su.getDuration() !=null? su.getDuration():null );
				 sv.setCost(su.getCost() != null ?su.getCost():null);
				 sv.setCostEnt(su.getCostEnt() !=null ?su.getCostEnt():null);
				 sv.setSubject(su);
				 subjectViewInvoices.add(sv);
			 }
		}
		else subjectViewInvoices.add(new SubjectInvoiceVO());
		 return subjectViewInvoices;
	}
	
	public @ResponseBody List<UserEnrollmentVO> searchSubjectViewForUserEnrollement(@RequestBody String searchText) {
		List<Subject> subjects = new ArrayList<Subject>();
		List<UserEnrollmentVO> subjectViewInvoices = new ArrayList<UserEnrollmentVO>();
		LOGGER.info("Course list Requested : " + searchText);
		 subjects= baseService.searchSubject(searchText);
		if(subjects!=null && subjects.size()>0){
			 for(Subject su:subjects){
				 UserEnrollmentVO sv = new UserEnrollmentVO();
				 sv.setId(su.getId());
				 sv.setCode(su.getCode() !=null? su.getCode():null );
				 sv.setName(su.getName());
				 subjectViewInvoices.add(sv);
			 }
		}
		else subjectViewInvoices.add(new UserEnrollmentVO());
		 return subjectViewInvoices;
	}
	
	
	@RequestMapping(value = "/getAllSubjectInvoiceView", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<SubjectInvoiceVO> getAllSubjectInvoiceView() {
		List<Subject> subjects = new ArrayList<Subject>();
		List<SubjectInvoiceVO> subjectViewInvoices = new ArrayList<SubjectInvoiceVO>();
		LOGGER.info("Course list Requested : " );
		 subjects= (List) baseService.loadAll(Subject.class); 
		if(subjects!=null && subjects.size()>0){
			 for(Subject su:subjects){
				 SubjectInvoiceVO sv = new SubjectInvoiceVO();
				 sv.setId(su.getId());
				 sv.setCode(su.getCode() !=null? su.getCode():null );
				 sv.setName(su.getName());
				 sv.setExam(su.getExam() != null? su.getExam(): null);
				 sv.setDuration(su.getDuration() !=null? su.getDuration():null );
				 sv.setCost(su.getCost() != null ?su.getCost():null);
				 sv.setCostEnt(su.getCostEnt() !=null ?su.getCostEnt():null);
				 sv.setSubject(su);
				 subjectViewInvoices.add(sv);
			 }
		}
		else subjectViewInvoices.add(new SubjectInvoiceVO());
		 return subjectViewInvoices;
	}
	
	
	@RequestMapping(value = "/searchSubject", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<Subject> search(@RequestBody String searchText) {
		LOGGER.info("Course list Requested : " + searchText);
		List<Subject> retList = baseService.searchSubject(searchText);
		Collections.reverse(retList);
		 return retList;
	}
	
	@RequestMapping(value = "/getSubject", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Subject getSubject(@RequestBody Long subjectId) {

		LOGGER.info("Get getSubject:" + subjectId); 
		Subject subject = null;
		try {
			subject = (Subject) baseService.getById(Subject.class, subjectId);
			LOGGER.info("Get getSubject::" + subject);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return subject;
		}
	}
	
	@RequestMapping(value = "/getSubjectCourses", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<CourseView> getSubjectCourses(@RequestBody Long subjectId) {

		LOGGER.info("Get getCourses:" + subjectId); 
		 List<CourseView> courses=null;
		try {
			courses =  baseService.getSubjectCourses(subjectId); 
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return courses;
		}
	}
	
	
	@RequestMapping(value = "{id}/savePrerequisit", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Prerequisit savePrerequisit(@RequestBody Prerequisit prerequisit, 
			@PathVariable("id") Long subjectId) {
		LOGGER.info("Saving prerequisit:" + prerequisit); 
		try {
			prerequisit.setSubject(new Subject(subjectId));
			baseService.save(prerequisit);
			LOGGER.info("Prerequisit saved:" + prerequisit);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return prerequisit;
		}
	}

	@RequestMapping(value = "/getSubjectPrerequisits", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<BaseEntity> getSubjectPrerequisits(@RequestBody Long subjectId) {

		LOGGER.info("Get getPrerequisits:" + subjectId); 
		 List<BaseEntity> prerequisits = null;
		try {
			prerequisits = baseService.loadByParentsIds(Prerequisit.class, "subject", subjectId, null, null);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return prerequisits;
		}
	}
	
	@RequestMapping(value = "/deletePrerequisit", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String deletePrerequisit(@RequestBody Prerequisit prerequisit) {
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
	
	@RequestMapping(value = "/getUserSubjects", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<SubjectInvoiceVO> getUserSubjects(@RequestBody User user) {

		LOGGER.info("Get getUserSubjects:" + user.getId()); 
		 List<SubjectInvoiceVO> userSubjects=null;
		try {
			userSubjects =  baseService.getUserSubjects(user.getId()); 
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return userSubjects;
		}
	}
	
	@RequestMapping(value = "/deleteUserSubject", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String deleteUserSubject(@RequestBody Long userSubjectId) {
		LOGGER.info("Deleting userSubject:" + userSubjectId);
		UserSubject userSubject = null;
		String ret = "Success";
		try {
			userSubject = (UserSubject) baseService.getById(UserSubject.class, userSubjectId);
			baseService.delete(userSubject);
			LOGGER.info("userSubject deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}
	
//	@RequestMapping(value = "/searchUserSubject/{id}", method = RequestMethod.POST, headers = "Accept=application/json")
//	public @ResponseBody List<UserSubjectVO> searchUserSubject(@RequestBody SearchInvoice searchInvoice, 
//			@PathVariable("id") Long veudeurId) {
//	
//		LOGGER.info("Get getUserSubjects:" + searchInvoice.toString()); 
//		 List<UserSubjectVO> userSubjects=null;
//		try {
//			userSubjects =  baseService.searchUserSubject(searchInvoice, veudeurId); 
//		} catch (Exception e) {
//			e.printStackTrace();
//		} finally {
//			return userSubjects;
//		}
//		
//	}
}