package com.esoft.restservice;
import javax.servlet.ServletContext;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.esoft.model.MailingList;
import com.esoft.service.BaseService;

@RestController
@RequestMapping("/service/signup")
public class SignUpRestService {

private static final Logger LOGGER = Logger.getLogger(SignUpRestService.class);
	
	@Autowired
	BaseService baseService;
	@Autowired
	ServletContext context;

	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody MailingList save(@RequestBody MailingList signUp) {
		LOGGER.info("Saving SignUp:" + signUp); 
		try {
			MailingList existing = (MailingList) baseService.findByColumn(MailingList.class, "email", signUp.getEmail());
			
			if (existing == null) {
				baseService.save(signUp);
				LOGGER.info("SignUp saved:" + signUp);
			}
			else {
				LOGGER.info("SignUp already exists:" + signUp);
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return signUp;
		}
	}

}