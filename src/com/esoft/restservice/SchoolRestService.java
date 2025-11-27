package com.esoft.restservice;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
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
import com.esoft.model.SMPP;
import com.esoft.model.SMS;
import com.esoft.model.School;
import com.esoft.model.Student;
import com.esoft.model.User;
import com.esoft.service.UserService;
import com.esoft.util.BulkSMS;
import com.esoft.util.Constants;
import com.esoft.util.SimpleMail;

@RestController
@RequestMapping("/service/school")
public class SchoolRestService {

	private static final Logger LOGGER = Logger.getLogger(SchoolRestService.class);

	@Autowired
	UserService userService;
	@Autowired
	ServletContext context;

	@RequestMapping(value = "/{schoolId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody School getById(@PathVariable("schoolId") Long SchoolId) {
		LOGGER.info("School Requested for id: " + SchoolId);
		School School = (School) userService.getById(School.class, SchoolId);

		return School == null ? new School() : School;
	}

	@RequestMapping(value = "/{schoolName}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody School getByName(@PathVariable("schoolName") String schoolName) {
		LOGGER.info("School Requested for name: " + schoolName);
		School school = (School) userService.findByColumn(School.class, "name", schoolName);

		return school == null ? new School() : school;
	}
	
	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody School save(@RequestBody School school) {
		LOGGER.info("Saving School: " + school);
		try {
			userService.save(school);
			LOGGER.info("School saved:" + school);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return school;
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody School school) {
		LOGGER.info("Deleting School: " + school);
		String ret = "Success";
		try {
			userService.delete(school);
			LOGGER.info("School deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}

	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<School> getAll() {
		LOGGER.info("School list Requested");
		List<School> retList = (List) userService.loadAll(School.class);
		Collections.reverse(retList);
		return retList;
	}
}