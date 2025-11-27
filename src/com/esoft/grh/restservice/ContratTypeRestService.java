/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.esoft.grh.restservice;

import com.esoft.model.grh.ContractType;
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
@RequestMapping("/service/contractType")
public class ContratTypeRestService {

    private static final Logger LOGGER = Logger.getLogger(ContratTypeRestService.class);

    @Autowired
    BaseService baseService;
    
    @Autowired
    ServletContext context;

    @RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody
    ContractType save(@RequestBody ContractType contractType) {
        LOGGER.info("Saving ContractType:" + contractType);
        try {
            baseService.save(contractType);
            LOGGER.info("ContractType saved:" + contractType);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return contractType;
        }
    }

    @RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody
    String delete(@RequestBody ContractType contractType) {
        LOGGER.info("Deleting ContractType:" + contractType);
        String ret = "Success";
        try {
            baseService.delete(contractType);
            LOGGER.info("ContractType deleted");
        } catch (Exception e) {
            e.printStackTrace();
            ret = "Failure";
        } finally {
            return ret;
        }
    }

    @RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
    public @ResponseBody
    List<ContractType> getAll() {
        LOGGER.info("ContractType list Requested");
        List<ContractType> retList = (List) baseService.loadAll(ContractType.class);
        return retList;
    }
 
}
