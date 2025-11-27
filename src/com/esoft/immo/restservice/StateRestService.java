package com.esoft.immo.restservice;

import java.util.List;

import javax.servlet.ServletContext;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.esoft.model.immo.State;
import com.esoft.service.BaseService;

@RestController
@RequestMapping("/service/immobilisation/state")
public class StateRestService {
	
	private static final Logger LOGGER = Logger.getLogger(StateRestService.class);
	
	@Autowired
    BaseService baseService;
    
    @Autowired
    ServletContext context;
    
    @RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody State save(@RequestBody State state) {
		LOGGER.info("Saving State:" + state); 
		try {
			baseService.save(state);
			LOGGER.info("State saved:" + state);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return state;
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody State state) {
		LOGGER.info("Deleting State:" + state);
		String ret = "Success";
		try {
			baseService.delete(state);
			LOGGER.info("State deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}
	
	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<State> getAll() {
		LOGGER.info("State list Requested");
		List<State> retList =(List) baseService.loadAll(State.class); 
		return retList;
	}
}
