/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.esoft.grh.restservice;

import com.esoft.model.grh.Employee;
import com.esoft.model.grh.EmployeeDocument;
import com.esoft.model.grh.EmployeeDocumentType;
import com.esoft.model.grh.LetterContent;
import com.esoft.model.grh.PayDetail;
import com.esoft.service.BaseService;

import java.util.ArrayList;
import java.util.Date;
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
@RequestMapping("/service/employeeDocumentType")
public class EmployeeDocumentTypeRestService {
    private static final Logger LOGGER = Logger.getLogger(EmployeeDocumentTypeRestService.class);

    @Autowired
    BaseService baseService;
    
    @Autowired
    ServletContext context;

    @RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody EmployeeDocumentType save(@RequestBody EmployeeDocumentType employeeDocumentType) {
        LOGGER.info("Saving EmployeeDocumentType Type:" + employeeDocumentType);
        try {
        	 boolean isPresent = false;
        	 if(employeeDocumentType.getId()==null)
        		 isPresent = false;
        	 else
        		 isPresent = true;
        	
        	employeeDocumentType.setStatus((short) 1);
        	employeeDocumentType.setAnotherDocumentType((short)0);
            baseService.save(employeeDocumentType);
           
            List<Employee> emps = (List) baseService.loadAll(Employee.class);
            if(isPresent == false){
            	for(Employee emp: emps){
            		EmployeeDocument empNewDoc = new EmployeeDocument();
                	empNewDoc.setAnotherDocument(0L);
                	empNewDoc.setEmployee(emp);
                	empNewDoc.setEmployeeDocumentType(employeeDocumentType);
                	empNewDoc.setCreateDate(new Date());
    				baseService.save(empNewDoc);
            	}
            }
            
           
            LOGGER.info("EmployeeDocumentType saved:" + employeeDocumentType);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return employeeDocumentType;
        }
    }
    
    @RequestMapping(value = "/saveAnotherDocument", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody EmployeeDocumentType saveAnotherDocument(@RequestBody EmployeeDocumentType employeeDocumentType) {
        LOGGER.info("Saving EmployeeDocumentType Type:" + employeeDocumentType);
        try {
        	 boolean isPresent = false;
        	 if(employeeDocumentType.getId()==null)
        		 isPresent = false;
        	 else
        		 isPresent = true;
        	
        	employeeDocumentType.setStatus((short) 1);
        	employeeDocumentType.setAnotherDocumentType((short)1);
            baseService.save(employeeDocumentType);
            if(isPresent == false){
            	EmployeeDocument empNewDoc = new EmployeeDocument();
            	empNewDoc.setAnotherDocument(1L);
            	empNewDoc.setEmployee(employeeDocumentType.getEmp());
            	empNewDoc.setEmployeeDocumentType(employeeDocumentType);
            	empNewDoc.setCreateDate(new Date());
				baseService.save(empNewDoc);
            }
            LOGGER.info("EmployeeDocumentType saved:" + employeeDocumentType);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return employeeDocumentType;
        }
    }

    @RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody String delete(@RequestBody EmployeeDocumentType employeeDocumentType) {
        LOGGER.info("Deleting EmployeeDocumentType:" + employeeDocumentType);
        String ret = "Success";
        try {
        	employeeDocumentType.setStatus((short) 0);
        	
            baseService.save(employeeDocumentType);
            LOGGER.info("EmployeeDocumentType saved:" + employeeDocumentType);
        } catch (Exception e) {
            e.printStackTrace();
            ret = "Failure";
        } finally {
            return ret;
        }
    }

    @RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
    public @ResponseBody List<EmployeeDocumentType> getAll() {
        LOGGER.info("EmployeeDocumentType list Requested");
        List<EmployeeDocumentType> employeeDocumentTypes = (List) baseService.findByColumn(EmployeeDocumentType.class, "anotherDocumentType", (short)0);
        return employeeDocumentTypes;
    }
    
    @RequestMapping(value = "/getEmployeeAnotherDocument/{empId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<EmployeeDocumentType> getEmployeeAnotherDocument(@PathVariable("empId") Long empId) {
		LOGGER.info("Documents  Requested");
		List<EmployeeDocumentType> employeeAnotherActiveDocumentTypes = new ArrayList<>();
		List<EmployeeDocumentType> employeeAnotherDocumentTypes = (List)baseService.getEmployeeAnotherDocument(empId);
		if(employeeAnotherDocumentTypes.size()>0){
			for(EmployeeDocumentType dt :employeeAnotherDocumentTypes){
				if(dt.getStatus()==1)
					employeeAnotherActiveDocumentTypes.add(dt);
			}
		}
		return employeeAnotherActiveDocumentTypes;
	}
    
    @RequestMapping(value = "/getAllActive", method = RequestMethod.GET, headers = "Accept=application/json")
    public @ResponseBody List<EmployeeDocumentType> getAllActive() {

        LOGGER.info("Get All Active EmployeeDocumentType");
        List<EmployeeDocumentType> employeeDocumentTypes = null;
        List<EmployeeDocumentType> employeeActifDocumentTypes = new ArrayList<EmployeeDocumentType>();
        
		try {
			
			employeeDocumentTypes = (List) baseService.findByColumn(EmployeeDocumentType.class, "anotherDocumentType", (short)0);
			if(employeeDocumentTypes.size()>0){
				for(EmployeeDocumentType edt:employeeDocumentTypes){
					if(edt.getStatus()==1)
						employeeActifDocumentTypes.add(edt);
				}
			}
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
		
		return employeeActifDocumentTypes;
    }

    
}
