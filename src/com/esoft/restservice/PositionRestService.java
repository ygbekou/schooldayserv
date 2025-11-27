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

import com.esoft.model.Position;
import com.esoft.service.BaseService;

@RestController
@RequestMapping("/service/position")
public class PositionRestService {

private static final Logger LOGGER = Logger.getLogger(PositionRestService.class);
	
	@Autowired
	BaseService baseService;
	@Autowired
	ServletContext context;

	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Position save(@RequestBody Position position) {
		LOGGER.info("Saving Position:" + position); 
		try {
			baseService.save(position);
			LOGGER.info("Position saved:" + position);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return position;
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody Position position) {
		LOGGER.info("Deleting Position:" + position);
		String ret = "Success";
		try {
			baseService.delete(position);
			LOGGER.info("Position deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}

	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Position> getAll() {
		LOGGER.info("Position list Requested");
		List<Position> retList =(List) baseService.loadAll(Position.class);
		Collections.reverse(retList);
		return retList;
	}

	@RequestMapping(value = "/getPosition", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Position getPosition(@RequestBody Long positionId) {

		LOGGER.info("Get getPosition:" + positionId); 
		Position position=null;
		try {
			position = (Position)baseService.getById(Position.class, positionId);
			LOGGER.info("Get getPosition::" + position);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return position;
		}
	}
	
}