/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.esoft.grh.restservice;

import com.esoft.model.grh.AvantageValue;
import com.esoft.model.grh.Employee;
import com.esoft.model.grh.PayDetail;
import com.esoft.service.BaseService;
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
@RequestMapping("/service/avantageValue")
public class AvantageValueRestService {
    
    private static final Logger LOGGER = Logger.getLogger(AvantageValueRestService.class);

    @Autowired
    BaseService baseService;
    
    @Autowired
    ServletContext context;

    @RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody AvantageValue save(@RequestBody AvantageValue avantageValue) {
        LOGGER.info("Saving AvantageValue:" + avantageValue);
        try {
        	PayDetail payDetail = (PayDetail) baseService.findByParents(PayDetail.class, "employee", avantageValue.getPayDetail().getEmployee().getId(), null, null);
        	
        	avantageValue.setPayDetail(payDetail);
        	avantageValue.setStatus((short) 1);
        	
            baseService.save(avantageValue);
            LOGGER.info("AvantageValue saved:" + avantageValue);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return avantageValue;
        }
    }

    @RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody String delete(@RequestBody AvantageValue avantageValue) {
        LOGGER.info("Deleting AvantageValue:" + avantageValue);
        String ret = "Success";
        try {
        	/*
            baseService.delete(avantageValue);
            LOGGER.info("AvantageValue deleted");
            */
        	avantageValue.setStatus((short) 0);
        	
            baseService.save(avantageValue);
            LOGGER.info("AvantageValue saved:" + avantageValue);
        } catch (Exception e) {
            e.printStackTrace();
            ret = "Failure";
        } finally {
            return ret;
        }
    }

    @RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
    public @ResponseBody
    List<AvantageValue> getAll() {
        LOGGER.info("AvantageValue list Requested");
        List<AvantageValue> retList = (List) baseService.loadAll(AvantageValue.class);
        return retList;
    }

    @RequestMapping(value = "/getByEmployee", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody List<AvantageValue> getAvantagesValueByEmployee(@RequestBody Employee employee) {

        LOGGER.info("Get AvantageValue for Employee Id:" + employee);
        List<AvantageValue> avantageValues = null;
        
        PayDetail payDetail = (PayDetail) baseService.findByParents(PayDetail.class, "employee", employee.getId(), null, null);
        
		if(payDetail == null) {
			avantageValues = null;
		}
		else {
			try {
				avantageValues = (List) baseService.findActiveByParentsIdsWihtoutStartAtAndEndsAt(AvantageValue.class, "payDetail", payDetail.getId());
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
		}
		
		return avantageValues;
    }
      
}
