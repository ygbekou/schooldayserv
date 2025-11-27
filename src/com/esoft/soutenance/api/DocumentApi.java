package com.esoft.soutenance.api;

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

import com.esoft.model.soutenance.Document;
import com.esoft.service.BaseService;


@RestController
@RequestMapping("/service/document")
public class DocumentApi {

	private static final Logger LOGGER = Logger.getLogger(DocumentApi.class);
	
	
	@Autowired
	BaseService baseService;
	
	@Autowired
	ServletContext context;

	
	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Document save(@RequestBody Document Document) {
		LOGGER.info("Saving type Document:" + Document); 
		try {
			baseService.save(Document);
			LOGGER.info("Document saved:" + Document);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return Document;
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody Document document) {
		LOGGER.info("Deleting Document:" + document);
		String ret = "Success";
		try {
			baseService.delete(document);
			LOGGER.info("type Document deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}

	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Document> getAll() {
		LOGGER.info("Document list Requested");
		List<Document> retList =(List) baseService.loadAll(Document.class); 
		Collections.reverse(retList);
		return retList;
	}
	
	@RequestMapping(value = "/getDocument", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Document getDocument(@RequestBody Long documentId) {

		LOGGER.info("Get document :" + documentId); 
		Document document=null;
		try {
			document = (Document)baseService.getById(Document.class, documentId);
			LOGGER.info("Get document:" + document);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return document;
		}
		
	}
	
	

}
