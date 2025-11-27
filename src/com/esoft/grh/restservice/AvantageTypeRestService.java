/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.esoft.grh.restservice;

import com.esoft.model.grh.AvantageType;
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
@RequestMapping("/service/avantageType")
public class AvantageTypeRestService {
    private static final Logger LOGGER = Logger.getLogger(AvantageTypeRestService.class);

    @Autowired
    BaseService baseService;
    
    @Autowired
    ServletContext context;

    @RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody
    AvantageType save(@RequestBody AvantageType avantageType) {
        LOGGER.info("Saving Avantage Type:" + avantageType);
        try {
            baseService.save(avantageType);
            LOGGER.info("AvantageType saved:" + avantageType);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return avantageType;
        }
    }

    @RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody
    String delete(@RequestBody AvantageType avantageType) {
        LOGGER.info("Deleting AvantageType:" + avantageType);
        String ret = "Success";
        try {
            baseService.delete(avantageType);
            LOGGER.info("AvantageType deleted");
        } catch (Exception e) {
            e.printStackTrace();
            ret = "Failure";
        } finally {
            return ret;
        }
    }

    @RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
    public @ResponseBody
    List<AvantageType> getAll() {
        LOGGER.info("AvantageType list Requested");
        List<AvantageType> avantageTypes = (List) baseService.loadAll(AvantageType.class);
        return avantageTypes;
    }

    
}
