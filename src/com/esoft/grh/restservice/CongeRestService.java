/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.esoft.grh.restservice;

import com.esoft.model.Parameter;
import com.esoft.model.grh.CongeHistory;
import com.esoft.model.grh.Employee;
import com.esoft.model.grh.EmployeeDocument;
import com.esoft.model.grh.GetConge;
import com.esoft.model.grh.PaySlip;
import com.esoft.model.grh.Periode;
import com.esoft.service.BaseService;
import com.esoft.vo.RunReportVO;

import java.util.ArrayList;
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

import java.text.SimpleDateFormat;
import java.time.LocalDate;

/**
 *
 * @author kpizia
 */
@RestController
@RequestMapping("/service/conge")
public class CongeRestService {
    
    private static final Logger LOGGER = Logger.getLogger(CongeRestService.class);

    @Autowired
    BaseService baseService;
    @Autowired
    ServletContext context;

    @RequestMapping(value = "/saveGetConge", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody
    GetConge saveGetConge(@RequestBody GetConge getConge) {
        LOGGER.info("Saving GetConge:" + getConge);
        try {
        	
            baseService.save(getConge);
            LOGGER.info("GetConge saved:" + getConge);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return getConge;
        }
    }

    @RequestMapping(value = "/deleteGetConge", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody
    String deleteGetConge(@RequestBody GetConge getConge) {
        LOGGER.info("Deleting GetConge:" + getConge);
        String ret = "Success";
        try {
            baseService.delete(getConge);
            LOGGER.info("GetConge deleted");
        } catch (Exception e) {
            e.printStackTrace();
            ret = "Failure";
        } finally {
            return ret;
        }
    }
    // méthode pour retourner la liste des congés d'un employé
    @RequestMapping(value = "/getAllGetConge/{employeeId}", method = RequestMethod.GET, headers = "Accept=application/json")
    public @ResponseBody
    // List<EmployeeDocument> employeeDocuments = (List) baseService.loadAllByColumn(EmployeeDocument.class,"employee.id", employeeId);
    List<GetConge> getAllGetConge(@PathVariable("employeeId") Long employeeId) {
        LOGGER.info("GetConge list Requested");
        List<GetConge> retList = (List) baseService.getEmployeeAllConge(employeeId);
        return retList;
    }
    
    @RequestMapping(value = "/accepte", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody
    GetConge accepte(@RequestBody GetConge getConge) {
        LOGGER.info("Saving GetConge:" + getConge);
        try {
        	getConge.setStatus((short)1);
            baseService.save(getConge);
            LOGGER.info("GetConge saved:" + getConge);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return getConge;
        }
    }
    
    @RequestMapping(value = "/refuse", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody
    GetConge refuse(@RequestBody GetConge getConge) {
        LOGGER.info("Saving GetConge:" + getConge);
        try {
        	getConge.setStatus((short)2);
            baseService.save(getConge);
            LOGGER.info("GetConge saved:" + getConge);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return getConge;
        }
    }
    
    
    
    @RequestMapping(value = "/close", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody
    GetConge close(@RequestBody GetConge getConge) {
        LOGGER.info("Saving GetConge:" + getConge);
        try {
        	getConge.setClose((short)1);
            baseService.save(getConge);
            LOGGER.info("GetConge saved:" + getConge);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return getConge;
        }
    }
    
    @RequestMapping(value = "/getCongeById/{id}", method = RequestMethod.GET, headers = "Accept=application/json")
    public @ResponseBody
    GetConge getCongeById(@PathVariable("id") Long id ) {
    	GetConge gc = null;
        LOGGER.info("getting congé:" + id);
        try {
        	// Employee emp = (Employee)baseService.getById(Employee.class, getConge.getId());
        	gc = (GetConge)baseService.getById(GetConge.class,id);
            LOGGER.info("GetConge " + id);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return gc;
        }
    }
    
    @RequestMapping(value = "/getEmployeeCongeHistory/{empId}", method = RequestMethod.GET, headers = "Accept=application/json")
    public @ResponseBody
    List<CongeHistory> getEmployeeCongeHistory(@PathVariable("empId") Long empId ) {
    	List<CongeHistory> gc = null;
        LOGGER.info("getting History:" + empId);
        try {
        	// Employee emp = (Employee)baseService.getById(Employee.class, getConge.getId());
        	gc = baseService.getEmployeeCongeHistory(empId);
            LOGGER.info("CongeHistory " + empId);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return gc;
        }
    }
    
    @RequestMapping(value = "/printAllEmployeeCongeStatus", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody String printAllEmployeeCongeStatus() {
		LOGGER.info("printAllEmployeeCongeStatus : " );
		try {
			// generate acceptation
			RunReportVO runReport = new RunReportVO();
//			List<Parameter> parameters = new ArrayList<Parameter>();
//			Parameter p = new Parameter();
//			p.setName("matricule");
//			System.out.println(paySlip.getEmployee().getMatricule());
//			p.setValue(paySlip.getEmployee().getMatricule());
//			parameters.add(p);
//
//			SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
//
//			Parameter p2 = new Parameter();
//			p2.setName("dateDebut");
//			System.out.println(paySlip.getPeriode().getStartDate());
//			p2.setValue(simpleDateFormat.format(paySlip.getPeriode().getStartDate()));
//			parameters.add(p2);
//
//			Parameter p3 = new Parameter();
//			p3.setName("dateFin");
//			System.out.println(paySlip.getPeriode().getEndDate());
//			p3.setValue(simpleDateFormat.format(paySlip.getPeriode().getEndDate()));
//			parameters.add(p3);

			runReport.setParameters(null);
			runReport.setReportName("allEmployeeCongeHistory");
			return baseService.createReport(runReport);

		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}


}
