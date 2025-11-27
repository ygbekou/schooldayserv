package com.esoft.restservice;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

import javax.servlet.ServletContext;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.esoft.model.BaseEntity;
import com.esoft.model.Event;
import com.esoft.model.News;
import com.esoft.service.BaseService;

@RestController
@RequestMapping("/service/event")

public class EventRestService {

	private static final Logger LOGGER = Logger.getLogger(EventRestService.class);
	
	@Autowired
	BaseService baseService;
	@Autowired
	ServletContext context;

	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Event save(@RequestBody Event event) {
		LOGGER.info("Saving Event:" + event); 
		try {
			baseService.save(event);
			LOGGER.info("Event saved:" + event);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return event;
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody Event event) {
		LOGGER.info("Deleting Event:" + event);
		String ret = "Success";
		try {
			baseService.delete(event);
			LOGGER.info("Event deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}

	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Event> getAll() {
		LOGGER.info("Event list Requested");
		List<Event> retList = (List)baseService.loadAll(Event.class);
		Collections.sort(retList);
		return retList;
	}

	@RequestMapping(value = "/getActiveEvents", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Event> getActiveEvents() {
		LOGGER.info("Active Event list Requested"); 
		List<Event> retList =(List) baseService.findByColumn(Event.class, "status", (short)1);
		Collections.sort(retList);
		return retList;
	}
	
	@RequestMapping(value = "/getFutureEvents", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<Event> getFutureEvents() {
		LOGGER.info("Future Events list requested");
		List<Event> retList = (List)baseService.loadAll(Event.class);
		Collections.sort(retList);
		return retList;
	}

	@RequestMapping(value = "/getLatestEvents", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Event> getLatestEvents() {
		LOGGER.info("Top 4 Events list requested"); 
		List<Event> events =(List) baseService.findByColumn(Event.class, "status", (short)1);
		List<Event> retList = new ArrayList<Event>();
		Collections.sort(events);
		int count = 0;
		for (Event e : events) {
			retList.add(e);
			count++;
			if (count >= 5) {
				break;
			}
		}
		Collections.sort(retList);
		return retList;
	}


}