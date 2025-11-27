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

import com.esoft.model.Course;
import com.esoft.model.SchoolYear;
import com.esoft.model.StudentEnrollment;
import com.esoft.model.StudentTuition;
import com.esoft.model.Tuition;
import com.esoft.service.BaseService;

@RestController
@RequestMapping("/service/schoolyear")

public class SchoolYearRestService {

	private static final Logger LOGGER = Logger.getLogger(SchoolYearRestService.class);
	
	@Autowired
	BaseService baseService;
	@Autowired
	ServletContext context;

	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody SchoolYear createSchoolYear(@RequestBody SchoolYear schoolYear) {

		LOGGER.info("Saving SchoolYear:" + schoolYear); 
		try {
			baseService.save(schoolYear);
			LOGGER.info("SchoolYear saved:" + schoolYear);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return schoolYear;
		}
	}

	@RequestMapping(value = "/getSchoolYear", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody SchoolYear getSchoolYear(@RequestBody Long schoolYearId) {

		LOGGER.info("Get SchoolYear:" + schoolYearId); 
		SchoolYear schoolYear=null;
		try {
			schoolYear = (SchoolYear)baseService.getById(SchoolYear.class, schoolYearId);
			LOGGER.info("SchoolYear saved:" + schoolYear);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return schoolYear;
		}
	}
	
	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody SchoolYear schoolYear) {
		LOGGER.info("Deleting SchoolYear:" + schoolYear);
		String ret = "Success";
		try {
			List<Tuition> ts = (List) baseService.loadByParentsIds(Tuition.class, "schoolYear", schoolYear.getId(), null, null);
			List<Course> sts = (List) baseService.loadByParentsIds(Course.class, "schoolYear", schoolYear.getId(), null, null);
			List<StudentEnrollment> stes = (List) baseService.loadByParentsIds(StudentEnrollment.class, "schoolYear", schoolYear.getId(), null, null);
			if(ts.isEmpty() && sts.isEmpty() && stes.isEmpty()){
				baseService.delete(schoolYear);
				ret = "Success";
			}else{
				ret = "Failure";
			}
			LOGGER.info("SchoolYear deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}
	
	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<SchoolYear> getAll() {
		LOGGER.info("SchoolYear list Requested");
		List<SchoolYear> retList =(List) baseService.loadAll(SchoolYear.class);
		Collections.sort(retList);
		return retList;
	}

}