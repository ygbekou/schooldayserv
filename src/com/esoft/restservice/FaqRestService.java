package com.esoft.restservice;
import java.util.Collections;
import java.util.List;

import javax.servlet.ServletContext;
 
import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController; 
import com.esoft.model.Faq;
import com.esoft.model.Mark;
import com.esoft.service.BaseService;

@RestController
@RequestMapping("/service/faq")

public class FaqRestService {

	private static final Logger LOGGER = Logger.getLogger(FaqRestService.class); 
	
	@Autowired
	BaseService baseService;
	@Autowired
	ServletContext context;

	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Faq createFaq(@RequestBody Faq faq) {

		LOGGER.info("Saving Faq:" + faq); 
		try {
			baseService.save(faq);
			if(faq.getRank()==null){
				faq.setRank(faq.getId());
				baseService.save(faq);
			}
			LOGGER.info("Faq saved:" + faq);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return faq;
		}
	}

	@RequestMapping(value = "/getFaq", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Faq getFaq(@RequestBody Long faqId) {

		LOGGER.info("Get Faq:" + faqId); 
		Faq faq=null;
		try {
			faq = (Faq)baseService.getById(Faq.class, faqId);
			LOGGER.info("Faq saved:" + faq);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return faq;
		}
	}
	
	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody Faq faq) {
		LOGGER.info("Deleting Faq:" + faq);
		String ret = "Success";
		try {
			baseService.delete(faq);
			LOGGER.info("Faq deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}
	
	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Faq> getAll() {
		LOGGER.info("Faq list Requested");
		List<Faq> retList =(List) baseService.loadAll(Faq.class);
		Collections.sort(retList);
		return retList;
	}
 
	@RequestMapping(value = "/getActiveFaqs", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Faq> getActiveFaqs() {
		LOGGER.info("Video list Requested");
		List<Faq> retList =(List) baseService.findByColumn(Faq.class, "status", (short)1);
		Collections.sort(retList);
		return retList;
	}
	
	
	
}