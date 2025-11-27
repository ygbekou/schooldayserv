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
import com.esoft.model.RegistrationRequest;
import com.esoft.model.UserRegistrationRequest;
import com.esoft.service.BaseService;

@RestController
@RequestMapping("/service/registrationRequest")
public class RegistrationRequestRestService {
	
	
	@Autowired
	BaseService baseService;

	
	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody RegistrationRequest save(@RequestBody RegistrationRequest registrationRequest) {
		try {
			baseService.save(registrationRequest);
		
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return registrationRequest;
		}
	}
	
	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<RegistrationRequest> getAll() {
		List<RegistrationRequest> retList = (List) baseService.loadAll(RegistrationRequest.class);
		return retList;
	}
	
	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody RegistrationRequest registrationRequest) {
		String ret = "Success";
		try {
			baseService.delete(registrationRequest);
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}
	
	@RequestMapping(value = "/saveURR", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody UserRegistrationRequest saveUserRegistrationRequest(@RequestBody UserRegistrationRequest userRegistrationRequest) {
		try {
			 if (userRegistrationRequest.getCollege() != null 
		                && userRegistrationRequest.getCollege().getId() == null) {

		            userRegistrationRequest.setCollege(null);
		        }
			 
			 if (userRegistrationRequest.getUser().getCountryOrigin() != null) {
				    double montant = userRegistrationRequest.getUser().getCountryOrigin().getId() == 215 
				                   ? 10000 
				                   : 25000;
				    userRegistrationRequest.setMontant(montant);
				}

			baseService.save(userRegistrationRequest);
		
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return userRegistrationRequest;
		}
	}
	
	@RequestMapping(value = "/getURRByRegistrationRequest", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<UserRegistrationRequest> getUCByRegistrationRequest(@RequestBody RegistrationRequest registrationRequest) {
		List<UserRegistrationRequest> rets = new ArrayList<UserRegistrationRequest>();
		try {
			 rets = (List) baseService.loadAllByColumn(UserRegistrationRequest.class, "registrationRequest.id", registrationRequest.getId());
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return rets;
		}
	}
	
	@RequestMapping(value = "/deleteURR", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String deleteURR(@RequestBody UserRegistrationRequest userRegistrationRequest) {
		String ret = "Success";
		try {
			baseService.delete(userRegistrationRequest);
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}
	
	@RequestMapping(value = "/getByCollege", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<UserRegistrationRequest> getAllUserRegistrationRequestByCollege(@RequestBody College college) {
	    return baseService.findByObjectColumn(UserRegistrationRequest.class, "college", college);
	}
	
	
	@RequestMapping(value = "/searchUserRegistrationRequest", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<UserRegistrationRequest> searchUserRegistrationRequest(@RequestBody UserRegistrationRequest userRegistrationRequest) {
	    return baseService.searchUserRegistrationRequest(userRegistrationRequest);
	}

}
