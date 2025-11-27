package com.esoft.restservice;

import java.io.File;
import java.security.SecureRandom;
import java.sql.Time;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletContext;

import org.apache.commons.lang3.StringUtils;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.esoft.model.BaseEntity;
import com.esoft.model.ChartData;
import com.esoft.model.Classe;
import com.esoft.model.College;
import com.esoft.model.Contact;
import com.esoft.model.Country;
import com.esoft.model.CourseView;
import com.esoft.model.Currency;
import com.esoft.model.Department;
import com.esoft.model.Document;
import com.esoft.model.EventType;
import com.esoft.model.ExamType;
import com.esoft.model.Faq;
import com.esoft.model.Mail;
import com.esoft.model.News;
import com.esoft.model.OnlineRegistration;
import com.esoft.model.PieChartData;
import com.esoft.model.SMPP;
import com.esoft.model.SMS;
import com.esoft.model.School;
import com.esoft.model.SchoolYear;
import com.esoft.model.Student;
import com.esoft.model.Teacher;
import com.esoft.model.Term;
import com.esoft.model.TermGroup;
import com.esoft.model.TimePeriod;
import com.esoft.model.TuitionType;
import com.esoft.model.User;
import com.esoft.service.BaseService;
import com.esoft.util.BulkSMS;
import com.esoft.util.Constants;
import com.esoft.util.SimpleMail;
import com.esoft.model.Weekday;

@RestController
@RequestMapping("/service/mobile")

public class MobileRestService {
	@Autowired
	BaseService baseService;

	private static final Logger LOGGER = Logger.getLogger(MobileRestService.class);

	@RequestMapping(value = "/getAllCountries", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Country> getAllCountries() {
		List<Country> baseEntities = (List) baseService.loadAll(Country.class);
		return baseEntities;
	}

}