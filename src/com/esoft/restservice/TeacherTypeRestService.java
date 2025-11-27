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

import com.esoft.model.grh.TeacherTypeNew;
import com.esoft.service.BaseService;

@RestController
@RequestMapping("/service/teacherTypeNew")
public class TeacherTypeRestService {

    private static final Logger LOGGER = Logger.getLogger(TeacherTypeRestService.class);

    @Autowired
    BaseService baseService;
    @Autowired
    ServletContext context;

    @RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody
    TeacherTypeNew save(@RequestBody TeacherTypeNew teacherTypeNew) {
        LOGGER.info("Saving TeacherTypeNew:" + teacherTypeNew);
        try {
            baseService.save(teacherTypeNew);
            LOGGER.info("TeacherTypeNew saved:" + teacherTypeNew);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return teacherTypeNew;
        }
    }

    @RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody
    String delete(@RequestBody TeacherTypeNew teacherTypeNew) {
        LOGGER.info("Deleting teacherTypeNew:" + teacherTypeNew);
        String ret = "Success";
        try {
            baseService.delete(teacherTypeNew);
            LOGGER.info("TeacherTypeNew deleted");
        } catch (Exception e) {
            e.printStackTrace();
            ret = "Failure";
        } finally {
            return ret;
        }
    }

    @RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
    public @ResponseBody
    List<TeacherTypeNew> getAll() {
        LOGGER.info("TeacherTypeNew list Requested");
        List<TeacherTypeNew> retList = (List) baseService.loadAll(TeacherTypeNew.class);
        return retList;
    }
    
}

