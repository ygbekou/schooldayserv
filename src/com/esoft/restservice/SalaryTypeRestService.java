package com.esoft.restservice;

import java.util.List;

import javax.servlet.ServletContext;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.esoft.model.grh.SalaryType;
import com.esoft.service.BaseService;

@RestController
@RequestMapping("/service/salaryType")
public class SalaryTypeRestService {

    private static final Logger LOGGER = Logger.getLogger(SalaryTypeRestService.class);

    @Autowired
    BaseService baseService;
    @Autowired
    ServletContext context;

    @RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody
    SalaryType save(@RequestBody SalaryType salaryType) {
        LOGGER.info("Saving SalaryType:" + salaryType);
        try {
            baseService.save(salaryType);
            LOGGER.info("SalaryType saved:" + salaryType);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return salaryType;
        }
    }

    @RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody
    String delete(@RequestBody SalaryType salaryType) {
        LOGGER.info("Deleting salaryType:" + salaryType);
        String ret = "Success";
        try {
            baseService.delete(salaryType);
            LOGGER.info("SalaryType deleted");
        } catch (Exception e) {
            e.printStackTrace();
            ret = "Failure";
        } finally {
            return ret;
        }
    }

    @RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
    public @ResponseBody
    List<SalaryType> getAll() {
        LOGGER.info("SalaryType list Requested");
        List<SalaryType> retList = (List) baseService.loadAll(SalaryType.class);
        return retList;
    }
    
}

