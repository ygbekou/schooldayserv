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

import com.esoft.model.Level;
import com.esoft.model.soutenance.DemandeSoutenance;
import com.esoft.model.soutenance.TitreJury;
import com.esoft.model.soutenance.TypeDocument;
import com.esoft.service.BaseService;
import com.esoft.soutenance.service.DemandeSoutenanceService;


@RestController
@RequestMapping("/service/type-document")
public class TypeDocumentApi {

	private static final Logger LOGGER = Logger.getLogger(TypeDocumentApi.class);
	
	
	@Autowired
	BaseService baseService;
	
	@Autowired
	ServletContext context;

	
	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody TypeDocument save(@RequestBody TypeDocument typeDocument) {
		LOGGER.info("Saving type Document:" + typeDocument); 
		try {
			baseService.save(typeDocument);
			LOGGER.info("typeDocument saved:" + typeDocument);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return typeDocument;
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody TypeDocument typeDocument) {
		LOGGER.info("Deleting type Document:" + typeDocument);
		String ret = "Success";
		try {
			baseService.delete(typeDocument);
			LOGGER.info("type Document deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}

	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<TypeDocument> getAll() {
		LOGGER.info("Type Document list Requested");
		List<TypeDocument> retList =(List) baseService.loadAll(TypeDocument.class); 
		Collections.reverse(retList);
		return retList;
	}
	
	@RequestMapping(value = "/getTypeDocument", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody TypeDocument getTypeDocument(@RequestBody Long typeDocId) {

		LOGGER.info("Get type document :" + typeDocId); 
		TypeDocument typeDocument=null;
		try {
			typeDocument = (TypeDocument)baseService.getById(TypeDocument.class, typeDocId);
			LOGGER.info("Get Titre Jury:" + typeDocument);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return typeDocument;
		}
	}
	
	

}
