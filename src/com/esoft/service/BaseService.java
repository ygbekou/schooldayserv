package com.esoft.service;

import java.math.BigInteger;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import com.esoft.model.Attendance;
import com.esoft.model.AttendanceDetails;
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
import com.esoft.model.Event;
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
import com.esoft.model.OnlineRegistration;
import com.esoft.model.Payment;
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
import com.esoft.model.StudentProject;
import com.esoft.model.StudentProjectCategory;
import com.esoft.model.StudentProjectCategoryVO;
import com.esoft.model.StudentProjectCollege;
import com.esoft.model.StudentProjectPhaseVO;
import com.esoft.model.StudentProjectStudentVO;
import com.esoft.model.StudentProjectTopicPhase;
import com.esoft.model.StudentTranscript;
import com.esoft.model.StudentTuitionVO;
import com.esoft.model.Subject;
import com.esoft.model.Term;
import com.esoft.model.TermGroup;
import com.esoft.model.TimeSheetEntryDetail;
import com.esoft.model.Tuition;
import com.esoft.model.TuitionView;
import com.esoft.model.User;
import com.esoft.model.UserConcours;
import com.esoft.model.UserRegistrationRequest;
import com.esoft.model.UserSubject;
import com.esoft.model.YearData;
import com.esoft.model.grh.CongeHistory;
import com.esoft.model.grh.Employee;
import com.esoft.model.grh.EmployeeDocument;
import com.esoft.model.grh.EmployeeDocumentType;
import com.esoft.model.grh.GetConge;
import com.esoft.model.grh.LetterContentVo;
import com.esoft.model.grh.Periode;
import com.esoft.model.statistiques.CountryStats;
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
import com.esoft.vo.RunReportVO;
import com.esoft.vo.StudentCourseGlobalResult;
import com.esoft.vo.StudentVO;
import com.esoft.vo.SubjectInvoiceVO;
import com.esoft.vo.SubjectLevelVO;
import com.esoft.vo.TeacherOnlineRegistrationVo;
import com.esoft.vo.TeamMemberVO;
import com.esoft.vo.UserOnlineRegistrationVO;
import com.esoft.vo.UserSubjectVO;

@Transactional(readOnly = true)
public interface BaseService {
	@Transactional(readOnly = false)
	public void delete(Long id, Class cl);

	// @Adébayor 07/09/2021
	public void deleteAll(List<? extends BaseEntity> entities);

	public BaseEntity getById(Class cl, Long id);

	public List<BaseEntity> getUsers(Class cl, String userName, String lastName, String firstName, User user);

	public String generateMatricule(Class cl,String firstName, String lastName,
			Date birthDate, Short role);
	
	@Transactional(readOnly = false)
	public void update(BaseEntity entity, User user);

	@Transactional(readOnly = false)
	public void save(BaseEntity entity, User user);

	public void save(BaseEntity entity);
	
	public void save(List<? extends BaseEntity> entities);

	public BaseEntity load(BaseEntity entity);

	// public List<BaseEntity> loadAll(Class<?extends BaseEntity> cl);
	public List<BaseEntity> loadAll(Class<? extends BaseEntity> cl);
	
	public List<BaseEntity> loadAllOrderByColumnDesc(Class<? extends BaseEntity> cl, String stringColumn);
	
	public List<BaseEntity> loadAllOrderByColumnAsc(Class<? extends BaseEntity> cl, String column);
	
	public List<BaseEntity> loadAllOrderByDateColumnDesc(Class<? extends BaseEntity> c, String dateColumn);
	
	public List<BaseEntity> loadAllOrderByDateColumnAsc(Class<? extends BaseEntity> c, String dateColumn);

	public List<User> loadAllUsers();

	public List<BaseEntity> loadAllByParentId(Class<? extends BaseEntity> c, String parentName, String parentProperty,
			Long parentPropertyValue);

	public <T> List<BaseEntity> findByColumnValues(Class cl, String columnName, List<T> columnValues);
	
	@Transactional(readOnly = false)
	public BaseEntity findByColumn(Class cl, String columnName, Integer columnValue);

	@Transactional(readOnly = false)
	public List<BaseEntity>  findByColumn(Class cl, String columnName, Short columnValue);
	
	public BaseEntity findByColumn(Class cl, String columnName, String columnValue);
	
	public BaseEntity findByColumn(Class cl, String columnName, Long columnValue);//12/04/2022
	
	public <T> List<T> findByObjectColumn(Class<T> cl, String columnName, Object columnValue); // 08-03-2025
	
	public List<BaseEntity> findElementsByColumn(Class cl, String columnName, Boolean columnValue);//05/05/2022

	public BaseEntity findByName(Class cl, String name, String parentName, String parentProperty,
			String parentPropertyValue);

	public BaseEntity findByParents(Class cl, String firstParent, String firstParentName, String secondParent,
			String secondParentName);

	public BaseEntity findByParents(Class cl, String firstParent, Long firstParentId, String secondParent,
			Long secondParentId);

	/* Add 12042020 */
	public BaseEntity findByActiveParents(Class cl, String firstParent, Long firstParentId, String secondParent, Long secondParentId);

	public List<BaseEntity> loadByParentsIds(Class cl, String firstParent, Long firstParentId, String secondParent,
			Long secondParentId);

	public List<BaseEntity> loadByParentsIds(Class cl, String firstParent, Long firstParentId, String secondParent,
			Long secondParentId, String thirdParent, Long thirdParentId);

	public List<BaseEntity> findActiveByParentsIds(Class<? extends BaseEntity> c, String firstParentName, Long firstParentId);
	
	/* Add 26032020 */
	public List<BaseEntity> findActiveByParentsIdsWihtoutStartAtAndEndsAt(Class<? extends BaseEntity> c, String firstParentName, Long firstParentId);

	/* Add 12052020 */
	public BaseEntity findActiveByParentIdWihtoutStartAtAndEndsAt(Class<? extends BaseEntity> c, String firstParentName, Long firstParentId);
	
	public List<BaseEntity> findByParentsIds(Class<? extends BaseEntity> c, String firstParentName, Long firstParentId);
	
	public List<BaseEntity> findByColumns(Class cl, List<String> columnNames, List<String> columnValues);
	
	public List<BaseEntity> findByColumnsLongValues(Class cl, List<String> columnNames, List<Long> columnValues);
	
	public List<BaseEntity> findByColumnsAllValues(Class cl, List<String> columnNames, List<Object> columnValues);

	public List<BaseEntity> getEntityByPropertyComparison(Class cl, String propertyName1, String propertyName2);

	public List<BaseEntity> findByColumnsLike(Class cl, List<String> columnNames, List<String> columnValues);

	public void delete(BaseEntity entity);

	public List<BaseEntity> loadAllByColumn(Class cl, String columnName, Integer columnValue);
	
	public Configuration getConfig(String prop);
	
	public List<BaseEntity> loadAllByColumn(Class cl, String columnName, Long columnValue) ;
	
	public List<CourseView> getCollegeCourses(Long collegeId);
	
	public int checkStudentCollege(Long userId, Long collegeId);
	
	public List<CourseView> getSubjectCourses(Long subjectId);
	
	public List<CourseView> getLevelCourses(Long levelId);
	
	public List<CourseView> getUserCourses(Long userId);
	
	public List<CourseView> getStudentsByCourse(Long courseId);
	
	public List<CourseView> getUserCoursesBySchoolYear(Long userId,Long schoolyearId);
	
	public CourseView getOneCourseByUserAndSchoolyearAndSubject(Long userId, Long schoolyearId, Long subjectId);
	
	public List<TeamMemberVO> getTeamMembers();

	public List<CourseView> getPendingCourses(Short status, Long userId);

	public Long getCourseId(Long subjectId, Long classId);
	
	public List<Exam> findExam(String searchText) ;
	
	public List<Exam> findExamByTeacherId(String searchText, long teacherId) ;
	
	public List<MarkView> getMarks(Long examId, Long classId);
	
	public Grade findGrade( Double moyenne, Double maxMark);
	
	public List<TuitionView> getTuitions(Long schoolYearId, Long studentId, Long sEnrollmentId);

	public List<Bulletin> getTermSummaries(SchoolYear schoolYear, Classe lClass,
			Term term, User currentUser);
	
	public List<MarkView> getStudentMarks(Long schoolYearId, Long studentId);
	
	public String createReport(RunReportVO runReport);
	
	public List<String> getParameterNames(String reportFileName);
	@Transactional(readOnly = false)
	public void calculateMonth(SchoolYear schoolYear, Classe lclass, Term term, User user) ;
	@Transactional(readOnly = false)
	public void calculateSemester(SchoolYear schoolYear, Classe lclass, TermGroup termGroup, User user) ;
	@Transactional(readOnly = false)
	public void calculateYear(SchoolYear schoolYear, Classe lclass, User user);
	@Transactional(readOnly = false)
	public void lockUnlockResults(SchoolYear schoolYear, Classe lclass,	Term term, User currentUser);
	@Transactional(readOnly = false)
	public void publishResults(SchoolYear schoolYear, Classe lclass, Term term, User currentUser);
	
	public List<Object[]> getReportParameterValues(String sql);
	
	public List<ResultSummaryVO> getAllBulletins(SchoolYear schoolYear, Term term, String className, TermGroup termGroup, Long studentId);
	
	public List<AverageVO> getAveragesVOs(Long schoolYearId, String className, Long termId, Long studentId);
	
	public List<ResultSummaryVO> getAllTermGroupSummarys(SchoolYear schoolYear, TermGroup termGroup, String className);
	public List<ResultSummaryVO> getAllYearSummarys(SchoolYear schoolYear, String className);
	
	public  ChartData  getSessionChart();
	
	public ChartData getMarkProgress(SchoolYear schoolYear, Long studentId);

	public ChartData getAvgProgress(Long id);
	
	public ChartData getPaymentGraph(SchoolYear schoolYear);
	
	public ChartData getPaymentGraphTotal(SchoolYear schoolYear);
	
	public List<TuitionView> getClassTuitions(Long schoolYearId, Long classId);
	
	public List<TuitionView> getTuitionList(Long schoolYearId, Long studentId);

	public PieChartData getInscriptionChart(long cycleId);
	
	public PieChartData getInscriptioLevelChart(long cycleId);
	
	public PieChartData getInscriptionCountryChart(long cycleId);

	public List<SubjectLevelVO> getSubjectLevels();
	
	public List<OnlineRegistration> getOnlineRegistrationsByType(String theType, String theValue,long cycleId);

	public int getMaxRank(Long subjectId, Long levelId);

	public String getEMails(Mail amail, int email);
	
	public Classe getUserClasse(User user) ;

	public List<Course> searchCourse(String searchText);
	
	//Ferdinand
	public List<Subject> searchSubject(String searchText) ;
	
	List<StudentTuitionVO> getPaymentDue(int reminderType);
	
	public Currency getBaseCurrency();
	
	public void updateStudentTuitionLatestRemindDate(List<StudentTuitionVO> studentTuitions, int reminderType);

	public List<TeamMemberVO> getTeamMembers(Long dept);
	
	public SchoolYear getCurrentSchoolYear();
	
	/**
	 * Récupérer la dernière année année scolaire dans laquelle
	 * l' étudiant s'est inscrit.
	 * 
	 * @param matricule le matricule de l'étudiant
	 * @return la dernière année scolaire de l'étudiant s'il existe
	 *  et un null dans le cas contraire
	 */
	public SchoolYear getLatestSchoolYear(String matricule);
	
	public List<SDMessage> getSDMessages(Long userId,int period, Integer msgType) ;
	
	public Integer countSDMessages(Long userId, int period);
	
	public String countSDMessagesByType(Long userId, int period);
	
	public List<SDMessage> getSentSDMessages(Long userId, int period) ;
	
	@Transactional(readOnly = false)
	public void saveStudentCourse(StudentCourse studentCourse) throws Exception;

	@Transactional(readOnly = false)
	public void calculateCourseAvg(Course course);
	
	@Transactional(readOnly = false)
	public void calculateStudentCourseAvg(Course cours, Student student);
	
	public void deleteAvgByStCourse(StudentCourse st);

	public Long getCourseId(Exam exam);
	
	public Long getRatioSum(Long courseId);
	
	public Long getExamsByCourseAndExamtype(Long courseId, Long examTypeId);
	
	public Long getNumberOfExamsByYearAndExamtype(Long yearId, Long examTypeId);

	public void createRattrapageGrades(Exam exam, Course course);
	
	public void createRattrapageGradeForStudent(Exam exam, Course course, Student student,Long studentCourseId);
	
	public void deleteMarksByExamAndStudentCourse(Long examId, Long studentCourseId);
	
	 public  String generateInvoiceNumber();
	 
	 public  String generateProformaNumber();
	
	public List<Company> getCompany(String searchText);
	
	public List<InvoiceContact> getInvoiceContact(String searchText);
	
	public List<Invoice> searchInvoice(SearchInvoice searchText);
	
	public List<Proforma> searchProforma(SearchInvoice searchInvoice);
	
	public List<InvoiceVO> getInvoices();
	
	public List<ProformaVO> getProformas();
	
	public List<InvoiceVO> getInvoicesSearch(SearchInvoice searchInvoice);
	
	public List<ProformaVO> getProformasSearch(SearchInvoice searchInvoice);
	
	public InvoiceVO getInvoicesById(Long searchInvoice);
	
	public ProformaVO getProformaById(Long proformaId);
	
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
	
	public List<YearData> getYearMarks(Long id);
	
	public List<YearData> getYearAttendance(Long id); 
	
	public List<TuitionView> getTuitionCommitment(Long studentTuitionId);

	/* Liste des engagements d'une tranche avec les paiements de ces engagements */
	public List<PaymentCommitmentVO> getCommitmentPayment(Long studentTuitionId);
	
	/* Somme des montants des engagements actifs sur une tranche de paiement */
	public Double getSumAmountCommitmentPaymentActiveByStudentTuition(Long studentTuitionId);
	
	/* Somme des remises effectuées sur une tranche de paiement */
	public Double getSumAmountRebateStudentTuition(Long studentTuitionId);
	
	public List<TuitionView> getTuitionCommitmentNew(Long studentTuitionId);
	
	public List<DepartmentVO> getActiveDepartment();
	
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
	

	//Implement method to find the information about the course which the teacher has now
	public Map<String, Object> getTeacherInfosCourseNow(Cico cico);
	
	//Implement method to find the information about the course which the teacher has now (Manuel)
	public Map<String, Object> getTeacherInfosCourseNowManually(Cico cico);
	
	
	public List<CourseVO> getTodayTimeTableCourse();
	
	public Map<String, Object> saveTimeSheetEntryDetailAutomatic(Map<String, Object> mapData);
	
	public Map<String, Object> saveTimeSheetEntryDetailAutomaticManually(Map<String, Object> mapData, Date date);

	public List<LevelSubject> searchLevelSubject(String searchText);

	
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
	public List<CourseVO> gettodayClassName();
	public List<AnyVO>  getAllStudentHaveCourseToday(AnyVO info);
	public List<AnyVO> getADateTimeTableCourse(AnyVO any);
	public List<CourseVO> getStudentTodayCourse(Long studentId);
	public List<CourseVO> getStudentADateCourse(Long studentId, Date date);
	public List<CourseVO> getTodayCoursesFromTimeTable();
	public Attendance courseVOToAttendance(CourseVO course);
	public CourseVO attendanceToCourseVO(Attendance at);
	public List<Attendance> getAttendanceByTeacher(Long teacherId);
	public List<AttendanceDetails> loadAttendanceDetails(Attendance att);
	public List<Attendance> getAllttendancesWithTeacherName();
	public List<AttendanceDetails>  getAttendanceDetailsByAttendanceId(Long attendanceId);
	public List<AttendanceDetails>  getAllTodayAbsentAttendanceDetails();
	
	public List<BigInteger>  getAllTodayAbsentStudendIds();
	public List<BigInteger>  getAllTodayCoursDuSoirAbsentStudendIds();
	
	public List<AttendanceDetails>  getAllTodayAbsentAttendanceDetailsByStudentId(BigInteger studentId);
	public List<AttendanceDetails>  getAllAttendanceDetailsByStudentId(BigInteger studentId);
	
	public List<AttendanceDetails>  getSearchAttendanceDetails(SearchAttendance searchAttendance);
	
	public List<AttendanceDetails> getSearchAttendanceDetailsByStudentId(SearchAttendance searchAttendance,BigInteger studentId);
	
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
