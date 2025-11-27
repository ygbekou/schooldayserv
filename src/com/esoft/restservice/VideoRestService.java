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
import com.esoft.model.Video;
import com.esoft.service.BaseService;

@RestController
@RequestMapping("/service/video")
public class VideoRestService {

private static final Logger LOGGER = Logger.getLogger(VideoRestService.class);
	
	@Autowired
	BaseService baseService;
	@Autowired
	ServletContext context;

	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Video save(@RequestBody Video video) {
		LOGGER.info("Saving Video:" + video); 
		try {
			baseService.save(video);
			if(video.getRank()==null){
				video.setRank(video.getId());
				baseService.save(video);
			}
			LOGGER.info("Video saved:" + video);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return video;
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody Video video) {
		LOGGER.info("Deleting Video:" + video);
		String ret = "Success";
		try {
			baseService.delete(video);
			LOGGER.info("Video deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}

	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Video> getAll() {
		LOGGER.info("Video list Requested");
		List<Video> retList =(List) baseService.loadAll(Video.class);
		Collections.sort(retList);
		return retList;
	}

	@RequestMapping(value = "/getActiveVideos", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Video> getActiveVideos() {
		LOGGER.info("Video list Requested");
		List<Video> retList =(List) baseService.findByColumn(Video.class, "status", (short)1);
		Collections.sort(retList);
		retList.remove(0);
		return retList;
	}
	
	@RequestMapping(value = "/getFirstVideo", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody  Video  getFirstVideo() {
		LOGGER.info("Video list Requested");
		List<Video> retList =(List) baseService.findByColumn(Video.class, "status", (short)1);
		Collections.sort(retList);
		return retList.get(0);
	}
}