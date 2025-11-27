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

import com.esoft.model.stocks.Author;
import com.esoft.service.BaseService;

@RestController
@RequestMapping("/service/author")
public class AuthorRestService {

private static final Logger LOGGER = Logger.getLogger(AuthorRestService.class);
	
	@Autowired
	BaseService baseService;
	@Autowired
	ServletContext context;

	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Author save(@RequestBody Author author) {
		LOGGER.info("Saving author:" + author); 
		try {
			baseService.save(author);
			LOGGER.info("Author saved:" + author);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return author;
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody Author author) {
		LOGGER.info("Deleting author:" + author);
		String ret = "Success";
		try {
			baseService.delete(author);
			LOGGER.info("Author deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}

	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Author> getAll() {
		LOGGER.info("Author list Requested");
		List<Author> retList =(List) baseService.loadAll(Author.class); 
		Collections.reverse(retList);
		return retList;
	}
	
	@RequestMapping(value = "/getAuthor", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Author getAuthor(@RequestBody Long authorId) {

		LOGGER.info("Get getAuthor:" + authorId); 
		Author author = null;
		try {
			author = (Author) baseService.getById(Author.class, authorId);
			LOGGER.info("Get getAuthor::" + author);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return author;
		}
	}
}