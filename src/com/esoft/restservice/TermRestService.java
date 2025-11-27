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
import com.esoft.model.Term;
import com.esoft.service.BaseService;

@RestController
@RequestMapping("/service/term")

public class TermRestService {

	private static final Logger LOGGER = Logger.getLogger(TermRestService.class);
	
	@Autowired
	BaseService baseService;
	@Autowired
	ServletContext context;

	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Term createTerm(@RequestBody Term term) {

		LOGGER.info("Saving Term:" + term); 
		try {
			baseService.save(term);
			LOGGER.info("Term saved:" + term);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return term;
		}
	}

	@RequestMapping(value = "/getTerm", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Term getTerm(@RequestBody Long termId) {

		LOGGER.info("Get Term:" + termId); 
		Term term=null;
		try {
			term = (Term)baseService.getById(Term.class, termId);
			LOGGER.info("Term saved:" + term);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return term;
		}
	}
	
	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody Term term) {
		LOGGER.info("Deleting Term:" + term);
		String ret = "Success";
		try {
			List<Course> tms = (List) baseService.loadByParentsIds(Course.class, "term", term.getId(), null, null);
			if(tms.isEmpty()){
				baseService.delete(term);
				ret = "Success";
			}else{
				ret = "Failure";
			}
			LOGGER.info("Term deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}
	
	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Term> getAll() {
		LOGGER.info("Term list Requested");
		List<Term> retList =(List) baseService.loadAll(Term.class);
		Collections.sort(retList);
		return retList;
	}

}