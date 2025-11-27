/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.esoft.grh.restservice;

import com.esoft.model.grh.PayParameterType;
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
@RequestMapping("/service/payParameterType")
public class PayParameterTypeRestService {
    
    private static final Logger LOGGER = Logger.getLogger(PayParameterTypeRestService.class);

    @Autowired
    BaseService baseService;
    @Autowired
    ServletContext context;

    @RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody
    PayParameterType save(@RequestBody PayParameterType parameterType) {
        LOGGER.info("Saving PayParameterType:" + parameterType);
        try {
            baseService.save(parameterType);
            LOGGER.info("PayParameterType saved:" + parameterType);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return parameterType;
        }
    }

    @RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody
    String delete(@RequestBody PayParameterType parameterType) {
        LOGGER.info("Deleting PayParameterType:" + parameterType);
        String ret = "Success";
        try {
            baseService.delete(parameterType);
            LOGGER.info("PayParameterType deleted");
        } catch (Exception e) {
            e.printStackTrace();
            ret = "Failure";
        } finally {
            return ret;
        }
    }

    @RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
    public @ResponseBody
    List<PayParameterType> getAll() {
        LOGGER.info("BPayParameterType list Requested");
        List<PayParameterType> retList = (List) baseService.loadAll(PayParameterType.class);
        return retList;
    }

    

}
