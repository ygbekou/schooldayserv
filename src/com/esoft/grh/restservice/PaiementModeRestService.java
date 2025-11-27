/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.esoft.grh.restservice;

import com.esoft.model.grh.PaiementMode;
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
@RequestMapping("/service/paiementMode")
public class PaiementModeRestService {
    
    private static final Logger LOGGER = Logger.getLogger(PaiementModeRestService.class);

    @Autowired
    BaseService baseService;
    @Autowired
    ServletContext context;

    @RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody PaiementMode save(@RequestBody PaiementMode paiementMode) {
        LOGGER.info("Saving PaiementMode:" + paiementMode);
        try {
            baseService.save(paiementMode);
            LOGGER.info("PaiementMode saved:" + paiementMode);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return paiementMode;
        }
    }

    @RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody String delete(@RequestBody PaiementMode paiementMode) {
        LOGGER.info("Deleting PaiementMode:" + paiementMode);
        String ret = "Success";
        try {
            baseService.delete(paiementMode);
            LOGGER.info("PaiementMode deleted");
        } catch (Exception e) {
            e.printStackTrace();
            ret = "Failure";
        } finally {
            return ret;
        }
    }

    @RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
    public @ResponseBody List<PaiementMode> getAll() {
        LOGGER.info("PaiementMode list Requested");
        List<PaiementMode> retList = (List) baseService.loadAll(PaiementMode.class);
        return retList;
    }

    

}
