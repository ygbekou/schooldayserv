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

import com.esoft.model.immo.Place;
import com.esoft.service.BaseService;

@RestController
@RequestMapping("/service/immobilisation/place")
public class PlaceRestService {
	private static final Logger LOGGER = Logger.getLogger(PlaceRestService.class);
	
    @Autowired
    BaseService baseService;
    
    @Autowired
    ServletContext context;
    
    @RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Place save(@RequestBody Place place) {
		LOGGER.info("Saving Place:" + place); 
		try {
			baseService.save(place);
			LOGGER.info("Place saved:" + place);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return place;
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody Place place) {
		LOGGER.info("Deleting Place:" + place);
		String ret = "Success";
		try {
			baseService.delete(place);
			LOGGER.info("Place deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}
	
	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Place> getAll() {
		LOGGER.info("Place list Requested");
		List<Place> retList =(List) baseService.loadAll(Place.class); 
		return retList;
	}
}
