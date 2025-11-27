/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.esoft.grh.restservice;

import com.esoft.model.grh.Bank;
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
@RequestMapping("/service/grh/bank")
public class BankRestService {
    
    private static final Logger LOGGER = Logger.getLogger(BankRestService.class);

    @Autowired
    BaseService baseService;
    @Autowired
    ServletContext context;

    @RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody Bank save(@RequestBody Bank bank) {
        LOGGER.info("Saving Bank:" + bank);
        try {
            baseService.save(bank);
            LOGGER.info("Bank saved:" + bank);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return bank;
        }
    }

    @RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody String delete(@RequestBody Bank bank) {
        LOGGER.info("Deleting Bank:" + bank);
        String ret = "Success";
        try {
            baseService.delete(bank);
            LOGGER.info("Bank deleted");
        } catch (Exception e) {
            e.printStackTrace();
            ret = "Failure";
        } finally {
            return ret;
        }
    }

    @RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
    public @ResponseBody List<Bank> getAll() {
        LOGGER.info("Bank list Requested");
        List<Bank> retList = (List) baseService.loadAll(Bank.class);
        return retList;
    }

    

}
