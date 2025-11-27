/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.esoft.grh.restservice;

import com.esoft.model.grh.PaySlipAvantageValue;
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
@RequestMapping("/service/paySlipAvantageValue")
public class PaySlipAvantageValueRestService {
    
   private static final Logger LOGGER = Logger.getLogger(PaySlipAvantageValueRestService.class);

    @Autowired
    BaseService baseService;
    @Autowired
    ServletContext context;

    @RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody
    PaySlipAvantageValue save(@RequestBody PaySlipAvantageValue paySlipAvantageValue) {
        LOGGER.info("Saving PaySlipAvantageValue:" + paySlipAvantageValue);
        try {
            baseService.save(paySlipAvantageValue);
            LOGGER.info("PaySlipAvantageValue saved:" + paySlipAvantageValue);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return paySlipAvantageValue;
        }
    }

    @RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody
    String delete(@RequestBody PaySlipAvantageValue paySlipAvantageValue) {
        LOGGER.info("Deleting PaySlipAvantageValue:" + paySlipAvantageValue);
        String ret = "Success";
        try {
            baseService.delete(paySlipAvantageValue);
            LOGGER.info("PaySlipAvantageValue deleted");
        } catch (Exception e) {
            e.printStackTrace();
            ret = "Failure";
        } finally {
            return ret;
        }
    }

    @RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
    public @ResponseBody
    List<PaySlipAvantageValue> getAll() {
        LOGGER.info("PaySlipAvantageValue list Requested");
        List<PaySlipAvantageValue> retList = (List) baseService.loadAll(PaySlipAvantageValue.class);
        return retList;
    }

    

}
