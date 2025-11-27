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

import com.esoft.model.grh.TeacherLevelNew;
import com.esoft.service.BaseService;

@RestController
@RequestMapping("/service/teacherLevelNew")
public class TeacherLevelRestService {

    private static final Logger LOGGER = Logger.getLogger(TeacherLevelRestService.class);

    @Autowired
    BaseService baseService;
    @Autowired
    ServletContext context;

    @RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody
    TeacherLevelNew save(@RequestBody TeacherLevelNew teacherLevelNew) {
        LOGGER.info("Saving TeacherLevelNew:" + teacherLevelNew);
        try {
            baseService.save(teacherLevelNew);
            LOGGER.info("TeacherLevelNew saved:" + teacherLevelNew);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return teacherLevelNew;
        }
    }

    @RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody
    String delete(@RequestBody TeacherLevelNew teacherLevelNew) {
        LOGGER.info("Deleting teacherLevelNew:" + teacherLevelNew);
        String ret = "Success";
        try {
            baseService.delete(teacherLevelNew);
            LOGGER.info("TeacherLevelNew deleted");
        } catch (Exception e) {
            e.printStackTrace();
            ret = "Failure";
        } finally {
            return ret;
        }
    }

    @RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
    public @ResponseBody
    List<TeacherLevelNew> getAll() {
        LOGGER.info("TeacherLevelNew list Requested");
        List<TeacherLevelNew> retList = (List) baseService.loadAll(TeacherLevelNew.class);
        return retList;
    }
    
}

