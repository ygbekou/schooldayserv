package com.esoft.dao;

import java.math.BigInteger;
import java.util.Date;
import java.util.List;
import java.util.Map;

import com.esoft.model.Attendance;
import com.esoft.model.AttendanceDetails;
import com.esoft.model.Averages;
import org.hibernate.SessionFactory;
import org.springframework.core.LocalVariableTableParameterNameDiscoverer;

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
import com.esoft.model.Cycle;
import com.esoft.model.DailyHours;
import com.esoft.model.Exam;
import com.esoft.model.ExamType;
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
import com.esoft.model.PaymentCommitmentVO;
import com.esoft.model.PieChartData;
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
import com.esoft.model.StudentProjectCategory;
import com.esoft.model.StudentProjectCategoryVO;
import com.esoft.model.StudentProjectCollege;
import com.esoft.model.StudentProjectPhaseVO;
import com.esoft.model.StudentProjectStudentVO;
import com.esoft.model.StudentTranscript;
import com.esoft.model.StudentTuitionVO;
import com.esoft.model.Subject;
import com.esoft.model.Term;
import com.esoft.model.TermGroup;
import com.esoft.model.TermResult;
import com.esoft.model.TimeSheetEntryDetail;
import com.esoft.model.TimeSheetPeriod;
import com.esoft.model.Tuition;
import com.esoft.model.TuitionView;
import com.esoft.model.User;
import com.esoft.model.UserConcours;
import com.esoft.model.UserRegistrationRequest;
import com.esoft.model.YearData;
import com.esoft.model.grh.CongeHistory;
import com.esoft.model.grh.Employee;
import com.esoft.model.grh.EmployeeDocument;
import com.esoft.model.grh.EmployeeDocumentType;
import com.esoft.model.grh.GetConge;
import com.esoft.model.grh.LetterContentVo;
import com.esoft.model.grh.Periode;
import com.esoft.model.statistiques.CountryStats;
import com.esoft.model.statistiques.FiliereInfos;
import com.esoft.model.statistiques.FiliereStats;
import com.esoft.vo.AnyVO;
import com.esoft.vo.AverageVO;
import com.esoft.vo.ContractDetailVO;
import com.esoft.vo.CourseVO;
import com.esoft.vo.DepartmentVO;
import com.esoft.vo.InvoiceVO;
import com.esoft.vo.ParentVO;
import com.esoft.vo.ProformaVO;
import com.esoft.vo.ResultSummaryVO;
import com.esoft.vo.ScheduleEventVO;
import com.esoft.vo.StudentCourseGlobalResult;
import com.esoft.vo.StudentVO;
import com.esoft.vo.SubjectInvoiceVO;
import com.esoft.vo.SubjectLevelVO;
import com.esoft.vo.SyllabusVO;
import com.esoft.vo.TeamMemberVO;
import com.esoft.vo.TimeTableVO;
import com.esoft.vo.UserOnlineRegistrationVO;
import com.esoft.vo.UserSubjectVO;

public interface BaseDao {

	public void delete(BaseEntity entity);

	// @Adébayor 07/09/2021
	public void deleteAll(List<? extends BaseEntity> entities);

	public BaseEntity getById(Class cl, Long id);

	public void update(BaseEntity entity, User user);
	
	// Carlo GBOSSOU 22/11/2023
	public void update(BaseEntity entity, Long id);

	public void save(BaseEntity entity, User user);

	public void save(BaseEntity entity);
	
	public BaseEntity load(BaseEntity entity);

	public List<BaseEntity> loadAll(Class<? extends BaseEntity> cl);
	
	public List<BaseEntity> loadAllOrderByColumnDesc(Class<? extends BaseEntity> cl, String stringColumn);
	
	public List<BaseEntity> loadAllOrderByColumnAsc(Class<? extends BaseEntity> cl, String column);
	
	public List<BaseEntity> loadAllOrderByDateColumnDesc(Class<? extends BaseEntity> c, String dateColumn);
	
	public List<BaseEntity> loadAllOrderByDateColumnAsc(Class<? extends BaseEntity> c, String dateColumn);

	public void deleteById(String cl, Long id);

	public void deleteByParentIds(String cl, Map<String, Long> parentNameIds);

	public BaseEntity findByName(Class cl, String name, String parentName, String parentProperty,
			String parentPropertyValue);

	public List<BaseEntity> findByColumnsLike(Class cl, List<String> columnNames, List<String> columnValues);

	public List<BaseEntity> loadAllByParentId(Class<? extends BaseEntity> c, String parentName, String parentProperty,
			Long parentPropertyValue);

	public List<BaseEntity> findByParentsIds(Class<? extends BaseEntity> c, String firstParentName, Long firstParentId,
			String secondParentName, Long secondParentId);

	public BaseEntity findByParentsIds(Class<? extends BaseEntity> c, String firstParentName, Long firstParentId,
			String secondParentName, Long secondParentId, String thirdParentName, Long thirdParentId);

	public List<BaseEntity> findAllByParentsIds(Class<? extends BaseEntity> c, String firstParentName,
			Long firstParentId, String secondParentName, Long secondParentId, String thirdParentName,
			Long thirdParentId);

	public List<BaseEntity> findByParentsIds(Class<? extends BaseEntity> c, String firstParentName,
			Long firstParentId);
	
	public List<BaseEntity> findActiveByParentsIds(Class<? extends BaseEntity> c, String firstParentName,
			Long firstParentId);
	
	/* Add 26032020 */
	public List<BaseEntity> findActiveByParentsIdsWihtoutStartAtAndEndsAt(Class<? extends BaseEntity> c, String firstParentName, Long firstParentId);

	/* Add 12052020 */
	public BaseEntity findActiveByParentIdWihtoutStartAtAndEndsAt(Class<? extends BaseEntity> c, String firstParentName, Long firstParentId);
	
	public BaseEntity findByColumn(Class cl, String columnName, Integer columnValue);

	public List<BaseEntity> findByColumn(Class cl, String columnName, Short columnValue);

	public BaseEntity findByColumn(Class cl, String columnName, String columnValue);
	
	public BaseEntity findByColumn(Class cl, String columnName, Long columnValue); //12/04/2022
	
	public <T> List<T> findByObjectColumn(Class<T> cl, String columnName, Object columnValue);
	
	public List<BaseEntity> findElementsByColumn(Class cl, String columnName, Boolean columnValue);//05/05/2022

	public List<BaseEntity> findByColumns(Class cl, List<String> columnNames, List<String> columnValues);
	
	public List<BaseEntity> findByColumnsLongValues(Class cl, List<String> columnNames, List<Long> columnValues);
	
	public List<BaseEntity> findByColumnsAllValues(Class cl, List<String> columnNames, List<Object> columnValues);

	public BaseEntity findByParents(Class cl, String firstParent, Long firstParentId, String secondParent,
			Long secondParentId);
	
	/* Add 12042020 */
	public BaseEntity findByActiveParents(Class cl, String firstParent, Long firstParentId, String secondParent, Long secondParentId);

	public List<User> loadAllUsers();

	public <T> List<BaseEntity> findByColumnValues(Class cl, String columnName, List<T> columnValues);

	public List<BaseEntity> getUsers(Class cl, String userName, String lastName, String firstName, User user);

	public List<BaseEntity> getMenus(Class cl, String menuName);

	public List<News> getAllSortedNews();

	public BaseEntity findByParents(Class cl, String firstParent, String firstParentName, String secondParent,
			String secondParentName);

	public List<BaseEntity> loadAllByColumn(Class cl, String columnName, Integer columnValue);

	public Configuration getConfig(String prop);

	public List<BaseEntity> loadAllByColumn(Class cl, String columnName, Long columnValue);

	public List<CourseView> getCollegeCourses(Long collegeId);

	public int checkStudentCollege(Long userId, Long collegeId);

	public List<CourseView> getSubjectCourses(Long subjectId);

	public List<CourseView> getLevelCourses(Long levelId);

	public List<TeamMemberVO> getTeamMembers();

	public List<CourseView> getUserCourses(Long userId);
	
	public List<CourseView> getStudentsByCourse(Long courseId);
	
	public List<CourseView> getUserCoursesBySchoolYear(Long userId,Long schoolyearId);
	
	public CourseView getOneCourseByUserAndSchoolyearAndSubject(Long userId, Long schoolyearId, Long subjectId); 

	public List<CourseView> getPendingCourses(Short status, Long userId);

	public Long getCourseId(Long subjectId, Long classId);

	public List<Exam> findExam(String searchText);
	
	public List<Exam> findExamByTeacherId(String searchText, long teacherId);

	public List<MarkView> getMarks(Long examId, Long classId);

	public List<TuitionView> getTuitions(Long schoolYearId, Long studentId, Long sEnrollmentId);

	public List<MarkView> getStudentMarks(Long schoolYearId, Long studentId);

	public TermResult fetchTermResults(SchoolYear schoolYear, Classe lclass, Term term);

	public List<Bulletin> getAllBulletins(SchoolYear schoolYear);

	public List<Bulletin> getAllBulletins(SchoolYear schoolYear, String className);

	public List<ResultSummaryVO> getAllBulletins(SchoolYear schoolYear, Term term, String className,
			TermGroup termGroup, Long studentId);

	public List<ResultSummaryVO> getAllTermGroupSummarys(SchoolYear schoolYear, TermGroup termGroup, String className);

	public List<ResultSummaryVO> getAllYearSummarys(SchoolYear schoolYear, String className);

	public List<Bulletin> getAllBulletins(SchoolYear schoolYear, TermGroup termGroup, String className);

	public int executeDeleteQuery(String sqlQuery);

	public void flush();

	public List<Averages> getAverages(SchoolYear schoolYear, Classe lclass, Term term);

	public List<Averages> getAverages(SchoolYear schoolYear, Classe lclass, Term term, Long studentId);

	public List<Averages> getAverages(SchoolYear schoolYear, Classe lclass, Long studentId);

	public List<AverageVO> getAveragesVOs(Long schoolYearId, String className, Long termId, Long studentId);

	public List<Bulletin> getBulletins(SchoolYear schoolYear, Classe lclass, Term term);

	public SessionFactory getCurrentSessionFactory();

	public List<Object[]> getReportParameterValues(String sql);

	public ChartData getSessionChart();

	public ChartData getMarkProgress(SchoolYear schoolYear, Long studentId);

	public ChartData getAvgProgress(Long id);

	public List<TuitionView> getTuitionList(Long schoolYearId, Long studentId);

	public ChartData getPaymentGraph(SchoolYear schoolYear);

	public ChartData getPaymentGraphTotal(SchoolYear schoolYear);
	
	public List<TuitionView> getClassTuitions(Long schoolYearId, Long classId) ;
	
	public Exam getExam(ExamType examType, Term term, SchoolYear schoolYear, Course course, Classe levelClass);

	public List<SyllabusVO> getSyllabuses(Long courseId, Long levelId, Long subjectId);

	public List<TimeTableVO> getTimeTables(Long courseId);

	public List<ScheduleEventVO> getScheduleEvents(Long courseId);

	public List<ScheduleEventVO> getScheduleEventsByClass(Long classId);

	public List<ScheduleEventVO> getFullScheduleEventsByClass(Long classId);

	public List<ScheduleEventVO> getFullScheduleEventsByStudent(Long studentId);

	public boolean userExists(String firstName, String lastName, Date birthDate);

	public PieChartData getInscriptionChart(long cycleId);

	public PieChartData getInscriptioLevelChart(long cycleId);

	public PieChartData getInscriptionCountryChart(long cycleId);

	public List<SubjectLevelVO> getSubjectLevels();

	public List<OnlineRegistration> getOnlineRegistrationsByType(String theType, String theValue,long cycleId);

	public int getMaxRank(Long subjectId, Long levelId);

	public String getEMails(Mail amail, int email);

	public Classe getUserClasse(User user);

	public List<Course> searchCourse(String searchText);
	
	//Ferdinand
	
	public List<Subject> searchSubject(String searchText) ;

	public List<ScheduleEventVO> getScheduleEventsByClassTerm(Long classId, Long termId);

	public List<ScheduleEventVO> getScheduleEventsByTerm(Long courseId, Long termId);

	public List<ScheduleEventVO> getFullScheduleEventsByTeacher(Long userId);

	List<StudentTuitionVO> getPaymentDue(int remindType);

	void updateStudentTuitionLatestRemindDate(List<StudentTuitionVO> studentTuitions, int reminderType);

	public List<TeamMemberVO> getTeamMembers(Long dept);

	public SchoolYear getCurrentSchoolYear();
	
	public SchoolYear getLatestSchoolYear(String matricule);
	
	public List<SDMessage> getSDMessages(Long userId,int period, Integer msgType) ;

	Integer countSDMessages(Long userId, int period);

	String countSDMessagesByType(Long userId, int period);
	
	public List<SDMessage> getSentSDMessages(Long userId, int period) ;

	public TermResult fetchTermResults(Course cours);
	
	public TermResult fetchTermResultsForStudent(Course cours, Student student);

	public Long getCourseId(Exam exam);
	
	public Long getRatioSum(Long courseId);
	
	public Long getExamsByCourseAndExamtype(Long courseId, Long examTypeId);
	
	public Long getNumberOfExamsByYearAndExamtype(Long yearId, Long examTypeId);

	public void createRattrapageGrades(Exam exam, Course course);
	
	public void createRattrapageGradeForStudent(Exam exam, Course course, Student student,Long studentCourseId);
	
	public void deleteMarksByExamAndStudentCourse(Long examId, Long studentCourseId);
	
	public List<Company> getCompany(String searchText);
	
	public List<InvoiceContact> getInvoiceContact(String searchText);
	
	public List<Invoice> searchInvoice(SearchInvoice searchInvoice);
	
	public List<Proforma> searchProforma(SearchInvoice searchInvoice);
	
	public List<String> getInvoiceNumbers();
	
	public List<String> getInvoiceNumbers(int currentYearPart);
	
	public List<String> getProformaNumbers();
	
	public List<String> getProformaNumbers(int currentYearPart);
	
	public List<InvoiceVO> getInvoices();
	
	public List<ProformaVO> getProformas();
	
	//public List<InvoiceVO> getInvoicesSearch(SearchInvoice text);
	public List<InvoiceVO> getInvoicesSearch(SearchInvoice searchInvoice);
	
	public List<ProformaVO> getProformasSearch(SearchInvoice searchInvoice);
	
	public InvoiceVO getInvoicesById(Long searchInvoice);
	
	public ProformaVO getProformaById(Long proformaId);
	//public String getInvoiceMaxNumber(Short status);
	
	
	//public List<Invoice> searchInInvoice(String searchText);

	public List<StudentProjectPhaseVO> getProjectPhases(Long studentProjectId);

	public List<StudentProjectPhaseVO> getProjectCollegePhases(Long studentProjectCollegeId, Long studentProjectId);

	public List<StudentProjectPhaseVO> getProjectCollegePhases(Long studentProjectId);
	
	public List<StudentProjectCategoryVO> getStudentProjectTopicsByCategory();

	public List<StudentProjectStudentVO> getProjectCollegeStudents(Long studentProjectId);

	public List<StudentProjectStudentVO> getProjectCollegeStudents(Long studentProjectCollegeId, Long studentProjectId);

	public List<StudentProjectCollege> getProjectCollegeByTopicId(Long studentProjectId);

	public List<StudentProjectCollege> getProjectCollegeByTopicIdAndCodeCycle(Long studentProjectId, String codeCycle);

	public int getTotalPercentagePhaseOK(Long studentProjectCollegeId, Long studentProjectId);
	
	public List<StudentProjectCollege> searchStudentProjects(String searchText);

	public List<SubjectInvoiceVO> getUserSubjects(Long userId);

	public List<YearData> getYearTuition(Long id);

	List<YearData> getYearMarks(Long id);

	List<YearData> getYearAttendance(Long id); 
	
	public List<TuitionView> getTuitionCommitment(Long studentTuitionId);

	/* Liste des engagements d'une tranche avec les paiements de ces engagements */
	public List<PaymentCommitmentVO> getCommitmentPayment(Long studentTuitionId);
	
	/* Somme des montants des engagements actifs sur une tranche de paiement */
	public Double getSumAmountCommitmentPaymentActiveByStudentTuition(Long studentTuitionId);
	
	/* Somme des remises effectuées sur une tranche de paiement */
	public Double getSumAmountRebateStudentTuition(Long studentTuitionId);
	
	public List<TuitionView> getTuitionCommitmentNew(Long studentTuitionId);
	
	public List<DepartmentVO> getActiveDepartment();
	
	public List<StudentTuitionVO> getPaymentDue();

	public List<StudentTuitionVO> getLatePaymentsBySchoolYear(SchoolYear schoolYear);

	Object executeSelectQuery(String sqlQuery);
	
	public List<StudentTranscript> getStudentTranscript(String matricule);
	
	public void deleteStudentTranscript(String matricule);
	
	public void deleteStudentTranscriptByCode(String code);

	/* Get CloseSemestreGroup by Cycle and SchoolYear */
	public CloseSemestreGroup getCloseSemestreGroupBySemestreGroupAndCycleAndSchoolYear(SemestreGroup semestreGroup, Cycle cycle, SchoolYear schoolYear);

	/* Get Course list not clotured by term and SchoolYear */
	public List<Course> getListCoursesNotCloturedByTermAndSchoolYear(Term term, SchoolYear schoolYear);
	
	public List<ParentVO> getStudentParent(Long studentId);
	
	public List<LetterContentVo> getLetterContent();
	
	public List<EmployeeDocumentType> getEmployeeAnotherDocument(Long empId);
	
	public List<EmployeeDocument> getEmployeeAnotherDocumentDocument(Long empId);
	
	// public List<UserSubjectVO> searchUserSubject(SearchInvoice searchInvoice,  Long vendeureId);
	
	public List<Level> searchLevel(String searchText);

	/* Recupération de tous les Levels qui n'ont pas Licence et Master dans leur nom 24092020 */
	// public List<Level> searchLevelNotLicenceOrMaster();
	
	public  List<OnlineRegistration> searchUserOnlineRegistration(Long userId);
	
	public List<UserOnlineRegistrationVO> getOlineUserRegistrationVO(SearchInvoice searchInvoice);
	
	public List<UserSubjectVO> getOlineRegistrationUsers(SearchInvoice searchInvoice);
	
	public List<AnyVO> getCyclesBySchoolyear(Long schoolYearId);
	
	public List<AnyVO> getLevelsBySchoolyearAndCycle(Long schoolYearId, Long cycleId);
	
	public List<AnyVO> getLevelsBySchoolyearAndCycleFromScoolday(Long schoolYearId, Long cycleId);
	
	public List<AnyVO> getLevelsBySchoolyearAndCycleOnSite(Long schoolYearId, Long cycleId);
	
	public List<AnyVO> getProspectByStatusAndLevel(AnyVO any);
	
	public List<AnyVO> getStudentBySchoolYearAndClass(AnyVO any);
	
	public List<AnyVO> adminKiosk();
	
	public List<GetConge> getEmployeeAllConge(Long empId);
	
	public List<CongeHistory> getEmployeeCongeHistory(Long empId);
	
	/* Mise à jour de la paie d'une période - Recupération de la liste des employés actifs qui n'étaient pas pris en compte avant */
	public List<Employee> findNewActiveEmployeesPeriode(Periode periode);

	public List<Level> searchLevelNotLicenceOrMaster();
	
	public List<College> getActiveCollegeFormationsProfessionnelles();
	
	public List<College> getActiveCollegeFormationsProfessionnellesEtEcolesByCycle(Cycle cycle);
	
	public List<Level> getActiveLevelsByCollege(College college);
	
	public List<StudentEnrollment> getStudentEnrollmentsBySchoolYearAndClass(Long schoolYearId, Long classeId);
	
	public List<StudentVO> getStudentVOBySchoolYearAndClass(Long schoolYearId, Long classeId);
	
	public List<Course> getCoursesBySchoolYearAndClassAndTermAndSessionType(Long schoolYearId, Long classeId, Long termId, Short sessionTypeId);
	
	public List<StudentCourse> getResgisteredCourseByStudent(Student student, Course course);
	

//	//Implement method to find the information about the course which the teacher has now
//	public Map<String, Object> getTeacherInfosCourseNow(Cico cico);
	
	public Map<String, Object> saveTimeSheetEntryDetailAutomatic(Map<String, Object> mapData);
	
	public Map<String, Object> saveTimeSheetEntryDetailAutomaticManually(Map<String, Object> mapData,Date date);
	
	public List<CourseVO> getListCourseVOTeacherToDoNowByMatricule(String matricule);
	
	public List<CourseVO> getListCourseVOTeacherToDoNowByMatriculeManually(String matricule,Date date);
	
	public List<CourseVO> getTodayTimeTableCourse();
	
	public List<CourseVO> getListCourseVOTeacherHadDoByMatricule(String matricule);

	public List<LevelSubject> searchLevelSubject(String searchText);

	public List<TimeSheetEntryDetail> getListTimeSheetEntryDetailNotCloseWhenTeacherGo(Cico cico, java.time.LocalDateTime lclDatetime, Date date);
	
	public List<CourseView> getLeveCoursesPro(Long collegeId);
	
	public List<Level> getActiveLevels();
	
	public List<LevelSubjectPro> searchLevelSubjectPro(String searchText);
	
	// sortir la liste des montants à payer pour une année scolaire
	public List<AnyVO> getStudentTuitionByYear(Long schoolYearId);
	
	public List<TuitionView> getTuitionsByYearStudent(Long schoolYearId, Long studentId, Long sEnrollmentId);
	
	//Recuperation des infortions sur contracts des enseignants
	public List<ContractDetailVO> getEmployeeOrTeacherContractsDetailByIdUser(Long userId);
	
	//16-05-2022
	public List<TimeSheetEntryDetail> getTimeSheetEntryDetailsByYearIdAndMonthIdWithCourseId(Long yearId, Long monthId, Long courseId);
	
	// Cours de la journée d'un étudiant
	
	public List<CourseVO> getStudentTodayCourse(Long studentId);
	public List<CourseVO> getAllStudentTodayCourse();
	public List<CourseVO> gettodayClassName() ;
	public List<AnyVO>  getAllStudentHaveCourseToday(AnyVO info);
	public List<AnyVO> getADateTimeTableCourse(AnyVO any);
	public List<CourseVO> getStudentADateCourse(Long studentId, Date date);
	public List<CourseVO> getTodayCoursesFromTimeTable();
	public List<AttendanceDetails> loadAttendanceDetails(Attendance att);
	public List<Attendance> getAllttendancesWithTeacherName();
	
	// FRED DJAOURA
	
	public List<AttendanceDetails>  getAttendanceDetailsByAttendanceId(Long attendanceId);
	public List<AttendanceDetails>  getAllTodayAbsentAttendanceDetails();
	public List<BigInteger> getAllTodayAbsentStudendIds();
	public List<BigInteger> getAllTodayCoursDuSoirAbsentStudendIds();
	public List<AttendanceDetails>  getAllTodayAbsentAttendanceDetailsByStudentId(BigInteger studentId);
	public List<AttendanceDetails> getAllAttendanceDetailsByStudentId(BigInteger studentId);
	public List<AttendanceDetails>  getSearchAttendanceDetails(SearchAttendance searchAttendance);
	public List<AttendanceDetails>  getSearchAttendanceDetailsByStudentId(SearchAttendance searchAttendance,BigInteger studentId);
	
	
	public List<MonthlyHours> getMonthlyHoursByTeacherAndYear(CalculHoursParams hoursParams);
	public List<DailyHours> getDailyHoursByTeacherAndMonth(CalculHoursParams hoursParams);
	public List<HoursCourse> getCourseHoursByTeacherAndDay(CalculHoursParams hoursParams);
	
	public List<CourseVO> getListCourseVOStudentToHaveNowByMatricule(String matricule);
	public String getMessageArrive(List<CourseVO> listCourseVO);
	
	public List<College> getAllProjectColleges();
	public List<College> getAllNewProjectColleges();
	
	public List<StudentProjectCategoryVO> getStudentProjectTopicsByThemeId(StudentProjectCategory theme);
	public List<StudentProjectCategoryVO> getStudentProjectByThemeId(StudentProjectCategory theme);
	public List<StudentProjectCategory> getStudentProjectThemesByCollegeId(College college);
	public List<StudentProjectCategory> getStudentNewProjectThemesByCollegeId(College college);
	
	public List<StudentProjectCategory> getStudentInterFiliereProjectThemes();
	public List<StudentProjectCategory> getMarketingDigitalProjectThemes();
	public List<StudentProjectCategory> getSupporITProjectThemes();
	
	public List<College> getAllColleges();
	public List<UserConcours> searchUserConcours(UserConcours userConcours);
	public List<UserRegistrationRequest> searchUserRegistrationRequest(UserRegistrationRequest userRegistrationRequest);

	public List<StudentCourseGlobalResult> getStudentCourseGlobalResult(StudentGlobalResultRequest request);
	
	public FiliereStats getFilieresStat(Long schoolYearId);
	
	public CountryStats getCountriesStat(Long schoolYearId);
	
	public FiliereStats getGlobalFilieresStat();
	
	public List<StudentAttendanceResponse> getStudentAttendanceWithCourses(AnyVO any);
	
	
	

}
