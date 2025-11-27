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

import com.esoft.model.SemestreGroup;
import com.esoft.service.BaseService;

@RestController
@RequestMapping("/service/semestreGroup")
public class SemestreGroupRestService {

    private static final Logger LOGGER = Logger.getLogger(SemestreGroupRestService.class);

    @Autowired
    BaseService baseService;
    @Autowired
    ServletContext context;

    @RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody SemestreGroup save(@RequestBody SemestreGroup semestreGroup) {
        LOGGER.info("Saving SemestreGroup:" + semestreGroup);
        try {
            baseService.save(semestreGroup);
            LOGGER.info("SemestreGroup saved:" + semestreGroup);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return semestreGroup;
        }
    }

    @RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody String delete(@RequestBody SemestreGroup semestreGroup) {
        LOGGER.info("Deleting semestreGroup:" + semestreGroup);
        String ret = "Success";
        try {
            baseService.delete(semestreGroup);
            LOGGER.info("SemestreGroup deleted");
        } catch (Exception e) {
            e.printStackTrace();
            ret = "Failure";
        } finally {
            return ret;
        }
    }

    @RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
    public @ResponseBody List<SemestreGroup> getAll() {
        LOGGER.info("SemestreGroup list Requested");
        List<SemestreGroup> retList = (List) baseService.loadAll(SemestreGroup.class);
        return retList;
    }
}

