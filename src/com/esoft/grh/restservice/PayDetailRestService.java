/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.esoft.grh.restservice;

import com.esoft.model.grh.Contract;
import com.esoft.model.grh.Employee;
import com.esoft.model.grh.PayDetail;
import com.esoft.model.grh.PaySlip;
import com.esoft.service.BaseService;

import java.util.Iterator;
import java.util.List;
import javax.servlet.ServletContext;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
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
@RequestMapping("/service/payDetail")
public class PayDetailRestService {
    
    private static final Logger LOGGER = Logger.getLogger(PayDetailRestService.class);

    @Autowired
    BaseService baseService;
    @Autowired
    ServletContext context;

    @RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody
    PayDetail save(@RequestBody PayDetail payDetail) {
        LOGGER.info("Saving PayDetail:" + payDetail);
        try {
        	//PayDetail active = (PayDetail) baseService.findActiveByParentsIds(PayDetail.class, null, null);
    		
    		
    		//S'il s'agit d'un update, on vérifie si on a déjà utilisé ce payDetail dans PaySlip
    		if(payDetail.getId() != null) {
    			//Récupération de la liste des paySlips pour ce payDetail
    			List<PaySlip> listePaySlipsByPayDetail = (List) baseService.findActiveByParentsIdsWihtoutStartAtAndEndsAt(PaySlip.class, "payDetail", payDetail.getId());
    			//Vérification si la liste est vide, alors faire le update
    			if(listePaySlipsByPayDetail.size() > 0) {
    				//Si la liste n'est pas vide, le signifier au front à partir du code 2 dans le status sans faire le save
    				
    				for(PaySlip p : listePaySlipsByPayDetail) {
    					if(p.getPaySlipHisory().getStatus() == 1) {
    						payDetail.setStatus((short) 2);
    	    				return payDetail; 
    					}
    				}
    				
    			}
    		}
    		//S'il s'agit d'un ajout
    		else {
    			PayDetail activePayDetail = (PayDetail) baseService.findActiveByParentIdWihtoutStartAtAndEndsAt(PayDetail.class, "employee", payDetail.getEmployee().getId());
            	
    			// Vérification si un pay detail actif est affecté à l'employé. Si oui, le désactiver
        		if(activePayDetail != null) { 
        			activePayDetail.setStatus((short) 0);
        			System.out.println(activePayDetail);
                	baseService.save(activePayDetail);
        		}
    		}
    		
        	payDetail.setStatus((short) 1);
            baseService.save(payDetail);
            LOGGER.info("PayDetail saved:" + payDetail);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return payDetail;
        }
    }

    @RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody
    String delete(@RequestBody PayDetail payDetail) {
        LOGGER.info("Deleting payDetail:" + payDetail);
        String ret = "Success";
        try {
            baseService.delete(payDetail);
            LOGGER.info("payDetail deleted");
        } catch (Exception e) {
            e.printStackTrace();
            ret = "Failure";
        } finally {
            return ret;
        }
    }

    @RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
    public @ResponseBody
    List<PayDetail> getAll() {
        LOGGER.info("PayDetail list Requested");
        List<PayDetail> retList = (List) baseService.loadAll(PayDetail.class);
        return retList;
    }
    
    @RequestMapping(value = "/getOne", method = RequestMethod.GET, headers = "Accept=application/json")
    public @ResponseBody
    PayDetail getOne() {
        LOGGER.info("PayDetail list Requested");
        PayDetail entity = (PayDetail) baseService.findActiveByParentsIds(PayDetail.class, null, null);
        return entity;
    }

    @RequestMapping(value = "/getByEmployee", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody PayDetail getByEmployee(@RequestBody Employee employee) {
		LOGGER.info("PayDetail Requested for employeeId: " + employee.getId());
		PayDetail payDetail = (PayDetail) baseService.findActiveByParentsIds(PayDetail.class, "employee", employee.getId());
		if(payDetail == null) {
			payDetail = new PayDetail();
		}
		return payDetail;
	}

    @RequestMapping(value = "/getListByEmployee", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<PayDetail> getListByEmployee(@RequestBody Employee employee) {
		LOGGER.info("PayDetail Requested for employeeId: " + employee.getId());
		List<PayDetail> listePayDetail = (List) baseService.findByParentsIds(PayDetail.class, "employee", employee.getId());
		
		return listePayDetail;
	}

}
