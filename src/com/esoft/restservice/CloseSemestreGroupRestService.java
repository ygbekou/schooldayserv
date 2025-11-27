package com.esoft.restservice;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletContext;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.esoft.model.CloseSemestreGroup;
import com.esoft.model.Course;
import com.esoft.model.Exam;
import com.esoft.model.Term;
import com.esoft.model.grh.EmployeeDocument;
import com.esoft.service.BaseService;

@RestController
@RequestMapping("/service/closeSemestreGroup")
public class CloseSemestreGroupRestService {

    private static final Logger LOGGER = Logger.getLogger(CloseSemestreGroupRestService.class);

    @Autowired
    BaseService baseService;
    @Autowired
    ServletContext context;

    @RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody CloseSemestreGroup save(@RequestBody CloseSemestreGroup closeSemestreGroup) {
        LOGGER.info("Saving CloseSemestreGroup:" + closeSemestreGroup);
        
        /* Get All courses not clotured for this SchoolYear of all terms in the SemestreGroup */
        List<Course> courseListNotClotured = new ArrayList<>();
        List<Term> listTerms =  (List) baseService.loadAllByColumn(Term.class, "semestreGroup.id", closeSemestreGroup.getSemestreGroup().getId());
        System.out.println(listTerms);
        if(listTerms.size() > 0) {
        	for(Term term : listTerms) {
            	List<Course> clnc = this.baseService.getListCoursesNotCloturedByTermAndSchoolYear(term, closeSemestreGroup.getSchoolYear());
            	courseListNotClotured.addAll(clnc);
            }
        }
        System.out.println(courseListNotClotured);
        System.out.println(courseListNotClotured.size());
        
        /* Checking de la table CLOSE_SEMESTRE_GROUP pour voir si on a déjà clôturé ce groupe de semestre de ce cycle aucours de l'année universitaire */
        CloseSemestreGroup csg = baseService.getCloseSemestreGroupBySemestreGroupAndCycleAndSchoolYear(closeSemestreGroup.getSemestreGroup(), closeSemestreGroup.getCycle(), closeSemestreGroup.getSchoolYear());
        
        /* Si on n'a pas encore clôturé pour ce groupe de semestres de ce cycle aucours l'année universitaire et qu'on a clôturé tous les cours des semestres de ce groupe */
        if (csg.getId() == null && courseListNotClotured.size() == 0) { 
        	try {
                baseService.save(closeSemestreGroup);
                LOGGER.info("CloseSemestreGroup saved:" + closeSemestreGroup);
            } catch (Exception e) {
                e.printStackTrace();
            } 
        }
        else if (csg.getId() != null) {
        	closeSemestreGroup.setError("On a déjà délibéré pour ce groupe de semestre en : " + closeSemestreGroup.getCycle().getName() + ", " + closeSemestreGroup.getSchoolYear().getDescription() + " !");
        }
        else if (courseListNotClotured.size() > 0) {
        	closeSemestreGroup.setError("Tous les cours ne sont pas clôturés pour ce groupe de semestres, " + closeSemestreGroup.getCycle().getName() + ", "  + closeSemestreGroup.getSchoolYear().getDescription() + " !");
        }
        return closeSemestreGroup;
    }

    @RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody String delete(@RequestBody CloseSemestreGroup closeSemestreGroup) {
        LOGGER.info("Deleting CloseSemestreGroup:" + closeSemestreGroup);
        String ret = "Success";
        try {
            baseService.delete(closeSemestreGroup);
            LOGGER.info("CloseSemestreGroup deleted");
        } catch (Exception e) {
            e.printStackTrace();
            ret = "Failure";
        } finally {
            return ret;
        }
    }

    @RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
    public @ResponseBody List<CloseSemestreGroup> getAll() {
        LOGGER.info("CloseSemestreGroup list Requested");
        List<CloseSemestreGroup> retList = (List) baseService.loadAll(CloseSemestreGroup.class);
        return retList;
    }

    @RequestMapping(value = "/getCloseSemestreGroupBySemestreGroupAndCycleAndSchoolYear", method = RequestMethod.POST, headers = "Accept=application/json")
    public @ResponseBody CloseSemestreGroup getCloseSemestreGroupBySemestreGroupAndCycleAndSchoolYear(@RequestBody Exam exam) {
        LOGGER.info("Getting CloseSemestreGroupBySemestreGroupAndCycleAndSchoolYear");
        
        System.out.println("GET CLOSE");
        
        CloseSemestreGroup closeSemestreGroup = new CloseSemestreGroup();
        try {
        	closeSemestreGroup = baseService.getCloseSemestreGroupBySemestreGroupAndCycleAndSchoolYear(exam.getTerm().getSemestreGroup(), exam.getCourse().getClasse().getLevel().getCollege().getCycle(), exam.getSchoolYear());
            LOGGER.info("CloseSemestreGroupBySemestreGroupAndCycleAndSchoolYear Getted:" + closeSemestreGroup);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return closeSemestreGroup;
        }
    }
}

