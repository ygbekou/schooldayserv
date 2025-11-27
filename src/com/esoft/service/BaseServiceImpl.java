package com.esoft.service;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import com.esoft.util.AverageStatus;
import com.esoft.util.Utils;
import com.esoft.vo.AnyVO;
import com.esoft.vo.AverageVO;
import com.esoft.vo.ContractDetailVO;
import com.esoft.vo.CourseVO;
import com.esoft.vo.DepartmentVO;
import com.esoft.vo.InvoiceVO;
import com.esoft.vo.ParentVO;
import com.esoft.vo.ProformaVO;
import com.esoft.vo.ResultSummaryVO;
import com.esoft.vo.RunReportVO;
import com.esoft.vo.StudentCourseGlobalResult;
import com.esoft.vo.StudentVO;
import com.esoft.vo.SubjectInvoiceVO;
import com.esoft.vo.SubjectLevelVO;
import com.esoft.vo.TeamMemberVO;
import com.esoft.vo.UserOnlineRegistrationVO;
import com.esoft.vo.UserSubjectVO;
import com.ibm.icu.text.DecimalFormat;
import com.squareup.okhttp.logging.HttpLoggingInterceptor.Logger;
import com.esoft.dao.BaseDao;
import com.esoft.model.Attendance;
import com.esoft.model.AttendanceDetails;
import com.esoft.model.Averages;
import com.esoft.model.BaseEntity;
import com.esoft.model.Bulletin;
import com.esoft.model.CalculHoursParams;
import com.esoft.model.ChartData;
import com.esoft.model.Cico;
import com.esoft.model.Classe;
import com.esoft.model.CloseSemestreGroup;
import com.esoft.model.College;
import com.esoft.model.Company;
import com.esoft.model.Concours;
import com.esoft.model.Configuration;
import com.esoft.model.Course;
import com.esoft.model.CourseView;
import com.esoft.model.Currency;
import com.esoft.model.Cycle;
import com.esoft.model.DailyHours;
import com.esoft.model.Exam;
import com.esoft.model.ExamType;
import com.esoft.model.Grade;
import com.esoft.model.HoursCourse;
import com.esoft.model.Invoice;
import com.esoft.model.InvoiceContact;
import com.esoft.model.Level;
import com.esoft.model.LevelSubject;
import com.esoft.model.LevelSubjectPro;
import com.esoft.model.Mail;
import com.esoft.model.MarkView;
import com.esoft.model.MonthlyHours;
import com.esoft.model.News;
import com.esoft.model.OnlineRegistration;
import com.esoft.model.Parameter;
import com.esoft.model.Payment;
import com.esoft.model.PaymentCommitmentVO;
import com.esoft.model.PieChartData;
import com.esoft.model.PrerequisitWaiver;
import com.esoft.model.Proforma;
import com.esoft.model.RegistrationRequest;
import com.esoft.model.SDMessage;
import com.esoft.model.SchoolYear;
import com.esoft.model.SearchAttendance;
import com.esoft.model.SearchInvoice;
import com.esoft.model.SemestreGroup;
import com.esoft.model.Student;
import com.esoft.model.StudentAttendanceResponse;
import com.esoft.model.StudentCourse;
import com.esoft.model.StudentEnrollment;
import com.esoft.model.StudentGlobalResultRequest;
import com.esoft.model.StudentProject;
import com.esoft.model.StudentProjectCategory;
import com.esoft.model.StudentProjectCategoryVO;
import com.esoft.model.StudentProjectCollege;
import com.esoft.model.StudentProjectPhaseVO;
import com.esoft.model.StudentProjectStudentVO;
import com.esoft.model.StudentTranscript;
import com.esoft.model.StudentTuition;
import com.esoft.model.StudentTuitionVO;
import com.esoft.model.Subject;
import com.esoft.model.Teacher;
import com.esoft.model.Term;
import com.esoft.model.TermGroup;
import com.esoft.model.TermGroupSummary;
import com.esoft.model.TermResult;
import com.esoft.model.TermResultDtl;
import com.esoft.model.TermResultSummary;
import com.esoft.model.TimeSheetEntryDetail;
import com.esoft.model.Tuition;
import com.esoft.model.TuitionView;
import com.esoft.model.User;
import com.esoft.model.UserConcours;
import com.esoft.model.UserRegistrationRequest;
import com.esoft.model.UserSubject;
import com.esoft.model.YearData;
import com.esoft.model.YearSummary;
import com.esoft.model.grh.CongeHistory;
import com.esoft.model.grh.Employee;
import com.esoft.model.grh.EmployeeDocument;
import com.esoft.model.grh.EmployeeDocumentType;
import com.esoft.model.grh.GetConge;
import com.esoft.model.grh.LetterContentVo;
import com.esoft.model.grh.PaySlipHisory;
import com.esoft.model.grh.Periode;
import com.esoft.model.statistiques.CountryStats;
import com.esoft.model.statistiques.FiliereStats;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigInteger;
import java.sql.Connection;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.engine.jdbc.connections.spi.ConnectionProvider;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import com.esoft.util.Constants;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperRunManager;

@Service("baseService")
public class BaseServiceImpl implements BaseService {

	@Autowired
	@Qualifier("baseDao")
	private BaseDao baseDao;
	@Autowired
	private ResourceLoader resourceLoader;

	public BaseEntity getById(Class cl, Long id) {
		return baseDao.getById(cl, id);
	}

	@Transactional(readOnly = false)
	public void update(BaseEntity entity, User user) {
		baseDao.update(entity, user);
	}

	@Transactional(readOnly = false)
	public void save(BaseEntity entity, User user) {
		baseDao.save(entity, user);
	}

	@Transactional(readOnly = false)
	public void save(BaseEntity entity) {
		baseDao.save(entity);
	}

	@Transactional(readOnly = false)
	public void save(List<? extends BaseEntity> entities) {
		for (BaseEntity entity : entities) {
			baseDao.save(entity);
		}
	}

	public BaseEntity load(BaseEntity entity) {
		return baseDao.load(entity);

	}

	public List<BaseEntity> loadAll(Class<? extends BaseEntity> cl) {
		return baseDao.loadAll(cl);
	}

	public List<BaseEntity> loadAllOrderByColumnDesc(Class<? extends BaseEntity> cl, String stringColumn) {
		return baseDao.loadAllOrderByColumnDesc(cl, stringColumn);
	}

	public List<BaseEntity> loadAllOrderByColumnAsc(Class<? extends BaseEntity> cl, String column) {
		return baseDao.loadAllOrderByColumnAsc(cl, column);
	}

	public List<BaseEntity> loadAllOrderByDateColumnDesc(Class<? extends BaseEntity> c, String dateColumn) {
		return baseDao.loadAllOrderByDateColumnDesc(c, dateColumn);
	}

	public List<BaseEntity> loadAllOrderByDateColumnAsc(Class<? extends BaseEntity> c, String dateColumn) {
		return baseDao.loadAllOrderByDateColumnAsc(c, dateColumn);
	}

	public BaseEntity findByColumn(Class cl, String columnName, Integer columnValue) {
		return baseDao.findByColumn(cl, columnName, columnValue);
	}

	public List<BaseEntity> findByColumn(Class cl, String columnName, Short columnValue) {
		return baseDao.findByColumn(cl, columnName, columnValue);
	}

	public BaseEntity findByColumn(Class cl, String columnName, String columnValue) {
		return baseDao.findByColumn(cl, columnName, columnValue);
	}

	// 12/04/2022
	public BaseEntity findByColumn(Class cl, String columnName, Long columnValue) {
		return baseDao.findByColumn(cl, columnName, columnValue);
	}
	
	public <T> List<T> findByObjectColumn(Class<T> cl, String columnName, Object columnValue){
		return baseDao.findByObjectColumn(cl, columnName, columnValue);
	}

	// 05/05/2022
	public List<BaseEntity> findElementsByColumn(Class cl, String columnName, Boolean columnValue) {
		return baseDao.findElementsByColumn(cl, columnName, columnValue);
	}

	public List<BaseEntity> findByColumns(Class cl, List<String> columnNames, List<String> columnValues) {
		return baseDao.findByColumns(cl, columnNames, columnValues);
	}
	
	public List<BaseEntity> findByColumnsLongValues(Class cl, List<String> columnNames, List<Long> columnValues) {
		return baseDao.findByColumnsLongValues(cl, columnNames, columnValues);
	}
	
	public List<BaseEntity> findByColumnsAllValues(Class cl, List<String> columnNames, List<Object> columnValues){
		return baseDao.findByColumnsAllValues(cl, columnNames, columnValues);
	}

	public List<BaseEntity> findByColumnsLike(Class cl, List<String> columnNames, List<String> columnValues) {
		return baseDao.findByColumnsLike(cl, columnNames, columnValues);
	}

	public BaseEntity findByName(Class cl, String nom, String parentName, String parentProperty,
			String parentPropertyValue) {
		return baseDao.findByName(cl, nom, parentName, parentProperty, parentPropertyValue);
	}

	public List<BaseEntity> loadAllByParentId(Class<? extends BaseEntity> c, String parentName, String parentProperty,
			Long parentPropertyValue) {
		return baseDao.loadAllByParentId(c, parentName, parentProperty, parentPropertyValue);
	}

	public BaseEntity findByParents(Class cl, String firstParent, String firstParentName, String secondParent,
			String secondParentName) {
		return baseDao.findByParents(cl, firstParent, firstParentName, secondParent, secondParentName);
	}

	public List<BaseEntity> loadByParentsIds(Class cl, String firstParentName, Long firstParentId,
			String secondParentName, Long secondParentId) {
		return baseDao.findByParentsIds(cl, firstParentName, firstParentId, secondParentName, secondParentId);
	}

	public List<BaseEntity> loadByParentsIds(Class cl, String firstParentName, Long firstParentId,
			String secondParentName, Long secondParentId, String thirdParentName, Long thirdParentId) {
		return baseDao.findAllByParentsIds(cl, firstParentName, firstParentId, secondParentName, secondParentId,
				thirdParentName, thirdParentId);
	}

	public List<BaseEntity> findActiveByParentsIds(Class<? extends BaseEntity> c, String firstParentName,
			Long firstParentId) {
		return baseDao.findActiveByParentsIds(c, firstParentName, firstParentId);
	}

	/* Add 26032020 */
	public List<BaseEntity> findActiveByParentsIdsWihtoutStartAtAndEndsAt(Class<? extends BaseEntity> c,
			String firstParentName, Long firstParentId) {
		return baseDao.findActiveByParentsIdsWihtoutStartAtAndEndsAt(c, firstParentName, firstParentId);
	}

	/* Add 12052020 */
	public BaseEntity findActiveByParentIdWihtoutStartAtAndEndsAt(Class<? extends BaseEntity> c, String firstParentName,
			Long firstParentId) {
		return baseDao.findActiveByParentIdWihtoutStartAtAndEndsAt(c, firstParentName, firstParentId);
	}

	public List<BaseEntity> findByParentsIds(Class<? extends BaseEntity> c, String firstParentName,
			Long firstParentId) {
		return baseDao.findByParentsIds(c, firstParentName, firstParentId);
	}

	public BaseEntity findByParents(Class cl, String firstParent, Long firstParentId, String secondParent,
			Long secondParentId) {
		return baseDao.findByParents(cl, firstParent, firstParentId, secondParent, secondParentId);
	}

	/* Add 12042020 */
	public BaseEntity findByActiveParents(Class cl, String firstParent, Long firstParentId, String secondParent,
			Long secondParentId) {
		return baseDao.findByActiveParents(cl, firstParent, firstParentId, secondParent, secondParentId);
	}

	public List<User> loadAllUsers() {
		return baseDao.loadAllUsers();
	}

	public List<BaseEntity> getUsers(Class cl, String userName, String lastName, String firstName, User user) {
		return baseDao.getUsers(cl, userName, lastName, firstName, user);
	}

	public List<BaseEntity> getMenus(Class cl, String menuName) {
		return baseDao.getMenus(cl, menuName);
	}

	public List<News> getAllSortedNews() {
		// TODO Auto-generated method stub
		return baseDao.getAllSortedNews();
	}

	@Override
	public void delete(Long id, Class cl) {
		baseDao.deleteById(cl.getName(), id);
	}

	@Transactional(readOnly = false)
	public void delete(BaseEntity entity) {
		baseDao.delete(entity);
	}

	@Transactional(readOnly = false)
	public void deleteAll(List<? extends BaseEntity> entities) {
		baseDao.deleteAll(entities);
	}

	@Override
	public <T> List<BaseEntity> findByColumnValues(Class cl, String columnName, List<T> columnValues) {
		// TODO Auto-generated method stub
		return baseDao.findByColumnValues(cl, columnName, columnValues);
	}

	@Override
	public List<BaseEntity> getEntityByPropertyComparison(Class cl, String propertyName1, String propertyName2) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<BaseEntity> loadAllByColumn(Class cl, String columnName, Integer columnValue) {
		return baseDao.loadAllByColumn(cl, columnName, columnValue);
	}

	@Override
	public List<BaseEntity> loadAllByColumn(Class cl, String columnName, Long columnValue) {
		return baseDao.loadAllByColumn(cl, columnName, columnValue);
	}

	@Override
	public Configuration getConfig(String prop) {
		// TODO Auto-generated method stub
		return baseDao.getConfig(prop);
	}

	public String generateMatricule(Class cl, String firstName, String lastName, Date birthDate, Short role) {
		String mat = null;
		if (role == 7) {// this is visitor
			mat = "V";
			boolean exists = true;
			int i = 0;
			while (exists && i <= 999) {
				i++;
				if (findByColumn(Teacher.class, "matricule", "V" + String.format("%03d", i)) == null) {
					exists = false;
					mat = "V" + String.format("%03d", i);
				}
			}
		} else {

			if (lastName != null && firstName != null) {
				if (lastName.length() >= 3) {
					mat = lastName.substring(0, 3) + firstName.substring(0, 1);
				} else if (firstName.length() >= 2) {
					mat = lastName + firstName.substring(0, 2);
				} else {
					mat = lastName + firstName;
				}
				mat = mat + (birthDate.getDate() < 10 ? "0" + birthDate.getDate() : birthDate.getDate());
				mat = mat + (birthDate.getMonth() + 1 < 10 ? "0" + (birthDate.getMonth() + 1)
						: (birthDate.getMonth() + 1));
			}
			boolean exists = true;
			int i = 0;
			while (exists && i <= 99) {
				String matt = mat + (i < 10 ? "0" + i : i);
				i++;
				if (findByColumn(Teacher.class, "matricule", matt) == null
						&& findByColumn(Student.class, "matricule", matt) == null) {
					exists = false;
					mat = matt;
				}
			}
			if (exists) {

				int ii = 0;
				while (exists && ii <= 999999999) {
					String matt = mat + Utils.getRandomString(2);
					ii++;
					if (findByColumn(Teacher.class, "matricule", matt) == null
							&& findByColumn(Student.class, "matricule", matt) == null) {
						exists = false;
						mat = matt;
					}
				}
			}
		}
		return mat == null ? null : mat.toUpperCase();
	}

	public List<CourseView> getCollegeCourses(Long collegeId) {
		return baseDao.getCollegeCourses(collegeId);
	}

	public int checkStudentCollege(Long userId, Long collegeId) {
		return baseDao.checkStudentCollege(userId, collegeId);
	}

	public List<CourseView> getSubjectCourses(Long subjectId) {
		return baseDao.getSubjectCourses(subjectId);
	}

	public List<CourseView> getLevelCourses(Long levelId) {
		return baseDao.getLevelCourses(levelId);
	}

	public List<CourseView> getUserCourses(Long userId) {
		return baseDao.getUserCourses(userId);
	}
	
	public List<CourseView> getStudentsByCourse(Long courseId) {
		return baseDao.getStudentsByCourse(courseId);
	}
	
	public List<CourseView> getUserCoursesBySchoolYear(Long userId,Long schoolyearId) {
		return baseDao.getUserCoursesBySchoolYear(userId,schoolyearId);
	}

	public CourseView getOneCourseByUserAndSchoolyearAndSubject(Long userId, Long schoolyearId, Long subjectId) {
		return baseDao.getOneCourseByUserAndSchoolyearAndSubject(userId, schoolyearId, subjectId);
	}

	public List<TeamMemberVO> getTeamMembers() {
		return baseDao.getTeamMembers();
	}

	public List<CourseView> getPendingCourses(Short status, Long userId) {
		return baseDao.getPendingCourses(status, userId);
	}

	@Override
	public Long getCourseId(Long subjectId, Long classId) {
		// TODO Auto-generated method stub
		return baseDao.getCourseId(subjectId, classId);
	}

	public Long getCourseId(Exam exam) {
		return baseDao.getCourseId(exam);
	}
	
	public Long getRatioSum(Long courseId) {
		return baseDao.getRatioSum(courseId);
	}
	
	public Long getExamsByCourseAndExamtype(Long courseId, Long examTypeId) {
		return baseDao.getExamsByCourseAndExamtype(courseId,examTypeId);
	}
	
	public Long getNumberOfExamsByYearAndExamtype(Long yearId, Long examTypeId) {
		return baseDao.getNumberOfExamsByYearAndExamtype(yearId,examTypeId);
	}

	public List<Exam> findExam(String searchText) {
		return baseDao.findExam(searchText);
	}
	
	public List<Exam> findExamByTeacherId(String searchText, long teacherId) {
		return baseDao.findExamByTeacherId(searchText, teacherId);
	}

	public List<MarkView> getMarks(Long examId, Long classId) {
		return baseDao.getMarks(examId, classId);
	}

	public Grade findGrade(Double moyenne, Double maxMark) {
		// TODO Auto-generated method stub

		// ramener le resultat sur 20
		
		Double moyenneSur20 = 0.0;
		
		if (moyenne != null){
			 moyenneSur20 = moyenne * 20.0 / maxMark;
		}
		
		List<BaseEntity> grades = loadAll(Grade.class);

		for (BaseEntity grade : grades) {

			Grade grd = (Grade) grade;
			if (moyenneSur20 >= grd.getBeginRange() && moyenneSur20 <= grd.getEndRange()) {
				return grd;
			}
		}

		return null;
	}

	public Grade findGrade(List<BaseEntity> grades, Double moyenne, Integer maxMark) {
		// TODO Auto-generated method stub

		// ramener le resultat sur 20
		Double moyenneSur20 = moyenne * 20.0 / maxMark;
		
		moyenneSur20 = Math.round(moyenneSur20 * 1000.0) / 1000.0;

		// List<BaseEntity> grades = loadAll(Grade.class, school);

		for (BaseEntity grade : grades) {

			Grade grd = (Grade) grade;
			if (moyenneSur20 >= grd.getBeginRange() && moyenneSur20 <= grd.getEndRange()) {
				return grd;
			}
		}
		return null;
	}

	public List<TuitionView> getTuitions(Long schoolYearId, Long studentId, Long sEnrollmentId) {
		return baseDao.getTuitions(schoolYearId, studentId, sEnrollmentId);
	}

	public List<TuitionView> getClassTuitions(Long schoolYearId, Long classId) {
		return baseDao.getClassTuitions(schoolYearId, classId);
	}

	@Override
	public List<MarkView> getStudentMarks(Long schoolYearId, Long studentId) {
		// TODO Auto-generated method stub
		return baseDao.getStudentMarks(schoolYearId, studentId);
	}

	public List<Bulletin> getTermSummaries(SchoolYear schoolYear, Classe lClass, Term term, User currentUser) {
		return baseDao.getBulletins(schoolYear, lClass, term);
	}

	public TermResult fetchTermResults(SchoolYear schoolYear, Classe lclass, Term term) {
		// TODO Auto-generated method stub
		return baseDao.fetchTermResults(schoolYear, lclass, term);
	}

	public TermResult fetchTermResults(Course cours) {
		// TODO Auto-generated method stub
		return baseDao.fetchTermResults(cours);
	}
	
	public TermResult fetchTermResultsForStudent(Course cours,Student student) {
		// TODO Auto-generated method stub
		return baseDao.fetchTermResultsForStudent(cours, student);
	}

	public void calculateMonth(SchoolYear schoolYear, Classe lclass, Term term, User user) {

		// List<Averages> averages = baseDao.getAverages(schoolYear, lclass,
		// term);

		String sqlQuery = "DELETE FROM Averages WHERE schoolYear.id = " + schoolYear.getId() + " AND term.id = "
				+ term.getId() + " AND class_name = '" + lclass.getName().replace("'", "''") + "'";
		baseDao.executeDeleteQuery(sqlQuery);

		sqlQuery = "DELETE FROM Bulletin WHERE schoolYear.id = " + schoolYear.getId() + " AND term.id = " + term.getId()
				+ " AND class_name = '" + lclass.getName().replace("'", "''") + "'";
		baseDao.executeDeleteQuery(sqlQuery);

		sqlQuery = "SELECT  COUNT(*) FROM SENROLLMENT WHERE CLASS_ID=" + lclass.getId() + " AND SCHOOLYEAR_ID="
				+ schoolYear.getId();

		Integer nbrStudents = ((java.math.BigInteger) baseDao.executeSelectQuery(sqlQuery)).intValue();
		lclass.setNbrStudents(nbrStudents);
		baseDao.save(lclass);

		baseDao.flush();

		Map<Integer, Term> termMap = new HashMap<Integer, Term>();
		Map<Integer, Student> studentMap = new HashMap<Integer, Student>();
		Map<Integer, Teacher> teacherMap = new HashMap<Integer, Teacher>();
		Map<String, Subject> subjectMap = new HashMap<String, Subject>();
		Map<String, Course> courseMap = new HashMap<String, Course>();

		TermResult tr = fetchTermResults(schoolYear, lclass, term);
		List<Averages> allAvgs = new ArrayList<Averages>();
		if (tr != null) {
			tr.rank();
			List<TermResultSummary> rss = tr.getTermResultSmry();
			List<BaseEntity> grades = loadAll(Grade.class);

			for (TermResultSummary rs : rss) {

				Bulletin bull = new Bulletin();
				bull.setClassName(tr.getClassName());
				bull.setNbrStudent(tr.getNbrOfStudent());
				bull.setMark(rs.getMoyenne());
				bull.setStatus(AverageStatus.CREATED_UNLOCKED.getValue());

				if (termMap.get(tr.getTermId()) == null)
					termMap.put(tr.getTermId(), new Term(new Long(tr.getTermId())));
				bull.setTerm(termMap.get(tr.getTermId()));

				bull.setLevel(lclass.getLevel());
				bull.setSchoolYear(schoolYear);

				if (studentMap.get(rs.getStudentId()) == null)
					studentMap.put(rs.getStudentId(), new Student(rs.getStudentId().longValue()));
				bull.setStudent(studentMap.get(rs.getStudentId()));

				Grade ggg = findGrade(grades, rs.getMoyenne(), 20);
				bull.setGradeName(ggg == null ? null : ggg.getName());
				bull.setRankNbr(rs.getRank());

				if (bull.getMark() < 10) {
					bull.setDecision("ECHEC");
					bull.setDecisionCode(2);
				} else {
					bull.setDecision("SUCCES");
					bull.setDecisionCode(1);
				}

				baseDao.save(bull, user);

				List<TermResultDtl> trDtls = rs.getTermResultDtl();

				for (TermResultDtl trDtl : trDtls) {
					Averages avg = new Averages();
					avg.setClassName(tr.getClassName());
					avg.setSchoolYear(schoolYear);
					avg.setLevel(lclass.getLevel());
					avg.setStatus(AverageStatus.CREATED_UNLOCKED.getValue());

					if (termMap.get(tr.getTermId()) == null)
						termMap.put(tr.getTermId(), new Term(new Long(tr.getTermId())));

					avg.setTerm(termMap.get(tr.getTermId()));
					avg.setNbrStudent(tr.getNbrOfStudent());
					avg.setAverageMark(trDtl.getMoyenne());
					avg.setClassMark(trDtl.getMoyenneClasse());
					avg.setClassRatio(trDtl.getRatioClass());
					avg.setExamMark(trDtl.getMoyenneExam());
					avg.setExamRatio(trDtl.getRatioExam());
					avg.setMaxMark(trDtl.getMaxMark());

					if (subjectMap.get(trDtl.getSubjectName()) == null)
						subjectMap.put(trDtl.getSubjectName(),
								(Subject) baseDao.findByColumn(Subject.class, "name", trDtl.getSubjectName()));
					avg.setSubject(subjectMap.get(trDtl.getSubjectName()));

					if (teacherMap.get(trDtl.getTeacherId()) == null)
						teacherMap.put(trDtl.getTeacherId(), new Teacher(trDtl.getTeacherId().longValue()));
					avg.setTeacher(teacherMap.get(trDtl.getTeacherId()));

					if (studentMap.get(rs.getStudentId()) == null)
						studentMap.put(rs.getStudentId(), new Student(rs.getStudentId().longValue()));
					avg.setStudent(studentMap.get(rs.getStudentId()));

					if (courseMap.get(tr.getClassName() + trDtl.getSubjectName()) == null)
						courseMap.put(tr.getClassName() + trDtl.getSubjectName(), (Course) findByParents(Course.class,
								"classe", tr.getClassName(), "subject", trDtl.getSubjectName()));
					Course course = courseMap.get(tr.getClassName() + trDtl.getSubjectName());
					if (course != null) {
						avg.setSubjectGroup(course.getCourseGroupeCode().getName());
						avg.setCredit(course.getCredit());
					}

					Grade gg = findGrade(grades, trDtl.getMoyenne(), trDtl.getMaxMark());
					avg.setGradeName(gg == null ? null : gg.getName());

					allAvgs.add(avg);
					// baseDao.save(avg, user);
				}

			}

		}
		Collections.sort(allAvgs);
		int rank = 1;
		String subject = "";
		for (Averages avg : allAvgs) {

			if (!avg.getSubject().getName().equals(subject)) {
				rank = 1;
			}
			avg.setRankNbr(rank++);
			baseDao.save(avg, user);
			subject = avg.getSubject().getName();
		}
	}

	public void calculateSemester(SchoolYear schoolYear, Classe lclass, TermGroup termGroup, User user) {

		String sqlQuery = "DELETE FROM TermGroupSummary WHERE schoolYear.id = " + schoolYear.getId()
				+ " AND termGroup.id = " + termGroup.getId() + " AND class_name = '"
				+ lclass.getName().replace("'", "''") + "'";
		baseDao.executeDeleteQuery(sqlQuery);
		baseDao.flush();

		List<Bulletin> bulletins = baseDao.getAllBulletins(schoolYear, termGroup, lclass.getName());

		Map<Long, Level> levelMap = new HashMap<Long, Level>();
		Map<Long, Student> studentMap = new HashMap<Long, Student>();

		Long preStud = 0L;
		TermGroupSummary ySmry = null;
		int nbrTerm = 0;
		List<TermGroupSummary> ySmries = new ArrayList<TermGroupSummary>();
		for (Bulletin bul : bulletins) {

			if (!(bul.getStudentId().toString().equals(preStud.toString()))) {

				nbrTerm = 0;

				ySmry = new TermGroupSummary();
				ySmry.setClassName(bul.getClassName());
				ySmry.setNbrStudent(bul.getNbrStudent());
				ySmry.setSchoolYear(schoolYear);

				if (levelMap.get(bul.getLevelId()) == null)
					levelMap.put(bul.getLevelId(), new Level(bul.getLevelId()));

				ySmry.setLevel(levelMap.get(bul.getLevelId()));
				ySmry.setStatus(AverageStatus.CREATED_UNLOCKED.getValue());

				if (studentMap.get(bul.getStudentId()) == null)
					studentMap.put(bul.getStudentId(), new Student(bul.getStudentId()));

				ySmry.setStudent(studentMap.get(bul.getStudentId()));
				ySmry.setMark(bul.getMark());
				ySmries.add(ySmry);
				nbrTerm++;
			} else {
				ySmry.setMark(ySmry.getMark() + bul.getMark());
				nbrTerm++;
			}

			if (ySmry != null) {
				ySmry.setNbrTerms(nbrTerm);
			}

			preStud = bul.getStudentId();
		}
		Collections.sort(ySmries);
		int r = 1;
		List<BaseEntity> grades = loadAll(Grade.class);
		for (TermGroupSummary smry : ySmries) {
			smry.setMark(smry.getMark() / smry.getNbrTerms());
			Grade gg = findGrade(grades, smry.getMark(), 20);
			smry.setGradeName(gg == null ? null : gg.getName());
			if (smry.getMark() < 10) {
				smry.setDecision("ECHEC");
				smry.setDecisionCode(2);
			} else {
				smry.setDecision("SUCCES");
				smry.setDecisionCode(1);
			}
			smry.setRankNbr(r++);
			smry.setTermGroup(termGroup);
			baseDao.save(smry, user);
		}

		// baseDao.save(ySmries, currentUser);
	}

	public void calculateYear(SchoolYear schoolYear, Classe lclass, User user) {

		String sqlQuery = "DELETE FROM YearSummary WHERE schoolYear.id = " + schoolYear.getId();

		if (StringUtils.isNotEmpty(lclass.getName())) {
			sqlQuery += (" AND class_name = '" + lclass.getName().replace("'", "''") + "'");
		}

		baseDao.executeDeleteQuery(sqlQuery);
		baseDao.flush();

		List<Bulletin> bulletins = baseDao.getAllBulletins(schoolYear, lclass.getName());

		Map<Long, Level> levelMap = new HashMap<Long, Level>();
		Map<Long, Student> studentMap = new HashMap<Long, Student>();

		Long preStud = 0L;
		YearSummary ySmry = null;
		int nbrTerm = 0;
		List<YearSummary> ySmries = new ArrayList<YearSummary>();
		for (Bulletin bul : bulletins) {

			if (!(bul.getStudentId().toString().equals(preStud.toString()))) {
				nbrTerm = 0;

				ySmry = new YearSummary();
				ySmry.setClassName(bul.getClassName());
				ySmry.setNbrStudent(bul.getNbrStudent());
				ySmry.setSchoolYear(schoolYear);

				if (levelMap.get(bul.getLevelId()) == null)
					levelMap.put(bul.getLevelId(), new Level(bul.getLevelId()));

				ySmry.setLevel(levelMap.get(bul.getLevelId()));
				ySmry.setStatus(AverageStatus.CREATED_UNLOCKED.getValue());

				if (studentMap.get(bul.getStudentId()) == null)
					studentMap.put(bul.getStudentId(), new Student(bul.getStudentId()));

				ySmry.setStudent(studentMap.get(bul.getStudentId()));
				ySmry.setMark(bul.getMark());
				ySmries.add(ySmry);
				nbrTerm++;
			} else {
				ySmry.setMark(ySmry.getMark() + bul.getMark());
				nbrTerm++;
			}
			if (ySmry != null) {
				ySmry.setNbrTerms(nbrTerm);
			}
			preStud = bul.getStudentId();
		}
		Collections.sort(ySmries);
		int r = 1;
		List<BaseEntity> grades = loadAll(Grade.class);

		for (YearSummary smry : ySmries) {
			smry.setMark(smry.getMark() / smry.getNbrTerms());
			Grade gg = findGrade(grades, smry.getMark(), 20);
			smry.setGradeName(gg == null ? null : gg.getName());
			if (smry.getMark() < 10) {
				smry.setDecision("ECHEC");
				smry.setDecisionCode(2);
			} else {
				smry.setDecision("SUCCES");
				smry.setDecisionCode(1);
			}
			smry.setRankNbr(r++);
			baseDao.save(smry, user);
		}

	}

	public void lockUnlockResults(SchoolYear schoolYear, Classe lclass, Term term, User currentUser) {

		List<Averages> averages = baseDao.getAverages(schoolYear, lclass, term);

		for (Averages avg : averages) {
			if (avg.getStatus().equals(AverageStatus.CREATED_LOCKED.getValue())) {
				avg.setStatus(AverageStatus.CREATED_UNLOCKED.getValue());
				baseDao.update(avg, currentUser);
			} else if (avg.getStatus().equals(AverageStatus.CREATED_UNLOCKED.getValue())) {
				avg.setStatus(AverageStatus.CREATED_LOCKED.getValue());
				baseDao.update(avg, currentUser);
			} else if (avg.getStatus().equals(AverageStatus.PUBLISHED_LOCKED.getValue())) {
				avg.setStatus(AverageStatus.PUBLISHED_UNLOCKED.getValue());
				baseDao.update(avg, currentUser);
			} else if (avg.getStatus().equals(AverageStatus.PUBLISHED_UNLOCKED.getValue())) {
				avg.setStatus(AverageStatus.PUBLISHED_LOCKED.getValue());
				baseDao.update(avg, currentUser);
			}
		}

		List<Bulletin> bulls = baseDao.getBulletins(schoolYear, lclass, term);

		for (Bulletin bull : bulls) {
			if (bull.getStatus().equals(AverageStatus.CREATED_LOCKED.getValue())) {
				bull.setStatus(AverageStatus.CREATED_UNLOCKED.getValue());
				baseDao.update(bull, currentUser);
			} else if (bull.getStatus().equals(AverageStatus.CREATED_UNLOCKED.getValue())) {
				bull.setStatus(AverageStatus.CREATED_LOCKED.getValue());
				baseDao.update(bull, currentUser);
			} else if (bull.getStatus().equals(AverageStatus.PUBLISHED_LOCKED.getValue())) {
				bull.setStatus(AverageStatus.PUBLISHED_UNLOCKED.getValue());
				baseDao.update(bull, currentUser);
			} else if (bull.getStatus().equals(AverageStatus.PUBLISHED_UNLOCKED.getValue())) {
				bull.setStatus(AverageStatus.PUBLISHED_LOCKED.getValue());
				baseDao.update(bull, currentUser);
			}
		}
	}

	public void publishResults(SchoolYear schoolYear, Classe lclass, Term term, User currentUser) {

		List<Averages> averages = baseDao.getAverages(schoolYear, lclass, term);

		for (Averages avg : averages) {
			if (avg.getStatus().equals(AverageStatus.CREATED_LOCKED.getValue())) {
				avg.setStatus(AverageStatus.PUBLISHED_LOCKED.getValue());
				baseDao.update(avg, currentUser);
			} else if (avg.getStatus().equals(AverageStatus.CREATED_UNLOCKED.getValue())) {
				avg.setStatus(AverageStatus.PUBLISHED_UNLOCKED.getValue());
				baseDao.update(avg, currentUser);
			}
		}

		List<Bulletin> bulls = baseDao.getBulletins(schoolYear, lclass, term);

		for (Bulletin bull : bulls) {
			if (bull.getStatus().equals(AverageStatus.CREATED_LOCKED.getValue())) {
				bull.setStatus(AverageStatus.PUBLISHED_LOCKED.getValue());
				baseDao.update(bull, currentUser);
			} else if (bull.getStatus().equals(AverageStatus.CREATED_UNLOCKED.getValue())) {
				bull.setStatus(AverageStatus.PUBLISHED_UNLOCKED.getValue());
				baseDao.update(bull, currentUser);
			}
		}

	}
	/*
	public @ResponseBody String createReport(@RequestBody RunReportVO runReport) {
		try {
			System.out.println(runReport.getReportName());
			Resource resource = resourceLoader
					.getResource("classpath:/reports/" + runReport.getReportName() + ".jasper");

			InputStream reportStream = resource.getInputStream();

			Map parameters = new HashMap();

			if (runReport.getParameters() != null)
				for (Parameter p : runReport.getParameters()) {
					if (p.getName().contains("Id")) {
						parameters.put(p.getName(), Long.parseLong(p.getValue()));
					} else {
						System.out.println(p.getName() + " " + p.getValue());
						parameters.put(p.getName(), p.getValue());
					}
				}
			parameters.put("SUBREPORT_DIR", resourceLoader.getResource("classpath:/reports").getFile().getAbsolutePath()
					+ java.io.File.separator);
			// this is for some reports needing pictures.

			parameters.put("USER_IMAGE_DIR", Constants.PIC_FOLDER + java.io.File.separator + "assets"
					+ java.io.File.separator + "images" + java.io.File.separator + "user" + java.io.File.separator);

			parameters.put("REPORT_LOCALE", Constants.LOCALE);

			OutputStream ouputStream = new ByteArrayOutputStream();

			Connection c = baseDao.getCurrentSessionFactory().getSessionFactoryOptions().getServiceRegistry()
					.getService(ConnectionProvider.class).getConnection();

			byte[] reportBytes = JasperRunManager.runReportToPdf(reportStream, parameters, c);

			String reportName = runReport.getReportName() + "_" + System.currentTimeMillis() + ".pdf";

			FileOutputStream fileOuputStream = new FileOutputStream(Constants.REPORT_RESULT_FOLDER + reportName);
			fileOuputStream.write(reportBytes);

			return reportName;

		} catch (JRException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}
	 */
	
	
	public @ResponseBody String createReport(@RequestBody RunReportVO runReport) {
	    try {
	        System.out.println(runReport.getReportName());
	        Resource resource = resourceLoader
	                .getResource("classpath:/reports/" + runReport.getReportName() + ".jasper");

	        InputStream reportStream = resource.getInputStream();

	        Map<String, Object> parameters = new HashMap<>();

	        if (runReport.getParameters() != null) {
	            for (Parameter p : runReport.getParameters()) {
	                if (p.getName().contains("Id")) {
	                    parameters.put(p.getName(), Long.parseLong(p.getValue()));
	                } else {
	                    System.out.println(p.getName() + " " + p.getValue());
	                    parameters.put(p.getName(), p.getValue());
	                }
	            }
	        }

	        parameters.put("SUBREPORT_DIR", resourceLoader.getResource("classpath:/reports")
	                .getFile().getAbsolutePath() + File.separator);
	        parameters.put("USER_IMAGE_DIR", Constants.PIC_FOLDER + File.separator + "assets" + File.separator + "images"
	                + File.separator + "user" + File.separator);
	        parameters.put("REPORT_LOCALE", Constants.LOCALE);

	        Connection c = baseDao.getCurrentSessionFactory().getSessionFactoryOptions()
	                .getServiceRegistry().getService(ConnectionProvider.class).getConnection();

	        
	        JasperPrint jasperPrint = JasperFillManager.fillReport(reportStream, parameters, c);

	        
	        if (jasperPrint.getPages() == null || jasperPrint.getPages().isEmpty()) {
	            return null;
	        }

	        byte[] reportBytes = JasperExportManager.exportReportToPdf(jasperPrint);

	        String reportName = runReport.getReportName() + "_" + System.currentTimeMillis() + ".pdf";
	        FileOutputStream fileOuputStream = new FileOutputStream(Constants.REPORT_RESULT_FOLDER + reportName);
	        fileOuputStream.write(reportBytes);
	        fileOuputStream.close();

	        return reportName;

	    } catch (JRException | SQLException | IOException e) {
	        e.printStackTrace();
	        return null;
	    }
	}

	public List<String> getParameterNames(String reportFileName) {

		// return Arrays.asList("Name", "Status");

		List<String> parameterNames = new ArrayList<String>();
		String reportName = null;
		Map<String, String> parameterValueMap = new HashMap<String, String>();
		Map<String, String> parameterClassMap = new HashMap<String, String>();

		try {
			Resource resource = resourceLoader.getResource("classpath:/reports/" + reportFileName + ".jrxml");
			InputStream reportStream = resource.getInputStream();

			DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
			DocumentBuilder db = dbf.newDocumentBuilder();
			Document doc = db.parse(reportStream);
			doc.getDocumentElement().normalize();
			NodeList nodeLst = doc.getElementsByTagName("parameter");

			NodeList headerLst = doc.getElementsByTagName("jasperReport");
			for (int s = 0; s < headerLst.getLength(); s++) {
				Node fstNode = headerLst.item(s);
				if (fstNode.getNodeType() == Node.ELEMENT_NODE) {
					Element parameterElmnt = (Element) fstNode;
					reportName = parameterElmnt.getAttribute("name");
				}
			}

			for (int s = 0; s < nodeLst.getLength(); s++) {

				Node fstNode = nodeLst.item(s);

				if (fstNode.getNodeType() == Node.ELEMENT_NODE) {

					Element parameterElmnt = (Element) fstNode;
					String parameterName = parameterElmnt.getAttribute("name");
					String parameterClassName = parameterElmnt.getAttribute("class");

					if (parameterName != null) {
						if (parameterName.equalsIgnoreCase("SUBREPORT_DIR"))
							parameterValueMap.put(parameterName, parameterName);
						else
							parameterNames.add(parameterName);
						parameterClassMap.put(parameterName, parameterClassName);
					}
				}

			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return parameterNames;
	}

	public List<Object[]> getReportParameterValues(String sql) {
		return baseDao.getReportParameterValues(sql);
	}

	public List<ResultSummaryVO> getAllBulletins(SchoolYear schoolYear, Term term, String className,
			TermGroup termGroup, Long studentId) {
		return baseDao.getAllBulletins(schoolYear, term, className, termGroup, studentId);
	}

	public List<AverageVO> getAveragesVOs(Long schoolYearId, String className, Long termId, Long studentId) {
		return baseDao.getAveragesVOs(schoolYearId, className, termId, studentId);
	}

	public List<ResultSummaryVO> getAllTermGroupSummarys(SchoolYear schoolYear, TermGroup termGroup, String className) {
		return baseDao.getAllTermGroupSummarys(schoolYear, termGroup, className);
	}

	public List<ResultSummaryVO> getAllYearSummarys(SchoolYear schoolYear, String className) {
		return baseDao.getAllYearSummarys(schoolYear, className);
	}

	public ChartData getSessionChart() {
		return baseDao.getSessionChart();
	}

	public ChartData getMarkProgress(SchoolYear schoolYear, Long studentId) {
		return baseDao.getMarkProgress(schoolYear, studentId);
	}

	@Override
	public ChartData getAvgProgress(Long id) {
		// TODO Auto-generated method stub
		return baseDao.getAvgProgress(id);
	}

	@Override
	public ChartData getPaymentGraph(SchoolYear schoolYear) {
		// TODO Auto-generated method stub
		return baseDao.getPaymentGraph(schoolYear);
	}

	@Override
	public ChartData getPaymentGraphTotal(SchoolYear schoolYear) {
		// TODO Auto-generated method stub
		return baseDao.getPaymentGraphTotal(schoolYear);
	}

	public List<TuitionView> getTuitionList(Long schoolYearId, Long studentId) {
		return baseDao.getTuitionList(schoolYearId, studentId);
	}

	public PieChartData getInscriptionChart(long cycleId) {
		return baseDao.getInscriptionChart(cycleId);
	}

	public PieChartData getInscriptioLevelChart(long cycleId) {
		return baseDao.getInscriptioLevelChart(cycleId);
	}

	public PieChartData getInscriptionCountryChart(long cycleId) {
		return baseDao.getInscriptionCountryChart(cycleId);
	}

	public List<SubjectLevelVO> getSubjectLevels() {
		return baseDao.getSubjectLevels();
	}

	@Override
	public List<OnlineRegistration> getOnlineRegistrationsByType(String theType, String theValue, long cycleId) {
		// TODO Auto-generated method stub
		return baseDao.getOnlineRegistrationsByType(theType, theValue, cycleId);
	}

	public int getMaxRank(Long subjectId, Long levelId) {
		return baseDao.getMaxRank(subjectId, levelId);
	}

	@Override
	public String getEMails(Mail amail, int email) {
		// TODO Auto-generated method stub
		return baseDao.getEMails(amail, email);
	}

	public Classe getUserClasse(User user) {
		return baseDao.getUserClasse(user);
	}

	@Override
	public List<Course> searchCourse(String searchText) {
		// TODO Auto-generated method stub
		return baseDao.searchCourse(searchText);
	}

	// Ferdinand

	public List<Subject> searchSubject(String searchText) {
		// TODO Auto-generated method stub
		return baseDao.searchSubject(searchText);
	}

	public List<StudentTuitionVO> getPaymentDue(int reminderType) {
		return baseDao.getPaymentDue(reminderType);
	}

	public Currency getBaseCurrency() {
		Currency curr = null;
		List<Currency> currs = (List) loadAll(Currency.class);
		for (Currency c : currs) {
			if (c.getMain() == 1) {
				curr = c;
				break;
			}
		}

		return curr;
	}

	public void updateStudentTuitionLatestRemindDate(List<StudentTuitionVO> studentTuitions, int reminderType) {
		this.baseDao.updateStudentTuitionLatestRemindDate(studentTuitions, reminderType);
	}

	@Override
	public List<TeamMemberVO> getTeamMembers(Long dept) {
		// TODO Auto-generated method stub
		return baseDao.getTeamMembers(dept);
	}

	public SchoolYear getCurrentSchoolYear() {
		return baseDao.getCurrentSchoolYear();
	}

	@Override
	public SchoolYear getLatestSchoolYear(String matricule) {
		return baseDao.getLatestSchoolYear(matricule);
	}

	public List<SDMessage> getSDMessages(Long userId, int period, Integer msgType) {
		return baseDao.getSDMessages(userId, period, msgType);
	}

	public Integer countSDMessages(Long userId, int period) {
		return baseDao.countSDMessages(userId, period);
	}

	public String countSDMessagesByType(Long userId, int period) {
		return baseDao.countSDMessagesByType(userId, period);
	}

	public List<SDMessage> getSentSDMessages(Long userId, int period) {
		return baseDao.getSentSDMessages(userId, period);
	}

	public void saveStudentCourse(StudentCourse studentCourse) throws Exception {

		if (!loadByParentsIds(PrerequisitWaiver.class, "student", studentCourse.getStudent().getId(), "subject",
				studentCourse.getCourse().getSubject().getId()).isEmpty()) {
			this.save(studentCourse);

			StudentTuition studentTuition = new StudentTuition(studentCourse);
			this.save(studentTuition);
		} else {
			throw new Exception("Vous manquez de pre-requis pour prendre ce cours.");
		}
	}
	
	@Transactional(readOnly = false)
	public void deleteAvgByStCourse(StudentCourse st){
		
	    if (st == null || st.getCourse() == null || st.getStudent() == null) {
	        throw new IllegalArgumentException("StudentCourse or its dependencies cannot be null");
	    }
		
		String sqlQuery = "DELETE FROM Averages WHERE SCHOOLYEAR_ID = " + st.getCourse().getSchoolYear().getId()
				+ " AND TERM_ID = " + st.getCourse().getTerm().getId() + " AND SUBJECT_ID=" + st.getCourse().getSubject().getId()
				+ " AND COURSE_ID=" + st.getCourse().getId() + " AND STUDENT_ID="+ st.getStudent().getId();
		

		baseDao.executeDeleteQuery(sqlQuery);
		
		baseDao.flush();
		
	}

	@Transactional(readOnly = false)
	public void calculateCourseAvg(Course cours) {
		// String subjectCode = cours.getCourseGroupeCode().getName();

		// List<Averages> averages = baseDao.getAverages(schoolYear, lclass,
		// term);

		// String sqlQuery = "DELETE FROM Averages WHERE schoolYear.id = " +
		// cours.getSchoolYear().getId()
		// + " AND term.id = " + cours.getTerm().getId() + " AND className = '"
		// + cours.getClasse().getName().replace("'", "''") + "'" + " AND
		// teacher.id=" + cours.getTeacher().getId()
		// + " AND subject.id=" + cours.getSubject().getId() + " AND courseId="
		// + cours.getId();
		// String sqlQuery = "DELETE FROM AVERAGES WHERE SCHOOLYEAR_ID = " +
		// cours.getSchoolYear().getId()
		// + " AND TERM_ID = " + cours.getTerm().getId() + " AND SUBJECT_ID=" +
		// cours.getSubject().getId()
		// + " AND COURSE_ID=" + cours.getId();
		String sqlQuery = "DELETE FROM Averages WHERE SCHOOLYEAR_ID = " + cours.getSchoolYear().getId()
				+ " AND TERM_ID = " + cours.getTerm().getId() + " AND SUBJECT_ID=" + cours.getSubject().getId()
				+ " AND COURSE_ID=" + cours.getId();

		baseDao.executeDeleteQuery(sqlQuery);
		/*
		 * sqlQuery = "DELETE FROM Bulletin WHERE schoolYear.id = " +
		 * cours.getSchoolYear().getId() + " AND term.id = " +
		 * cours.getTerm().getId() + " AND className = '" +
		 * cours.getClasse().getName().replace("'", "''") + "'" +
		 * " AND teacher.id=" + cours.getTeacher().getId() + " AND subject.id="
		 * + cours.getSubject().getId(); baseDao.executeDeleteQuery(sqlQuery);
		 */
		baseDao.flush();
		User user = (User) baseDao.getById(User.class, cours.getModifiedBy());

		Map<Integer, Term> termMap = new HashMap<Integer, Term>();
		Map<Integer, Student> studentMap = new HashMap<Integer, Student>();
		Map<Integer, Teacher> teacherMap = new HashMap<Integer, Teacher>();
		Map<String, Subject> subjectMap = new HashMap<String, Subject>();
		Map<String, Course> courseMap = new HashMap<String, Course>();
		
		TermResult tr = fetchTermResults(cours);
		System.out.println("system tr : " + tr);
		List<Averages> allAvgs = new ArrayList<Averages>();
		if (tr != null) {
			tr.rank();
			List<TermResultSummary> rss = tr.getTermResultSmry();
			List<BaseEntity> grades = loadAll(Grade.class);

			for (TermResultSummary rs : rss) {

				List<TermResultDtl> trDtls = rs.getTermResultDtl();

				for (TermResultDtl trDtl : trDtls) {
					Averages avg = new Averages();
					avg.setClassName(tr.getClassName());
					avg.setSchoolYear(cours.getSchoolYear());
					avg.setCredit(cours.getCredit());
					avg.setLevel(cours.getClasse().getLevel());
					avg.setStatus(AverageStatus.CREATED_UNLOCKED.getValue());

					if (termMap.get(tr.getTermId()) == null)
						termMap.put(tr.getTermId(), new Term(new Long(tr.getTermId())));

					avg.setTerm(termMap.get(tr.getTermId()));
					avg.setNbrStudent(tr.getNbrOfStudent());
					System.out.println("tr.getNbrOfStudent() : " + tr.getNbrOfStudent());
					avg.setAverageMark(trDtl.getMoyenne());
					avg.setClassMark(trDtl.getMoyenneClasse());
					System.out.println("trDtl.getRatioClass() : "+trDtl.getRatioClass());
					avg.setClassRatio(trDtl.getRatioClass());
					avg.setExamMark(trDtl.getMoyenneExam());
					System.out.println("trDtl.getMoyenneExam() : "+trDtl.getMoyenneExam());
					avg.setExamRatio(trDtl.getRatioExam());
					avg.setMaxMark(trDtl.getMaxMark());

					if (subjectMap.get(trDtl.getSubjectName()) == null)
						subjectMap.put(trDtl.getSubjectName(),
								(Subject) baseDao.findByColumn(Subject.class, "name", trDtl.getSubjectName()));
					avg.setSubject(subjectMap.get(trDtl.getSubjectName()));

					if (teacherMap.get(trDtl.getTeacherId()) == null)
						teacherMap.put(trDtl.getTeacherId(), new Teacher(trDtl.getTeacherId().longValue()));
					avg.setTeacher(teacherMap.get(trDtl.getTeacherId()));

					if (studentMap.get(rs.getStudentId()) == null)
						studentMap.put(rs.getStudentId(), new Student(rs.getStudentId().longValue()));
					avg.setStudent(studentMap.get(rs.getStudentId()));

					if (courseMap.get(tr.getClassName() + trDtl.getSubjectName()) == null)
						courseMap.put(tr.getClassName() + trDtl.getSubjectName(), (Course) findByParents(Course.class,
								"classe", tr.getClassName(), "subject", trDtl.getSubjectName()));
					Course course = courseMap.get(tr.getClassName() + trDtl.getSubjectName());
					if (course != null)
						if (cours.getCourseGroupeCode() != null) {

							avg.setSubjectGroup(cours.getCourseGroupeCode().getName());
						}

						else
							avg.setSubjectGroup("Fondamentale");

					Grade gg = findGrade(grades, trDtl.getMoyenne(), trDtl.getMaxMark());
					avg.setGradeName(gg == null ? null : gg.getName());
					allAvgs.add(avg);
					avg.setCourseId(cours.getId());
					updateStudentCourse(cours, avg);
				}

			}

		}
		Collections.sort(allAvgs);
		int rank = 1;
		String subject = "";
		for (Averages avg : allAvgs) {

			if (!avg.getSubject().getName().equals(subject)) {
				rank = 1;
			}
			avg.setRankNbr(rank++);

			baseDao.save(avg, user);
			System.out.println("Hello " + avg.getSubjectGroup());
			System.out.println(avg);
			subject = avg.getSubject().getName();
		}
	}
	
	
	@Transactional(readOnly = false)
	public void calculateStudentCourseAvg(Course cours, Student student) {
	    if (cours == null || student == null) {
	        throw new IllegalArgumentException("cours et student ne doivent pas être null");
	    }

	    try {
	        // 1️⃣ Supprimer les anciennes moyennes
	        String sqlDelete = "DELETE FROM Averages WHERE SCHOOLYEAR_ID = " + cours.getSchoolYear().getId()
	                + " AND TERM_ID = " + cours.getTerm().getId()
	                + " AND SUBJECT_ID = " + cours.getSubject().getId()
	                + " AND COURSE_ID = " + cours.getId()
	                + " AND STUDENT_ID = " + student.getId();
	        baseDao.executeDeleteQuery(sqlDelete);
	        baseDao.flush();

	        // 2️⃣ Calculer le TermResult uniquement pour cet étudiant
	        TermResult tr = fetchTermResultsForStudent(cours, student);
	        if (tr == null || tr.getTermResultSmry().isEmpty()) {
	            System.out.println("Aucun TermResult trouvé pour l'étudiant " + student.getId());
	            return;
	        }

	        List<BaseEntity> grades = loadAll(Grade.class);
	        TermResultSummary summary = tr.getTermResultSmry().get(0); // un seul étudiant
	        List<TermResultDtl> trDtls = summary.getTermResultDtl();

	        for (TermResultDtl trDtl : trDtls) {
	            Averages avg = new Averages();
	            avg.setClassName(tr.getClassName());
	            avg.setSchoolYear(cours.getSchoolYear());
	            avg.setCredit(cours.getCredit());
	            avg.setLevel(cours.getClasse().getLevel());
	            avg.setStatus(AverageStatus.CREATED_UNLOCKED.getValue());

	            avg.setTerm(new Term(Long.valueOf(tr.getTermId())));
	            avg.setNbrStudent(1);
	            avg.setAverageMark(trDtl.getMoyenne());
	            avg.setClassMark(trDtl.getMoyenneClasse());
	            avg.setClassRatio(trDtl.getRatioClass());
	            avg.setExamMark(trDtl.getMoyenneExam());
	            avg.setExamRatio(trDtl.getRatioExam());
	            avg.setMaxMark(trDtl.getMaxMark());

	            Subject subject = (Subject) baseDao.findByColumn(Subject.class, "name", trDtl.getSubjectName());
	            avg.setSubject(subject);

	            avg.setTeacher(new Teacher(trDtl.getTeacherId().longValue()));
	            avg.setStudent(student);
	            avg.setCourseId(cours.getId());
	            avg.setSubjectGroup(
	                    cours.getCourseGroupeCode() != null ? cours.getCourseGroupeCode().getName() : "Fondamentale");

	            Grade gg = findGrade(grades, trDtl.getMoyenne(), trDtl.getMaxMark());
	            avg.setGradeName(gg == null ? null : gg.getName());

	            User user = (User) baseDao.getById(User.class, cours.getModifiedBy());
	            baseDao.save(avg, user);

	            // Met à jour le StudentCourse selon le résultat
	            updateStudentCourse(cours, avg);
	        }

	    } catch (Exception e) {
	        System.out.println("Erreur calculateStudentCourseAvg pour courseId=" + cours.getId() + " studentId=" + student.getId());
	        throw new RuntimeException("Erreur lors du calcul de la moyenne pour un étudiant : " + e.getMessage(), e);
	    }
	}



	private void updateStudentCourse(Course cours, Averages avg) {
		List<StudentCourse> scs = (List) loadByParentsIds(StudentCourse.class, "course", cours.getId(), "student",
				avg.getStudent().getId());
		for (StudentCourse sc : scs) {
			if (sc.getStatus() != 2) {// abandon
				if (avg.getAverageMark() * 20.0 / avg.getMaxMark() >= 10) {
					sc.setStatus((short) 3);// success
				} else {
					sc.setStatus((short) 4);// failure
				}
				baseDao.save(sc);
			}
		}
	}

	@Override
	public void createRattrapageGrades(Exam exam, Course course) {
		// TODO Auto-generated method stub
		baseDao.createRattrapageGrades(exam, course);
	}
	
	@Override
	public void createRattrapageGradeForStudent(Exam exam, Course course, Student student, Long studentCourseId) {
		// TODO Auto-generated method stub
		baseDao.createRattrapageGradeForStudent(exam, course, student, studentCourseId);
	}
	
	public void deleteMarksByExamAndStudentCourse(Long examId, Long studentCourseId) {
		baseDao.deleteMarksByExamAndStudentCourse(examId, studentCourseId);
	}

	public Double invoiceDetailTotalCost(Double pu, Short qt, Double disc) {
		Double result = 0.0;
		result = pu * qt * (1 - (disc / 100));
		return result;
	}
	/*
	 * public String generateInvoiceNumber(List<String> numbers){ int year =
	 * LocalDate.now().getYear(); int currentYearPart = 19; DateTimeFormatter f
	 * = DateTimeFormatter.ofPattern("yy"); int month =
	 * LocalDate.now().getMonthValue(); int day =
	 * LocalDate.now().getDayOfMonth(); LocalDate date = LocalDate.of(year,
	 * month, day); String yearPart = f.format(date); DecimalFormat df = new
	 * DecimalFormat("0000"); List<Integer> lt = new LinkedList<Integer>(); int
	 * max = 0; if(numbers != null && numbers.size() >0){ int nb = 0; for(int
	 * i=0;i<numbers.size();i++ ){
	 * 
	 * if(numbers.get(i) != null){ String[] str = numbers.get(i).split("/");
	 * //vérifions que le premier élément du tableau str est un nombre
	 * 
	 * boolean isNumeric = str[0].chars().allMatch( Character::isDigit );
	 * if(isNumeric){ nb = Integer.parseInt(str[0]); lt.add(nb) ; } lt.add(0); }
	 * lt.add(0); } for(Integer i: lt){ if((int)i > max) max = (int)i; }
	 * 
	 * } else max = 0; if(Integer.parseInt(yearPart) != currentYearPart) max =
	 * 0; max = max+1; String s = df.format(max); String invoiceNumber = s + "/"
	 * +yearPart+"/"+"DC-DG"; return invoiceNumber; }
	 */

	/*
	 * Ferdinand public String generateInvoiceNumber() { List<String> numbers =
	 * baseDao.getInvoiceNumbers(); int year = LocalDate.now().getYear(); int
	 * currentYearPart = 19; DateTimeFormatter f =
	 * DateTimeFormatter.ofPattern("yy"); int month =
	 * LocalDate.now().getMonthValue(); int day =
	 * LocalDate.now().getDayOfMonth(); LocalDate date = LocalDate.of(year,
	 * month, day); String yearPart = f.format(date); DecimalFormat df = new
	 * DecimalFormat("0000"); List<Integer> lt = new LinkedList<Integer>(); int
	 * max = 0; if (numbers != null && numbers.size() > 0) { int nb = 0; for
	 * (int i = 0; i < numbers.size(); i++) {
	 * 
	 * if (numbers.get(i) != null) { String[] str = numbers.get(i).split("/");
	 * // vérifions que le premier élément du tableau str est un nombre
	 * 
	 * boolean isNumeric = str[0].chars().allMatch(Character::isDigit); if
	 * (isNumeric) { nb = Integer.parseInt(str[0]); lt.add(nb); } lt.add(0); }
	 * lt.add(0); } for (Integer i : lt) { if ((int) i > max) max = (int) i; }
	 * 
	 * } else max = 0; if (Integer.parseInt(yearPart) != currentYearPart) max =
	 * 0; max = max + 1; String s = df.format(max); String invoiceNumber = s +
	 * "/" + yearPart + "/" + "DC-DG"; return invoiceNumber; }
	 */

	public String generateInvoiceNumber() {
		/*
		 * Adébayor 23012020 List<String> numbers = baseDao.getInvoiceNumbers();
		 */

		int year = LocalDate.now().getYear();

		/*
		 * Adébayor 23012020 int currentYearPart = 19;
		 */
		int currentYearPart = 20;
		List<String> numbers = baseDao.getInvoiceNumbers(currentYearPart);

		DateTimeFormatter f = DateTimeFormatter.ofPattern("yy");
		int month = LocalDate.now().getMonthValue();
		int day = LocalDate.now().getDayOfMonth();
		LocalDate date = LocalDate.of(year, month, day);
		String yearPart = f.format(date);
		DecimalFormat df = new DecimalFormat("0000");
		List<Integer> lt = new LinkedList<Integer>();
		int max = 0;
		if (numbers != null && numbers.size() > 0) {
			int nb = 0;
			for (int i = 0; i < numbers.size(); i++) {

				if (numbers.get(i) != null) {
					String[] str = numbers.get(i).split("/");
					// vérifions que le premier élément du tableau str est un
					// nombre

					boolean isNumeric = str[0].chars().allMatch(Character::isDigit);
					if (isNumeric) {
						nb = Integer.parseInt(str[0]);
						lt.add(nb);
					}
					lt.add(0);
				}
				lt.add(0);
			}
			for (Integer i : lt) {
				if ((int) i > max)
					max = (int) i;
			}

		} else
			max = 0;
		if (Integer.parseInt(yearPart) != currentYearPart)
			max = 0;
		max = max + 1;
		String s = df.format(max);
		String invoiceNumber = s + "/" + yearPart + "/" + "DC-DG";
		return invoiceNumber;
	}

	/*
	 * Ferdinand public String generateProformaNumber() { List<String> numbers =
	 * baseDao.getProformaNumbers(); int year = LocalDate.now().getYear(); int
	 * currentYearPart = 19; DateTimeFormatter f =
	 * DateTimeFormatter.ofPattern("yy"); int month =
	 * LocalDate.now().getMonthValue(); int day =
	 * LocalDate.now().getDayOfMonth(); LocalDate date = LocalDate.of(year,
	 * month, day); String yearPart = f.format(date); DecimalFormat df = new
	 * DecimalFormat("0000"); List<Integer> lt = new LinkedList<Integer>(); int
	 * max = 0; if (numbers != null && numbers.size() > 0) { int nb = 0; for
	 * (int i = 0; i < numbers.size(); i++) {
	 * 
	 * if (numbers.get(i) != null) { String[] str = numbers.get(i).split("/");
	 * // vérifions que le premier élément du tableau str est un nombre
	 * 
	 * boolean isNumeric = str[0].chars().allMatch(Character::isDigit); if
	 * (isNumeric) { nb = Integer.parseInt(str[0]); lt.add(nb); } lt.add(0); }
	 * lt.add(0); } for (Integer i : lt) { if ((int) i > max) max = (int) i; }
	 * 
	 * } else max = 0; if (Integer.parseInt(yearPart) != currentYearPart) max =
	 * 0; max = max + 1; String s = df.format(max); String invoiceNumber = s +
	 * "/" + yearPart + "/" + "DC-DG"; return invoiceNumber; }
	 */

	public String generateProformaNumber() {
		/*
		 * Adébayor 23012020 List<String> numbers =
		 * baseDao.getProformaNumbers();
		 */

		int year = LocalDate.now().getYear();

		/*
		 * Adébayor 23012020 int currentYearPart = 19;
		 */
		int currentYearPart = 20;
		List<String> numbers = baseDao.getProformaNumbers(currentYearPart);

		DateTimeFormatter f = DateTimeFormatter.ofPattern("yy");
		int month = LocalDate.now().getMonthValue();
		int day = LocalDate.now().getDayOfMonth();
		LocalDate date = LocalDate.of(year, month, day);
		String yearPart = f.format(date);
		DecimalFormat df = new DecimalFormat("0000");
		List<Integer> lt = new LinkedList<Integer>();
		int max = 0;
		if (numbers != null && numbers.size() > 0) {
			int nb = 0;
			for (int i = 0; i < numbers.size(); i++) {

				if (numbers.get(i) != null) {
					String[] str = numbers.get(i).split("/");
					// vérifions que le premier élément du tableau str est un
					// nombre

					boolean isNumeric = str[0].chars().allMatch(Character::isDigit);
					if (isNumeric) {
						nb = Integer.parseInt(str[0]);
						lt.add(nb);
					}
					lt.add(0);
				}
				lt.add(0);
			}
			for (Integer i : lt) {
				if ((int) i > max)
					max = (int) i;
			}

		} else
			max = 0;
		if (Integer.parseInt(yearPart) != currentYearPart)
			max = 0;
		max = max + 1;
		String s = df.format(max);
		String invoiceNumber = s + "/" + yearPart + "/" + "DC-DG";
		return invoiceNumber;
	}

	/**
	 * public Integer generateInvoiceNumber(short status){ int year =
	 * LocalDate.now().getYear(); int currentYearPart = 19; DateTimeFormatter f
	 * = DateTimeFormatter.ofPattern("yy"); int month =
	 * LocalDate.now().getMonthValue(); int day =
	 * LocalDate.now().getDayOfMonth(); LocalDate date = LocalDate.of(year,
	 * month, day); String yearPart = f.format(date); DecimalFormat df = new
	 * DecimalFormat("0000"); List<Integer> lt = new LinkedList<Integer>();
	 * Integer max = 0; String number; if(status == 0){ number =
	 * baseDao.getInvoiceMaxNumber(status); max = Integer.parseInt(number); }
	 * 
	 * if(status == 1){ number = baseDao.getInvoiceMaxNumber(status); max =
	 * Integer.parseInt(number); } return max +1; }
	 **/

	public List<Company> getCompany(String searchText) {
		return baseDao.getCompany(searchText);
	}

	public List<Invoice> searchInvoice(SearchInvoice searchInvoice) {
		return baseDao.searchInvoice(searchInvoice);
	}

	public List<Proforma> searchProforma(SearchInvoice searchInvoice) {
		return baseDao.searchProforma(searchInvoice);

	}

	public List<InvoiceVO> getInvoices() {
		return baseDao.getInvoices();
	}

	public List<ProformaVO> getProformas() {
		return baseDao.getProformas();
	}

	public List<InvoiceVO> getInvoicesSearch(SearchInvoice searchInvoice) {
		return baseDao.getInvoicesSearch(searchInvoice);
	}

	public List<ProformaVO> getProformasSearch(SearchInvoice searchInvoice) {
		return baseDao.getProformasSearch(searchInvoice);
	}

	public InvoiceVO getInvoicesById(Long searchInvoice) {
		return baseDao.getInvoicesById(searchInvoice);
	}

	public ProformaVO getProformaById(Long proformaId) {
		return baseDao.getProformaById(proformaId);
	}

	public List<StudentProjectPhaseVO> getProjectPhases(Long studentProjectId) {
		return baseDao.getProjectPhases(studentProjectId);
	}

	public List<StudentProjectPhaseVO> getProjectCollegePhases(Long studentProjectCollegeId, Long studentProjectId) {
		return baseDao.getProjectCollegePhases(studentProjectCollegeId, studentProjectId);
	}

	public List<StudentProjectPhaseVO> getProjectCollegePhases(Long studentProjectId) {
		return baseDao.getProjectCollegePhases(studentProjectId);
	}

	public List<StudentProjectCategoryVO> getStudentProjectTopicsByCategory() {
		return baseDao.getStudentProjectTopicsByCategory();
	}

	public List<StudentProjectStudentVO> getProjectCollegeStudents(Long studentProjectId) {
		return baseDao.getProjectCollegeStudents(studentProjectId);
	}

	public List<StudentProjectStudentVO> getProjectCollegeStudents(Long studentProjectCollegeId,
			Long studentProjectId) {
		return baseDao.getProjectCollegeStudents(studentProjectCollegeId, studentProjectId);
	}

	public List<StudentProjectCollege> getProjectCollegeByTopicId(Long studentProjectId) {
		return baseDao.getProjectCollegeByTopicId(studentProjectId);
	}

	public List<StudentProjectCollege> getProjectCollegeByTopicIdAndCodeCycle(Long studentProjectId, String codeCycle) {
		return baseDao.getProjectCollegeByTopicIdAndCodeCycle(studentProjectId, codeCycle);
	}

	public int getTotalPercentagePhaseOK(Long studentProjectCollegeId, Long studentProjectId) {
		return baseDao.getTotalPercentagePhaseOK(studentProjectCollegeId, studentProjectId);
	}

	public List<StudentProjectCollege> searchStudentProjects(String searchText) {
		return baseDao.searchStudentProjects(searchText);
	}

	public List<SubjectInvoiceVO> getUserSubjects(Long userId) {
		return baseDao.getUserSubjects(userId);
	}

	public List<InvoiceContact> getInvoiceContact(String searchText) {
		return baseDao.getInvoiceContact(searchText);

	}

	@Override
	public List<YearData> getYearTuition(Long id) {
		// TODO Auto-generated method stub
		return baseDao.getYearTuition(id);
	}

	@Override
	public List<YearData> getYearMarks(Long id) {
		// TODO Auto-generated method stub
		return baseDao.getYearMarks(id);
	}

	@Override
	public List<YearData> getYearAttendance(Long id) {
		// TODO Auto-generated method stub
		return baseDao.getYearAttendance(id);
	}

	public List<TuitionView> getTuitionCommitment(Long studentTuitionId) {
		return baseDao.getTuitionCommitment(studentTuitionId);
	}

	/*
	 * Liste des engagements d'une tranche avec les paiements de ces engagements
	 */
	public List<PaymentCommitmentVO> getCommitmentPayment(Long studentTuitionId) {
		return baseDao.getCommitmentPayment(studentTuitionId);
	}

	/* Somme des montants des engagements actifs sur une tranche de paiement */
	public Double getSumAmountCommitmentPaymentActiveByStudentTuition(Long studentTuitionId) {
		return baseDao.getSumAmountCommitmentPaymentActiveByStudentTuition(studentTuitionId);
	}

	/* Somme des remises effectuées sur une tranche de paiement */
	public Double getSumAmountRebateStudentTuition(Long studentTuitionId) {
		return baseDao.getSumAmountRebateStudentTuition(studentTuitionId);
	}

	public List<TuitionView> getTuitionCommitmentNew(Long studentTuitionId) {
		return baseDao.getTuitionCommitmentNew(studentTuitionId);
	}

	public List<DepartmentVO> getActiveDepartment() {
		return baseDao.getActiveDepartment();
	}

	public List<StudentTranscript> getStudentTranscript(String matricule) {
		return baseDao.getStudentTranscript(matricule);
	}

	public void deleteStudentTranscript(String matricule) {
		baseDao.deleteStudentTranscript(matricule);
	}

	public void deleteStudentTranscriptByCode(String code) {
		baseDao.deleteStudentTranscriptByCode(code);
	}

	/* Get CloseSemestreGroup by Cycle and SchoolYear */
	public CloseSemestreGroup getCloseSemestreGroupBySemestreGroupAndCycleAndSchoolYear(SemestreGroup semestreGroup,
			Cycle cycle, SchoolYear schoolYear) {
		return baseDao.getCloseSemestreGroupBySemestreGroupAndCycleAndSchoolYear(semestreGroup, cycle, schoolYear);
	}

	/* Get Course list not clotured by term and SchoolYear */
	public List<Course> getListCoursesNotCloturedByTermAndSchoolYear(Term term, SchoolYear schoolYear) {
		return baseDao.getListCoursesNotCloturedByTermAndSchoolYear(term, schoolYear);
	}

	public List<ParentVO> getStudentParent(Long studentId) {
		return baseDao.getStudentParent(studentId);
	}

	public List<LetterContentVo> getLetterContent() {
		return baseDao.getLetterContent();
	}

	public List<EmployeeDocumentType> getEmployeeAnotherDocument(Long empId) {
		return baseDao.getEmployeeAnotherDocument(empId);
	}

	public List<EmployeeDocument> getEmployeeAnotherDocumentDocument(Long empId) {
		return baseDao.getEmployeeAnotherDocumentDocument(empId);
	}
	// public List<UserSubjectVO> searchUserSubject(SearchInvoice searchInvoice,
	// Long vendeureId){
	// return baseDao.searchUserSubject(searchInvoice, vendeureId);
	// }

	public List<Level> searchLevel(String searchText) {
		return baseDao.searchLevel(searchText);
	}

	/*
	 * Recupération de tous les Levels qui n'ont pas Licence et Master dans leur
	 * nom 24092020
	 */
	// public List<Level> searchLevelNotLicenceOrMaster(){
	// return baseDao.searchLevelNotLicenceOrMaster();
	// }

	public List<OnlineRegistration> searchUserOnlineRegistration(Long userId) {
		return baseDao.searchUserOnlineRegistration(userId);
	}

	public List<UserOnlineRegistrationVO> getOlineUserRegistrationVO(SearchInvoice searchInvoice) {
		return baseDao.getOlineUserRegistrationVO(searchInvoice);
	}

	public List<UserSubjectVO> getOlineRegistrationUsers(SearchInvoice searchInvoice) {
		return baseDao.getOlineRegistrationUsers(searchInvoice);
	}

	public List<AnyVO> getCyclesBySchoolyear(Long schoolYearId) {
		return baseDao.getCyclesBySchoolyear(schoolYearId);
	}

	public List<AnyVO> getLevelsBySchoolyearAndCycle(Long schoolYearId, Long cycleId) {
		return baseDao.getLevelsBySchoolyearAndCycle(schoolYearId, cycleId);
	}

	public List<AnyVO> getLevelsBySchoolyearAndCycleFromScoolday(Long schoolYearId, Long cycleId) {
		return baseDao.getLevelsBySchoolyearAndCycleFromScoolday(schoolYearId, cycleId);
	}

	public List<AnyVO> getLevelsBySchoolyearAndCycleOnSite(Long schoolYearId, Long cycleId) {
		return baseDao.getLevelsBySchoolyearAndCycleOnSite(schoolYearId, cycleId);
	}

	public List<AnyVO> getProspectByStatusAndLevel(AnyVO any) {
		return baseDao.getProspectByStatusAndLevel(any);
	}

	public List<AnyVO> getStudentBySchoolYearAndClass(AnyVO any) {
		return baseDao.getStudentBySchoolYearAndClass(any);
	}

	public List<AnyVO> adminKiosk() {
		return baseDao.adminKiosk();
	}

	public List<GetConge> getEmployeeAllConge(Long empId) {
		return baseDao.getEmployeeAllConge(empId);
	}

	public List<CongeHistory> getEmployeeCongeHistory(Long empId) {
		return baseDao.getEmployeeCongeHistory(empId);
	}

	/*
	 * Mise à jour de la paie d'une période - Recupération de la liste des
	 * employés actifs qui n'étaient pas pris en compte avant
	 */
	public List<Employee> findNewActiveEmployeesPeriode(Periode periode) {
		return baseDao.findNewActiveEmployeesPeriode(periode);
	}

	public List<Level> searchLevelNotLicenceOrMaster() {
		return baseDao.searchLevelNotLicenceOrMaster();
	}

	public List<College> getActiveCollegeFormationsProfessionnelles() {
		return baseDao.getActiveCollegeFormationsProfessionnelles();
	}

	public List<College> getActiveCollegeFormationsProfessionnellesEtEcolesByCycle(Cycle cycle) {
		return baseDao.getActiveCollegeFormationsProfessionnellesEtEcolesByCycle(cycle);
	}

	public List<Level> getActiveLevelsByCollege(College college) {
		return baseDao.getActiveLevelsByCollege(college);
	}

	public List<StudentEnrollment> getStudentEnrollmentsBySchoolYearAndClass(Long schoolYearId, Long classeId) {
		return baseDao.getStudentEnrollmentsBySchoolYearAndClass(schoolYearId, classeId);
	}

	public List<StudentVO> getStudentVOBySchoolYearAndClass(Long schoolYearId, Long classeId) {
		return baseDao.getStudentVOBySchoolYearAndClass(schoolYearId, classeId);
	}

	public List<Course> getCoursesBySchoolYearAndClassAndTermAndSessionType(Long schoolYearId, Long classeId,
			Long termId, Short sessionTypeId) {
		return baseDao.getCoursesBySchoolYearAndClassAndTermAndSessionType(schoolYearId, classeId, termId,
				sessionTypeId);
	}

	public List<StudentCourse> getResgisteredCourseByStudent(Student student, Course course) {
		return baseDao.getResgisteredCourseByStudent(student, course);
	}

	// Implement method to find the information about the course which the
	// teacher has now
	public Map<String, Object> getTeacherInfosCourseNow(Cico cico) {
		// TODO Auto-generated method stub
		// return baseDao.getTeacherInfosCourseNow(cico);

		Date date = new Date();// cico.getCi();//new Date();
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy MM dd hh:mm:ss", Locale.FRENCH);

		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy MM dd HH:mm:ss", new Locale("fr", "DK"));

		java.time.LocalDateTime lclDatetime = java.time.LocalDateTime.now();
		List<CourseVO> listCourseToDoVo = new ArrayList<CourseVO>();
		List<TimeSheetEntryDetail> listTimeSheetEntryDetail = new ArrayList<TimeSheetEntryDetail>();
		Map<String, Object> mapData = new HashMap<String, Object>();
		mapData.put("timeSheetEntryDetail", null);
		mapData.put("listTimeSheetEntryDetail", new ArrayList<TimeSheetEntryDetail>());
		mapData.put("listCourseToDoVo", new ArrayList<CourseVO>());

		mapData.put("arriveOrGo", "");

		mapData.put("cicoId", cico.getId());

		mapData.put("statusLatente", "ok");
		try {

			if (cico.getCo() != null) {// Depart du prof

				listTimeSheetEntryDetail = this.baseDao.getListTimeSheetEntryDetailNotCloseWhenTeacherGo(cico,
						lclDatetime, date);

				mapData.replace("listTimeSheetEntryDetail", listTimeSheetEntryDetail);

				if (listTimeSheetEntryDetail.isEmpty()) {
					mapData.replace("arriveOrGo", "go");
				}

			} else {// Arrivé du prof

				listCourseToDoVo = this.baseDao.getListCourseVOTeacherToDoNowByMatricule(cico.getMatricule());

				if (listCourseToDoVo.isEmpty()) {
					mapData.replace("arriveOrGo", "arrive");
				}
				Date normalDateBegin = null;
				Date dateScanContinueOrEndCourse = null;
				java.time.LocalDateTime lDT = null;
				List<CourseVO> listCourseToDoVoNew = new ArrayList<CourseVO>();
				for (int i = 0; i < listCourseToDoVo.size(); i++) {
					if (listCourseToDoVo.get(i).getBeginDate() != null
							&& listCourseToDoVo.get(i).getEndDate() != null) {
						lDT = java.time.LocalDateTime.now()
								.withHour(listCourseToDoVo.get(i).getEndHourTimePeriod().intValue())
								.withMinute(listCourseToDoVo.get(i).getEndMinuteTimePeriod().intValue());
						if (lDT.isAfter(date.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime())) {

							normalDateBegin = Date.from(
									lclDatetime.withHour(listCourseToDoVo.get(i).getBeginHourTimePeriod().intValue())
											.withMinute(listCourseToDoVo.get(i).getBeginMinuteTimePeriod().intValue())
											.withSecond(0).atZone(ZoneId.systemDefault()).toInstant());

							if (this.getTimeLocal(normalDateBegin).compareTo(this.getTimeLocal(date)) >= 0) {// Verifier
																												// si
																												// le
																												// cours
																												// n'est
																												// pas
																												// encore
																												// commenecé
								dateScanContinueOrEndCourse = normalDateBegin;
							} else {
								dateScanContinueOrEndCourse = date;
							}

							listCourseToDoVo.get(i).setBeginDate(dateScanContinueOrEndCourse);
							listCourseToDoVoNew.add(listCourseToDoVo.get(i));
							mapData.replace("listCourseToDoVo", listCourseToDoVoNew);

						}
					}

				}

			}

			return mapData;
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return mapData;
		}
	}
	
	@Override
	public Map<String, Object> getTeacherInfosCourseNowManually(Cico cico) {

				Date date = cico.getCi();// cico.getCi(); // date renseignée
				SimpleDateFormat sdf = new SimpleDateFormat("yyyy MM dd hh:mm:ss", Locale.FRENCH);

				DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy MM dd HH:mm:ss", new Locale("fr", "DK"));

				java.time.LocalDateTime lclDatetime = date.toInstant()
                        .atZone(ZoneId.systemDefault())
                        .toLocalDateTime();
				
				List<CourseVO> listCourseToDoVo = new ArrayList<CourseVO>();
				List<TimeSheetEntryDetail> listTimeSheetEntryDetail = new ArrayList<TimeSheetEntryDetail>();
				Map<String, Object> mapData = new HashMap<String, Object>();
				mapData.put("timeSheetEntryDetail", null);
				mapData.put("listTimeSheetEntryDetail", new ArrayList<TimeSheetEntryDetail>());
				mapData.put("listCourseToDoVo", new ArrayList<CourseVO>());

				mapData.put("arriveOrGo", "");

				mapData.put("cicoId", cico.getId());

				mapData.put("statusLatente", "ok");
				
				try {

					if (cico.getCo() != null) {// Depart du prof
						
						date = cico.getCo();
						listTimeSheetEntryDetail = this.baseDao.getListTimeSheetEntryDetailNotCloseWhenTeacherGo(cico,
								lclDatetime, date);

						mapData.replace("listTimeSheetEntryDetail", listTimeSheetEntryDetail);

						if (listTimeSheetEntryDetail.isEmpty()) {
							mapData.replace("arriveOrGo", "go");
						}

					} else {// Arrivé du prof

						listCourseToDoVo = this.baseDao.getListCourseVOTeacherToDoNowByMatriculeManually(cico.getMatricule(),date);

						if (listCourseToDoVo.isEmpty()) {
							mapData.replace("arriveOrGo", "arrive");
						}
						Date normalDateBegin = null;
						Date dateScanContinueOrEndCourse = null;
						java.time.LocalDateTime lDT = null;
						List<CourseVO> listCourseToDoVoNew = new ArrayList<CourseVO>();
						for (int i = 0; i < listCourseToDoVo.size(); i++) {
							if (listCourseToDoVo.get(i).getBeginDate() != null
									&& listCourseToDoVo.get(i).getEndDate() != null) {
								lDT = date.toInstant()
				                        .atZone(ZoneId.systemDefault())
				                        .toLocalDateTime()
										.withHour(listCourseToDoVo.get(i).getEndHourTimePeriod().intValue())
										.withMinute(listCourseToDoVo.get(i).getEndMinuteTimePeriod().intValue());
								if (lDT.isAfter(date.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime())) {

									normalDateBegin = Date.from(
											lclDatetime.withHour(listCourseToDoVo.get(i).getBeginHourTimePeriod().intValue())
													.withMinute(listCourseToDoVo.get(i).getBeginMinuteTimePeriod().intValue())
													.withSecond(0).atZone(ZoneId.systemDefault()).toInstant());

									if (this.getTimeLocal(normalDateBegin).compareTo(this.getTimeLocal(date)) >= 0) {// Verifier
																														// si
																														// le
																														// cours
																														// n'avait
																														// pas
																														// encore
																														// commenecé
										dateScanContinueOrEndCourse = normalDateBegin;
									} else {
										dateScanContinueOrEndCourse = date;
									}

									listCourseToDoVo.get(i).setBeginDate(dateScanContinueOrEndCourse);
									listCourseToDoVoNew.add(listCourseToDoVo.get(i));
									mapData.replace("listCourseToDoVo", listCourseToDoVoNew);

								}
							}

						}

					}

					return mapData;
			} 
				catch (Exception e) {
					e.printStackTrace();
				} finally {
					return mapData;
				}
		
	}

	public List<CourseVO> getTodayTimeTableCourse() {
		return baseDao.getTodayTimeTableCourse();
	}

	public Map<String, Object> saveTimeSheetEntryDetailAutomatic(Map<String, Object> mapData) {
		// TODO Auto-generated method stub
		return baseDao.saveTimeSheetEntryDetailAutomatic(mapData);
	}
	
	public Map<String, Object> saveTimeSheetEntryDetailAutomaticManually(Map<String, Object> mapData, Date date) {
		// TODO Auto-generated method stub
		return baseDao.saveTimeSheetEntryDetailAutomaticManually(mapData, date);
	}

	public List<LevelSubject> searchLevelSubject(String searchText) {
		return baseDao.searchLevelSubject(searchText);
	}

	public List<CourseView> getLeveCoursesPro(Long collegeId) {
		return baseDao.getLeveCoursesPro(collegeId);
	}

	public List<Level> getActiveLevels() {
		return baseDao.getActiveLevels();
	}

	public List<LevelSubjectPro> searchLevelSubjectPro(String searchText) {
		return baseDao.searchLevelSubjectPro(searchText);
	}

	// sortir la liste des montants à payer pour une année scolaire
	public List<AnyVO> getStudentTuitionByYear(Long schoolYearId) {
		return baseDao.getStudentTuitionByYear(schoolYearId);
	}

	public List<TuitionView> getTuitionsByYearStudent(Long schoolYearId, Long studentId, Long sEnrollmentId) {
		return baseDao.getTuitionsByYearStudent(schoolYearId, studentId, sEnrollmentId);
	}

	// Recuperation des infortions sur contracts des enseignants
	public List<ContractDetailVO> getEmployeeOrTeacherContractsDetailByIdUser(Long userId) {
		return baseDao.getEmployeeOrTeacherContractsDetailByIdUser(userId);
	}

	// 16-05-2022
	public List<TimeSheetEntryDetail> getTimeSheetEntryDetailsByYearIdAndMonthIdWithCourseId(Long yearId, Long monthId,
			Long courseId) {
		return baseDao.getTimeSheetEntryDetailsByYearIdAndMonthIdWithCourseId(yearId, monthId, courseId);
	}

	public String getTimeLocal(Date date) {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy MM dd hh:mm:ss", Locale.FRENCH);
		Calendar cal = Calendar.getInstance();
		cal.setTime(date);

		String str = sdf.format(date);

		// yyyy MM dd HH:mm:ss
		String yyyy = str.split(" ")[0];
		String MM = str.split(" ")[1];
		String dd = str.split(" ")[2];

		int HH = new Integer(str.split(" ")[3].split(":")[0]).intValue();

		String mm = str.split(" ")[3].split(":")[1];
		String ss = str.split(" ")[3].split(":")[2];

		if (cal.get(Calendar.AM_PM) == Calendar.PM) {
			if (HH < 12) {
				HH += 12;
			}
		} else if (cal.get(Calendar.AM_PM) == Calendar.AM) {
			if (HH == 12) {
				HH = 0;
			}
		}
		String h = "" + HH;
		if (HH < 10) {
			h = "0" + HH;
		}
		return yyyy + " " + MM + " " + dd + " " + h + ":" + mm + ":" + ss;
	}

	public static Map<String, String> okEndCourseInTime(String dateStringOfCourse, String dateStringOfBeEndTeacher) {
		// yyyy + " " + MM + " " + dd + " " + h + ":" + mm + ":" + ss
		int HHLimit = 0;
		int mmLimit = 0;
		String HHLimitString = "";
		String mmLimitString = "";

		String tempsStringOfCourse = dateStringOfCourse.split(" ")[3];
		int HHStringOfCourse = new Integer(tempsStringOfCourse.split(":")[0]).intValue();
		int mmStringOfCourse = new Integer(tempsStringOfCourse.split(":")[1]).intValue();

		int minAfterAdd30 = mmStringOfCourse + 30;
		if (minAfterAdd30 >= 60) {
			HHLimit = HHStringOfCourse + 1;
			if (HHStringOfCourse == 24)
				HHLimit = 0;
			mmLimit = minAfterAdd30 - 60;

		} else {
			HHLimit = HHStringOfCourse;
			mmLimit = minAfterAdd30;
		}

		if (HHLimit < 10) {
			HHLimitString = "0" + HHLimit;
		} else {
			HHLimitString = "" + HHLimit;
		}
		if (mmLimit < 10) {
			mmLimitString = "0" + mmLimit;
		} else {
			mmLimitString = "" + mmLimit;
		}
		System.out.println(HHLimitString + "h " + mmLimitString + "min");

		String dateStringLimitStart = dateStringOfCourse.split(" ")[0] + " " + dateStringOfCourse.split(" ")[1] + " "
				+ dateStringOfCourse.split(" ")[2] + " " + HHLimitString + ":" + mmLimitString + ":"
				+ tempsStringOfCourse.split(":")[2];

		Map<String, String> result = new HashMap<String, String>();
		if (dateStringLimitStart.compareTo(dateStringOfBeEndTeacher) >= 0) {
			System.out.println("Dans le temps END");
			result.put("message", "Vous etes dans le temps... votre cours est pris en compte... Aurevoir.");
			result.put("status", "true");
		} else {
			System.out.println("Pas dans le temps END");
			result.put("message",
					"Votre cours était fini depuis il y a plus de 30 minutes. Le cours n'est pas pris en compte... Veuillez allez voir l'administration pour plus d'éclaircissement. Merci!!!");
			result.put("status", "false");
		}

		return result;
	}

	public static Map<String, String> okStartCourseInTime(String dateStringOfCourse, String dateStringOfBeComeTeacher) {
		// yyyy + " " + MM + " " + dd + " " + h + ":" + mm + ":" + ss
		int HHLimit = 0;
		int mmLimit = 0;
		String HHLimitString = "";
		String mmLimitString = "";

		String tempsStringOfCourse = dateStringOfCourse.split(" ")[3];
		int HHStringOfCourse = new Integer(tempsStringOfCourse.split(":")[0]).intValue();
		int mmStringOfCourse = new Integer(tempsStringOfCourse.split(":")[1]).intValue();

		int diff = mmStringOfCourse - 30;
		if (diff < 0) {
			HHLimit = HHStringOfCourse - 1;
			if (HHStringOfCourse == -1)
				HHLimit = 23;
			mmLimit = 60 + diff;

		} else {
			HHLimit = HHStringOfCourse;
			mmLimit = diff;
		}

		if (HHLimit < 10) {
			HHLimitString = "0" + HHLimit;
		} else {
			HHLimitString = "" + HHLimit;
		}
		if (mmLimit < 10) {
			mmLimitString = "0" + mmLimit;
		} else {
			mmLimitString = "" + mmLimit;
		}
		System.out.println(HHLimitString + "h " + mmLimitString + "min");

		String dateStringLimitStart = dateStringOfCourse.split(" ")[0] + " " + dateStringOfCourse.split(" ")[1] + " "
				+ dateStringOfCourse.split(" ")[2] + " " + HHLimitString + ":" + mmLimitString + ":"
				+ tempsStringOfCourse.split(":")[2];

		Map<String, String> result = new HashMap<String, String>();
		if (dateStringLimitStart.compareTo(dateStringOfBeComeTeacher) <= 0) {
			System.out.println("Dans le temps");
			result.put("message", "Vous etes dans le temps... Bonne arrivée");
			result.put("status", "true");
		} else {
			System.out.println("Pas dans le temps");
			result.put("message",
					"Il reste plus de 30 minutes avant que votre cours prochain ne commence... Pour conseil, veuillez rebadger et attendre qu'il reste au moins 30 minutes avant que vous ne rebadger encore. Merci!!!");
			result.put("status", "false");
		}

		return result;
	}

	public List<CourseVO> gettodayClassName() {
		List<CourseVO> list = this.baseDao.gettodayClassName();
		List<CourseVO> retList = new ArrayList<>();
		List<Long> retLong = new ArrayList<>();
		for (CourseVO c : list) {
			if (!retLong.contains(c.getClassId().longValue())) {
				retLong.add(c.getClassId().longValue());
				retList.add(c);
			}

		}
		return retList;
	}

	public List<AnyVO> getAllStudentHaveCourseToday(AnyVO info) {
		return this.baseDao.getAllStudentHaveCourseToday(info);
	}

	public List<AnyVO> getADateTimeTableCourse(AnyVO any) {
		return this.baseDao.getADateTimeTableCourse(any);
	}

	public List<CourseVO> getStudentTodayCourse(Long studentId) {
		return this.baseDao.getStudentTodayCourse(studentId);
	}

	public List<CourseVO> getStudentADateCourse(Long studentId, Date date) {
		return this.baseDao.getStudentADateCourse(studentId, date);
	}
	public List<CourseVO> getTodayCoursesFromTimeTable(){
		return this.baseDao.getTodayCoursesFromTimeTable();
	}
	public Attendance courseVOToAttendance(CourseVO cours){
		Attendance at = new Attendance();
		at.setCourseId(cours.getId());
		at.setSubjectName(cours.getSubject());
		at.setSubjectCode(cours.getSubjectCode());
		at.setTeacherId(cours.getTeacherId());
		at.setBeginHour(cours.getBeginHourTimePeriod());
		at.setBeginMinute(cours.getBeginMinuteTimePeriod());
		at.setEndHour(cours.getEndHourTimePeriod());
		at.setEndMinute(cours.getEndMinuteTimePeriod());
		at.setWeekDayName(cours.getWeekdayName());
		at.setSubjectId(cours.getSubjectId());
		at.setTimePeriodeId(cours.getTimePeriodId());
		return at;
	}
	public CourseVO attendanceToCourseVO(Attendance at){
		return new CourseVO();
	}
	public List<Attendance> getAttendanceByTeacher(Long teacherId){
		List<Attendance> getAttendances = (List)this.baseDao.loadAllByColumn(Attendance.class, "teacherId", teacherId);
		if(!getAttendances.isEmpty()){
			for(Attendance at : getAttendances){
				
					DateFormat f = new SimpleDateFormat("dd-MM-YYYY");
					at.setDescription(f.format(at.getCreateDate())+" "+at.getBeginHour()+"H"+at.getBeginMinute()+
							"-"+at.getEndHour()+"H"+at.getEndMinute()+" "+at.getSubjectName());	
			}
		}
		
		Collections.sort(getAttendances, new Comparator<Attendance>() {
		    @Override
		    public int compare(Attendance o1, Attendance o2) {  
		        return o2.getCreateDate().compareTo(o1.getCreateDate());  
		    }
		});
		return getAttendances;
	}
	
	public List<AttendanceDetails> loadAttendanceDetails(Attendance att){
		return this.baseDao.loadAttendanceDetails(att);
	}
	public List<Attendance> getAllttendancesWithTeacherName(){
		return this.baseDao.getAllttendancesWithTeacherName();
	}
	public List<AttendanceDetails>  getAttendanceDetailsByAttendanceId(Long attendanceId){
		return this.baseDao. getAttendanceDetailsByAttendanceId( attendanceId);
	}
	
	public List<AttendanceDetails>  getAllTodayAbsentAttendanceDetails(){
		return this.baseDao.getAllTodayAbsentAttendanceDetails();
	}
	
	public List<AttendanceDetails> getSearchAttendanceDetails(SearchAttendance searchAttendance){
		return this.baseDao.getSearchAttendanceDetails(searchAttendance);
	}
	
	public List<AttendanceDetails> getSearchAttendanceDetailsByStudentId(SearchAttendance searchAttendance,BigInteger studentId){
		return this.baseDao.getSearchAttendanceDetailsByStudentId(searchAttendance,studentId);
	}

	public List<BigInteger> getAllTodayAbsentStudendIds() {
		return this.baseDao.getAllTodayAbsentStudendIds();
	}
	
	public List<BigInteger> getAllTodayCoursDuSoirAbsentStudendIds() {
		return this.baseDao.getAllTodayCoursDuSoirAbsentStudendIds();
	}
	
	public List<AttendanceDetails> getAllTodayAbsentAttendanceDetailsByStudentId(BigInteger studentId) {
		return this.baseDao.getAllTodayAbsentAttendanceDetailsByStudentId(studentId);
	}
	
	public List<AttendanceDetails> getAllAttendanceDetailsByStudentId(BigInteger studentId) {
		return this.baseDao.getAllAttendanceDetailsByStudentId(studentId);
	}
	
	
	public List<MonthlyHours> getMonthlyHoursByTeacherAndYear(CalculHoursParams hoursParams){
		return this.baseDao.getMonthlyHoursByTeacherAndYear(hoursParams);
	}
	public List<DailyHours> getDailyHoursByTeacherAndMonth(CalculHoursParams hoursParams){
		return this.baseDao.getDailyHoursByTeacherAndMonth(hoursParams);
	}
	public List<HoursCourse> getCourseHoursByTeacherAndDay(CalculHoursParams hoursParams){
		return this.baseDao.getCourseHoursByTeacherAndDay(hoursParams);
	}
	
	public List<CourseVO> getListCourseVOStudentToHaveNowByMatricule(String matricule){
		return this.baseDao.getListCourseVOStudentToHaveNowByMatricule(matricule);
	}
	
	public String getMessageArrive(List<CourseVO> listCourseVO) {
		return this.baseDao.getMessageArrive(listCourseVO);
	}
	
	public List<College> getAllProjectColleges(){
		return this.baseDao.getAllProjectColleges();
	}
	
	public List<College> getAllNewProjectColleges(){
		return this.baseDao.getAllNewProjectColleges();
	}
	
	public List<StudentProjectCategoryVO> getStudentProjectTopicsByThemeId(StudentProjectCategory theme){
		return this.baseDao.getStudentProjectTopicsByThemeId(theme);
	}
	
	public List<StudentProjectCategoryVO> getStudentProjectByThemeId(StudentProjectCategory theme){
		return this.baseDao.getStudentProjectByThemeId(theme);
	}
	
	public List<StudentProjectCategory> getStudentProjectThemesByCollegeId(College college){
		return this.baseDao.getStudentProjectThemesByCollegeId(college);
	}
	
	public List<StudentProjectCategory> getStudentNewProjectThemesByCollegeId(College college){
		return this.baseDao.getStudentNewProjectThemesByCollegeId(college);
	}
	
	public List<StudentProjectCategory> getStudentInterFiliereProjectThemes(){
		return this.baseDao.getStudentInterFiliereProjectThemes();
	}
	
	public List<StudentProjectCategory> getMarketingDigitalProjectThemes(){
		return this.baseDao.getMarketingDigitalProjectThemes();
	}
	
	public List<StudentProjectCategory> getSupporITProjectThemes(){
		return this.baseDao.getSupporITProjectThemes();
	}
	
	public List<College> getAllColleges(){
		return this.baseDao.getAllColleges();
	}
	
	 public List<UserConcours> searchUserConcours(UserConcours userConcours) {
		return this.baseDao.searchUserConcours(userConcours);
	 }
	 
	 public List<UserRegistrationRequest> searchUserRegistrationRequest(UserRegistrationRequest userRegistrationRequest) {
		return this.baseDao.searchUserRegistrationRequest(userRegistrationRequest);
	}
	 
	 public List<StudentCourseGlobalResult> getStudentCourseGlobalResult(StudentGlobalResultRequest request) {
		 return this.baseDao.getStudentCourseGlobalResult(request);
	 }
	 
	 public FiliereStats getFilieresStat(Long schoolYearId) {
		 return this.baseDao.getFilieresStat(schoolYearId);
	 }
	 
	 public CountryStats getCountriesStat(Long schoolYearId) {
		 return this.baseDao.getCountriesStat(schoolYearId);
	 }
	 
	 public FiliereStats getGlobalFilieresStat() {
		 return this.baseDao.getGlobalFilieresStat();
	 }
	 
	 public List<StudentAttendanceResponse> getStudentAttendanceWithCourses(AnyVO any) {
		 
		 return this.baseDao.getStudentAttendanceWithCourses(any);
	 }
	
	
}