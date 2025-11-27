package com.esoft.restservice;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import javax.servlet.ServletContext;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.esoft.model.BaseEntity;
import com.esoft.model.Parent;
import com.esoft.service.BaseService;

@RestController
@RequestMapping("/service/parent")
public class ParentRestService {

	private static final Logger LOGGER = Logger.getLogger(ParentRestService.class);

	@Autowired
	BaseService baseService;
	@Autowired
	ServletContext context;

	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Parent save(@RequestBody Parent parent) {
		LOGGER.info("Saving Parent:" + parent);
		try {
			baseService.save(parent);
			LOGGER.info("Parent saved:" + parent);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return parent;
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody Parent parent) {
		LOGGER.info("Deleting Parent:" + parent);
		String ret = "Success";
		try {
			baseService.delete(parent);
			LOGGER.info("Parent deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}

	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Parent> getAll() {
		LOGGER.info("Parent list Requested");
		List<Parent> retList = loadAllParents(Parent.class);
		return retList;
	}

	@RequestMapping(value = "/getByUser/{userId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody Parent getByUser(@PathVariable("userId") Long userId) {
		LOGGER.info("Parent Requested for id: " + userId);
		Parent parent = (Parent) baseService.findByColumn(Parent.class, "user.id", userId.intValue());
		return parent == null ? new Parent() : parent;
	}

	private List<Parent> loadAllParents(Class<Parent> class1) {
		List<BaseEntity> ees = baseService.loadAll(Parent.class);
		List<Parent> parents = null;
		if (ees != null) {
			parents = new ArrayList<Parent>();
			for (BaseEntity be : ees) {
				Parent ee = (Parent) be;
				parents.add(ee);
			}

		}
		return parents;
	}

}