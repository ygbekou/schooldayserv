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

import com.esoft.model.ExamConfiguration;
import com.esoft.service.BaseService;


@RestController
@RequestMapping("/service/examConfiguration")
public class ExamConfigurationRestService {
	
private static final Logger LOGGER = Logger.getLogger(ExamConfigurationRestService.class);
	
	@Autowired
	BaseService baseService;
	@Autowired
	ServletContext context;

	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody ExamConfiguration ave(@RequestBody ExamConfiguration examConfiguration) {
		LOGGER.info("Saving ExamConfiguration:" + examConfiguration); 
		try {
			baseService.save(examConfiguration);
			LOGGER.info("ExamConfiguration saved:" + examConfiguration);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return examConfiguration;
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody ExamConfiguration examConfiguration) {
		LOGGER.info("Deleting ExamConfiguration:" + examConfiguration);
		String ret = "Success";
		try {
			baseService.delete(examConfiguration);
			LOGGER.info("ExamConfiguration deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}

	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<ExamConfiguration> getAll() {
		LOGGER.info("ExamConfiguration list Requested");
		List<ExamConfiguration> retList =(List) baseService.loadAll(ExamConfiguration.class);
		Collections.reverse(retList);
		return retList;
	}

	@RequestMapping(value = "/getExamConfiguration", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody ExamConfiguration getExamConfiguration(@RequestBody Long examConfigurationId) {

		LOGGER.info("Get getExamConfiguration:" + examConfigurationId); 
		ExamConfiguration examConfiguration=null;
		try {
			examConfiguration = (ExamConfiguration)baseService.getById(ExamConfiguration.class, examConfigurationId);
			LOGGER.info("Get getExamConfiguration::" + examConfiguration);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return examConfiguration;
		}
	}
	

}
