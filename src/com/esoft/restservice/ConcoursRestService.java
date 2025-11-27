package com.esoft.restservice;

import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.esoft.model.College;
import com.esoft.model.Concours;
import com.esoft.model.UserConcours;
import com.esoft.service.BaseService;

@RestController
@RequestMapping("/service/concours")
public class ConcoursRestService {
	
	
	@Autowired
	BaseService baseService;

	
	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Concours save(@RequestBody Concours concours) {
		try {
			baseService.save(concours);
		
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return concours;
		}
	}
	
	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Concours> getAll() {
		List<Concours> retList = (List) baseService.loadAll(Concours.class);
		return retList;
	}
	
	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody Concours concours) {
		String ret = "Success";
		try {
			baseService.delete(concours);
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}
	
	@RequestMapping(value = "/saveUC", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody UserConcours saveUserConcours(@RequestBody UserConcours userConcours) {
		try {
			 if (userConcours.getCollege() != null 
		                && userConcours.getCollege().getId() == null) {

				 userConcours.setCollege(null);
		        }
			baseService.save(userConcours);
		
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return userConcours;
		}
	}
	
	@RequestMapping(value = "/getUCByConcours", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<UserConcours> getUCByConcours(@RequestBody Concours concours) {
		List<UserConcours> rets = new ArrayList<UserConcours>();
		try {
			 rets = (List) baseService.loadAllByColumn(UserConcours.class, "concours.id", concours.getId());
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return rets;
		}
	}
	
	@RequestMapping(value = "/deleteUC", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String deleteUC(@RequestBody UserConcours userConcours) {
		String ret = "Success";
		try {
			baseService.delete(userConcours);
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}
	
	@RequestMapping(value = "/getByCollege", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<UserConcours> getAllUserConcoursByCollege(@RequestBody College college) {;
	    return baseService.findByObjectColumn(UserConcours.class, "college", college);
	}
	
	@RequestMapping(value = "/searchUserConcours", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<UserConcours> searchUserConcours(@RequestBody UserConcours userConcours) {;
	    return baseService.searchUserConcours(userConcours);
	}



}
