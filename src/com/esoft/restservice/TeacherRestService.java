package com.esoft.restservice;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

import javax.servlet.ServletContext;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.esoft.grh.service.impl.TeacherServiceImpl;
import com.esoft.model.BaseEntity;
import com.esoft.model.Cico;
import com.esoft.model.Parameter;
import com.esoft.model.Teacher;
import com.esoft.model.User;
import com.esoft.model.grh.Employee;
import com.esoft.model.grh.EmployeeType;
import com.esoft.model.grh.TeacherType;
import com.esoft.service.BaseService;
import com.esoft.service.UserService;
import com.esoft.vo.AnyVO;
import com.esoft.vo.RunReportVO;
import com.esoft.vo.TeamMemberVO;

@RestController
@RequestMapping("/service/teacher")
public class TeacherRestService {

private static final Logger LOGGER = Logger.getLogger(TeacherRestService.class);
	
	@Autowired
	BaseService baseService;
	
	@Autowired
    @Qualifier(value = "teacherService")
    private TeacherServiceImpl service;
	
	@Autowired
	ServletContext context;

	@Autowired
	UserService userService;
	
	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Teacher save(@RequestBody Teacher teacher) {
		LOGGER.info("Saving Teacher:" + teacher); 
		try {
			if (teacher.getMatricule() == null){
				try {
					//activate the user.
					User user = teacher.getUser();
					user.setStatus(teacher.getStatus());
					
					teacher=updateTeacher(teacher);
					teacher.setMatricule(baseService.generateMatricule(Teacher.class, teacher.getUser().getFirstName(),
							teacher.getUser().getLastName(), teacher.getUser().getBirthDate(),teacher.getUser().getRole()));
		
					baseService.save(user);
					LOGGER.info("User saved:" + user);
					
					teacher.setUser(user);
					baseService.save(teacher);
					LOGGER.info("Teacher saved:" + teacher);
					System.out.println("Teacher saved:" + teacher);
					if(teacher.getTeacherType().equals(TeacherType.INTERNE)) {
						Employee employee = new Employee();
						employee=copyEmployee(teacher, employee);
						employee.setEmployeeType(EmployeeType.INTERNE);
						employee.setUser(user);
						/*employee.setMatricule(baseService.generateMatricule(Teacher.class, teacher.getUser().getFirstName(),
								teacher.getUser().getLastName(), teacher.getUser().getBirthDate(),teacher.getUser().getRole()));*/
						employee.setMatricule(teacher.getMatricule());
						baseService.save(employee);
						LOGGER.info("Employee saved:" + employee);
						System.out.println("Employee saved:" + employee);
					}
					
					
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			else{
				User user = teacher.getUser();
				user.setStatus(teacher.getStatus());
				
				teacher=updateTeacher(teacher);
	
				baseService.save(user);
				LOGGER.info("User saved:" + user);
				
				teacher.setUser(user);
				baseService.save(teacher);
				LOGGER.info("Teacher saved:" + teacher);
				System.out.println("Teacher saved:" + teacher);
				System.out.println("Teacher saved:");
				
				if(teacher.getTeacherType().equals(TeacherType.INTERNE)) {
					
					Employee employee;
					try {
						employee = (Employee) baseService.findByColumn(Employee.class, "matricule", teacher.getMatricule());
						if(employee == null) employee = new Employee();
					}catch(Exception exc) {
						employee = new Employee();
					}
					
					employee=copyEmployee(teacher, employee, user);
					employee.setEmployeeType(EmployeeType.INTERNE);
					employee.setUser(user);
					baseService.save(employee);
					LOGGER.info("Employee saved:" + employee);
					System.out.println("Employee saved:" + employee);
					
				}else if(teacher.getTeacherType().equals(TeacherType.EXTERNE)) {
					
					//Si le teacher change de status en EXTERNE, on essaie de desactiver le status de l'employee existant avec son Type
					// Pour eviter de le considerer à la suite comme un employee
					Employee employee;
					try {
						Employee employeeExiatant = (Employee) baseService.findByColumn(Employee.class, "matricule", teacher.getMatricule());
						if(employeeExiatant != null) {
							employeeExiatant.setStatus((short) 0);
							employeeExiatant.setEmployeeType(EmployeeType.EXTERNE);
							baseService.save(employeeExiatant);
						}
					}catch(Exception exc) {
						
					}
					
				}
				
			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return teacher;
		}
	}
	
	private Employee copyEmployee(Teacher teacher, Employee employee) {
		User user=teacher.getUser();
		//Employee employee=new Employee();
		System.out.println(user);
		employee.setFirstName(user.getFirstName());
		employee.setLastName(user.getLastName());
		employee.setMiddleName(user.getMiddleName());
		employee.setStatus(teacher.getStatus());
		employee.setDepartment(teacher.getDepartment()!=null?teacher.getDepartment():null);
		employee.setPosition(teacher.getPosition()!=null?teacher.getPosition():null);
		employee.setLevel(teacher.getLevel()!=null?teacher.getLevel():null);
		return employee;
   }
	private Employee copyEmployee(Teacher teacher, Employee employee, User user) {
		System.out.println(user);
		System.out.println(employee);
		employee.setMatricule(teacher.getMatricule());
		employee.setFirstName(teacher.getFirstName());
		employee.setLastName(teacher.getLastName());
		employee.setMiddleName(teacher.getMiddleName());
		employee.setStatus(teacher.getStatus());
		employee.setDepartment(teacher.getDepartment()!=null?teacher.getDepartment():null);
		employee.setPosition(teacher.getPosition()!=null?teacher.getPosition():null);
		employee.setLevel(teacher.getLevel()!=null?teacher.getLevel():null);
		return employee;
   }
	
	private Teacher updateTeacher(Teacher teacher) {
		User user=teacher.getUser();
		teacher.setFirstName(user.getFirstName());
		teacher.setLastName(user.getLastName());
		teacher.setMiddleName(user.getMiddleName());
		return teacher;
   }

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody Teacher teacher) {
		LOGGER.info("Deleting Teacher:" + teacher);
		String ret = "Success";
		try {
			baseService.delete(teacher);
			LOGGER.info("Teacher deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}

	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Teacher> getAll() {
		LOGGER.info("Teacher list Requested");
		List<Teacher> retList = loadAllTeachers(baseService.loadAll(Teacher.class));
		return retList;
	}
	
	@RequestMapping(value = "/getAllActives", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Teacher> getAllActives() {
		LOGGER.info("Teacher actives list Requested");
		List<Teacher> retList = loadAllTeachersActives(baseService.loadAll(Teacher.class));
		return retList;
	}
	
	@RequestMapping(value = "/getTeamMembers", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<TeamMemberVO> getTeamMembers() {
		LOGGER.info("Team Members list Requested");
		List<TeamMemberVO> retList = baseService.getTeamMembers();
		
		return retList;
	}

	@RequestMapping(value = "/getTeamMembers/{dept}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<TeamMemberVO> getTeamMembers(@PathVariable("dept") Long dept) {
		LOGGER.info("Team Members list Requested");
		List<TeamMemberVO> retList = baseService.getTeamMembers(dept);		
		return retList;
	}
	
	@RequestMapping(value = "/getByUser/{userId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody Teacher getByUser(@PathVariable("userId") Long userId) {
		LOGGER.info("Teacher Requested for id: " + userId);
		Teacher teacher = (Teacher) baseService.findByParents(Teacher.class, "user", userId, null, null);
		if (teacher == null) {
			teacher = new Teacher();
			teacher.setUser(new User());
		}
		return teacher;
	}

	@RequestMapping(value = "/getByUser", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Teacher getByUser(@RequestBody User user) {
		LOGGER.info("Teacher Requested for id: " + user.getId());
		System.out.println("Teacher Requested for id: " + user.getId());
		Teacher teacher = (Teacher) baseService.findByParents(Teacher.class, "user", user.getId(), null, null);
		if (teacher == null) {
			teacher = new Teacher();
			teacher.setUser(user);
		}
		return teacher;
	}


	private List<Teacher> loadAllTeachers(List<BaseEntity> ees) {
		List<Teacher> teachers = null;
		if (ees != null) {
			teachers = new ArrayList<Teacher>();
			for (BaseEntity be : ees) {
				Teacher ee = (Teacher) be;
				teachers.add(ee);
			}
		}
		return teachers;
	}
	
	private List<Teacher> loadAllTeachersActives(List<BaseEntity> ees) {
		List<Teacher> teachers = null;
		if (ees != null) {
			teachers = new ArrayList<Teacher>();
			for (BaseEntity be : ees) {
				Teacher ee = (Teacher) be;
				if(ee.getStatus() == 1)
					teachers.add(ee);
			}
		}
		return teachers;
	}

	@RequestMapping(value = "/printCard", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String printCard(@RequestBody String matricule) {
		LOGGER.info("getTuitionList:" + matricule);
		try {
			// generate acceptation
			RunReportVO runReport = new RunReportVO();
			List<Parameter> parameters = new ArrayList<Parameter>();
			Parameter p = new Parameter();
			p.setName("matricule");
			p.setValue(matricule);
			parameters.add(p); 
			runReport.setParameters(parameters);
			runReport.setReportName("idcardEmployee");
			return baseService.createReport(runReport);

		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
	@RequestMapping(value = "/getByTypeAndLevel/{type}/{level}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Teacher> getTeacherByTypeAndLevel(@PathVariable("type") String type,@PathVariable("type") String level) {
		LOGGER.info("Teacher Requested by type and level: " + type+" level "+level);
		 List<Teacher> teachers = null;
		try {
			teachers =  (List)service.getTeacherByTypeAndLevel(type,level);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return teachers;
		}
	} 
	
	@RequestMapping(value = "/getAllTeacherHaveCourseToday", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<AnyVO> getAllTeacherHaveCourseToday(@RequestBody AnyVO any) {
		LOGGER.info("Students for: " + any);
		System.out.println(any.getId1()+" "+any.getId2()+" "+ any.getDate1()+" "+any.getId3());
		List<AnyVO> list = baseService.getADateTimeTableCourse(any);
		List<AnyVO> retList = new ArrayList<>();
		List<AnyVO> retList1 = new ArrayList<>();
		List<Long> longList = new ArrayList<>();
		List<Cico> cicos = null;
		for(AnyVO a: list){
			if(!longList.contains(a.getId1().longValue())){
				longList.add(a.getId1().longValue());
				retList1.add(a);
			}
		}
		
		for(AnyVO an: retList1){
			User user = (User)this.baseService.getById(User.class, an.getId1());
			if(user!=null){
				System.out.println("User not null"+any.getDate1()+" today java date"+ new Date());
				 cicos = this.userService.getTodayUserCICO(user, any.getDate1());
				 System.out.println("Cico length "+cicos.size());
			}
				
			
			if(!cicos.isEmpty()){
				System.out.println("Badger");
				Collections.reverse(cicos);
				Cico ci = cicos.get(0);
				System.out.println("Satut cico: "+ci.getStatus());
				if(ci.getStatus()==0){
					System.out.println("Présent");
					an.setStatus1(0l);
					System.out.println("Présent");
				}
				
				else if(ci.getStatus()==1&&ci.getDuration()>0){
					System.out.println("il est sorti");
					an.setStatus1(1l);
				}
					
			}else{
				an.setStatus1(2l);
			}
			retList.add(an);
		}
		return retList;
				
		
	}
	
}