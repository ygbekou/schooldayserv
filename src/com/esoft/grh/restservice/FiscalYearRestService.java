/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.esoft.grh.restservice;

import com.esoft.model.grh.FiscalYear;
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
@RequestMapping("/service/fiscalYear")
public class FiscalYearRestService  {

    private static final Logger LOGGER = Logger.getLogger(FiscalYearRestService.class);

    @Autowired
    BaseService baseService;
    @Autowired
    ServletContext context;

    @RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody
    FiscalYear save(@RequestBody FiscalYear fiscalYear) {
        LOGGER.info("Saving FiscalYear:" + fiscalYear);
        try {
            baseService.save(fiscalYear);
            LOGGER.info("FiscalYear saved:" + fiscalYear);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return fiscalYear;
        }
    }

    @RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody
    String delete(@RequestBody FiscalYear fiscalYear) {
        LOGGER.info("Deleting FiscalYear:" + fiscalYear);
        String ret = "Success";
        try {
            baseService.delete(fiscalYear);
            LOGGER.info("FiscalYear deleted");
        } catch (Exception e) {
            e.printStackTrace();
            ret = "Failure";
        } finally {
            return ret;
        }
    }

    @RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
    public @ResponseBody
    List<FiscalYear> getAll() {
        LOGGER.info("FiscalYear list Requested");
        List<FiscalYear> retList = (List) baseService.loadAll(FiscalYear.class);
        return retList;
    }

    
}
