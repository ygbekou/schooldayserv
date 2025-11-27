/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.esoft.grh.restservice;

import com.esoft.model.grh.PayParameter;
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
@RequestMapping("/service/payParameter")
public class PayParameterRestService {
    
    private static final Logger LOGGER = Logger.getLogger(PayDetailRestService.class);

    @Autowired
    BaseService baseService;
    @Autowired
    ServletContext context;

    @RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody
    PayParameter save(@RequestBody PayParameter payParameter) {
        LOGGER.info("Saving PayParameter:" + payParameter);
        try {
            baseService.save(payParameter);
            LOGGER.info("PayParameter saved:" + payParameter);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return payParameter;
        }
    }

    @RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody
    String delete(@RequestBody PayParameter payParameter) {
        LOGGER.info("Deleting PayParameter:" + payParameter);
        String ret = "Success";
        try {
            baseService.delete(payParameter);
            LOGGER.info("PayParameter deleted");
        } catch (Exception e) {
            e.printStackTrace();
            ret = "Failure";
        } finally {
            return ret;
        }
    }

    @RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
    public @ResponseBody
    List<PayParameter> getAll() {
        LOGGER.info("PayParameter list Requested");
        List<PayParameter> retList = (List) baseService.loadAll(PayParameter.class);
        return retList;
    }

}
