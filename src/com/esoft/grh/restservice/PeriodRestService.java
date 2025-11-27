/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.esoft.grh.restservice;

import com.esoft.model.grh.Periode;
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
@RequestMapping("/service/period")
public class PeriodRestService {
    
    private static final Logger LOGGER = Logger.getLogger(PeriodRestService.class);

    @Autowired
    BaseService baseService;
    @Autowired
    ServletContext context;

    @RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody
    Periode save(@RequestBody Periode periode) {
        LOGGER.info("Saving Periode:" + periode);
        try {
            baseService.save(periode);
            LOGGER.info("Periode saved:" + periode);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return periode;
        }
    }

    @RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody
    String delete(@RequestBody Periode periode) {
        LOGGER.info("Deleting Periode:" + periode);
        String ret = "Success";
        try {
            baseService.delete(periode);
            LOGGER.info("Periode deleted");
        } catch (Exception e) {
            e.printStackTrace();
            ret = "Failure";
        } finally {
            return ret;
        }
    }

    @RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
    public @ResponseBody
    List<Periode> getAll() {
        LOGGER.info("Periode list Requested");
        List<Periode> retList = (List) baseService.loadAll(Periode.class);
        return retList;
    }

}
