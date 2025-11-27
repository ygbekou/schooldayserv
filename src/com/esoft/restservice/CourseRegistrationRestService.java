package com.esoft.restservice;

import java.util.*;

import java.util.Collections;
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
import com.esoft.model.CourseRegistration;
import com.esoft.model.User;
import com.esoft.service.BaseService;
import com.esoft.util.Constants;
import com.esoft.util.SimpleMail;

@RestController
@RequestMapping("/service/courseRegistration")
public class CourseRegistrationRestService {

	private static final Logger LOGGER = Logger.getLogger(CourseRegistrationRestService.class);

	@Autowired
	BaseService baseService;
	@Autowired
	ServletContext context;

	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String save(@RequestBody List<CourseRegistration> courseRegistrations) {
		LOGGER.info("Saving Course Registration:" + courseRegistrations);
		String retVal = "Success";
		try {
			StringBuffer content = new StringBuffer();
			double cost = 0;
			boolean first = true;
			User user = null;
			for (CourseRegistration courseRegistration : courseRegistrations) {
				if (first) {
					user = courseRegistration.getUser();
				}
				baseService.save(courseRegistration);
				double aCost = 0;
				Course course=(Course)baseService.getById(Course.class, courseRegistration.getCourse().getId());
				if (course != null && course.getCost() != null) {
					aCost = course.getCost().doubleValue();
				}
				cost += aCost;
				content.append(" <tr><td   class=\"data-heading\">"
						+ course.getSubject().getName() + ":</td><td class=\"data-value\"> "
						+ aCost + " CFA </td> </tr>");
				LOGGER.info("Course saved: " + courseRegistration);
			}

			content.append(" <tr><td   class=\"data-heading\">Total:</td><td class=\"data-value\"> " + cost
					+ " CFA </td> </tr>");

			try {
				String mail=Constants.EMAIL_TEMPLATE_1;

				mail=mail.replace("EMAILHEADER", "Bonjour "+user.getFirstName()
				+" <br/>Nous vous remercions de votre interet a nos formations.<br/> Nous allons vous contacter tres bientot.");
				mail=mail.replace("CONTENTHEADER", "Liste des formations demandees");
				mail=mail.replace("CONTENTBODY", content);
				mail=mail.replace("ORG_WEBSITE", baseService.getConfig("ORG_WEBSITE").getValue());
				mail=mail.replaceAll("ORG_NAME", baseService.getConfig("ORG_NAME").getValue());
				mail = mail.replaceAll("ORG_ADDRESS", baseService.getConfig("ORG_ADDRESS").getValue());
				SimpleMail.sendMail("Inscription aux formations a IPNET EXPERTS",
						mail, baseService.getConfig("ORG_EMAIL").getValue(),
						baseService.getConfig("ORG_EMAIL").getValue()+","+user.getEmail()+((baseService.getConfig("CC_EMAIL").getValue()==null?"":","+baseService.getConfig("CC_EMAIL").getValue())), baseService.getConfig("ORG_SMTP").getValue(),
						baseService.getConfig("ORG_EMAIL").getValue(),
						baseService.getConfig("ORG_EMAIL_PASSWORD").getValue(),false);
			} catch (Exception e) {
				e.printStackTrace();
			}

		} catch (Exception e) {
			e.printStackTrace();
			retVal = "Erreur: " + e.getMessage();
		} finally {
			return retVal;
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody Course course) {
		LOGGER.info("Deleting Course:" + course);
		String ret = "Success";
		try {
			baseService.delete(course);
			LOGGER.info("Course deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}

	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Course> getAll() {
		LOGGER.info("Course list Requested");
		List<BaseEntity> ees = baseService.loadAll(Course.class);
		List<Course> retList = loadAllCourses(ees);
		return retList;
	}

	@RequestMapping(value = "/getByTeacher/{userId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Course> getByTeacher(@PathVariable("userId") Long userId) {
		LOGGER.info("Course list Requested for teacher id: " + userId);
		List<BaseEntity> ees = baseService.loadByParentsIds(Course.class, "teacher.user", userId, null, null);
		List<Course> retList = loadAllCourses(ees);
		return retList;
	}

	@RequestMapping(value = "/getByLevel/{levelId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Course> getByLevel(@PathVariable("levelId") Long levelId) {
		LOGGER.info("Course list Requested for teacher id: " + levelId);
		List<Course> ees = (List) baseService.loadByParentsIds(Course.class, "classe.level", levelId, null, null);
		List<Course> retList = new ArrayList<Course>();
		for (Course c : ees) {
			if (c.getBeginDate() != null && c.getEndDate() == null || c.getEndDate().after(new Date())) {
				retList.add(c);
			}
		}

		Collections.sort(retList);
		return retList;
	}

	private List<Course> loadAllCourses(List<BaseEntity> ees) {
		List<Course> courses = null;
		if (ees != null) {
			courses = new ArrayList<Course>();
			for (BaseEntity be : ees) {
				Course ee = (Course) be;
				courses.add(ee);
			}

		}
		return courses;
	}

}