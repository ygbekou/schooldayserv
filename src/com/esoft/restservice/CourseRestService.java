package com.esoft.restservice;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.*;

import javax.servlet.ServletContext;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.esoft.listener.AttendanceWatcher;
import com.esoft.model.Attendance;
import com.esoft.model.AttendanceDetails;
import com.esoft.model.BaseEntity;
import com.esoft.model.Classe;
import com.esoft.model.Course;
import com.esoft.model.CourseClassStudentView;
import com.esoft.model.CoursePayment;
import com.esoft.model.CourseRegistration;
import com.esoft.model.CourseView;
import com.esoft.model.CourseViewInvoice;
import com.esoft.model.Exam;
import com.esoft.model.ExamType;
import com.esoft.model.Expense;
import com.esoft.model.Invoice;
import com.esoft.model.Mark;
import com.esoft.model.SearchAttendance;
import com.esoft.model.Parameter;
import com.esoft.model.Payment;
import com.esoft.model.Prerequisit;
import com.esoft.model.PrerequisitWaiver;
import com.esoft.model.SchoolYear;
import com.esoft.model.Search;
import com.esoft.model.Student;
import com.esoft.model.StudentCourse;
import com.esoft.model.StudentEnrollment;
import com.esoft.model.StudentGlobalResultRequest;
import com.esoft.model.StudentTuition;
import com.esoft.model.Subject;
import com.esoft.model.Term;
import com.esoft.model.User;
import com.esoft.service.BaseService;
import com.esoft.vo.CourseVO;
import com.esoft.vo.RunReportVO;
import com.esoft.vo.ScheduleEventVO;
import com.esoft.vo.StudentCourseGlobalResult;
import com.esoft.vo.StudentVO;
import com.google.common.net.MediaType;

@RestController
@RequestMapping("/service/course")
public class CourseRestService {

	private static final Logger LOGGER = Logger.getLogger(CourseRestService.class);

	@Autowired
	BaseService baseService;
	@Autowired
	ServletContext context;
	
	@Autowired
	AttendanceWatcher attendanceWatcher;

	@RequestMapping(value = "/printCourseFinance", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String printCourseFinance(@RequestBody Course course) {
		LOGGER.info("getTuitionList:" + course);
		try {
			// generate acceptation
			RunReportVO runReport = new RunReportVO();
			List<Parameter> parameters = new ArrayList<Parameter>();
			Parameter p = new Parameter();
			p.setName("courseId");
			p.setValue(course.getId().toString());
			parameters.add(p);
			runReport.setParameters(parameters);
			runReport.setReportName("bilanFinancierFormation");
			return baseService.createReport(runReport);

		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Course save(@RequestBody Course course) {
		LOGGER.info("Saving Course:" + course);
		try {
			if (course.getMaxMark() == null) {
				course.setMaxMark(20.00);
			}
			baseService.save(course);
			LOGGER.info("Course saved:" + course);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return course;
		}
	}

	@RequestMapping(value = "/saveExpense", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Expense saveExpense(@RequestBody Expense exp) {
		LOGGER.info("Saving Expense:" + exp);
		try {
			baseService.save(exp);
			LOGGER.info("Expense saved:" + exp);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return exp;
		}
	}

	@RequestMapping(value = "/getExpenses", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<Expense> getExpenses(@RequestBody Course course) {
		LOGGER.info("Saving Course:" + course);
		List<Expense> retVal = new ArrayList<Expense>();
		try {
			retVal = (List) baseService.loadByParentsIds(Expense.class, "course", course.getId(), null, null);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return retVal == null ? new ArrayList<Expense>() : retVal;
	}

	@RequestMapping(value = "/approve", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String approve(@RequestBody CourseView cv) {
		LOGGER.info("Approving CourseView:" + cv);
		String retVal = "Success";
		try {

			// Approve
			CourseRegistration cr = (CourseRegistration) baseService.getById(CourseRegistration.class,
					cv.getCourseRegistrationId());
			cr.setStatus((short) 1);
			baseService.save(cr);
			cr.setComments(cv.getDescription());
			// create student course
			StudentCourse sc = new StudentCourse();
			sc.setCourse((Course) baseService.getById(Course.class, cv.getId()));
			sc.setEnrollmentDate(new Date());
			// get Statudent
			User user = (User) baseService.findByColumn(User.class, "email", cv.getStudentMail());
			Student st = (Student) baseService.findByColumn(Student.class, "user.id", user.getId().intValue());
			if (st == null) {
				try {
					st = new Student();
					st.setUser(user);
					st.setMatricule(baseService.generateMatricule(Student.class, st.getUser().getFirstName(),
							st.getUser().getLastName(), st.getUser().getBirthDate(),user.getRole()));
					baseService.save(st);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}

			sc.setStudent(st);
			baseService.save(sc);

		} catch (Exception e) {
			e.printStackTrace();
			retVal = "Erreur: " + e.getMessage();
		} finally {
			return retVal;
		}
	}

	@RequestMapping(value = "/reject", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String reject(@RequestBody CourseView cv) {
		LOGGER.info("Approving CourseView:" + cv);
		String retVal = "Success";
		try {

			// Approve
			CourseRegistration cr = (CourseRegistration) baseService.getById(CourseRegistration.class,
					cv.getCourseRegistrationId());
			cr.setStatus((short) 2);
			cr.setComments(cv.getDescription());
			baseService.save(cr);

		} catch (Exception e) {
			e.printStackTrace();
			retVal = "Erreur: " + e.getMessage();
		} finally {
			return retVal;
		}
	}

	@RequestMapping(value = "/deleteRegistration", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String deleteRegistration(@RequestBody CourseView cv) {
		LOGGER.info("Approving CourseView:" + cv);
		String retVal = "Success";
		try {

			// Approve
			CourseRegistration cr = (CourseRegistration) baseService.getById(CourseRegistration.class,
					cv.getCourseRegistrationId());
			cr.setStatus((short) 2);
			baseService.delete(cr);

		} catch (Exception e) {
			e.printStackTrace();
			retVal = "Erreur: " + e.getMessage();
		} finally {
			return retVal;
		}
	}

	@RequestMapping(value = "/savePayment", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String savePayment(@RequestBody CourseView coursev) {
		LOGGER.info("Saving Course Payment:" + coursev);
		String retVal = "Success";
		try {
			if (coursev.getPay() != null && coursev.getPay() != 0) {
				StudentCourse sc = (StudentCourse) baseService.getById(StudentCourse.class,
						coursev.getStudentCourseId());
				CoursePayment cp = new CoursePayment();
				cp.setAmount(coursev.getPay());
				cp.setStudentCourse(sc);
				cp.setPaymentDate(new Date());
				baseService.save(cp);
				LOGGER.info("Course payment saved:" + cp);
			} else {
				retVal = "Entrez un montant valide";
			}

		} catch (Exception e) {
			retVal = "Error :" + e.getMessage();
			e.printStackTrace();
		} finally {
			return retVal;
		}
	}

	@RequestMapping(value = "/saveMark", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String saveMark(@RequestBody CourseView coursev) {
		LOGGER.info("Saving Course Mark:" + coursev);
		String retVal = "Success";
		try {
			if (coursev.getMark() != null && coursev.getMark() != 0 && coursev.getMaxMark() != null
					&& coursev.getMaxMark() != 0) {
				StudentCourse sc = (StudentCourse) baseService.getById(StudentCourse.class,
						coursev.getStudentCourseId());
				Mark mark = new Mark();
				mark.setMark(coursev.getMark());
				mark.setMaxMark(coursev.getMaxMark());
				mark.setComments(coursev.getDescription());
				mark.setStudentCourse(sc);
				baseService.save(mark);
				LOGGER.info("Course Mark saved:" + mark);
			} else {
				retVal = "Entrez une note valide";
			}

		} catch (Exception e) {
			retVal = "Error :" + e.getMessage();
			e.printStackTrace();
		} finally {
			return retVal;
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody Course course) {
		LOGGER.info("Deleting Course:" + course);
		String ret = "Success";
		try {
			baseService.delete(course);
			LOGGER.info("Course deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}

	@RequestMapping(value = "/deleteExpense", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String deleteExpense(@RequestBody Expense exp) {
		LOGGER.info("Deleting Expense:" + exp);
		String ret = "Success";
		try {
			baseService.delete(exp);
			LOGGER.info("Expense deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}

	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Course> getAll() {
		LOGGER.info("Course list Requested");
		List<Course> retList = (List) baseService.loadAll(Course.class);
		return retList;
	}

	@RequestMapping(value = "/getByTeacher/{userId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Course> getByTeacher(@PathVariable("userId") Long userId) {
		LOGGER.info("Course list Requested for teacher id: " + userId);
		List<Course> retList = (List) baseService.loadByParentsIds(Course.class, "teacher.user", userId, null, null);
		return retList;
	}

	@RequestMapping(value = "/getPayments/{studentCourseId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<CoursePayment> getPayments(@PathVariable("studentCourseId") Long studentCourseId) {
		LOGGER.info("Payment list Requested for studentCourseId: " + studentCourseId);
		return (List) baseService.loadByParentsIds(CoursePayment.class, "studentCourse", studentCourseId, null, null);

	}

	@RequestMapping(value = "/getMarks/{studentCourseId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Mark> getMarks(@PathVariable("studentCourseId") Long studentCourseId) {
		LOGGER.info("Mark list Requested for studentCourseId: " + studentCourseId);
		return (List) baseService.loadByParentsIds(Mark.class, "studentCourse", studentCourseId, null, null);

	}

	@RequestMapping(value = "/getByLevel/{levelId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Course> getByLevel(@PathVariable("levelId") Long levelId) {
		LOGGER.info("Course list Requested for teacher id: " + levelId);
		List<Course> ees = (List) baseService.loadByParentsIds(Course.class, "classe.level", levelId, null, null);
		List<Course> retList = new ArrayList<Course>();
		for (Course c : ees) {
			if (c.getBeginDate() != null && c.getEndDate() == null || c.getEndDate().after(new Date())) {
				retList.add(c);
			}
		}

		Collections.sort(retList);
		return retList;
	}

	@RequestMapping(value = "/getByUser/{userId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<CourseView> getByUser(@PathVariable("userId") Long userId) {
		LOGGER.info("Course list Requested for user Id: " + userId);
		return baseService.getUserCourses(userId);
	}
	
	@RequestMapping(value = "/getStudentsByCourse/{courseId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<CourseView> getStudentsByCourse(@PathVariable("courseId") Long courseId) {
		
		return baseService.getStudentsByCourse(courseId);
	}
	
	@RequestMapping(value = "/getByUserAndSchoolYear/{userId}/{schoolyearId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<CourseView> getByUserAndSchoolYear(@PathVariable("userId") Long userId,@PathVariable("schoolyearId") Long schoolyearId) {
		return baseService.getUserCoursesBySchoolYear(userId,schoolyearId);
	}

	@RequestMapping(value = "/getRegistrations/{status}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<CourseView> getRegistrations(@PathVariable("status") Short status) {
		LOGGER.info("Registration list Requested for status: " + status);
		return baseService.getPendingCourses(status, null);
	}

	@RequestMapping(value = "/getRegistrations/getByUser/{userId}/{status}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<CourseView> getRegistrations(@PathVariable("userId") Long userId,
			@PathVariable("status") Short status) {
		LOGGER.info("Registration list Requested for user/status: " + userId + "/" + status);
		return baseService.getPendingCourses((short) status, userId);
	}

	@RequestMapping(value = "/getByStudent/{userId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Course> getByStudent(@PathVariable("userId") Long userId) {
		LOGGER.info("Course list Requested for teacher id: " + userId);
		// get user latest class
		try {
			User user = (User) baseService.getById(User.class, userId);
			Classe classe = baseService.getUserClasse(user);
			List<Course> retList = (List) baseService.loadByParentsIds(Course.class, "classe", classe.getId(), null,
					null);
			
			//if (retList == null || retList.size() == 0) {
				Student student = (Student) baseService.findByParents(Student.class, "user", userId, null, null);
				List<StudentCourse> retList2 = (List) baseService.loadByParentsIds(StudentCourse.class, "student", student.getId(), null,
						null);
				for (StudentCourse sc : retList2) {
					retList.add(sc.getCourse());
				}
			//}
			
			return retList;
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	@RequestMapping(value = "/printSyllabus/{userId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody String printSyllabus(@PathVariable("userId") Long userId) {
		LOGGER.info("printSyllabus user:" + userId);
		try {
			// generate acceptation
			User user = (User) baseService.getById(User.class, userId);
			Classe classe = baseService.getUserClasse(user);
			if (classe != null) {
				RunReportVO runReport = new RunReportVO();
				List<Parameter> parameters = new ArrayList<Parameter>();
				Parameter p = new Parameter();
				p.setName("className");
				p.setValue(classe.getName());
				parameters.add(p);
				runReport.setParameters(parameters);
				runReport.setReportName("classSyllabus");
				return baseService.createReport(runReport);
			} else {
				return null;
			}

		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	@RequestMapping(value = "/search", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<Course> search(@RequestBody String searchText) {
		LOGGER.info("Course list Requested : " + searchText);
		return baseService.searchCourse(searchText);
	}
	
	@RequestMapping(value = "/searchCourseInvoice", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<CourseViewInvoice> searchCourseInvoice(@RequestBody String searchText) {
		LOGGER.info("Course list Requested : " + searchText);
	 /* id: number;

    course: Course;

    discPerc: number;

    description: String;

    qty: number;

    totalCost: number;

    cost: number;

    costEnt: number;
    fee: Fee;*/
		List<Course> courses = new ArrayList<Course>();
		courses = baseService.searchCourse(searchText);
		List<CourseViewInvoice> sourseViewInvoices = new ArrayList<CourseViewInvoice>();
		for(Course course: courses){
			CourseViewInvoice courseViewInvoice = new CourseViewInvoice();
			courseViewInvoice.setId(course.getId());
			courseViewInvoice.setCourse(course);
			courseViewInvoice.setCost(course.getCost());
			courseViewInvoice.setCostEnt(course.getCostEnt());
			/*courseViewInvoice.setDescription(course.getSubject().getName());
			courseViewInvoice.setClasseName(course.getClasse().getName());
			courseViewInvoice.setSubjectCode(course.getSubject().getCode());*/
			sourseViewInvoices.add(courseViewInvoice);
		}
		return sourseViewInvoices;
		
	}

	@RequestMapping(value = "/signup", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody CourseView signup(@RequestBody String str) {
		LOGGER.info("Course list Requested : " + str);
		// course.id + ',' + this.user.id + ',' + this.loggedIn.id + ',' +
		// this.theSchoolYear.id + ',' + this.theTerm.id

		try {

			String strs[] = str.split(",");
			Course c = (Course) baseService.getById(Course.class, Long.parseLong(strs[0]));
			Student student = (Student) baseService.findByColumn(Student.class, "user.id", Integer.parseInt(strs[1]));
			// check prereqs
			/*	List<Prerequisit> preReqs = (List) baseService.loadAllByColumn(Prerequisit.class, "subject.id",
					c.getSubject().getId());
			if (preReqs != null && preReqs.size() > 0) {
				// check course taken
				List<PrerequisitWaiver> pws = (List) baseService.loadByParentsIds(PrerequisitWaiver.class, "student",
						student.getId(), "subject", c.getSubject().getId());
				boolean waived = false;
				for (PrerequisitWaiver pw : pws) {
					if (pw.getSubject().getId().intValue() == c.getSubject().getId().intValue()) {
						waived = true;
						break;
					}
				}
				if (!waived) {
					List<StudentCourse> stcs = (List) baseService.loadAllByColumn(StudentCourse.class, "student.id",
							student.getId());

					StringBuffer sb = new StringBuffer();
					int i = 0;
					if (stcs != null && stcs.size() > 0) {
						for (Prerequisit pr : preReqs) {
							if (!taken(pr, stcs)) {
								if (i == 0) {
									sb.append(pr.getReqSubject().getCode());
								} else {
									sb.append(", " + pr.getReqSubject().getCode());
								}
								i++;
							}
						}

						if (i > 0) {
							CourseView cv = new CourseView();
							cv.setError("Erreur - Vous n'avez pas encore passe le(s) pre-requis suivant(s) : "
									+ sb.toString());
							return cv;
						}
					} else {
						String missing = getPrereqs(preReqs);
						CourseView cv = new CourseView();
						cv.setError("Erreur - Vous n'avez pas encore passe le(s) pre-requis suivant(s) : " + missing);
						return cv;
					}
				}
			}*/

			User u = (User) baseService.getById(User.class, Long.parseLong(strs[2]));
			SchoolYear sy = (SchoolYear) baseService.getById(SchoolYear.class, Long.parseLong(strs[3]));
			Term term = (Term) baseService.getById(Term.class, Long.parseLong(strs[4]));
			StudentCourse stc = new StudentCourse();
			stc.setCourse(c);
			stc.setModifiedBy(Long.parseLong(strs[2]));
			stc.setSchoolYear(sy);
			stc.setTerm(term);
			if (u.getRole() == 3) {
				stc.setStatus((short) 0);
			} else {
				stc.setStatus((short) 1);
			}
			stc.setEnrollmentDate(new Date());
			stc.setStudent(student);

			baseService.save(stc);

			StudentTuition studentTuition = new StudentTuition(stc);
			baseService.save(studentTuition);
			
			//copy grades if rattrapage
			if(c.getSessionType()==1) { 
				//
			}

			CourseView cv = new CourseView();
			cv.setStudentCourseId(stc.getId());
			cv.setName(c.getSubject().getName());
			cv.setCode(c.getSubject().getCode());
			cv.setCredit(c.getCredit());
			cv.setYear(sy.getYear());
			cv.setTeacherName(c.getTeacher().getFirstName() + " " + c.getTeacher().getLastName());
			cv.setCourseStatus(u.getRole() == 3 ? "NOUVEAU" : "INSCRIT");
			cv.setTermName(term.getName());
			cv.setId(c.getSubject().getId());
			cv.setError("Succes - Cours enregistre");
			return cv;
		} catch (Exception e) {
			e.printStackTrace();
			CourseView cv = new CourseView();
			cv.setError("Erreur - Cours non enregistre :" + e.getMessage());
			return cv;
		}
	}
	
	@RequestMapping(value = "/getStudentEnrollmentsBySchoolYearAndClass", method = RequestMethod.POST, headers = "Accept=application/json")
	public List<StudentEnrollment> getStudentEnrollmentsBySchoolYearAndClass(@RequestBody String parameters) {
		List<StudentEnrollment> studentEnrollments = new ArrayList<>();
		String parametersArray[] = parameters.split(",");
		
		SchoolYear schoolYear = (SchoolYear) baseService.getById(SchoolYear.class, Long.parseLong(parametersArray[0]));
		Classe classe = (Classe) baseService.getById(Classe.class, Long.parseLong(parametersArray[1]));
		
		studentEnrollments = this.baseService.getStudentEnrollmentsBySchoolYearAndClass(schoolYear.getId(), classe.getId());
		
		return studentEnrollments;
	}
	
	@RequestMapping(value = "/getStudentEnrollmentsBySchoolYearAndClass/{schoolYearId}/{classId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public List<StudentEnrollment> getStudentEnrollmentsBySchoolYearAndClass(@PathVariable Long schoolYearId, @PathVariable Long classId) {
		List<StudentEnrollment> studentEnrollments = new ArrayList<>();
		
		SchoolYear schoolYear = (SchoolYear) baseService.getById(SchoolYear.class, schoolYearId);
		Classe classe = (Classe) baseService.getById(Classe.class, classId);
		
		studentEnrollments = baseService.getStudentEnrollmentsBySchoolYearAndClass(schoolYear.getId(), classe.getId());
		
		System.out.println(schoolYearId);
		System.out.println(schoolYear);
		System.out.println(classId);
		System.out.println(classe);
		System.out.println(studentEnrollments);
		
		return studentEnrollments;
	}
	
	/* ***Comment by adabounou k.v 21-09-2022
	// Affectation des cours d'un semestre d'une classe à tous les étudiants de la classe lors d'une année universitaire 30112020
	@RequestMapping(value = "/signupCourseClassStudent", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<CourseClassStudentView> signupCourseClassStudent(@RequestBody String parameters) {
	//@RequestMapping(value = "/signupCourseClassStudent/{schoolYearId}/{classId}/{termId}/{sessionTypeId}/{createUserId}", method = RequestMethod.GET, headers = "Accept=application/json")
	//public List<CourseClassStudentView> signupCourseClassStudent(@PathVariable Long schoolYearId, @PathVariable Long classId
	//		, @PathVariable Long termId, @PathVariable Short sessionTypeId, @PathVariable Long createUserId) {
	//
		//LOGGER.info("Course list Requested : " + str);
		
		List<CourseClassStudentView> courseClassStudentViewList = new ArrayList<>();

		try {
			
			//Course c = (Course) baseService.getById(Course.class, Long.parseLong(strs[0]));
			//Student student = (Student) baseService.findByColumn(Student.class, "user.id", Integer.parseInt(strs[1]));
			

			String parametersArray[] = parameters.split(",");
			
			Long schoolYearId = Long.parseLong(parametersArray[0]);
			Long classId = Long.parseLong(parametersArray[1]);
			Long termId = Long.parseLong(parametersArray[2]);
			Short sessionTypeId = Short.parseShort(parametersArray[3]);
			Long createUserId = Long.parseLong(parametersArray[4]);
			
			//Récuperation de la liste des étudiants de la classe durant cette année universitaire
			List<StudentEnrollment> studentEnrollments = baseService.getStudentEnrollmentsBySchoolYearAndClass(schoolYearId, classId);
			
			//Récuperation de la liste des cours créés pour cette classe dans ce semestre au cours de cette année universitaire
			List<Course> courses = baseService.getCoursesBySchoolYearAndClassAndTermAndSessionType(schoolYearId, classId, termId, sessionTypeId);
			
			System.out.println(studentEnrollments);
			System.out.println(courses);
			
			for(StudentEnrollment studentEnrollment: studentEnrollments) {
				CourseClassStudentView courseClassStudentView = new CourseClassStudentView();
				Student student = studentEnrollment.getStudent();
				System.out.println(student.getLastName() + " " + student.getFirstName());
				
				//Gestion de l'affectation des cours à un étudiant
				List<CourseView> coursesViewStudent = new ArrayList<>();
				
				for(Course course: courses) {
					CourseView courseView = new CourseView();
					
					//Vérification si le cours est déjà affecté à l'étudiant
					List<StudentCourse> registeredStudentCourses = this.baseService.getResgisteredCourseByStudent(student, course);
					
					if(registeredStudentCourses.size() > 0) {
						courseView.setError("Cours déjà affecté à l'étudiant");
						courseClassStudentView.setNumberCoursesNotAffected(courseClassStudentView.getNumberCoursesNotAffected() + 1);
					}
					else {
						
						//Vérification si l'étudiant a validé les prérequis de la matière
						courseView = this.checkSubjectPrerequisit(course, student);
						
						//S'il n'y a pas de prérequis non validé
//						if(courseView.getError() == null) {
							courseClassStudentView.setNumberCoursesAffected(courseClassStudentView.getNumberCoursesAffected() + 1);
							
							User u = (User) baseService.getById(User.class, createUserId);
							
							//Save StudentCourse
							StudentCourse stc = new StudentCourse();
							stc.setCourse(course);
							stc.setModifiedBy(createUserId);
							stc.setSchoolYear(course.getSchoolYear());
							stc.setTerm(course.getTerm());
							if (u.getRole() == 3) {
								stc.setStatus((short) 0);
							} else {
								stc.setStatus((short) 1);
							}
							stc.setEnrollmentDate(new Date());
							stc.setStudent(student);

							baseService.save(stc);

							StudentTuition studentTuition = new StudentTuition(stc);
							baseService.save(studentTuition);

							courseView = this.constructCourseView(stc, u);
//						}
						//Il y a un prerequis non validé
//						else {
//							courseClassStudentView.setNumberCoursesNotAffected(courseClassStudentView.getNumberCoursesNotAffected() + 1);
//						}

						
						
					}
					
					//copy grades if rattrapage
					// 30112020
					//if(c.getSessionType()==1) { 
						//
					//}
					
					
					courseView.setName(course.getSubject().getName());
					courseView.setCode(course.getSubject().getCode());
					courseView.setCredit(course.getCredit());
					
					coursesViewStudent.add(courseView);
				}
				
				courseClassStudentView.setNumberCoursesClass(courses.size());
				
				courseClassStudentView.setCoursesView(coursesViewStudent);
				
				courseClassStudentView.setStudent(student);
				
				courseClassStudentViewList.add(courseClassStudentView);
				
				System.out.println(studentEnrollments);
				System.out.println(courses);
				System.out.println(courseClassStudentViewList);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			//
			//CourseView cv = new CourseView();
			//cv.setError("Erreur - Cours non enregistre :" + e.getMessage());
			//return cv;
			//
		}
		
		return courseClassStudentViewList;
	}*/
	
	
	
	
	
	//Mis en place par adabounou k.v
	// Affectation des cours d'un semestre d'une classe à tous les étudiants de la classe lors d'une année universitaire
	@RequestMapping(value = "/signupCourseClassStudent", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<CourseClassStudentView> signupCourseClassStudent(@RequestBody String parameters) {
	
		List<CourseClassStudentView> courseClassStudentViewList = new ArrayList<>();
		List<CourseClassStudentView> courseClassStudentViewList1 = new ArrayList<>();

		try {
			
			String parametersArray[] = parameters.split(",");
			
			Long schoolYearId = Long.parseLong(parametersArray[0]);
			Long classId = Long.parseLong(parametersArray[1]);
			Long termId = Long.parseLong(parametersArray[2]);
			Short sessionTypeId = Short.parseShort(parametersArray[3]);
			Long createUserId = Long.parseLong(parametersArray[4]);
			
			//Récuperation de la liste des étudiants de la classe durant cette année universitaire
			List<StudentEnrollment> studentEnrollments0 = baseService.getStudentEnrollmentsBySchoolYearAndClass(schoolYearId, classId);
			
			//Liste des etudiants inscrits ne contenant pas les etudiants en rattrapage ***dans une autre annee***
			List<StudentEnrollment> studentEnrollments = new ArrayList<>();
			
			System.out.println(sessionTypeId + "===========");
			for(StudentEnrollment s: studentEnrollments0) {
				for(StudentVO sVO: baseService.getStudentVOBySchoolYearAndClass(schoolYearId, classId)) {
					if(s.getStudent().getId().longValue() == sVO.getId().longValue()) {
						studentEnrollments.add(s);
					}
				}
			}
			
			
			//Récuperation de la liste des cours créés pour cette classe dans ce semestre au cours de cette année universitaire
			List<Course> courses = baseService.getCoursesBySchoolYearAndClassAndTermAndSessionType(schoolYearId, classId, termId, sessionTypeId);
			
			
			for(StudentEnrollment studentEnrollment: studentEnrollments) {
				CourseClassStudentView courseClassStudentView = new CourseClassStudentView();
				Student student = studentEnrollment.getStudent();
				System.out.println(student.getLastName() + " " + student.getFirstName());
				
				//Gestion de l'affectation des cours à un étudiant
				List<CourseView> coursesViewStudent = new ArrayList<>();
				
				for(Course course: courses) {
					CourseView courseView = new CourseView();
					
					//Vérification si le cours est déjà affecté à l'étudiant
					List<StudentCourse> registeredStudentCourses = this.baseService.getResgisteredCourseByStudent(student, course);
					
					if(registeredStudentCourses.size() > 0) {
						courseView.setError("Cours déjà affecté à l'étudiant");
						courseView.setStudentCourseId(registeredStudentCourses.get(0).getId());
						courseClassStudentView.setNumberCoursesNotAffected(courseClassStudentView.getNumberCoursesNotAffected() + 1);
					}
					else {
						
						
						courseView = baseService.getOneCourseByUserAndSchoolyearAndSubject(
								student.getUser().getId(), course.getSchoolYear().getId(), course.getSubject().getId()
								);
						
						
						if(sessionTypeId.shortValue() == 0) {//A la Session normal
							System.out.println("Affection de ===> "+course.getSubject().getName() );
							courseClassStudentView.setNumberCoursesAffected(courseClassStudentView.getNumberCoursesAffected() + 1);
							
							User u = (User) baseService.getById(User.class, createUserId);
							
							//Save StudentCourse
							StudentCourse stc = new StudentCourse();
							stc.setCourse(course);
							stc.setModifiedBy(createUserId);
							stc.setSchoolYear(course.getSchoolYear());
							stc.setTerm(course.getTerm());
							if (u.getRole() == 3) {
								stc.setStatus((short) 0);
							} else {
								stc.setStatus((short) 1);
							}
							stc.setEnrollmentDate(new Date());
							stc.setStudent(student);

							baseService.save(stc);

							StudentTuition studentTuition = new StudentTuition(stc);
							baseService.save(studentTuition);

							courseView = this.constructCourseView(stc, u);
						}
						else if(courseView.getCode() == null) { //Lorsqu'on est en phase d'affectation des cours de rattrapage
							 System.out.println("Le cours "+course.getSubject().getName() + " ne lui a pas ete affecte" );
						}
						else if(courseView.getStatus().shortValue() == 4 && sessionTypeId.shortValue() == 1) {//S'il n'a pas validé le cours
							System.out.println("IL N'A PAS VALIDE ===> "+course.getSubject().getName() );
							courseClassStudentView.setNumberCoursesAffected(courseClassStudentView.getNumberCoursesAffected() + 1);
							
							User u = (User) baseService.getById(User.class, createUserId);
							
							//Save StudentCourse
							StudentCourse stc = new StudentCourse();
							stc.setCourse(course);
							stc.setModifiedBy(createUserId);
							stc.setSchoolYear(course.getSchoolYear());
							stc.setTerm(course.getTerm());
							if (u.getRole() == 3) {
								stc.setStatus((short) 0);
							} else {
								stc.setStatus((short) 1);
							}
							stc.setEnrollmentDate(new Date());
							stc.setStudent(student);

							baseService.save(stc);

							StudentTuition studentTuition = new StudentTuition(stc);
							baseService.save(studentTuition);

							courseView = this.constructCourseView(stc, u);
						}else {
							System.out.println("IL A VALIDE ===> "+course.getSubject().getName() );
						}
						
						
						
						
					}

					courseView.setName(course.getSubject().getName());
					courseView.setCode(course.getSubject().getCode());
					courseView.setCredit(course.getCredit());
					
					coursesViewStudent.add(courseView);
					
				}

				courseClassStudentView.setNumberCoursesClass(courses.size());
				
				courseClassStudentView.setCoursesView(coursesViewStudent);
				
				courseClassStudentView.setStudent(student);
				
				courseClassStudentViewList.add(courseClassStudentView);
				
//				System.out.println(studentEnrollments);
//				System.out.println(courses);
//				System.out.println(courseClassStudentViewList);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		for(CourseClassStudentView c: courseClassStudentViewList) {
			if(c.getNumberCoursesAffected().intValue() != 0 || c.getNumberCoursesNotAffected().intValue() != 0) {
				courseClassStudentViewList1.add(c);
			}
		}
		
		return courseClassStudentViewList1;
	}
	
	/* Affectation des cours d'un semestre d'une classe à tous les étudiants de la classe lors d'une année universitaire 30112020 */
	@RequestMapping(value = "/signupCourseClassToStudentList/{parameters}/{studentsId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<CourseClassStudentView> signupCourseClassToStudentList(@PathVariable String parameters, @PathVariable String studentsId) {
	
		List<CourseClassStudentView> courseClassStudentViewList = new ArrayList<>();

		try {
			String parametersArray[] = parameters.split(",");
			
			Long schoolYearId = Long.parseLong(parametersArray[0]);
			Long classId = Long.parseLong(parametersArray[1]);
			Long termId = Long.parseLong(parametersArray[2]);
			Short sessionTypeId = Short.parseShort(parametersArray[3]);
			Long createUserId = Long.parseLong(parametersArray[4]);
			
			//Récuperation de la liste des cours créés pour cette classe dans ce semestre au cours de cette année universitaire
			List<Course> courses = baseService.getCoursesBySchoolYearAndClassAndTermAndSessionType(schoolYearId, classId, termId, sessionTypeId);
			
			String studentsIdArray[] = studentsId.split(",");
			for(String studentId : studentsIdArray) {
				CourseClassStudentView courseClassStudentView = new CourseClassStudentView();

				Student student = (Student) baseService.findByColumn(Student.class, "user.id", Integer.parseInt(studentId));
				
				StudentEnrollment studentEnrollment = (StudentEnrollment) baseService.findByColumn(StudentEnrollment.class, "student.id", Integer.parseInt(student.getId().toString()));
				
				//Gestion de l'affectation des cours à un étudiant
				List<CourseView> coursesViewStudent = new ArrayList<>();
				
				for(Course course: courses) {
					CourseView courseView = new CourseView();
					
					//Vérification si le cours est déjà affecté à l'étudiant
					List<StudentCourse> registeredStudentCourses = this.baseService.getResgisteredCourseByStudent(student, course);
					
					if(registeredStudentCourses.size() > 0) {
						courseView.setError("Cours déjà affecté à l'étudiant");
						courseClassStudentView.setNumberCoursesNotAffected(courseClassStudentView.getNumberCoursesNotAffected() + 1);
					}
					//Vérification de la classe du cours et de l'étudiant
					else if(studentEnrollment.getLevelClass().getLevel().getCollege().getId() != course.getClasse().getLevel().getCollege().getId()) {
						System.out.println("Id étudiant :"+ student.getId());
						System.out.println(studentEnrollment.getLevelClass().getLevel().getCollege().getId() + " "+ course.getClasse().getLevel().getCollege().getId());
						courseView.setError("Les filières (classes) du cours et de l'étudiant ne correspondent pas");
						courseClassStudentView.setNumberCoursesNotAffected(courseClassStudentView.getNumberCoursesNotAffected() + 1);
					}
					else {
						//Vérification si l'étudiant a validé les prérequis de la matière
						courseView = this.checkSubjectPrerequisit(course, student);
						
						//S'il n'y a pas de prérequis non validé
//						if(courseView.getError() == null) {
							courseClassStudentView.setNumberCoursesAffected(courseClassStudentView.getNumberCoursesAffected() + 1);
							
							User u = (User) baseService.getById(User.class, createUserId);
							
							//Save StudentCourse
							StudentCourse stc = new StudentCourse();
							stc.setCourse(course);
							stc.setModifiedBy(createUserId);
							stc.setSchoolYear(course.getSchoolYear());
							stc.setTerm(course.getTerm());
							if (u.getRole() == 3) {
								stc.setStatus((short) 0);
							} else {
								stc.setStatus((short) 1);
							}
							stc.setEnrollmentDate(new Date());
							stc.setStudent(student);

							baseService.save(stc);

							StudentTuition studentTuition = new StudentTuition(stc);
							baseService.save(studentTuition);

							courseView = this.constructCourseView(stc, u);
//						}
						//Il y a un prerequis non validé
//						else {
//							courseClassStudentView.setNumberCoursesNotAffected(courseClassStudentView.getNumberCoursesNotAffected() + 1);
//						}
					}
					
					courseView.setName(course.getSubject().getName());
					courseView.setCode(course.getSubject().getCode());
					courseView.setCredit(course.getCredit());
					
					coursesViewStudent.add(courseView);
				}
				
				courseClassStudentView.setNumberCoursesClass(courses.size());
				
				courseClassStudentView.setCoursesView(coursesViewStudent);
				
				courseClassStudentView.setStudent(student);
				
				courseClassStudentViewList.add(courseClassStudentView);
				
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return courseClassStudentViewList;
	}


	private boolean taken(Prerequisit pr, List<StudentCourse> stcs) {
		// TODO Auto-generated method stub
		for (StudentCourse stc : stcs) {
			if (stc.getCourse().getSubject().getId() == pr.getReqSubject().getId() && stc.getStatus() == 3) {
				return true;
			}
		}
		return false;
	}

	private String getPrereqs(List<Prerequisit> preReqs) {
		// TODO Auto-generated method stub
		StringBuffer sb = new StringBuffer();
		int i = 0;
		for (Prerequisit pr : preReqs) {
			if (i == 0) {
				sb.append(pr.getReqSubject().getCode());
			} else {
				sb.append(", " + pr.getReqSubject().getCode());
			}
			i++;
		}
		return sb.toString();
	}
	
	private CourseView constructCourseView(StudentCourse studentCourse, User user) {
		CourseView courseView = new CourseView();
		courseView.setStudentCourseId(studentCourse.getId());
		//courseView.setName(studentCourse.getCourse().getSubject().getName());
		//courseView.setCode(studentCourse.getCourse().getSubject().getCode());
		//courseView.setCredit(studentCourse.getCourse().getCredit());
		courseView.setYear(studentCourse.getSchoolYear().getYear());
		courseView.setTeacherName(studentCourse.getCourse().getTeacher().getFirstName() + " " + studentCourse.getCourse().getTeacher().getLastName());
		courseView.setCourseStatus(user.getRole() == 3 ? "NOUVEAU" : "INSCRIT");
		courseView.setTermName(studentCourse.getTerm().getName());
		courseView.setId(studentCourse.getCourse().getSubject().getId());
		courseView.setError("Succes - Cours enregistre");
		return courseView;
	}
	
	private CourseView checkSubjectPrerequisit(Course course, Student student) {
		CourseView courseView = new CourseView();
		
		List<Prerequisit> preReqs = (List) baseService.loadAllByColumn(Prerequisit.class, "subject.id",
				course.getSubject().getId());
		if (preReqs != null && preReqs.size() > 0) {
			// check course taken
			List<PrerequisitWaiver> pws = (List) baseService.loadByParentsIds(PrerequisitWaiver.class, "student",
					student.getId(), "subject", course.getSubject().getId());
			boolean waived = false;
			for (PrerequisitWaiver pw : pws) {
				if (pw.getSubject().getId().intValue() == course.getSubject().getId().intValue()) {
					waived = true;
					break;
				}
			}
			if (!waived) {
				List<StudentCourse> stcs = (List) baseService.loadAllByColumn(StudentCourse.class, "student.id",
						student.getId());

				StringBuffer sb = new StringBuffer();
				int i = 0;
				if (stcs != null && stcs.size() > 0) {
					for (Prerequisit pr : preReqs) {
						if (!taken(pr, stcs)) {
							if (i == 0) {
								sb.append(pr.getReqSubject().getCode());
							} else {
								sb.append(", " + pr.getReqSubject().getCode());
							}
							i++;
						}
					}

					if (i > 0) {
						//CourseView cv = new CourseView();
						courseView.setError("Erreur - Vous n'avez pas encore passe le(s) pre-requis suivant(s) : "
								+ sb.toString());
						return courseView;
					}
				} else {
					String missing = getPrereqs(preReqs);
					CourseView cv = new CourseView();
					courseView.setError("Erreur - Vous n'avez pas encore passe le(s) pre-requis suivant(s) : " + missing);
					return courseView;
				}
			}
		}
		
		return courseView;
	}

	@RequestMapping(value = "/approveRegistration", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String approveRegistration(@RequestBody String str) {
		LOGGER.info("remove course: " + str);
		try {
			String strs[] = str.split(",");
			StudentCourse stc = (StudentCourse) baseService.getById(StudentCourse.class, Long.parseLong(strs[0]));
			stc.setModifiedBy(Long.parseLong(strs[1]));
			stc.setStatus((short) 1);
			baseService.save(stc);
			return "Succes - Cours approve";
		} catch (Exception e) {
			return "Erreur - Cours non approve :" + e.getMessage();
		}
	}

	@RequestMapping(value = "/abandon", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String abandon(@RequestBody String str) {
		LOGGER.info("remove course: " + str);
		try {
			String strs[] = str.split(",");
			StudentCourse stc = (StudentCourse) baseService.getById(StudentCourse.class, Long.parseLong(strs[0]));
			stc.setModifiedBy(Long.parseLong(strs[1]));
			stc.setStatus((short) 2);
			baseService.save(stc);
			return "Succes - Cours abandonne";
		} catch (Exception e) {
			return "Erreur - Cours non abandonne :" + e.getMessage();
		}
	}

	@RequestMapping(value = "/remove", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String remove(@RequestBody String str) {
		LOGGER.info("remove course: " + str);
		try {
			// StudentCourse.id + ',' + this.loggedIn.id
			String strs[] = str.split(",");
			StudentCourse stc = (StudentCourse) baseService.getById(StudentCourse.class, Long.parseLong(strs[0]));
			List<Mark> rets = (List) baseService.loadAllByColumn(Mark.class, "studentCourse.id", stc.getId());
			if (rets != null && rets.size() > 0) {
				return "Erreur - Ce Cours ne peut etre retire, L'etudiant a deja des notes";
			}

			StudentTuition st = (StudentTuition) baseService.findByColumn(StudentTuition.class, "studentCourse.id",
					stc.getId().intValue());
			if (st != null) {
				List<Payment> pays = (List) baseService.loadAllByColumn(Payment.class, "studentTuition.id",
						st.getId());
				if (pays != null && pays.size() > 0) {
					return "Erreur - Cours non supprime. Il ya deja des payements ";
				} else {
					baseService.delete(st);
				}
			}

			baseService.delete(stc);

			return "Succes - Cours supprime";
		} catch (Exception e) {
			return "Erreur - Cours non supprime :" + e.getMessage();
		}
	}
	
	
	@RequestMapping(value = "/forceRemoval", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String forceRemoval(@RequestBody String str) {
		LOGGER.info("remove course: " + str);
		try {
			// StudentCourse.id + ',' + this.loggedIn.id
			String strs[] = str.split(",");
			StudentCourse stc = (StudentCourse) baseService.getById(StudentCourse.class, Long.parseLong(strs[0]));
			List<Mark> rets = (List) baseService.loadAllByColumn(Mark.class, "studentCourse.id", stc.getId());
			if (rets != null && rets.size() > 0) {
				
				baseService.deleteAvgByStCourse(stc);
				
				for (Mark mark : rets) {
					baseService.delete(mark);
				}
				
			}

			StudentTuition st = (StudentTuition) baseService.findByColumn(StudentTuition.class, "studentCourse.id",
					stc.getId().intValue());
			if (st != null) {
				List<Payment> pays = (List) baseService.loadAllByColumn(Payment.class, "studentTuition.id",
						st.getId());
				if (pays != null && pays.size() > 0) {
					
					for(Payment pay : pays) {
						baseService.delete(pay);
					}
					
				}
				baseService.delete(st);
				
			}

			baseService.delete(stc);

			return "Succes - Cours supprime";
		} catch (Exception e) {
			return "Erreur - Cours non supprime :" + e.getMessage();
		}
	}

	
	@RequestMapping(value = "/closeCourse", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String closeCourse(@RequestBody Course course) {
		
		LOGGER.info("calculateMonth:" + course);
		int ratio = 0;
		try {
			//if Rattrapage
			LOGGER.info("course.getSessionType() =" + course.getSessionType());
			if(course.getSessionType()==1) {
				System.out.println("rattrapage");
				
				//delete system created exam
				List<Exam> rets = (List) baseService.loadAllByColumn(Exam.class, "course.id", course.getId());
				for(Exam exam :rets) {
					if(exam.getEvaluationType()==0 && exam.getSource()!=null) {
						//delete system created mark
						List<Mark> marks = (List) baseService.loadAllByColumn(Mark.class, "exam.id", exam.getId());
						for(Mark mark:marks) {
							baseService.delete(mark);
						}
						
						baseService.delete(exam);
					}
				}
				
				ExamType et= (ExamType) baseService.getById(ExamType.class, 1L);
				Exam exam = new Exam();
				exam.setCourse(course);
				exam.setEvaluationType((short)0);
				exam.setMaxMark(20.0);
				exam.setExamDate(new Date());
				exam.setCreateDate(new Date());
				exam.setModDate(new Date());
				exam.setPublishMarks(false);
				exam.setTerm(course.getTerm());
				exam.setExamType(et);
				exam.setRatio(40);
				exam.setSource("SYSTEM");
				exam.setSessionType((short)1);
				exam.setSchoolYear(course.getSchoolYear());
				exam.setName("MOYENNE DS RATTRAPAGE");
				baseService.save(exam);				
				baseService.createRattrapageGrades(exam,course);				
			}
			
			//non rattrapage.
			List<Exam> rets = (List) baseService.loadAllByColumn(Exam.class, "course.id", course.getId());
			if (rets == null || rets.size() == 0) {
				return "Echec: Ce cours n'a aucune note";
			} else {
				
				System.out.println("\n\n il rentre ici");
				
				for (Exam ex : rets) {
					ratio += ex.getRatio();
				}
				if (ratio != 100) {
					
					if(ratio <100)
						return "Echec: Les evaluations de ce cours n'atteignent pas 100%. Revoyez le ratio de chaque evaluation.";
					if(ratio > 100)
						return "Echec: Les evaluations de ce cours dépasse 100%. Revoyez le ratio de chaque evaluation.";
				}
				
			}
			baseService.calculateCourseAvg(course);
			course.setStatus((short) 1);
			baseService.save(course);
			System.out.println("le ratio "+ratio+" coursId "+course.getId());
			return "Success";
		} catch (Exception e) {
			e.printStackTrace();
			return "Echec. Une erreur systeme s'est produite: " + e.getMessage();

		}
	}
	
	/*
	@RequestMapping(value = "/closeStudentCourse", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String closeStudentCourse(@RequestBody String str) {


	    try {

	    	String strs[] = str.split(",");
	    	StudentCourse studentCourse = (StudentCourse) baseService.getById(StudentCourse.class, Long.parseLong(strs[0]));
	        if (studentCourse == null || studentCourse.getCourse() == null || studentCourse.getStudent() == null) {
	            return "Echec: paramètres invalides (studentCourse, course ou student manquant).";
	        }

	        Course course = studentCourse.getCourse();
	        Student student = studentCourse.getStudent();

	        // Vérifier qu'il y a des exams pour ce cours
	        List<Exam> exams = (List) baseService.loadAllByColumn(Exam.class, "course.id", course.getId());
	    	;
	        if (exams == null || exams.isEmpty()) {
	            return "Echec: Ce cours n'a aucune évaluation.";
	        }

	        int totalRatio = exams.stream()
	                .mapToInt(e -> e.getRatio() == null ? 0 : e.getRatio())
	                .sum();

	        if (totalRatio != 100) {
	            if (totalRatio < 100)
	                return "Echec: Les évaluations de ce cours n'atteignent pas 100%. Revoyez le ratio de chaque évaluation.";
	            else
	                return "Echec: Les évaluations de ce cours dépassent 100%. Revoyez le ratio de chaque évaluation.";
	        }

	        // Si session rattrapage => créer exam système puis note pour l'étudiant
	        if (course.getSessionType() != null && course.getSessionType() == 1) {
	        	
	            ExamType et = (ExamType) baseService.getById(ExamType.class, 1L);

	            Exam exam = new Exam();
	            exam.setCourse(course);
	            exam.setEvaluationType((short) 0);
	            exam.setMaxMark(20.0);
	            exam.setExamDate(new Date());
	            exam.setCreateDate(new Date());
	            exam.setModDate(new Date());
	            exam.setPublishMarks(false);
	            exam.setTerm(course.getTerm());
	            exam.setExamType(et);
	            exam.setRatio(40);
	            exam.setSource("SYSTEM");
	            exam.setSessionType((short) 1);
	            exam.setSchoolYear(course.getSchoolYear());
	            exam.setName("MOYENNE DS RATTRAPAGE");
	            baseService.save(exam);

	            baseService.createRattrapageGradeForStudent(exam, course, student);
	        }

	        // Calculer la moyenne pour cet étudiant seulement
	        baseService.calculateStudentCourseAvg(course, student);

	        // Mettre à jour le statut du studentCourse (1 = approved/clôturé)
	        //studentCourse.setStatus((short) 1);
	        //baseService.save(studentCourse);

	      
	        return "Success";

	    } catch (Exception e) {
	        LOGGER.error("Erreur lors de la clôture du cours pour un étudiant", e);
	        return "Echec. Une erreur système s'est produite: " + e.getMessage();
	    }
	}*/
	
	/*
	@RequestMapping(value = "/closeStudentCourse", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String closeStudentCourse(@RequestBody String str) {

	    try {
	        String[] strs = str.split(",");
	        StudentCourse studentCourse = (StudentCourse) baseService.getById(StudentCourse.class, Long.parseLong(strs[0]));

	        if (studentCourse == null || studentCourse.getCourse() == null || studentCourse.getStudent() == null) {
	            return "Echec: paramètres invalides (studentCourse, course ou student manquant).";
	        }

	        Course course = studentCourse.getCourse();
	        Student student = studentCourse.getStudent();

	        // Vérifier qu'il y a des exams pour ce cours
	        List<Exam> exams = (List) baseService.loadAllByColumn(Exam.class, "course.id", course.getId());
	        if (exams == null || exams.isEmpty()) {
	            return "Echec: Ce cours n'a aucune évaluation.";
	        }

	        int totalRatio = exams.stream()
	                .mapToInt(e -> e.getRatio() == null ? 0 : e.getRatio())
	                .sum();

	        if (totalRatio != 100) {
	            if (totalRatio < 100)
	                return "Echec: Les évaluations de ce cours n'atteignent pas 100%. Revoyez le ratio de chaque évaluation.";
	            else
	                return "Echec: Les évaluations de ce cours dépassent 100%. Revoyez le ratio de chaque évaluation.";
	        }

	        // Si session rattrapage => supprimer la note système de cet étudiant puis créer la nouvelle note
	        if (course.getSessionType() != null && course.getSessionType() == 1) {

	            // Supprimer la note système existante pour cet étudiant uniquement
	            List<Exam> rattrapageExams = (List) baseService.loadAllByColumn(Exam.class, "course.id", course.getId());
	            for (Exam exam : rattrapageExams) {
	                if (exam.getEvaluationType() == 0 && exam.getSource() != null) {
	                    // Supprimer uniquement la note de l'étudiant
	                    List<Mark> marks = (List) baseService.loadAllByColumn(Mark.class, "exam.id", exam.getId());
	                    for (Mark mark : marks) {
	                        if (mark.getStudentCourse() != null && mark.getStudentCourse().getId().equals(studentCourse.getId())) {
	                            baseService.delete(mark);
	                        }
	                    }
	                    // Supprimer l'exam système uniquement si aucune note n'existe après nettoyage
	                    List<Mark> remainingMarks = (List) baseService.loadAllByColumn(Mark.class, "exam.id", exam.getId());
	                    if (remainingMarks.isEmpty()) {
	                        baseService.delete(exam);
	                    }
	                }
	            }

	            // Créer un nouvel exam système pour le rattrapage
	            ExamType et = (ExamType) baseService.getById(ExamType.class, 1L);
	            Exam exam = new Exam();
	            exam.setCourse(course);
	            exam.setEvaluationType((short) 0);
	            exam.setMaxMark(20.0);
	            exam.setExamDate(new Date());
	            exam.setCreateDate(new Date());
	            exam.setModDate(new Date());
	            exam.setPublishMarks(false);
	            exam.setTerm(course.getTerm());
	            exam.setExamType(et);
	            exam.setRatio(40);
	            exam.setSource("SYSTEM");
	            exam.setSessionType((short) 1);
	            exam.setSchoolYear(course.getSchoolYear());
	            exam.setName("MOYENNE DS RATTRAPAGE");
	            baseService.save(exam);

	         
	            baseService.createRattrapageGradeForStudent(exam, course, student);
	        }


	        baseService.calculateStudentCourseAvg(course, student);

	     

	        return "Success";

	    } catch (Exception e) {
	        LOGGER.error("Erreur lors de la clôture du cours pour un étudiant", e);
	        return "Echec. Une erreur système s'est produite: " + e.getMessage();
	    }
	}*/
	
	@RequestMapping(value = "/closeStudentCourse", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String closeStudentCourse(@RequestBody String str) {

	    
	        String[] strs = str.split(",");
	        StudentCourse studentCourse = (StudentCourse) baseService.getById(StudentCourse.class, Long.parseLong(strs[0]));

	        if (studentCourse == null || studentCourse.getCourse() == null || studentCourse.getStudent() == null) {
	            return "Echec: paramètres invalides (studentCourse, course ou student manquant).";
	        }

	        Course course = studentCourse.getCourse();
	        Student student = studentCourse.getStudent();

	        // Vérifier qu'il y a des exams pour ce cours
	        List<Exam> exams = (List) baseService.loadAllByColumn(Exam.class, "course.id", course.getId());
	        if (exams == null || exams.isEmpty()) {
	            return "Echec: Ce cours n'a aucune évaluation.";
	        }

	        int totalRatio = exams.stream()
	                .mapToInt(e -> e.getRatio() == null ? 0 : e.getRatio())
	                .sum();

	        if (totalRatio != 100) {
	            if (totalRatio < 100)
	                return "Echec: Les évaluations de ce cours n'atteignent pas 100%. Revoyez le ratio de chaque évaluation.";
	            else
	                return "Echec: Les évaluations de ce cours dépassent 100%. Revoyez le ratio de chaque évaluation.";
	        }

	        // Traitement rattrapage pour l'étudiant
	        if (course.getSessionType() != null && course.getSessionType() == 1) {

	            // Vérifier s'il existe déjà un exam système pour rattrapage
	            List<Exam> rattrapageExams = (List) baseService.loadAllByColumn(Exam.class, "course.id", course.getId());
	            Exam systemExam = null;
	            for (Exam exam : rattrapageExams) {
	                if (exam.getEvaluationType() == 0 && exam.getSource() != null && exam.getSessionType() == 1) {
	                    systemExam = exam;
	                    break;
	                }
	            }

	            if (systemExam != null) {
	            	//baseService.deleteMarksByExamAndStudentCourse(systemExam.getId(), studentCourse.getId());
	                
	                // Si l'étudiant n'avait pas de note, créer sa note
	                baseService.createRattrapageGradeForStudent(systemExam, course, student, studentCourse.getId());
	            } else {
	                // Aucun exam système, le créer
	                ExamType et = (ExamType) baseService.getById(ExamType.class, 1L);
	                Exam exam = new Exam();
	                exam.setCourse(course);
	                exam.setEvaluationType((short) 0);
	                exam.setMaxMark(20.0);
	                exam.setExamDate(new Date());
	                exam.setCreateDate(new Date());
	                exam.setModDate(new Date());
	                exam.setPublishMarks(false);
	                exam.setTerm(course.getTerm());
	                exam.setExamType(et);
	                exam.setRatio(40);
	                exam.setSource("SYSTEM");
	                exam.setSessionType((short) 1);
	                exam.setSchoolYear(course.getSchoolYear());
	                exam.setName("MOYENNE DS RATTRAPAGE");
	                baseService.save(exam);

	                baseService.createRattrapageGradeForStudent(exam, course, student,studentCourse.getId());
	            }
	        }

	        // Calculer la moyenne pour cet étudiant seulement
	        baseService.calculateStudentCourseAvg(course, student);

	        return "Success";

	   
	}


	
	
	@RequestMapping(value = "/getCourseById/{courseId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody Course getCourseById(@PathVariable("courseId") Long courseId) {
		LOGGER.info("Course Requested for id: " + courseId);
		Course course = (Course) baseService.findByColumn(Course.class, "id", courseId.intValue());
		return course == null ? new Course() : course;
	}
	
	@RequestMapping(value = "/getAttendanceByTeacher/{teacherId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Attendance> getAttendanceByTeacher(@PathVariable("teacherId") Long teacherId) {
		LOGGER.info("Course Requested for id: " + teacherId);
		List<Attendance> attendances = (List) baseService.getAttendanceByTeacher(teacherId);
		return attendances;
	}
	
	@RequestMapping(value = "/getAllAttendanceDetailsByStudentId/{studentId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<AttendanceDetails> getAllAttendanceDetailsByStudentId(@PathVariable("studentId") BigInteger studentId) {
		List<AttendanceDetails> atds = (List) baseService.getAllAttendanceDetailsByStudentId(studentId);
		
		for (AttendanceDetails atd : atds) {
			
			Attendance at = (Attendance) this.baseService.getById(Attendance.class, atd.getAttendanceId());
			
			atd.setAttendance(at);
		}
		return atds;
	}
	
	

	
	@RequestMapping(value = "/getAttendanceById/{attendanceId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody Attendance getAttendanceById(@PathVariable("attendanceId") Long attendanceId) {
		Attendance at = (Attendance) this.baseService.getById(Attendance.class, attendanceId);
		return at;
	}
	
	@RequestMapping(value = "/getSearchAttendanceDetails", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<AttendanceDetails> getSearchAttendanceDetails(@RequestBody SearchAttendance searchAttendance){
		
		List<AttendanceDetails> attendanceDetails = (List) baseService.getSearchAttendanceDetails(searchAttendance);
		

		for (AttendanceDetails atd : attendanceDetails) {
			
			Attendance at = (Attendance) this.baseService.getById(Attendance.class, atd.getAttendanceId());
			
			atd.setAttendance(at);
		}
		

		return attendanceDetails;
	}
	
	@RequestMapping(value = "/getSearchAttendanceDetailsByStudentId/{studentId}", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<AttendanceDetails> getSearchAttendanceDetailsByStudentId(@RequestBody SearchAttendance searchAttendance,@PathVariable("studentId")BigInteger studentId){
		
		List<AttendanceDetails> attendanceDetails = (List) baseService.getSearchAttendanceDetailsByStudentId(searchAttendance,studentId);
		
		for (AttendanceDetails atd : attendanceDetails) {
			
			Attendance at = (Attendance) this.baseService.getById(Attendance.class, atd.getAttendanceId());
			
			atd.setAttendance(at);
		}
		return attendanceDetails;
	}
	
	@RequestMapping(value = "/getAttendanceDetailsByAttendanceId", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<AttendanceDetails> getAttendanceDetailsByAttendanceId(@RequestBody Attendance at) {
		LOGGER.info("Attendance details: " );
		System.out.println("Detail id "+ at.getId());
		List<AttendanceDetails> retAttendanceDetails = new ArrayList<AttendanceDetails>();
		// List<AttendanceDetails> attendanceDetails = (List) baseService.getAllAttendanceDetailsByTeacherAndTimePeriod(at.getTeacherId(), at.getTimePeriodeId());
		List<AttendanceDetails> attendanceDetails = (List) baseService.getAttendanceDetailsByAttendanceId(at.getId());
		
		if(!attendanceDetails.isEmpty()){
			for(AttendanceDetails atd: attendanceDetails){
				if(atd.getEstPresent()==1){
					atd.setPresent(true);
				}
					
				else
					atd.setPresent(false);
				
				
				if(atd.getLastName().equalsIgnoreCase("abi")){
					System.out.println("Test abi "+atd.isPresent()+ " "+ atd.getEstPresent());
				}
			}
		}
		
		return attendanceDetails;
	}
	
	@RequestMapping(value = "/saveAttendanceDetail", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody AttendanceDetails saveAttendanceDetail(@RequestBody AttendanceDetails attendanceDetails) {
		LOGGER.info("Saving AttendanceDetails " );
		if(attendanceDetails.isPresent()==true)
			attendanceDetails.setEstPresent(0l);
		else
			attendanceDetails.setEstPresent(1l);
		Attendance atd = (Attendance) this.baseService.getById(Attendance.class, attendanceDetails.getAttendanceId());
		attendanceDetails.setAttendance(atd);
		
		//attendanceDetails.setUserId(userId);
		this.baseService.save(attendanceDetails);
		
		return attendanceDetails;
	}
	
	@RequestMapping(value = "/sendAttendanceSms", method = RequestMethod.GET)
	public void sendAttendanceSms() {
		
		try {
			
			this.attendanceWatcher.sendCoursDuJourSMS();

		}catch(Exception e){
			System.out.println( "Erreur "+e.getMessage());
		}
		
	}
	
	
	@RequestMapping(value = "/sendAttendanceSmsCs", method = RequestMethod.GET)
	public void sendAttendanceSmsCs() {
		
		try {
			
			this.attendanceWatcher.sendCoursDuSoirSMS();

		}catch(Exception e){
			System.out.println( "Erreur "+e.getMessage());
		}
		
	}
	
	
	@RequestMapping(value = "/doAttendance/{attendanceId}", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String doAttendance(@PathVariable("attendanceId") Long attendanceId) {
		LOGGER.info("Attendance done for id: " + attendanceId);
		String retVal = "Success";
		try{
			Attendance at = (Attendance) this.baseService.getById(Attendance.class, attendanceId);
			at.setAttendanceDone((byte)1);
			this.baseService.save(at);
			
			List<AttendanceDetails> attendanceDetails = this.getAttendanceDetailsByAttendanceId(at);
			
			for (AttendanceDetails atds : attendanceDetails) {
				
				if(atds.getAttendance() == null) {
					
					atds.setAttendance(at);
				}
			}
			
		}catch(Exception e){
			retVal = "Erreur "+e.getMessage();
		}
		return retVal;
	}
	
	@RequestMapping(value = "/getAllAttendances", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Attendance> getAllAttendances() {
		LOGGER.info("Get All attendances" );
		List<Attendance> attendances = (List) this.baseService.getAllttendancesWithTeacherName();
		List<Attendance> retAttendances = new ArrayList<>();
		if(!attendances.isEmpty()){
			for(Attendance at : attendances){
				if(retAttendances.isEmpty()){
				retAttendances.add(at);
				}else{
					if(retAttendances.get(retAttendances.size()-1).getTimePeriodeId()!=at.getTimePeriodeId()){
					retAttendances.add(at);
					}
				}				
			}
		}
		Collections.sort(retAttendances, new Comparator<Attendance>(){

			@Override
			public int compare(Attendance arg0, Attendance arg1) {
				
				return arg1.getCreateDate().compareTo(arg0.getCreateDate());
			}
			
		});
		return retAttendances;
	}
	
	
	 @RequestMapping(value = "/getStudentCourseGlobalResult", method = RequestMethod.POST, headers = "Accept=application/json")
	 public List<StudentCourseGlobalResult> getStudentCourseGlobalResult(@RequestBody StudentGlobalResultRequest request) {
		
		 return this.baseService.getStudentCourseGlobalResult(request);
	 }
	 
	
	
	
}