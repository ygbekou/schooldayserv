package com.esoft.restservice;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import javax.servlet.ServletContext;
import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import com.esoft.model.Cico;
import com.esoft.model.Course;
import com.esoft.model.TimeSheetEntryDetail;
import com.esoft.service.UserService;
import com.esoft.service.BaseService;
import com.esoft.util.Utils;
import com.esoft.vo.AnyVO;

@RestController
@RequestMapping("/service/cico")
@CrossOrigin("*")
public class CicoRestService {

	private static final Logger LOGGER = Logger.getLogger(CicoRestService.class);

	@Autowired
	UserService userService;
	
	@Autowired
	BaseService baseService;
	@Autowired
	ServletContext context;

	@RequestMapping(value = "/getById/{cicoId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody Cico getById(@PathVariable("cicoId") Long cicoId) {
		LOGGER.info("Cico Requested for id: " + cicoId);
		Cico cico = (Cico) userService.getById(Cico.class, cicoId);
		System.out.println("\n\n\n\n\nSaving Time Sheet Entry Detail get");
		return cico == null ? new Cico() : cico;
	}

	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Cico save(@RequestBody Cico cico) {
		LOGGER.info("Saving Cico:" + cico);
		System.out.println("\n\n\n\n\nSaving Time Sheet Entry Detail");
		try {
			
			
			if (cico.getCo() != null) {
				cico.setDuration(Math.round(cico.getCo().getTime() - cico.getCi().getTime()) / 1000.0);
			}

			userService.save(cico);
			
//			if(cico.getUser().getRole() == 2) {
//				Map<String, Object> mapData = baseService.getTeacherInfosCourseNow(cico);
//				Map<String, Object> infos = baseService.saveTimeSheetEntryDetailAutomatic(mapData);
//				LOGGER.info("Saving Time Sheet Entry Detail :" + infos.get("message"));
//				System.out.println("\n\n\n\n\nSaving Time Sheet Entry Detail :" + infos.get("message"));
//			}

			LOGGER.info("Cico saved:" + cico);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return cico;
		}
	}
	
	public static List<LocalDate> getDatesBetweenUsingJava8(
	    LocalDate startDate, LocalDate endDate) { 
	    
	        long numOfDaysBetween = ChronoUnit.DAYS.between(startDate, endDate); 
	        return IntStream.iterate(0, i -> i + 1)
	        .limit(numOfDaysBetween)
	        .mapToObj(i -> startDate.plusDays(i))
	        .collect(Collectors.toList()); 
	}
	

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody Cico cico) {
		LOGGER.info("Deleting Cico:" + cico);
		String ret = "";
		
		try {
			List<Cico> timeSheetEntryDs = (List) userService.loadAllByColumn(TimeSheetEntryDetail.class, "cico.id", cico.getId());
			
			//System.out.println("\n le nombre d'élement est : "+timeSheetEntryDs.size());
			
			if(timeSheetEntryDs.size() == 0) {
				userService.delete(cico);
				LOGGER.info("Cico deleted");
				ret = "Supprimé avec succes";
				
			}else {
				
				ret= "Échec : des heures de cours utilisent cet élément que vous voulez supprimer";
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}

	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Cico> getAll() {
		LOGGER.info("Cico list Requested");
		List<Cico> retList = (List) userService.loadAll(Cico.class);
		Collections.reverse(retList);
		return retList;
	}

	@RequestMapping(value = "/getUserCicos/{userId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Cico> getByUser(@PathVariable("userId") Long userId) {
		LOGGER.info("Cico list Requested for user id: " + userId);
		List<Cico> cicos = (List) userService.loadAllByColumn(Cico.class, "user.id", userId);
		System.out.println("\n\n\n\n\nSaving Time Sheet Entry Detail user");
		Collections.reverse(cicos);
		return cicos;
	}

	@RequestMapping(value = "/getCicoCleanupTime", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody Long getCicoCleanupTime() {
		return Utils.getConfig("KIOSK_CLEANUP_TIME") != null ? Long.valueOf(Utils.getConfig("KIOSK_CLEANUP_TIME")) : 5l;
	}
	
	@RequestMapping(value = "/getKioskUserCICO", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<AnyVO> adminKiosk() {
		LOGGER.info("Cico list Requested");
		List<AnyVO> retList = (List) baseService.adminKiosk();
		return retList;
	}
}