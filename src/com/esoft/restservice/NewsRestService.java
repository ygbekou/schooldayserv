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
import com.esoft.model.News;
import com.esoft.service.BaseService;

@RestController
@RequestMapping("/service/news")

public class NewsRestService {

	private static final Logger LOGGER = Logger.getLogger(NewsRestService.class);
	public static final String DEFAULT_IMAGE = "news_default.jpg";
	
	@Autowired
	BaseService baseService;
	@Autowired
	ServletContext context;
	
	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody News save(@RequestBody News news) {
		LOGGER.info("Saving news:" + news); 
		try {
			baseService.save(news);
			LOGGER.info("College saved:" + news);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return news;
		}
	}
/*
	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody News createNews(@RequestBody News news) {
		
		

		LOGGER.info("Saving News:" + news); 
		try {
			baseService.save(news);
			if(news.getRanking()==null){
				news.setRanking(news.getId());
				baseService.save(news);
			}
			LOGGER.info("News saved:" + news);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return news;
		}
	}*/

	@RequestMapping(value = "/getNews", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody News getNews(@RequestBody Long newsId) {

		LOGGER.info("Get News:" + newsId); 
		News news=null;
		try {
			news = (News)baseService.getById(News.class, newsId);
			LOGGER.info("News saved:" + news);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return news;
		}
	}
	
	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody News news) {
		LOGGER.info("Deleting News:" + news);
		String ret = "Success";
		try {
			baseService.delete(news);
			LOGGER.info("News deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}
	
	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<News> getAll() {
		LOGGER.info("News list Requested");
		List<News> retList =(List) baseService.loadAll(News.class);
		Collections.sort(retList);
		return retList;
	}

	@RequestMapping(value = "/getFirst3", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody  List<News> getFirst3() {
		LOGGER.info("News list Requested");
		//List<News> retList =(List) baseService.findByColumn(News.class, "status", (short)1);
		List<News> retList =(List) baseService.loadAll(News.class);
		 List<News>  ret= new  ArrayList<News> ();
		Collections.sort(retList);
		int ct=0;
		for(News n:retList){
			ct++;			
			ret.add(n);
			if(ct>=3){
				break;
			}
		}
		return ret;
	}

	@RequestMapping(value = "/getLatestNews", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody  List<News> getLatestNews() {
		LOGGER.info("getLatestNews list Requested");
		//List<News> retList =(List) baseService.findByColumn(News.class, "status", (short)1);
		List<News> retList =(List) baseService.loadAll(News.class);
		 List<News>  ret= new  ArrayList<News> ();
		Collections.sort(retList);
		int ct=0;
		for(News n:retList){
			ct++;			
			ret.add(n);
			if(ct>=5){
				break;
			}
		}
		return ret;
	}
	
	@RequestMapping(value = "/get3Plus", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<List<News>> get3Plus() {
		LOGGER.info("News list Requested");
		//List<News> retList =(List) baseService.findByColumn(News.class, "status", (short)1);
		List<News> retList =(List) baseService.loadAll(News.class);
		List<List<News>> ret= new  ArrayList<List<News>> ();
		Collections.sort(retList);
		List<News> grp3=new  ArrayList<News> ();
		int ct=0;
		for(News n:retList){
			ct++;		
			if(ct<=3){
				continue;
			}
			if(ct%3==0){
				ret.add(grp3);
				 grp3=new  ArrayList<News> ();
			} else if (ct==retList.size()){
				ret.add(grp3);
			}
			grp3.add(n);
		}
		return ret;
	}
	
	
	@RequestMapping(value = "/getNews0", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody   News  getNews0() {
		LOGGER.info("News 0 Requested");
		 return (News) baseService.findByColumn(News.class, "ranking", (int)0); 
	}
 
}