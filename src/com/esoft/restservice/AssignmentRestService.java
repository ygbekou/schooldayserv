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

import com.esoft.dao.AssignmentDao;
import com.esoft.model.Assignment;
import com.esoft.model.AssignmentResponse;
import com.esoft.model.BaseEntity;
import com.esoft.model.Course;
import com.esoft.model.News;
import com.esoft.model.stocks.Product;
import com.esoft.service.BaseService;
import com.esoft.service.ProductService;
import com.esoft.vo.AssignmentResponseVO;
import com.esoft.vo.AssignmentVO;
import com.esoft.vo.stocks.ProductVO;

@RestController
@RequestMapping("/service/assignment")
public class AssignmentRestService {

	private static final Logger LOGGER = Logger.getLogger(AssignmentRestService.class);
	
	@Autowired
	BaseService baseService;
	
	@Autowired
	AssignmentDao assignmentDao;
	
	@Autowired
	ServletContext context;

	@RequestMapping(value = "/save", method=RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Assignment save(@RequestBody Assignment assignment) {
		LOGGER.info("Saving asignment:" + assignment); 
		try {
			baseService.save(assignment);
			LOGGER.info("Assignment saved:" + assignment);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return assignment;
		}
	}
	
	@RequestMapping(value = "/list/course/{courseId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Assignment> getByCourse(@PathVariable("courseId") Long courseId) {

		LOGGER.info("Get Assignments by course: " + courseId); 
		List<Assignment> assignments = null;
		try {
			assignments = (List) baseService.loadByParentsIds(Assignment.class, "course", courseId, null, null);
			LOGGER.info("Get getAssignmentsByCourse::" + courseId);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			cleanParentObjects(assignments);
			return assignments;
		}
	}
	

	@RequestMapping(value = "/response/save", method=RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody AssignmentResponseVO saveResponse(@RequestBody AssignmentResponseVO assignmentResponseVO) {
		LOGGER.info("Saving asignment response vo:" + assignmentResponseVO); 
		AssignmentResponse assignmentResponse = AssignmentResponse.fromVoToEntity(assignmentResponseVO);
		try {
			this.baseService.save(assignmentResponse);
			LOGGER.info("Assignment saved:" + assignmentResponse);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return AssignmentResponse.fromEntityToVo(assignmentResponse);
		}
	}
	

	@RequestMapping(value = "/response/get/{id}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody AssignmentResponseVO getAssignmentResponseVO(@PathVariable("id") Long assignmentResponseId) {

		LOGGER.info("Get Assignment Response:" + assignmentResponseId); 
		AssignmentResponse assignmentResponse = null;
		try {
			assignmentResponse = (AssignmentResponse)baseService.getById(AssignmentResponse.class, assignmentResponseId);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (assignmentResponse == null) {
				return new AssignmentResponseVO();
			}
			return AssignmentResponse.fromEntityToVo(assignmentResponse);
		}
	}
	
	@RequestMapping(value = "/response/list/{assignmentId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<AssignmentResponseVO> getResponseByAssignment(@PathVariable("assignmentId") Long assignmentId) {

		LOGGER.info("Get response by assignment: " + assignmentId); 
		List<AssignmentResponseVO> responses = null;
		try {
			responses = (List) assignmentDao.getAssignmentResponse(assignmentId);
			LOGGER.info("Get AssignmentResponse::" + assignmentId);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return responses;
		}
	}

	
	private void cleanParentObjects(List<Assignment> assignments) {
		for (Assignment assignment : assignments) {
			assignment.setCourse(null);
		}
		
	}
}