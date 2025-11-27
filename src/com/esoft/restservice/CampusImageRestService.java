package com.esoft.restservice;

import java.util.ArrayList;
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

import com.esoft.model.BaseEntity;
import com.esoft.model.CampusImage;
import com.esoft.model.News;
import com.esoft.service.BaseService;

@RestController
@RequestMapping("/service/campusimage")
public class CampusImageRestService {

private static final Logger LOGGER = Logger.getLogger(CampusImageRestService.class);
	
	@Autowired
	BaseService baseService;
	@Autowired
	ServletContext context;

	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody CampusImage save(@RequestBody CampusImage campusImage) {
		LOGGER.info("Saving CampusImage:" + campusImage); 
		try {
			baseService.save(campusImage);
			if(campusImage.getRank()==null){
				campusImage.setRank(campusImage.getId());
				baseService.save(campusImage);
			}
			LOGGER.info("CampusImage saved:" + campusImage);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return campusImage;
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody CampusImage campusImage) {
		LOGGER.info("Deleting CampusImage:" + campusImage);
		String ret = "Success";
		try {
			baseService.delete(campusImage);
			LOGGER.info("CampusImage deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}

	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<CampusImage> getAll() {
		LOGGER.info("CampusImage list Requested");
		List<CampusImage> retList = loadAllCampusImages(CampusImage.class);
		Collections.sort(retList);
		return retList;
	}

	@RequestMapping(value = "/getActiveImages", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody  List<CampusImage> getActiveImages() {
		LOGGER.info("getActiveImages list Requested");
		List<CampusImage> retList =(List) baseService.findByColumn(CampusImage.class, "status", (short)1); 
		Collections.sort(retList);
		return retList;
	}

	private List<CampusImage> loadAllCampusImages(Class<CampusImage> class1) {
		List<BaseEntity> ees = baseService.loadAll(CampusImage.class);
		List<CampusImage> campusImages = null;
		if (ees != null) {
			campusImages = new ArrayList<CampusImage>();
			for (BaseEntity be : ees) {
				CampusImage ee = (CampusImage) be; 
				campusImages.add(ee);
			}

		}
		return campusImages;
	}

}