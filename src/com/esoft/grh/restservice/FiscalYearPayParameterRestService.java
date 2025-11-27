/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.esoft.grh.restservice;

import com.esoft.model.grh.FiscalYearPayParameter;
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
@RequestMapping("/service/fiscalYearPayParameter")
public class FiscalYearPayParameterRestService {
    
    private static final Logger LOGGER = Logger.getLogger(FiscalYearPayParameterRestService.class);

    @Autowired
    BaseService baseService;
    @Autowired
    ServletContext context;

    @RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody
    FiscalYearPayParameter save(@RequestBody FiscalYearPayParameter fiscalYearPayParameter) {
        LOGGER.info("Saving FiscalYearPayParameter:" + fiscalYearPayParameter);
        try {
            baseService.save(fiscalYearPayParameter);
            LOGGER.info("FiscalYearPayParameter saved:" + fiscalYearPayParameter);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return fiscalYearPayParameter;
        }
    }

    @RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody
    String delete(@RequestBody FiscalYearPayParameter fiscalYearPayParameter) {
        LOGGER.info("Deleting FiscalYearPayParameter:" + fiscalYearPayParameter);
        String ret = "Success";
        try {
            baseService.delete(fiscalYearPayParameter);
            LOGGER.info("FiscalYearPayParameter deleted");
        } catch (Exception e) {
            e.printStackTrace();
            ret = "Failure";
        } finally {
            return ret;
        }
    }

    @RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
    public @ResponseBody
    List<FiscalYearPayParameter> getAll() {
        LOGGER.info("FiscalYearPayParameter list Requested");
        List<FiscalYearPayParameter> retList = (List) baseService.loadAll(FiscalYearPayParameter.class);
        return retList;
    }

    
}
