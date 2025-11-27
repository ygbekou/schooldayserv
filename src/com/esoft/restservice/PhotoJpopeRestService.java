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
import com.esoft.model.PhotoJpope;
import com.esoft.model.SchoolYear;
import com.esoft.model.grh.PaySlip;
import com.esoft.model.News;
import com.esoft.service.BaseService;

@RestController
@RequestMapping("/service/photoJpope")
public class PhotoJpopeRestService {

private static final Logger LOGGER = Logger.getLogger(PhotoJpopeRestService.class);
	
	@Autowired
	BaseService baseService;
	@Autowired
	ServletContext context;

	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody PhotoJpope save(@RequestBody PhotoJpope photoJpope) {
		LOGGER.info("Saving PhotoJpope:" + photoJpope); 
		try {
			baseService.save(photoJpope);
			if(photoJpope.getRank()==null){
				photoJpope.setRank(photoJpope.getId());
				baseService.save(photoJpope);
			}
			LOGGER.info("PhotoJpope saved:" + photoJpope);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return photoJpope;
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody PhotoJpope photoJpope) {
		LOGGER.info("Deleting PhotoJpope:" + photoJpope);
		String ret = "Success";
		try {
			baseService.delete(photoJpope);
			LOGGER.info("PhotoJpope deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}

	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<PhotoJpope> getAll() {
		LOGGER.info("PhotoJpope list Requested");
		List<PhotoJpope> retList = loadAllPhotoJpopes(PhotoJpope.class);
		Collections.sort(retList);
		return retList;
	}

	@RequestMapping(value = "/getActiveImages", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody  List<PhotoJpope> getActiveImages() {
		LOGGER.info("getActiveImages list Requested");
		List<PhotoJpope> retList =(List) baseService.findByColumn(PhotoJpope.class, "status", (short)1); 
		Collections.sort(retList);
		return retList;
	}

	@RequestMapping(value = "/getBySchoolYear/{codeSchoolYear}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody  List<PhotoJpope> getBySchoolYear(@PathVariable String codeSchoolYear) {
		LOGGER.info("getActiveImages list Requested");
		
		SchoolYear schoolYear = (SchoolYear) baseService.findByColumn(SchoolYear.class,"code", codeSchoolYear);
		
		//List<PhotoJpope> retList =(List) baseService.findByColumn(PhotoJpope.class, "status", (short)1); 
		List<PhotoJpope> photosJpope = (List) baseService.findByParentsIds(PhotoJpope.class, "schoolYear", schoolYear.getId());
		Collections.sort(photosJpope);
		return photosJpope;
	}

	@RequestMapping(value = "/getBySchoolYear", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody  List<PhotoJpope> getBySchoolYear(@RequestBody SchoolYear schoolYear) {
		LOGGER.info("getActiveImages list Requested");
		//List<PhotoJpope> retList =(List) baseService.findByColumn(PhotoJpope.class, "status", (short)1); 
		List<PhotoJpope> photosJpope = (List) baseService.findByParentsIds(PhotoJpope.class, "schoolYear", schoolYear.getId());
		Collections.sort(photosJpope);
		return photosJpope;
	}

	private List<PhotoJpope> loadAllPhotoJpopes(Class<PhotoJpope> class1) {
		List<BaseEntity> ees = baseService.loadAll(PhotoJpope.class);
		List<PhotoJpope> photoJpopes = null;
		if (ees != null) {
			photoJpopes = new ArrayList<PhotoJpope>();
			for (BaseEntity be : ees) {
				PhotoJpope ee = (PhotoJpope) be; 
				photoJpopes.add(ee);
			}

		}
		return photoJpopes;
	}

}