/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.esoft.grh.restservice;

import com.esoft.model.grh.Employee;
import com.esoft.model.grh.PayDetail;
import com.esoft.model.grh.PaySlip;
import com.esoft.model.grh.PaySlipHisory;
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
@RequestMapping("/service/paySlip")
public class PaySlipRestService {
   
   private static final Logger LOGGER = Logger.getLogger(PaySlipRestService.class);

    @Autowired
    BaseService baseService;
    @Autowired
    ServletContext context;

    @RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody
    PaySlip save(@RequestBody PaySlip paySlip) {
        LOGGER.info("Saving PaySlip:" + paySlip);
        try {
            baseService.save(paySlip);
            LOGGER.info("PaySlip saved:" + paySlip);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return paySlip;
        }
    }

    @RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody
    String delete(@RequestBody PaySlip paySlip) {
        LOGGER.info("Deleting PaySlip:" + paySlip);
        String ret = "Success";
        try {
            baseService.delete(paySlip);
            LOGGER.info("PaySlip deleted");
        } catch (Exception e) {
            e.printStackTrace();
            ret = "Failure";
        } finally {
            return ret;
        }
    }

    @RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
    public @ResponseBody
    List<PaySlip> getAll() {
        LOGGER.info("PaySlip list Requested");
        List<PaySlip> retList = (List) baseService.loadAll(PaySlip.class);
        return retList;
    }
    
    @RequestMapping(value = "/getById/{id}", method = RequestMethod.GET, headers = "Accept=application/json")
    public @ResponseBody
    PaySlip getById(@PathVariable() Long id) {
        LOGGER.info("PaySlip list Requested");
        PaySlip paySlip =(PaySlip) baseService.findByColumn(PaySlip.class,"id", id.intValue());
        return paySlip;
    }
    
    @RequestMapping(value = "/getByHistory/{id}", method = RequestMethod.GET, headers = "Accept=application/json")
    public @ResponseBody
    List<PaySlip> getByHistory(@PathVariable() Long id) {
        LOGGER.info("PaySlip list Requested");
        List<PaySlip> retList = (List) baseService.findByParentsIds(PaySlip.class, "paySlipHisory", id);
        return retList;
    }

    @RequestMapping(value = "/getListPaySlipByPSHistory", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<PaySlip> getListPaySlipByPSHistory(@RequestBody PaySlipHisory paySlipHistory) {
		LOGGER.info("PaySlip list Requested for paySlipHistoryId: " + paySlipHistory.getId());
		
		List<PaySlip> listePaySlip = (List) baseService.findByParentsIds(PaySlip.class, "paySlipHisory", paySlipHistory.getId());
		
		return listePaySlip;
	}

}
