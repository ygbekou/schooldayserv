/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.esoft.grh.restservice;

import com.esoft.model.grh.Evaluation;
import com.esoft.model.grh.PaySlip;
import com.esoft.model.grh.Surveillance;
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

@RestController
@RequestMapping("/service/surveillance")
public class SurveillanceRestService {

    private static final Logger LOGGER = Logger.getLogger(SurveillanceRestService.class);

    @Autowired
    BaseService baseService;
    
    @Autowired
    ServletContext context;

    @RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody
    Surveillance save(@RequestBody Surveillance surveillance) {
        LOGGER.info("Saving Surveillance:" + surveillance);
        try {
            baseService.save(surveillance);
            LOGGER.info("Surveillance saved:" + surveillance);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return surveillance;
        }
    }

    @RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody
    String delete(@RequestBody Surveillance surveillance) {
        LOGGER.info("Deleting Surveillance:" + surveillance);
        String ret = "Success";
        try {
            baseService.delete(surveillance);
            LOGGER.info("Surveillance deleted");
        } catch (Exception e) {
            e.printStackTrace();
            ret = "Failure";
        } finally {
            return ret;
        }
    }

    @RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
    public @ResponseBody
    List<Surveillance> getAll() {
        LOGGER.info("Surveillance list Requested");
        List<Surveillance> retList = (List) baseService.loadAll(Surveillance.class);
        return retList;
    }
    
    @RequestMapping(value = "/getListByEvaluation", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody List<Surveillance> getListByEvaluation(@RequestBody Evaluation evaluation) {
    	List<Surveillance> surveillances = null;
    	
    	try {
    		surveillances = (List) baseService.loadAllByColumn(Surveillance.class,"evaluation.id", evaluation.getId());
    	} catch (Exception ex) {
    		System.out.println(ex.getMessage());
    	}
    	
    	return surveillances;
    }
 
}
