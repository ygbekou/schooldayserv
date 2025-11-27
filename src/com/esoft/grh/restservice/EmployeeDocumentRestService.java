/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.esoft.grh.restservice;

import com.esoft.grh.service.EmployeeService;
import com.esoft.model.grh.EmployeeDocument;
import com.esoft.model.grh.LetterContent;
import com.esoft.service.BaseService;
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

/**
 *
 * @author kpizia
 */
@RestController
@RequestMapping("/service/employeeDocument")
public class EmployeeDocumentRestService {
    private static final Logger LOGGER = Logger.getLogger(EmployeeDocumentRestService.class);

    @Autowired
    BaseService baseService;
    
    @Autowired
    EmployeeService employeeService;
    
    @Autowired
    ServletContext context;

    @RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody EmployeeDocument save(@RequestBody EmployeeDocument employeeDocument) {
        LOGGER.info("Saving EmployeeDocument:" + employeeDocument);
        try {
            baseService.save(employeeDocument);
            LOGGER.info("EmployeeDocument saved:" + employeeDocument);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return employeeDocument;
        }
    }

    @RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody String delete(@RequestBody EmployeeDocument employeeDocument) {
        LOGGER.info("Deleting EmployeeDocument:" + employeeDocument);
        String ret = "Success";
        try {
            baseService.delete(employeeDocument);
            LOGGER.info("EmployeeDocument deleted");
        } catch (Exception e) {
            e.printStackTrace();
            ret = "Failure";
        } finally {
            return ret;
        }
    }

    @RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
    public @ResponseBody List<EmployeeDocument> getAll() {
        LOGGER.info("EmployeeDocument list Requested");
        List<EmployeeDocument> employeeDocuments = (List) baseService.loadAll(EmployeeDocument.class);
        return employeeDocuments;
    }
    
    @RequestMapping(value = "/saveAnotherDocument", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody EmployeeDocument saveAnotherDocument(@RequestBody EmployeeDocument employeeDocument) {
        LOGGER.info("Saving EmployeeDocument:" + employeeDocument);
        try {
        	employeeDocument.setAnotherDocument(1L);
        	System.out.println(employeeDocument.getAnotherDocument());
            baseService.save(employeeDocument);
            LOGGER.info("EmployeeDocument saved:" + employeeDocument);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return employeeDocument;
        }
    }

    @RequestMapping(value = "/deleteAnotherDocument", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody String AnotherDocument(@RequestBody EmployeeDocument employeeDocument) {
        LOGGER.info("Deleting EmployeeDocument:" + employeeDocument);
        String ret = "Success";
        try {
            baseService.delete(employeeDocument);
            LOGGER.info("EmployeeDocument deleted");
        } catch (Exception e) {
            e.printStackTrace();
            ret = "Failure";
        } finally {
            return ret;
        }
    }

    
    @RequestMapping(value = "/getAllAnotherEmployeeDocument/{Id}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<EmployeeDocument> getAllAnotherEmployeeDocument(@PathVariable("Id") Long Id) {
		LOGGER.info("EmployeeDocument  Requested");
		List<EmployeeDocument> employeeDocuments = (List) baseService.getEmployeeAnotherDocumentDocument(Id);
        return employeeDocuments;
	}
   
    
}
