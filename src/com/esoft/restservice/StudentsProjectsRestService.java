package com.esoft.restservice;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletContext;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.esoft.model.College;
import com.esoft.model.Course;
import com.esoft.model.Cycle;
import com.esoft.model.Student;
import com.esoft.model.StudentEnrollment;
import com.esoft.model.StudentProject;
import com.esoft.model.StudentProjectCategory;
import com.esoft.model.StudentProjectCategoryVO;
import com.esoft.model.StudentProjectCollege;
import com.esoft.model.StudentProjectCollegePhase;
import com.esoft.model.StudentProjectCollegeTeam;
import com.esoft.model.StudentProjectPhase;
import com.esoft.model.StudentProjectPhaseVO;
import com.esoft.model.StudentProjectStudentVO;
import com.esoft.model.StudentProjectTopicPhase;
import com.esoft.model.StudentProjectTopicStudentsPhasesVO;
import com.esoft.model.StudentTuition;
import com.esoft.model.Term;
import com.esoft.model.Tuition;
import com.esoft.model.TuitionView;
import com.esoft.model.User;
import com.esoft.service.BaseService;

@RestController
@RequestMapping("/service/studentProject")
public class StudentsProjectsRestService {

private static final Logger LOGGER = Logger.getLogger(StudentsProjectsRestService.class);
	
	@Autowired
	BaseService baseService;
	@Autowired
	ServletContext context;

	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody StudentProject save(@RequestBody StudentProject studentProject) {
		LOGGER.info("Saving student project:" + studentProject); 
		try {
			baseService.save(studentProject);
			LOGGER.info("StudentProject saved:" + studentProject);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return studentProject;
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody StudentProject studentProject) {
		LOGGER.info("Deleting studentProject:" + studentProject);
		String ret = "Success";
		try {
			baseService.delete(studentProject);
			LOGGER.info("StudentProject deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}

	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<StudentProject> getAll() {
		LOGGER.info("StudentProject list Requested");
		List<StudentProject> retList =(List) baseService.loadAll(StudentProject.class); 
		Collections.reverse(retList);
		return retList;
	}
	
	@RequestMapping(value = "/getAllByCategory", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<StudentProject> getAllByCategory(@RequestBody StudentProjectCategory studentProjectCategory) {
		return baseService.findByObjectColumn(StudentProject.class, "studentProjectCategory", studentProjectCategory);
	}
	
	@RequestMapping(value = "/getStudentProject", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody StudentProject getStudentProject(@RequestBody Long studentProjectId) {

		LOGGER.info("Get getStudentProject:" + studentProjectId); 
		StudentProject studentProject = null;
		try {
			studentProject = (StudentProject) baseService.getById(StudentProject.class, studentProjectId);
			LOGGER.info("Get getStudentProject::" + studentProject);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return studentProject;
		}
	}

	@RequestMapping(value = "/getProjectPhases", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<StudentProjectPhaseVO> getProjectPhases(@RequestBody StudentProject studentProject) {
		LOGGER.info("getProjectPhases:" + studentProject);
		try {
			return baseService.getProjectPhases(studentProject.getId());
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
	
	/* Students projects phases */


	@RequestMapping(value = "/phase/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody StudentProjectPhase save(@RequestBody StudentProjectPhase studentProjectPhase) {
		LOGGER.info("Saving student project phase:" + studentProjectPhase); 
		try {
			baseService.save(studentProjectPhase);
			LOGGER.info("StudentProjectPhase saved:" + studentProjectPhase);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return studentProjectPhase;
		}
	}

	@RequestMapping(value = "/phase/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody StudentProjectPhase studentProjectPhase) {
		LOGGER.info("Deleting studentProjectPhase:" + studentProjectPhase);
		String ret = "Success";
		try {
			baseService.delete(studentProjectPhase);
			LOGGER.info("StudentProjectPhase deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}

	@RequestMapping(value = "/phase/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<StudentProjectPhase> getAllPhases() {
		LOGGER.info("StudentProjectPhase list Requested");
		List<StudentProjectPhase> retList =(List) baseService.loadAll(StudentProjectPhase.class); 
		Collections.reverse(retList);
		return retList;
	}
	
	@RequestMapping(value = "/phase/getStudentProjectPhase", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody StudentProjectPhase getStudentProjectPhase(@RequestBody Long studentProjectPhaseId) {

		LOGGER.info("Get getStudentProjectPhase:" + studentProjectPhaseId); 
		StudentProjectPhase studentProjectPhase = null;
		try {
			studentProjectPhase = (StudentProjectPhase) baseService.getById(StudentProjectPhase.class, studentProjectPhaseId);
			LOGGER.info("Get getStudentProjectPhase::" + studentProjectPhase);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return studentProjectPhase;
		}
	}
	
	
	/* Students projects COLLEGE */


	@RequestMapping(value = "/college/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody StudentProjectCollege save(@RequestBody StudentProjectCollege studentProjectCollege) {
		LOGGER.info("Saving student project phase:" + studentProjectCollege); 
		try {
			
			baseService.save(studentProjectCollege);
			LOGGER.info("StudentProjectCollege saved:" + studentProjectCollege);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return studentProjectCollege;
		}
	}

	@RequestMapping(value = "/college/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody StudentProjectCollege studentProjectCollege) {
		LOGGER.info("Deleting studentProjectCollege:" + studentProjectCollege);
		String ret = "Success";
		try {
			baseService.delete(studentProjectCollege);
			LOGGER.info("StudentProjectCollege deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}

	@RequestMapping(value = "/college/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<StudentProjectCollege> getAllColleges() {
		LOGGER.info("StudentProjectCollege list Requested");
		List<StudentProjectCollege> retList =(List) baseService.loadAll(StudentProjectCollege.class); 
		Collections.reverse(retList);
		return retList;
	}
	
	@RequestMapping(value = "/college/getStudentProjectCollege", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody StudentProjectCollege getStudentProjectCollege(@RequestBody Long studentProjectCollegeId) {

		LOGGER.info("Get getStudentProjectCollege:" + studentProjectCollegeId); 
		StudentProjectCollege studentProjectCollege = null;
		try {
			studentProjectCollege = (StudentProjectCollege) baseService.getById(StudentProjectCollege.class, studentProjectCollegeId);
			LOGGER.info("Get getStudentProjectCollege::" + studentProjectCollege);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return studentProjectCollege;
		}
	}

	@RequestMapping(value = "/college/getProjectCollegePhases", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<StudentProjectPhaseVO> getProjectCollegePhases(@RequestBody StudentProjectCollege studentProjectCollege) {
		LOGGER.info("getProjectCollegePhases:" + studentProjectCollege);
		try {
			return baseService.getProjectCollegePhases(studentProjectCollege.getId(), studentProjectCollege.getStudentProject().getId());
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	@RequestMapping(value = "/college/getProjectCollegePhasesById", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<StudentProjectPhaseVO> getProjectCollegePhasesByCollegeId(@RequestBody Long studentProjectCollegeId, @RequestBody Long studentProjectId) {
		LOGGER.info("getProjectCollegePhases:" + studentProjectCollegeId);
		try {
			return baseService.getProjectCollegePhases(studentProjectCollegeId, studentProjectId);
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	@RequestMapping(value = "/college/getProjectCollegePhasesByTopicId", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<StudentProjectPhaseVO> getProjectCollegePhasesByTopicId(@RequestBody Long studentProjectId) {
		LOGGER.info("getProjectCollegePhases:" + studentProjectId);
		try {
			return baseService.getProjectCollegePhases(studentProjectId);
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
	
	/* Students projects categories */


	@RequestMapping(value = "/category/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody StudentProjectCategory save(@RequestBody StudentProjectCategory studentProjectCategory) {
		LOGGER.info("Saving student project category:" + studentProjectCategory); 
		try {
			baseService.save(studentProjectCategory);
			LOGGER.info("StudentProjectCategory saved:" + studentProjectCategory);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return studentProjectCategory;
		}
	}

	@RequestMapping(value = "/category/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody StudentProjectCategory studentProjectCategory) {
		LOGGER.info("Deleting studentProjectCategory:" + studentProjectCategory);
		String ret = "Success";
		try {
			baseService.delete(studentProjectCategory);
			LOGGER.info("StudentProjectCategory deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}

	@RequestMapping(value = "/category/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<StudentProjectCategory> getAllCategories() {
		LOGGER.info("StudentProjectCategory list Requested");
		List<StudentProjectCategory> retList =(List) baseService.loadAll(StudentProjectCategory.class); 
		Collections.reverse(retList);
		return retList;
	}
	
	@RequestMapping(value = "/category/getByCollege", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<StudentProjectCategory> getAllCategoriesByCollege(@RequestBody College college) {
	    LOGGER.info("StudentProjectCategory list Requested");
	    return baseService.findByObjectColumn(StudentProjectCategory.class, "college", college);
	}

	@RequestMapping(value = "/category/getStudentProjectCategory", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody StudentProjectCategory getStudentProjectCategory(@RequestBody Long studentProjectCategoryId) {

		LOGGER.info("Get getStudentCategoryPhase:" + studentProjectCategoryId);
		StudentProjectCategory studentProjectCategory = null;
		try {
			studentProjectCategory = (StudentProjectCategory) baseService.getById(StudentProjectCategory.class, studentProjectCategoryId);
			LOGGER.info("Get getStudentProjectCategory::" + studentProjectCategory);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return studentProjectCategory;
		}
	}

	@RequestMapping(value = "/category/getStudentProjectTopicsByCategory", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<StudentProjectCategoryVO> getStudentProjectTopicsByCategory() {
		LOGGER.info("getStudentProjectTopicsByCategory");
		try {
			return baseService.getStudentProjectTopicsByCategory();
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
	
	/* Students projects topics phases */


	@RequestMapping(value = "/topicPhase/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody StudentProjectPhaseVO save(@RequestBody StudentProjectPhaseVO studentProjectTopicPhaseVO) {

		LOGGER.info("addStudentProjectPhase studentProjectPhase:" + studentProjectTopicPhaseVO);
		try {
			StudentProjectPhase spp = (StudentProjectPhase) baseService.getById(StudentProjectPhase.class, studentProjectTopicPhaseVO.getStudentProjectPhaseId());
			StudentProject sp = (StudentProject) baseService.getById(StudentProject.class, studentProjectTopicPhaseVO.getStudentProjectId());
			StudentProjectTopicPhase sptp = new StudentProjectTopicPhase();
			sptp.setStudentProject(sp);
			sptp.setStudentProjectPhase(spp);
			/*stt.setTuition(t);
			stt.setModifiedBy(tv.getModBy());
			baseService.save(stt);
			tv.setStudentTuitionId(stt.getId());
			tv.setStudentId(st.getId());*/
			baseService.save(sptp);
			studentProjectTopicPhaseVO.setStudentProjectTopicPhaseId(sptp.getId());
			LOGGER.info("addStudentProjectPhase saved:" + sptp);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return studentProjectTopicPhaseVO;
		}
	}

	@RequestMapping(value = "/topicPhase/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody Long studentProjectTopicPhaseId) {
		LOGGER.info("Deleting StudentProjectTopicPhase:" + studentProjectTopicPhaseId);
		String ret = "Success";
		try {
			StudentProjectTopicPhase sptp = (StudentProjectTopicPhase) baseService.getById(StudentProjectTopicPhase.class, studentProjectTopicPhaseId);
			baseService.delete(sptp);
			LOGGER.info("StudentProjectTopicPhase deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}
	
	
	/* Students projects colleges phases */


	@RequestMapping(value = "/collegePhase/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody StudentProjectPhaseVO saveCollegePhase(@RequestBody StudentProjectPhaseVO studentProjectTopicPhaseVO) {

		LOGGER.info("save studentProjectCollegePhase:" + studentProjectTopicPhaseVO);
		try {
			StudentProjectCollege spc = (StudentProjectCollege) baseService.getById(StudentProjectCollege.class, studentProjectTopicPhaseVO.getStudentProjectCollegeId());
			StudentProjectTopicPhase stp = (StudentProjectTopicPhase) baseService.getById(StudentProjectTopicPhase.class, studentProjectTopicPhaseVO.getStudentProjectTopicPhaseId());
			StudentProjectCollegePhase spcp = new StudentProjectCollegePhase();
			spcp.setStudentProjectCollege(spc);
			spcp.setStudentProjectTopicPhase(stp);
			baseService.save(spcp);
			studentProjectTopicPhaseVO.setStudentProjectCollegePhaseId(spcp.getId());
			LOGGER.info("addStudentProjectPhase saved:" + spcp);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return studentProjectTopicPhaseVO;
		}
	}


	@RequestMapping(value = "/collegePhase/deleteByStudentProjectPhaseVO", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody StudentProjectPhaseVO deleteCollegePhaseByStudentProjectPhaseVO(@RequestBody StudentProjectPhaseVO studentProjectTopicPhaseVO) {

		LOGGER.info("delete studentProjectCollegePhase:" + studentProjectTopicPhaseVO);
		try {
			/*
			StudentProjectCollege spc = (StudentProjectCollege) baseService.getById(StudentProjectCollege.class, studentProjectTopicPhaseVO.getStudentProjectCollegeId());
			StudentProjectTopicPhase stp = (StudentProjectTopicPhase) baseService.getById(StudentProjectTopicPhase.class, studentProjectTopicPhaseVO.getStudentProjectTopicPhaseId());
			*/
			
			//StudentProjectCollegePhase spcp = new StudentProjectCollegePhase();
			StudentProjectCollegePhase spcp = (StudentProjectCollegePhase) this.baseService.findByParents(
					StudentProjectCollegePhase.class, "studentProjectCollege", studentProjectTopicPhaseVO.getStudentProjectCollegeId(), 
					"studentProjectTopicPhase", studentProjectTopicPhaseVO.getStudentProjectTopicPhaseId());
			
			/*
			spcp.setStudentProjectCollege(spc);
			spcp.setStudentProjectTopicPhase(stp);
			baseService.save(spcp);
			studentProjectTopicPhaseVO.setStudentProjectCollegePhaseId(spcp.getId());
			*/
			
			if(spcp != null) {
				this.baseService.delete(spcp);
			}
			
			// Réinitialisation des données dans la vue
			studentProjectTopicPhaseVO.setStudentProjectCollegePhaseId(null);
			studentProjectTopicPhaseVO.setStudentProjectCollegePhaseStatus(false);
			
			LOGGER.info("addStudentProjectPhase deleted:" + spcp);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return studentProjectTopicPhaseVO;
		}
	}

	@RequestMapping(value = "/collegePhase/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String deleteCollegePhase(@RequestBody Long studentProjectCollegePhaseId) {
		LOGGER.info("Deleting StudentProjectTopicPhase:" + studentProjectCollegePhaseId);
		String ret = "Success";
		try {
			StudentProjectCollegePhase spcp = (StudentProjectCollegePhase) baseService.getById(StudentProjectCollegePhase.class, studentProjectCollegePhaseId);
			baseService.delete(spcp);
			LOGGER.info("StudentProjectCollegePhase deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}


	/*   */

	@RequestMapping(value = "/projectCategory/getProjectCollegeStudents", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<StudentProjectStudentVO> getProjectCollegeStudents(@RequestBody StudentProjectCategoryVO studentProjectCategoryVO) {
		LOGGER.info("getProjectCollegeStudents:" + studentProjectCategoryVO);
		try {
			return baseService.getProjectCollegeStudents(studentProjectCategoryVO.getProjectId());
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	@RequestMapping(value = "/projectCategory/getProjectCollegeAllStudents", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody StudentProjectTopicStudentsPhasesVO[] getProjectCollegeAllStudents(@RequestBody StudentProjectCategoryVO studentProjectCategoryVO) {
		LOGGER.info("getProjectCollegeStudents:" + studentProjectCategoryVO);
		
		List<StudentProjectCollege> listStudentProjectsColleges = new ArrayList<>();
		
		StudentProjectTopicStudentsPhasesVO[] projectTopicsStudentsPhasesVO;
		
		try {
			
			listStudentProjectsColleges = baseService.getProjectCollegeByTopicId(studentProjectCategoryVO.getProjectId());
			
			projectTopicsStudentsPhasesVO = new StudentProjectTopicStudentsPhasesVO[listStudentProjectsColleges.size()];
			
			for(int i=0; i<listStudentProjectsColleges.size(); i++)
			{
				projectTopicsStudentsPhasesVO[i] = new StudentProjectTopicStudentsPhasesVO();
				projectTopicsStudentsPhasesVO[i].setProjectUsers(baseService.getProjectCollegeStudents(listStudentProjectsColleges.get(i).getId(), studentProjectCategoryVO.getProjectId()));
				projectTopicsStudentsPhasesVO[i].setProjectPhases(baseService.getProjectCollegePhases(listStudentProjectsColleges.get(i).getId(), studentProjectCategoryVO.getProjectId()));
				projectTopicsStudentsPhasesVO[i].setTotalPercentagePhaseOK(baseService.getTotalPercentagePhaseOK(listStudentProjectsColleges.get(i).getId(), studentProjectCategoryVO.getProjectId()));
				
				//projectTopicsStudentsPhasesVO[i].setProjectUsers(baseService.getProjectCollegeStudents((long)1 ,studentProjectCategoryVO.getProjectId()));
				//projectTopicsStudentsPhasesVO[i].setProjectPhases(baseService.getProjectCollegePhases((long)1 ,studentProjectCategoryVO.getProjectId()));
			}
			
			//list.add(baseService.getProjectCollegeStudents(studentProjectCategoryVO.getProjectId()));
			
			//return baseService.getProjectCollegeStudents(studentProjectCategoryVO.getProjectId());
			
			return projectTopicsStudentsPhasesVO;
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	@RequestMapping(value = "/projectCategory/getProjectCollegeAllStudentsByProjectIdAndCodeCycle/{studentProjectId}/{codeCycle}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody StudentProjectTopicStudentsPhasesVO[] getProjectCollegeAllStudentsByProjectIdAndCodeCycle(@PathVariable Long studentProjectId, @PathVariable String codeCycle) {
		LOGGER.info("getProjectCollegeStudents:" + studentProjectId);
		
		List<StudentProjectCollege> listStudentProjectsColleges = new ArrayList<>();
		
		StudentProjectTopicStudentsPhasesVO[] projectTopicsStudentsPhasesVO;
		
		try {
			
			listStudentProjectsColleges = baseService.getProjectCollegeByTopicIdAndCodeCycle(studentProjectId, codeCycle);
			
			projectTopicsStudentsPhasesVO = new StudentProjectTopicStudentsPhasesVO[listStudentProjectsColleges.size()];
			
			for(int i=0; i<listStudentProjectsColleges.size(); i++)
			{
				projectTopicsStudentsPhasesVO[i] = new StudentProjectTopicStudentsPhasesVO();
				projectTopicsStudentsPhasesVO[i].setProjectUsers(baseService.getProjectCollegeStudents(listStudentProjectsColleges.get(i).getId(), studentProjectId));
				projectTopicsStudentsPhasesVO[i].setProjectPhases(baseService.getProjectCollegePhases(listStudentProjectsColleges.get(i).getId(), studentProjectId));
				projectTopicsStudentsPhasesVO[i].setTotalPercentagePhaseOK(baseService.getTotalPercentagePhaseOK(listStudentProjectsColleges.get(i).getId(), studentProjectId));
				
				//projectTopicsStudentsPhasesVO[i].setProjectUsers(baseService.getProjectCollegeStudents((long)1 ,studentProjectCategoryVO.getProjectId()));
				//projectTopicsStudentsPhasesVO[i].setProjectPhases(baseService.getProjectCollegePhases((long)1 ,studentProjectCategoryVO.getProjectId()));
			}
			
			//list.add(baseService.getProjectCollegeStudents(studentProjectCategoryVO.getProjectId()));
			
			//return baseService.getProjectCollegeStudents(studentProjectCategoryVO.getProjectId());
			
			return projectTopicsStudentsPhasesVO;
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	@RequestMapping(value = "/projectCategory/getProjectCollegeAllStudentsAndPhasesByCollege", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody StudentProjectTopicStudentsPhasesVO[] getProjectCollegeAllStudentsAndPhasesByCollege(@RequestBody StudentProjectCollege studentProjectCollege) {
		LOGGER.info("getProjectCollegeStudents:" + studentProjectCollege);
		
		List<StudentProjectCollege> listStudentProjectsColleges = new ArrayList<>();
		
		StudentProjectTopicStudentsPhasesVO[] projectTopicsStudentsPhasesVO;
		
		try {
			
			listStudentProjectsColleges = baseService.getProjectCollegeByTopicId(studentProjectCollege.getStudentProject().getId());
			
			projectTopicsStudentsPhasesVO = new StudentProjectTopicStudentsPhasesVO[listStudentProjectsColleges.size()];
			
			for(int i=0; i<listStudentProjectsColleges.size(); i++)
			{
				projectTopicsStudentsPhasesVO[i] = new StudentProjectTopicStudentsPhasesVO();
				projectTopicsStudentsPhasesVO[i].setProjectUsers(baseService.getProjectCollegeStudents(listStudentProjectsColleges.get(i).getId(), studentProjectCollege.getStudentProject().getId()));
				projectTopicsStudentsPhasesVO[i].setProjectPhases(baseService.getProjectCollegePhases(listStudentProjectsColleges.get(i).getId(), studentProjectCollege.getStudentProject().getId()));
				projectTopicsStudentsPhasesVO[i].setTotalPercentagePhaseOK(baseService.getTotalPercentagePhaseOK(listStudentProjectsColleges.get(i).getId(), studentProjectCollege.getStudentProject().getId()));
				
				//projectTopicsStudentsPhasesVO[i].setProjectUsers(baseService.getProjectCollegeStudents((long)1 ,studentProjectCategoryVO.getProjectId()));
				//projectTopicsStudentsPhasesVO[i].setProjectPhases(baseService.getProjectCollegePhases((long)1 ,studentProjectCategoryVO.getProjectId()));
			}
			
			//list.add(baseService.getProjectCollegeStudents(studentProjectCategoryVO.getProjectId()));
			
			//return baseService.getProjectCollegeStudents(studentProjectCategoryVO.getProjectId());
			
			return projectTopicsStudentsPhasesVO;
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
	/* MANAGE STUDENTS ON PROJECT */
	
	@RequestMapping(value = "/student/addStudentToProject", method = RequestMethod.POST, headers = "Accept=application/json")
	public StudentProjectCollegeTeam addStudentToProject(@RequestBody StudentProjectCollegeTeam studentProjectCollegeTeam) {
		LOGGER.info("Saving StudentProjectCollegeTeam:" + studentProjectCollegeTeam); 
		try {
			
			Student student = (Student) baseService.findByColumn(Student.class, "user.id", studentProjectCollegeTeam.getStudent().getUser().getId().intValue());
			
			/*
			StudentProjectCollegeTeam spct = (StudentProjectCollegeTeam) baseService.findActiveByParentIdWihtoutStartAtAndEndsAt(StudentProjectCollegeTeam.class, "student", student.getId());
			
			//Si l'étudiant ne travaille pas activement sur un projet
			if(spct == null) {
			*/
				studentProjectCollegeTeam.setStudent(student);
				this.baseService.save(studentProjectCollegeTeam);
				LOGGER.info("StudentProjectCollegeTeam saved:" + studentProjectCollegeTeam);
			//}
						
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		return studentProjectCollegeTeam;
	}
	
	@RequestMapping(value = "/student/removeStudentOnProject", method = RequestMethod.POST, headers = "Accept=application/json")
	public StudentProjectCollegeTeam removeStudentOnProject(@RequestBody User user) {
		StudentProjectCollegeTeam studentProjectCollegeTeam = null;
		
		try {
			Student student = (Student) baseService.findByColumn(Student.class, "user.id", user.getId().intValue());
						
			studentProjectCollegeTeam = (StudentProjectCollegeTeam) baseService.findActiveByParentIdWihtoutStartAtAndEndsAt(StudentProjectCollegeTeam.class, "student", student.getId());
			
			//Si l'étudiant travaille activement sur un projet
			if(studentProjectCollegeTeam.getId() > 0) {
				studentProjectCollegeTeam.setStatus((short) 0);
				this.baseService.save(studentProjectCollegeTeam);
			}
						
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		return studentProjectCollegeTeam;
	}
	
	@RequestMapping(value = "/student/removeStudentOnProjectByIds/{studentProjectCollegeId}/{userId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public StudentProjectCollegeTeam removeStudentOnProjectByIds(@PathVariable Integer studentProjectCollegeId, @PathVariable Integer userId) {
		StudentProjectCollegeTeam studentProjectCollegeTeam = null;
		
		try {
			Student student = (Student) baseService.findByColumn(Student.class, "user.id", userId);
			
			StudentProjectCollege studentProjectCollege = (StudentProjectCollege) baseService.findByColumn(StudentProjectCollege.class, "id", studentProjectCollegeId);
						
			studentProjectCollegeTeam = (StudentProjectCollegeTeam) baseService.findByActiveParents(StudentProjectCollegeTeam.class, "studentProjectCollege", studentProjectCollege.getId(), "student", student.getId());
			
			//Si l'étudiant travaille activement ce un projet
			if(studentProjectCollegeTeam.getId() > 0) {
				studentProjectCollegeTeam.setStatus((short) 0);
				this.baseService.save(studentProjectCollegeTeam);
			}
						
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		return studentProjectCollegeTeam;
	}
	
	@RequestMapping(value = "/student/getStudentsByProject", method = RequestMethod.POST, headers = "Accept=application/json")
	public List<User> getStudents(@RequestBody StudentProjectCollege studentProjectCollege) {
		
		List<User> users = new ArrayList<>();
		
		try {
			
			List<StudentProjectCollegeTeam> studentProjectCollegeTeams = (List) baseService.findActiveByParentsIdsWihtoutStartAtAndEndsAt(StudentProjectCollegeTeam.class, "studentProjectCollege", studentProjectCollege.getId());
			
			for(StudentProjectCollegeTeam studentProjectCollegeTeam : studentProjectCollegeTeams) {
				User user = (User) baseService.getById(User.class, studentProjectCollegeTeam.getStudent().getUser().getId());
				users.add(user);
			}
	
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		return users;
	}

	@RequestMapping(value = "/search", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<StudentProjectCollege> search(@RequestBody String searchText) {
		LOGGER.info("StudentProjectCollege list Requested : " + searchText);
		return baseService.searchStudentProjects(searchText);
	}
	
	@RequestMapping(value = "/getAllCollegeWithProjects", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<College> getAllCollegeWithProjects() {
		
		List<College> retList = (List) baseService.getAllProjectColleges();
		
		for(College cl : retList) {
			List<StudentProjectCategory> themes = (List) baseService.getStudentProjectThemesByCollegeId(cl);
			
			cl.setThemes(themes);
			
			for(StudentProjectCategory th : themes) {
				List<StudentProjectCategoryVO> projets = (List) baseService.getStudentProjectTopicsByThemeId(th);
				
				//System.out.println("\n\n"+cl.getName());
				//System.out.println(th.getName()+" : "+projets.size());
				
				th.setProjets(projets);
				
				
			}
		}
		
		return retList;
	}
	
	@RequestMapping(value = "/getAllCollegeWithNewProjects", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<College> getAllCollegeWithNewProjects() {
		
		List<College> retList = (List) baseService.getAllNewProjectColleges();
		
		for(College cl : retList) {
			List<StudentProjectCategory> themes = (List) baseService.getStudentNewProjectThemesByCollegeId(cl);
			
			cl.setThemes(themes);
			
			for(StudentProjectCategory th : themes) {
				List<StudentProjectCategoryVO> projets = (List) baseService.getStudentProjectByThemeId(th);
				
				th.setProjets(projets);
			}
		}
		
		return retList;
	}
	
	@RequestMapping(value = "/getAllInterFiliereThemeWithProjects", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<StudentProjectCategory> getAllInterFiliereThemeWithProjects() {
			
		List<StudentProjectCategory> themes = (List) baseService.getStudentInterFiliereProjectThemes();
		
		for(StudentProjectCategory th : themes) {
			List<StudentProjectCategoryVO> projets = (List) baseService.getStudentProjectByThemeId(th);
			
			th.setProjets(projets);
		}
		
		return themes;
	}
	
	@RequestMapping(value = "/getMarketingDigitalProject", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<StudentProjectCategory> getMarketingDigitalProject() {
			
		List<StudentProjectCategory> themes = (List) baseService.getMarketingDigitalProjectThemes();
		
		for(StudentProjectCategory th : themes) {
			List<StudentProjectCategoryVO> projets = (List) baseService.getStudentProjectByThemeId(th);
			
			th.setProjets(projets);
		}
		
		return themes;
	}
	
	@RequestMapping(value = "/getSupporITProject", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<StudentProjectCategory> getSupporITProject() {
			
		List<StudentProjectCategory> themes = (List) baseService.getSupporITProjectThemes();
		
		for(StudentProjectCategory th : themes) {
			List<StudentProjectCategoryVO> projets = (List) baseService.getStudentProjectByThemeId(th);
			
			th.setProjets(projets);
		}
		
		return themes;
	}
	
}