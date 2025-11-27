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

import com.esoft.model.grh.PersonnelType;
import com.esoft.service.BaseService;

@RestController
@RequestMapping("/service/personnelType")
public class PersonnelTypeRestService {

    private static final Logger LOGGER = Logger.getLogger(PersonnelTypeRestService.class);

    @Autowired
    BaseService baseService;
    @Autowired
    ServletContext context;

    @RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody
    PersonnelType save(@RequestBody PersonnelType personnelType) {
        LOGGER.info("Saving PersonnelType:" + personnelType);
        try {
            baseService.save(personnelType);
            LOGGER.info("PersonnelType saved:" + personnelType);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return personnelType;
        }
    }

    @RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody
    String delete(@RequestBody PersonnelType personnelType) {
        LOGGER.info("Deleting personnelType:" + personnelType);
        String ret = "Success";
        try {
            baseService.delete(personnelType);
            LOGGER.info("PersonnelType deleted");
        } catch (Exception e) {
            e.printStackTrace();
            ret = "Failure";
        } finally {
            return ret;
        }
    }

    @RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
    public @ResponseBody
    List<PersonnelType> getAll() {
        LOGGER.info("PersonnelType list Requested");
        List<PersonnelType> retList = (List) baseService.loadAll(PersonnelType.class);
        return retList;
    }
    
}

