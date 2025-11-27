package com.esoft.dao;

import java.math.BigInteger;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.sql.Timestamp;




import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.TreeSet;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import javax.persistence.EntityExistsException;

import org.apache.commons.lang3.StringUtils;
import org.apache.xmlbeans.impl.xb.xsdschema.RestrictionDocument.Restriction;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.criterion.Criterion;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.hibernate.jdbc.Work;
import org.joda.time.DateTimeConstants;
import org.joda.time.LocalDate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.orm.hibernate5.support.HibernateDaoSupport;
import org.springframework.stereotype.Repository;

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
import com.esoft.model.Cycle;
import com.esoft.model.DailyHours;
import com.esoft.model.Dataset;
import com.esoft.model.Department;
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
import com.esoft.model.PaymentCommitment;
import com.esoft.model.PaymentCommitmentVO;
import com.esoft.model.PieChartData;
import com.esoft.model.PieDataset;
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
import com.esoft.model.StudentTuitionVO;
import com.esoft.model.Subject;
import com.esoft.model.Teacher;
import com.esoft.model.Term;
import com.esoft.model.TermGroup;
import com.esoft.model.TermResult;
import com.esoft.model.TermResultDtl;
import com.esoft.model.TermResultSummary;
import com.esoft.model.TimeSheetEntry;
import com.esoft.model.TimeSheetEntryDetail;
import com.esoft.model.TimeSheetPeriod;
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
import com.esoft.model.grh.PaySlipHisory;
import com.esoft.model.grh.Periode;
import com.esoft.model.statistiques.CountryInfos;
import com.esoft.model.statistiques.CountryStats;
import com.esoft.model.statistiques.FiliereInfos;
import com.esoft.model.statistiques.FiliereStats;
import com.esoft.model.statistiques.TotauxInfos;
import com.esoft.util.Constants;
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

@Repository("baseDao")
@Scope("singleton")
public class BaseDaoImpl<T extends BaseEntity> extends HibernateDaoSupport implements BaseDao {

	public BaseDaoImpl() {
	}

	@Autowired
	public BaseDaoImpl(SessionFactory sessionFactory) {
		setSessionFactory(sessionFactory);
	}

	public void delete(BaseEntity entity) {
		getHibernateTemplate().delete(entity);
	}

	// @Adébayor 07/09/2021
	public void deleteAll(List<? extends BaseEntity> entities) {
		getHibernateTemplate().deleteAll(entities);
	}
	


	public SessionFactory getCurrentSessionFactory() {
		return getHibernateTemplate().getSessionFactory();
	}

	public BaseEntity getById(Class cl, final Long id) {
		return (BaseEntity) getHibernateTemplate().get(cl, id);
	}

	public void update(BaseEntity entity, User user) {
		entity.setModDate(new Date());
		// entity.setSchool(user.getSchool());
		entity.setModifiedBy(user.getId());
		getHibernateTemplate().update(entity);
	}
	
	
	// Carlo GBOSSOU 22/11/2023
		public void update(BaseEntity entity, Long id){
			BaseEntity existingEntity = getHibernateTemplate().get(BaseEntity.class, id);
			
			if(existingEntity != null) {
				entity.setModDate(new Date());
				getHibernateTemplate().update(existingEntity);
			}
			
			throw new EntityExistsException("This resource already exists !!");
		}


	public void save(BaseEntity entity, User user) {
		entity.setCreateDate(new Date());
		entity.setModDate(new Date());
		// entity.setSchool(user.getSchool());
		entity.setModifiedBy(user.getId());
		getHibernateTemplate().save(entity);
	}

	public void save(BaseEntity entity) {

		entity.setModDate(new Date());
		// entity.setSchool(user.getSchool());
		if (entity.getModifiedBy() == null)
			entity.setModifiedBy(1L);

		if (entity.getId() == null) {
			entity.setCreateDate(new Date());
			getHibernateTemplate().save(entity);
		} else {
			getHibernateTemplate().update(entity);
		}
	}

	public BaseEntity load(BaseEntity entity) {
		getHibernateTemplate().load(entity, entity.getId());
		return entity;
	}

	@SuppressWarnings("unchecked")
	public List<BaseEntity> loadAll(Class<? extends BaseEntity> cl) {
		return (List<BaseEntity>) getHibernateTemplate().loadAll(cl);
	}
	
	public List<BaseEntity> loadAllOrderByColumnDesc(Class<? extends BaseEntity> cl, String stringColumn) {
		BaseEntity entity = null;
		DetachedCriteria crit = DetachedCriteria.forClass(cl);

		crit.addOrder(Order.desc(stringColumn));

		List l = getHibernateTemplate().findByCriteria(crit);

		return l;
	}
	
	public List<BaseEntity> loadAllOrderByColumnAsc(Class<? extends BaseEntity> cl, String column) {
		BaseEntity entity = null;
		DetachedCriteria crit = DetachedCriteria.forClass(cl);

		crit.addOrder(Order.asc(column));

		List l = getHibernateTemplate().findByCriteria(crit);

		return l;
	}

	public List<BaseEntity> loadAllOrderByDateColumnDesc(Class<? extends BaseEntity> c, String dateColumn) {
		BaseEntity entity = null;
		DetachedCriteria crit = DetachedCriteria.forClass(c);

		crit.addOrder(Order.desc(dateColumn));

		List l = getHibernateTemplate().findByCriteria(crit);

		return l;
	}

	public List<BaseEntity> loadAllOrderByDateColumnAsc(Class<? extends BaseEntity> c, String dateColumn) {
		BaseEntity entity = null;
		DetachedCriteria crit = DetachedCriteria.forClass(c);

		crit.addOrder(Order.asc(dateColumn));

		List l = getHibernateTemplate().findByCriteria(crit);

		return l;
	}
	
	public BaseEntity findByName(Class cl, String name) {
		BaseEntity entity = null;
		DetachedCriteria crit = DetachedCriteria.forClass(cl);
		crit.add(Restrictions.eq("name", name));

		List l = getHibernateTemplate().findByCriteria(crit);

		if (l.size() > 0)
			entity = (BaseEntity) l.get(0);

		return entity;
	}

	public BaseEntity findByName(Class cl, String name, String parentName, String parentProperty,
			String parentPropertyValue) {
		BaseEntity entity = null;
		DetachedCriteria crit = DetachedCriteria.forClass(cl);
		crit.add(Restrictions.eq("name", name)).createCriteria(parentName)
				.add(Restrictions.eq(parentProperty, parentPropertyValue));
		// crit.add(Restrictions.eq(parentName, parentValue));

		List l = getHibernateTemplate().findByCriteria(crit);

		if (l.size() > 0)
			entity = (BaseEntity) l.get(0);

		return entity;
	}

	public BaseEntity findByParents(Class cl, String firstParent, String firstParentName, String secondParent,
			String secondParentName) {

		BaseEntity entity = null;
		DetachedCriteria crit = DetachedCriteria.forClass(cl);

		if (firstParent != null)
			crit.createCriteria(firstParent).add(Restrictions.eq("name", firstParentName));

		if (secondParent != null)
			crit.createCriteria(secondParent).add(Restrictions.eq("name", secondParentName));

		List l = getHibernateTemplate().findByCriteria(crit);

		if (l.size() > 0)
			entity = (BaseEntity) l.get(0);

		return entity;

	}

	public BaseEntity findByParents(Class cl, String firstParent, Long firstParentId, String secondParent,
			Long secondParentId) {

		BaseEntity entity = null;
		DetachedCriteria crit = DetachedCriteria.forClass(cl);

		if (firstParent != null)
			crit.createCriteria(firstParent).add(Restrictions.eq("id", firstParentId));

		if (secondParent != null)
			crit.createCriteria(secondParent).add(Restrictions.eq("id", secondParentId));

		List l = getHibernateTemplate().findByCriteria(crit);

		if (l.size() > 0)
			entity = (BaseEntity) l.get(0);

		return entity;

	}

	/* Add 12042020 */
	public BaseEntity findByActiveParents(Class cl, String firstParent, Long firstParentId, String secondParent, Long secondParentId) 
	{

		BaseEntity entity = null;
		DetachedCriteria crit = DetachedCriteria.forClass(cl);

		if (firstParent != null)
			crit.createCriteria(firstParent).add(Restrictions.eq("id", firstParentId));

		if (secondParent != null)
			crit.createCriteria(secondParent).add(Restrictions.eq("id", secondParentId));
		

		crit.add(Restrictions.eq("status", (short) 1));

		List l = getHibernateTemplate().findByCriteria(crit);

		if (l.size() > 0)
			entity = (BaseEntity) l.get(0);

		return entity;

	}

	public void deleteById(String cl, Long id) {
		String sql = "DELETE FROM " + cl + " WHERE id = " + id;
		Query query = getHibernateTemplate().getSessionFactory().getCurrentSession().createQuery(sql);
		int rowCount = query.executeUpdate();
	}

	public void deleteByParentIds(String cl, Map<String, Long> parentNameIds) {
		String sql = "DELETE FROM " + cl + " WHERE (1 = 1) ";

		for (String name : parentNameIds.keySet()) {
			sql += " AND " + name + ".id = " + parentNameIds.get(name);
		}

		Query query = getHibernateTemplate().getSessionFactory().getCurrentSession().createQuery(sql);
		int rowCount = query.executeUpdate();
	}

	public int deleteExamMark(Long examId) {
		String sql = "DELETE FROM Mark m WHERE m.exam.id = " + examId;
		Query query = getHibernateTemplate().getSessionFactory().getCurrentSession().createQuery(sql);
		return query.executeUpdate();
	}

	public List<BaseEntity> findByParentsIds(Class<? extends BaseEntity> c, String firstParentName, Long firstParentId,
			String secondParentName, Long secondParentId) {
		BaseEntity entity = null;
		DetachedCriteria crit = DetachedCriteria.forClass(c);

		if (firstParentName != null)
			crit.createCriteria(firstParentName).add(Restrictions.eq("id", firstParentId));
		if (secondParentName != null)
			crit.createCriteria(secondParentName).add(Restrictions.eq("id", secondParentId));

		List l = getHibernateTemplate().findByCriteria(crit);

		return l;
	}

	public List<BaseEntity> findAllByParentsIds(Class<? extends BaseEntity> c, String firstParentName,
			Long firstParentId, String secondParentName, Long secondParentId, String thirdParentName,
			Long thirdParentId) {
		BaseEntity entity = null;
		DetachedCriteria crit = DetachedCriteria.forClass(c);
		crit.createCriteria(firstParentName).add(Restrictions.eq("id", firstParentId));
		crit.createCriteria(secondParentName).add(Restrictions.eq("id", secondParentId));
		crit.createCriteria(thirdParentName).add(Restrictions.eq("id", thirdParentId));

		List l = getHibernateTemplate().findByCriteria(crit);

		return l;
	}

	public BaseEntity findByParentsIds(Class<? extends BaseEntity> c, String firstParentName, Long firstParentId,
			String secondParentName, Long secondParentId, String thirdParentName, Long thirdParentId) {

		BaseEntity entity = null;
		List l = findAllByParentsIds(c, firstParentName, firstParentId, secondParentName, secondParentId,
				thirdParentName, thirdParentId);
		if (l.size() > 0)
			entity = (BaseEntity) l.get(0);

		return entity;
	}

	public List<BaseEntity> findActiveByParentsIds(Class<? extends BaseEntity> c, String firstParentName,
			Long firstParentId) {
		BaseEntity entity = null;
		DetachedCriteria crit = DetachedCriteria.forClass(c);
		crit.add(Restrictions.eq("status", (short) 1));
		crit.add(Restrictions.le("startsAt", new Date()));
		crit.add(Restrictions.le("endsAt", new Date()));
		crit.createCriteria(firstParentName).add(Restrictions.eq("id", firstParentId));

		List l = getHibernateTemplate().findByCriteria(crit);

		return l;
	}
	
	/* Add 26032020 */
	public List<BaseEntity> findActiveByParentsIdsWihtoutStartAtAndEndsAt(Class<? extends BaseEntity> c, String firstParentName,
			Long firstParentId) {
		BaseEntity entity = null;
		DetachedCriteria crit = DetachedCriteria.forClass(c);
		crit.add(Restrictions.eq("status", (short) 1));
		crit.createCriteria(firstParentName).add(Restrictions.eq("id", firstParentId));

		List l = getHibernateTemplate().findByCriteria(crit);

		return l;
	}
	

	
	
	/* Add 12052020 */
	public BaseEntity findActiveByParentIdWihtoutStartAtAndEndsAt(Class<? extends BaseEntity> c, String firstParentName, Long firstParentId) {
		BaseEntity entity = null;
		DetachedCriteria crit = DetachedCriteria.forClass(c);
		crit.add(Restrictions.eq("status", (short) 1));
		crit.createCriteria(firstParentName).add(Restrictions.eq("id", firstParentId));

		List l = getHibernateTemplate().findByCriteria(crit);
		
		if (l.size() > 0)
			entity = (BaseEntity) l.get(0);

		return entity;
	}

	public BaseEntity findByColumn(Class cl, String columnName, String columnValue) {
		BaseEntity entity = null;
		DetachedCriteria crit = DetachedCriteria.forClass(cl);
		crit.add(Restrictions.eq(columnName, columnValue));
		List l = getHibernateTemplate().findByCriteria(crit);

		if (l.size() > 0)
			entity = (BaseEntity) l.get(0);

		return entity;
	}
	
	//12/04/2022
	public BaseEntity findByColumn(Class cl, String columnName, Long columnValue) {
		BaseEntity entity = null;
		DetachedCriteria crit = DetachedCriteria.forClass(cl);
		crit.add(Restrictions.eq(columnName, columnValue));
		List l = getHibernateTemplate().findByCriteria(crit);

		if (l.size() > 0)
			entity = (BaseEntity) l.get(0);

		return entity;
	}
	
	public <T> List<T> findByObjectColumn(Class<T> cl, String columnName, Object columnValue) {
	    DetachedCriteria crit = DetachedCriteria.forClass(cl);
	    crit.add(Restrictions.eq(columnName, columnValue));
	    return (List<T>) getHibernateTemplate().findByCriteria(crit);
	}

	
	//05/05/2022
	public List<BaseEntity> findElementsByColumn(Class cl, String columnName, Boolean columnValue) {
		BaseEntity entity = null;
		DetachedCriteria crit = DetachedCriteria.forClass(cl);
		crit.add(Restrictions.eq(columnName, columnValue));
		List l = getHibernateTemplate().findByCriteria(crit);
		return l;
	}
	

	public List<BaseEntity> findByColumns(Class cl, List<String> columnNames, List<String> columnValues) {
		BaseEntity entity = null;
		DetachedCriteria crit = DetachedCriteria.forClass(cl);
		int i = 0;
		for (String columnName : columnNames) {
			crit.add(Restrictions.eq(columnName, columnValues.get(i)).ignoreCase());
			i++;
		}

		List l = getHibernateTemplate().findByCriteria(crit);
		return l;
	}
	
	public List<BaseEntity> findByColumnsLongValues(Class cl, List<String> columnNames, List<Long> columnValues) {
		BaseEntity entity = null;
		DetachedCriteria crit = DetachedCriteria.forClass(cl);
		int i = 0;
		for (String columnName : columnNames) {
			crit.add(Restrictions.eq(columnName, columnValues.get(i)));
			i++;
		}

		List l = getHibernateTemplate().findByCriteria(crit);
		return l;
	}
	
	public List<BaseEntity> findByColumnsAllValues(Class cl, List<String> columnNames, List<Object> columnValues){
		
		BaseEntity entity = null;
		DetachedCriteria crit = DetachedCriteria.forClass(cl);
		int i = 0;
		for (String columnName : columnNames) {
			crit.add(Restrictions.eq(columnName, columnValues.get(i)));
			i++;
		}

		List l = getHibernateTemplate().findByCriteria(crit);
		return l;
	}
	
	public List<BaseEntity> findByColumnsLike(Class cl, List<String> columnNames, List<String> columnValues) {
		BaseEntity entity = null;
		DetachedCriteria crit = DetachedCriteria.forClass(cl);
		int i = 0;
		for (String columnName : columnNames) {
			crit.add(Restrictions.like(columnName, columnValues.get(i)));
			i++;
		}

		List l = getHibernateTemplate().findByCriteria(crit);
		return l;
	}

	public List<BaseEntity> loadAllByParentId(Class<? extends BaseEntity> c, String parentName, String parentProperty,
			Long parentPropertyValue) {
		DetachedCriteria crit = DetachedCriteria.forClass(c);
		crit.createCriteria(parentName).add(Restrictions.eq(parentProperty, parentPropertyValue));

		List l = getHibernateTemplate().findByCriteria(crit);

		return l;
	}

	public List<BaseEntity> loadEntitiesByParentAndDateRange(Class<? extends BaseEntity> c, String parentName,
			String parentProperty, Long parentPropertyValue, String dateColumn, Date beginDate, Date endDate) {
		DetachedCriteria crit = DetachedCriteria.forClass(c);
		crit.createCriteria(parentName).add(Restrictions.eq(parentProperty, parentPropertyValue));
		if (beginDate != null)
			crit.add(Restrictions.ge(dateColumn, beginDate));
		if (endDate != null)
			crit.add(Restrictions.le(dateColumn, endDate));

		crit.addOrder(Order.desc(dateColumn));
		List l = getHibernateTemplate().findByCriteria(crit);
		return l;
	}

	public List<BaseEntity> loadEntitiesByPropertyAndDateRange(Class<? extends BaseEntity> c, String property,
			String propertyValue, String dateColumn, Date beginDate, Date endDate) {
		DetachedCriteria crit = DetachedCriteria.forClass(c);
		crit.add(Restrictions.eq(property, propertyValue));
		if (beginDate != null)
			crit.add(Restrictions.ge(dateColumn, beginDate));
		if (endDate != null)
			crit.add(Restrictions.le(dateColumn, endDate));

		crit.addOrder(Order.desc(dateColumn));
		List l = getHibernateTemplate().findByCriteria(crit);
		return l;
	}

	@Override
	public BaseEntity findByColumn(Class cl, String columnName, Integer columnValue) {
		BaseEntity entity = null;
		DetachedCriteria crit = DetachedCriteria.forClass(cl);
		crit.add(Restrictions.eq(columnName, new Long(columnValue)));
		List l = getHibernateTemplate().findByCriteria(crit);

		if (l.size() > 0)
			entity = (BaseEntity) l.get(0);

		return entity;
	}

	@Override
	public List<BaseEntity> findByColumn(Class cl, String columnName, Short columnValue) {
		BaseEntity entity = null;
		DetachedCriteria crit = DetachedCriteria.forClass(cl);
		crit.add(Restrictions.eq(columnName, columnValue));
		return (List<BaseEntity>) getHibernateTemplate().findByCriteria(crit);
	}
		

	@Override
	public List<BaseEntity> loadAllByColumn(Class cl, String columnName, Integer columnValue) {
		BaseEntity entity = null;
		DetachedCriteria crit = DetachedCriteria.forClass(cl);
		crit.add(Restrictions.eq(columnName, columnValue.shortValue()));
		List l = getHibernateTemplate().findByCriteria(crit);

		return l;
	}

	@Override
	public List<BaseEntity> loadAllByColumn(Class cl, String columnName, Long columnValue) {
		BaseEntity entity = null;
		DetachedCriteria crit = DetachedCriteria.forClass(cl);
		crit.add(Restrictions.eq(columnName, columnValue));
		List l = getHibernateTemplate().findByCriteria(crit);

		return l;
	}

	@Override
	public List<User> loadAllUsers() {
		// TODO Auto-generated method stub

		DetachedCriteria crit = DetachedCriteria.forClass(User.class);
		crit.add(Restrictions.gt("id", 1L));
		List l = getHibernateTemplate().findByCriteria(crit);

		return l;
	}

	public <T> List<BaseEntity> findByColumnValues(Class cl, String columnName, List<T> columnValues) {
		List l = new ArrayList<>();
		if(!columnValues.isEmpty()) {
			DetachedCriteria crit = DetachedCriteria.forClass(cl);
			crit.add(Restrictions.in(columnName, columnValues));
			l = getHibernateTemplate().findByCriteria(crit);
		}
		
		return l;
	}

	@Override
	public List<BaseEntity> getUsers(Class cl, String userName, String lastName, String firstName, User user) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<BaseEntity> getMenus(Class cl, String menuName) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<News> getAllSortedNews() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Configuration getConfig(String prop) {
		// TODO Auto-generated method stub
		return (Configuration) findByColumn(Configuration.class, "name", prop);
	}

	public List<CourseView> getCollegeCourses(Long collegeId) {
		List<CourseView> courses = new ArrayList<CourseView>();

		Session session = getHibernateTemplate().getSessionFactory().openSession();

		College col = (College) getHibernateTemplate().get(College.class, collegeId);
		String sqlQuery = null;
//		if (col.getCollegeType() <= 1) {// ordinaire et PRO
//
//			sqlQuery = "SELECT DISTINCT S.NAME SUBJECT, S.OBJECTIF,S.SYLLABUS, L.NAME LEVEL, CR.MAX_MARK, S.CODE, '', S.SUBJECT_ID,CR.CREDIT, TM.NAME TNAME "
//					+ "FROM SUBJECT S, COLLEGE C, LEVELS L, CLASS CL , COURSE CR LEFT OUTER JOIN TERM TM ON (TM.TERM_ID=CR.TERM_ID) "
//					+ "WHERE S.SUBJECT_ID =CR.SUBJECT_ID " + "AND C.COLLEGE_ID=L.COLLEGE_ID "
//					+ "AND CL.LEVEL_ID=L.LEVEL_ID " + "AND CL.CLASS_ID=CR.CLASS_ID "
//					+ "AND C.COLLEGE_ID =? ORDER BY L.NAME,TM.NAME";
//		} else {// LMD
//
//			sqlQuery = "SELECT DISTINCT  S.NAME SUBJECT, S.OBJECTIF, S.SYLLABUS, L.NAME LEVEL, 0, S.CODE, PR.PREQ, S.SUBJECT_ID,S.CREDIT, TM.NAME TNAME, "
//					+ "LS.COURSE_NUMBER_HOURS, LS.TP_NUMBER_HOURS, LS.PERSONNAL_NUMBER_HOURS "
//					+ "FROM  COLLEGE C, LEVELS L, LEVEL_SUBJECT LS LEFT OUTER JOIN TERM TM ON (TM.TERM_ID=LS.TERM_ID) "
//					+ "INNER JOIN SUBJECT S ON (S.SUBJECT_ID =LS.SUBJECT_ID) "
//					+ "LEFT OUTER JOIN (SELECT PR.SUBJECT_ID, GROUP_CONCAT(DISTINCT S.CODE ORDER BY S.CODE  ASC SEPARATOR ' , ') PREQ FROM PREREQUISIT PR, SUBJECT S "
//					+ "WHERE PR.REQ_SUBJECT_ID = S.SUBJECT_ID "
//					+ "GROUP BY PR.SUBJECT_ID) PR ON (PR.SUBJECT_ID = S.SUBJECT_ID) "
//					+ "WHERE C.COLLEGE_ID=L.COLLEGE_ID " + "AND LS.LEVEL_ID=L.LEVEL_ID   "
//					+ "AND C.COLLEGE_ID =? ORDER BY L.NAME,TM.NAME";
//		}
		if (col.getCollegeType() <= 1) {// ordinaire et PRO

			sqlQuery = "SELECT DISTINCT S.NAME SUBJECT, S.OBJECTIF,S.SYLLABUS, L.NAME LEVEL, CR.MAX_MARK, S.CODE, '', S.SUBJECT_ID,CR.CREDIT, TM.NAME TNAME, "
					+ "IFNULL((SELECT CG.NAME FROM COURSE_GROUPE_CODE CG WHERE CG.COURSE_GROUPE_CODE_ID = CR.COURSE_GROUPE_CODE_ID ORDER BY CR.COURSE_ID DESC LIMIT 1), '---') AS COURSE_GROUPE_NAME "
					+ "FROM SUBJECT S, COLLEGE C, LEVELS L, CLASS CL , COURSE CR LEFT OUTER JOIN TERM TM ON (TM.TERM_ID=CR.TERM_ID) "
					+ "WHERE S.SUBJECT_ID =CR.SUBJECT_ID AND C.COLLEGE_ID=L.COLLEGE_ID "
					+ "AND CL.LEVEL_ID=L.LEVEL_ID AND CL.CLASS_ID=CR.CLASS_ID "
					+ "AND L.STATUS=1 AND C.COLLEGE_ID = " + collegeId + " ORDER BY L.NAME,TM.NAME";
		} else {// LMD

			sqlQuery = "SELECT DISTINCT  S.NAME SUBJECT, S.OBJECTIF, S.SYLLABUS, L.NAME LEVEL, 0, S.CODE, PR.PREQ, S.SUBJECT_ID,S.CREDIT, TM.NAME TNAME, "
					+ "LS.COURSE_NUMBER_HOURS, LS.TP_NUMBER_HOURS, LS.PERSONNAL_NUMBER_HOURS, "
					+ "IFNULL((SELECT CG.NAME FROM COURSE_GROUPE_CODE CG, COURSE CR, CLASS CLS WHERE CG.COURSE_GROUPE_CODE_ID = CR.COURSE_GROUPE_CODE_ID AND CR.SUBJECT_ID = S.SUBJECT_ID AND CR.CLASS_ID=CLS.CLASS_ID AND CLS.LEVEL_ID=L.LEVEL_ID ORDER BY CR.COURSE_ID DESC LIMIT 1), '---') AS COURSE_GROUPE_NAME "
					+ "FROM  COLLEGE C, LEVELS L, LEVEL_SUBJECT LS LEFT OUTER JOIN TERM TM ON (TM.TERM_ID=LS.TERM_ID) "
					+ "INNER JOIN SUBJECT S ON (S.SUBJECT_ID =LS.SUBJECT_ID) "
					+ "LEFT OUTER JOIN (SELECT PR.SUBJECT_ID, GROUP_CONCAT(DISTINCT S.CODE ORDER BY S.CODE  ASC SEPARATOR ' , ') PREQ FROM PREREQUISIT PR, SUBJECT S "
					+ "WHERE PR.REQ_SUBJECT_ID = S.SUBJECT_ID "
					+ "GROUP BY PR.SUBJECT_ID) PR ON (PR.SUBJECT_ID = S.SUBJECT_ID) "
					+ "WHERE C.COLLEGE_ID=L.COLLEGE_ID AND LS.LEVEL_ID=L.LEVEL_ID   "
					+ "AND L.STATUS=1 AND LS.STATUS=1 AND C.COLLEGE_ID = " + collegeId + " ORDER BY L.NAME,TM.NAME";
		}
		Query query = session.createSQLQuery(sqlQuery);

//		query.setParameter("ID", collegeId);
		List<Object[]> objects = query.list();

		for (Object[] obj : objects) {
			CourseView cv = new CourseView();
			cv.setName((String) obj[0]);
			cv.setDescription((String) obj[1]);
			cv.setSyllabusName((String) obj[2]);
			cv.setLevel((String) obj[3]);
			cv.setMaxMark(obj[4] != null ? new Double(obj[4].toString()) : null);
			cv.setCode((String) obj[5]);
			cv.setPrereq((String) obj[6]);
			cv.setId(new Long(obj[7].toString()));
			cv.setCredit(obj[8] != null ? new Integer(obj[8].toString()) : null);
			cv.setTermName((String) obj[9]);
			cv.setCourseNumberHours(obj[10] != null ? new Integer(obj[10].toString()) : null);
			cv.setTpNumberHours(obj[11] != null ? new Integer(obj[11].toString()) : null);
			cv.setPersonnalNumberHours(obj[12] != null ? new Integer(obj[12].toString()) : null);
			
			if (col.getCollegeType() <= 1) {// ordinaire et PRO
				cv.setGroupeCode((String) obj[10]);
			}else {
				cv.setGroupeCode((String) obj[13]); 
			}
			
			courses.add(cv);
		}
		session.close();
		return courses;
	}
	
	public List<CourseView> getLeveCoursesPro(Long collegeId) {
		List<CourseView> courses = new ArrayList<CourseView>();

		Session session = getHibernateTemplate().getSessionFactory().openSession();

		// College col = (College) getHibernateTemplate().get(College.class, collegeId);
		String sqlQuery = null;
	 

			sqlQuery = " SELECT DISTINCT SU.NAME, SU.DESCRIPTION, SU.EXAM, SU.DURATION "
					+" FROM LEVEL_SUBJECT_PRO LS INNER JOIN SUBJECT SU ON(SU.SUBJECT_ID = LS.SUBJECT_ID) "
					+" INNER JOIN LEVELS LE ON (LE.LEVEL_ID = LS.LEVEL_ID) "
					+" WHERE LS.LEVEL_ID = ? AND LS.STATUS = 1";
		
		Query query = session.createSQLQuery(sqlQuery);

		query.setParameter(0, collegeId);
		List<Object[]> objects = query.list();

		for (Object[] obj : objects) {
			CourseView cv = new CourseView();
			cv.setName((String) obj[0]);
			cv.setDescription((String) obj[1]);
			cv.setExam((String) obj[2]);
			cv.setDurationPro(obj[3] != null ? new Long(obj[3].toString()) : null);
			courses.add(cv);
		}
		session.close();
		return courses;
	}

	@Override
	public int checkStudentCollege(Long userId, Long collegeId) {
		// TODO Auto-generated method stub
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();

			String sqlQuery = "SELECT ST.USER_ID FROM SENROLLMENT SE "
					+ "INNER JOIN STUDENT ST ON (SE.STUDENT_ID = ST.STUDENT_ID) "
					+ "INNER JOIN CLASS C ON (SE.CLASS_ID = C.CLASS_ID) "
					+ "INNER JOIN LEVELS L ON (C.LEVEL_ID = L.LEVEL_ID) " + "WHERE ST.USER_ID = ? &&  L.COLLEGE_ID = ?";

			Query query = session.createSQLQuery(sqlQuery);
			query.setParameter(0, userId);
			query.setParameter(1, collegeId);

			List<Integer> objects = query.list();
			session.close();

			if (objects == null || objects.size() == 0) {
				return 0;
			} else {
				return 1;
			}

		} catch (Exception e) {
			e.printStackTrace();
			return 0;
		}

	}

	public List<CourseView> getSubjectCourses(Long subjectId) {
		List<CourseView> courses = new ArrayList<CourseView>();

		Session session = getHibernateTemplate().getSessionFactory().openSession();

		String sqlQuery = "SELECT DISTINCT S.NAME SUBJECT, S.OBJECTIF, CR.MAX_MARK, S.CODE, "
				+ "CR.PREREQ, U.FIRST_NAME, U.LAST_NAME, CR.BEGIN_DATE,CR.END_DATE, CR.CREDIT, TM.NAME TNAME "
				+ "FROM SUBJECT S, TEACHER T, USERS U, CLASS CL, COURSE CR LEFT OUTER JOIN TERM TM ON (TM.TERM_ID=CR.TERM_ID) "
				+ "WHERE S.SUBJECT_ID = CR.SUBJECT_ID " + "AND CL.CLASS_ID = CR.CLASS_ID "
				+ "AND CR.TEACHER_ID = T.TEACHER_ID " + "AND T.USER_ID = U.USER_ID "
				+ "AND S.SUBJECT_ID = ? ORDER BY BEGIN_DATE ";

		Query query = session.createSQLQuery(sqlQuery);

		query.setParameter(0, subjectId);
		List<Object[]> objects = query.list();

		for (Object[] obj : objects) {
			CourseView cv = new CourseView();
			cv.setName((String) obj[0]);
			cv.setDescription((String) obj[1]);
			cv.setMaxMark(obj[2] != null ? new Double(obj[2].toString()) : null);
			cv.setCode((String) obj[3]);
			cv.setPrereq((String) obj[4]);
			cv.setTeacherFirstName((String) obj[5]);
			cv.setTeacherLastName((String) obj[6]);
			cv.setBeginDate((Date) obj[7]);
			cv.setEndDate((Date) obj[8]);
			cv.setCredit(obj[9] != null ? new Integer(obj[9].toString()) : null);
			cv.setTermName((String) obj[10]);
			courses.add(cv);
		}
		session.close();
		return courses;
	}

	public List<CourseView> getLevelCourses(Long levelId) {
		List<CourseView> courses = new ArrayList<CourseView>();

		Session session = getHibernateTemplate().getSessionFactory().openSession();
		String sqlQuery = "SELECT DISTINCT S.NAME SUBJECT, S.OBJECTIF, S.EXAM EXAM, S.DURATION, S.CODE,'', CR.CREDIT , TM.NAME TNAME "
				+ "FROM SUBJECT S, COLLEGE C, LEVELS L,  CLASS CL, COURSE CR LEFT OUTER JOIN TERM TM ON (TM.TERM_ID=CR.TERM_ID)  "
				+ "WHERE S.SUBJECT_ID =CR.SUBJECT_ID " + "AND C.COLLEGE_ID=L.COLLEGE_ID "
				+ "AND CL.LEVEL_ID=L.LEVEL_ID " + "AND CL.CLASS_ID=CR.CLASS_ID "
				+ "AND L.LEVEL_ID =? ORDER BY TM.NAME,S.CODE";

		Query query = session.createSQLQuery(sqlQuery);

		query.setParameter(0, levelId);
		List<Object[]> objects = query.list();

		for (Object[] obj : objects) {
			CourseView cv = new CourseView();
			cv.setName((String) obj[0]);
			cv.setDescription((String) obj[1]);
			cv.setExam((String) obj[2]);
			cv.setDuration(obj[3] != null ? new Double(obj[3].toString()) : null);
			cv.setCode((String) obj[4]);
			cv.setPrereq((String) obj[5]);
			cv.setCredit(obj[6] != null ? new Integer(obj[6].toString()) : null);
			cv.setTermName((String) obj[7]);
			courses.add(cv);
		}
		session.close();
		return courses;
	}

	/*
	public List<CourseView> getUserCourses(Long userId) {
		List<CourseView> courses = new ArrayList<CourseView>();

		Session session = getHibernateTemplate().getSessionFactory().openSession();

		String sqlQuery = "SELECT S.CODE,S.NAME, CR.BEGIN_DATE,CR.END_DATE,SC.STUDENT_COURSE_ID,CR.COST,SUM(CP.AMOUNT) AMOUNT, "
				+ "SY.NAME SYEAR, TM.NAME TERM, CONCAT_WS(' ', TC.FIRST_NAME, TC.LAST_NAME) TNAME, "
				+ "SC.STATUS, CR.CREDIT, S.DESCRIPTION, S.SUBJECT_ID, SC.COURSE_ID, CL.NAME CLASSE, CR.SESSION_TYPE, CG.NAME COURSEGROUPE,  AV.AVERAGE_MARK, "
				+ "AV.RANK_NBR "
				+ "FROM STUDENT_COURSE SC INNER JOIN COURSE CR ON (SC.COURSE_ID = CR.COURSE_ID) "
				+ "INNER JOIN SUBJECT S ON (S.SUBJECT_ID =CR.SUBJECT_ID )  "
				+ "INNER JOIN CLASS CL ON (CL.CLASS_ID =CR.CLASS_ID )  "
				+ "INNER JOIN STUDENT ST ON (ST.STUDENT_ID=SC.STUDENT_ID) "
				+ "INNER JOIN TEACHER TC ON (TC.TEACHER_ID=CR.TEACHER_ID) "
				+ "INNER JOIN USERS U ON (U.USER_ID=ST.USER_ID)  "
				+ "LEFT JOIN AVERAGES AV ON (AV.COURSE_ID = SC.COURSE_ID AND AV.STUDENT_ID = ST.STUDENT_ID AND AV.SUBJECT_ID = CR.SUBJECT_ID) "
				+ "LEFT OUTER JOIN COURSE_PAYMENT CP ON (SC.STUDENT_COURSE_ID=CP.STUDENT_COURSE_ID) "
				+ "LEFT OUTER JOIN SCHOOLYEAR SY ON (SC.SCHOOLYEAR_ID = SY.SCHOOLYEAR_ID) "
				+ "LEFT OUTER JOIN TERM TM ON (TM.TERM_ID =SC.TERM_ID) " 
				+ "LEFT OUTER JOIN COURSE_GROUPE_CODE CG ON (CR.COURSE_GROUPE_CODE_ID = CG.COURSE_GROUPE_CODE_ID) " + "WHERE ST.USER_ID=? "
				+ "GROUP  BY S.NAME, S.CODE,CR.BEGIN_DATE, CR.END_DATE, SC.STUDENT_COURSE_ID,  CR.CREDIT, CL.NAME,"
				+ "SC.STATUS, CR.COST, SY.NAME, TM.NAME,CONCAT_WS(' ', TC.FIRST_NAME, TC.LAST_NAME), S.DESCRIPTION, S.SUBJECT_ID";

		Query query = session.createSQLQuery(sqlQuery);

		query.setParameter(0, userId);
		List<Object[]> objects = query.list();

		for (Object[] obj : objects) {
			CourseView cv = new CourseView();
			cv.setCode((String) obj[0]);
			cv.setName((String) obj[1]);
			cv.setBeginDate((Date) obj[2]);
			cv.setEndDate((Date) obj[3]);
			cv.setStudentCourseId(new Long(obj[4].toString()));
			cv.setCost(obj[5] != null ? new Double(obj[5].toString()) : 0);
			cv.setPaid(obj[6] != null ? new Double(obj[6].toString()) : 0);
			cv.setToPay(cv.getCost() - cv.getPaid());
			cv.setYear((String) obj[7]);
			cv.setTermName((String) obj[8]);
			cv.setTeacherName((String) obj[9]);
			cv.setCourseStatus(this.getCourseStatus(Integer.parseInt("" + ((Byte) obj[10]))));
			cv.setStatus(Short.parseShort("" + ((Byte) obj[10])));
			//cv.setPrereq((String) obj[11]);
			cv.setCredit((obj[11] != null ? new Integer(obj[11].toString()) : 0));
			cv.setDescription(obj[12] == null ? "" : obj[12].toString());
			cv.setId(((Integer) obj[13]).longValue());
			cv.setCourseId(((Integer) obj[14]).longValue());
			cv.setClasse((String) obj[15]);
			cv.setSessionType(Short.parseShort("" + ((Byte) obj[16])));
			cv.setGroupeCode((String) obj[17]);
			cv.setAverageMark((Double) obj[18]);
			//cv.setRankNbr((obj[19] != null ? new Integer(obj[19].toString()) : 0));
			cv.setRankNbr((Integer) obj[19]);
			courses.add(cv);
		}
		session.close();
		return courses;
	}
	*/
	
	public List<CourseView> getUserCourses(Long userId) {
	    List<CourseView> courses = new ArrayList<>();

	    Session session = getHibernateTemplate().getSessionFactory().openSession();

	    String sqlQuery =
	        "SELECT " +
	        "  S.CODE, " +
	        "  S.NAME, " +
	        "  CR.BEGIN_DATE, " +
	        "  CR.END_DATE, " +
	        "  SC.STUDENT_COURSE_ID, " +
	        "  CR.COST, " +
	        "  SUM(CP.AMOUNT) AS AMOUNT, " +
	        "  SY.NAME AS SYEAR, " +
	        "  TM.NAME AS TERM, " +
	        "  CONCAT_WS(' ', TC.FIRST_NAME, TC.LAST_NAME) AS TNAME, " +
	        "  SC.STATUS, " +
	        "  CR.CREDIT, " +
	        "  S.DESCRIPTION, " +
	        "  S.SUBJECT_ID, " +
	        "  SC.COURSE_ID, " +
	        "  CL.NAME AS CLASSE, " +
	        "  CR.SESSION_TYPE, " +
	        "  CG.NAME AS COURSEGROUPE, " +
	        "  MAX(AV.AVERAGE_MARK) AS AVERAGE_MARK, " +
	        "  MAX(AV.RANK_NBR) AS RANK_NBR " +
	        "FROM STUDENT_COURSE SC " +
	        "INNER JOIN COURSE CR ON SC.COURSE_ID = CR.COURSE_ID " +
	        "INNER JOIN SUBJECT S ON S.SUBJECT_ID = CR.SUBJECT_ID " +
	        "INNER JOIN CLASS CL ON CL.CLASS_ID = CR.CLASS_ID " +
	        "INNER JOIN STUDENT ST ON ST.STUDENT_ID = SC.STUDENT_ID " +
	        "INNER JOIN TEACHER TC ON TC.TEACHER_ID = CR.TEACHER_ID " +
	        "INNER JOIN USERS U ON U.USER_ID = ST.USER_ID " +
	        "LEFT JOIN AVERAGES AV ON AV.COURSE_ID = SC.COURSE_ID " +
	        "  AND AV.STUDENT_ID = ST.STUDENT_ID " +
	        "  AND AV.SUBJECT_ID = CR.SUBJECT_ID " +
	        "LEFT JOIN COURSE_PAYMENT CP ON SC.STUDENT_COURSE_ID = CP.STUDENT_COURSE_ID " +
	        "LEFT JOIN SCHOOLYEAR SY ON SC.SCHOOLYEAR_ID = SY.SCHOOLYEAR_ID " +
	        "LEFT JOIN TERM TM ON TM.TERM_ID = SC.TERM_ID " +
	        "LEFT JOIN COURSE_GROUPE_CODE CG ON CR.COURSE_GROUPE_CODE_ID = CG.COURSE_GROUPE_CODE_ID " +
	        "WHERE ST.USER_ID = ? " +
	        "GROUP BY " +
	        "  S.CODE, S.NAME, CR.BEGIN_DATE, CR.END_DATE, SC.STUDENT_COURSE_ID, " +
	        "  CR.COST, SY.NAME, TM.NAME, TC.FIRST_NAME, TC.LAST_NAME, " +
	        "  SC.STATUS, CR.CREDIT, S.DESCRIPTION, S.SUBJECT_ID, SC.COURSE_ID, " +
	        "  CL.NAME, CR.SESSION_TYPE, CG.NAME";

	    Query query = session.createSQLQuery(sqlQuery);
	    query.setParameter(0, userId);

	    List<Object[]> objects = query.list();

	    for (Object[] obj : objects) {
	        CourseView cv = new CourseView();
	        cv.setCode((String) obj[0]);
	        cv.setName((String) obj[1]);
	        cv.setBeginDate((Date) obj[2]);
	        cv.setEndDate((Date) obj[3]);
	        cv.setStudentCourseId(Long.valueOf(obj[4].toString()));
	        cv.setCost(obj[5] != null ? Double.valueOf(obj[5].toString()) : 0.0);
	        cv.setPaid(obj[6] != null ? Double.valueOf(obj[6].toString()) : 0.0);
	        cv.setToPay(cv.getCost() - cv.getPaid());
	        cv.setYear((String) obj[7]);
	        cv.setTermName((String) obj[8]);
	        cv.setTeacherName((String) obj[9]);
	        cv.setCourseStatus(this.getCourseStatus(Integer.parseInt("" + ((Byte) obj[10]))));
	        cv.setStatus(Short.parseShort("" + ((Byte) obj[10])));
	        cv.setCredit(obj[11] != null ? Integer.valueOf(obj[11].toString()) : 0);
	        cv.setDescription(obj[12] != null ? obj[12].toString() : "");
	        cv.setId(((Number) obj[13]).longValue());
	        cv.setCourseId(((Number) obj[14]).longValue());
	        cv.setClasse((String) obj[15]);
	        cv.setSessionType(Short.parseShort("" + ((Byte) obj[16])));
	        cv.setGroupeCode((String) obj[17]);
	        cv.setAverageMark(obj[18] != null ? ((Number) obj[18]).doubleValue() : null);
	        cv.setRankNbr(obj[19] != null ? ((Number) obj[19]).intValue() : null);
	        courses.add(cv);
	    }

	    session.close();
	    return courses;
	}

	
	public List<CourseView> getStudentsByCourse(Long courseId) {
	    List<CourseView> sts = new ArrayList<CourseView>();

	    Session session = getHibernateTemplate().getSessionFactory().openSession();

	    String sqlQuery = "SELECT ST.MATRICULE, ST.LAST_NAME, ST.FIRST_NAME, CL.NAME AS CLASSE, SC.STATUS, "
	            + "S.CODE, S.NAME, CONCAT(TC.FIRST_NAME, ' ', TC.LAST_NAME) AS TEACHER_NAME, CR.CREDIT, "
	            + "SC.STUDENT_COURSE_ID, CR.COST, SUM(CP.AMOUNT) AS AMOUNT_PAID, SY.NAME AS SCHOOL_YEAR, "
	            + "TM.NAME AS TERM, CR.SESSION_TYPE, CG.NAME AS COURSE_GROUP, CR.BEGIN_DATE, CR.END_DATE, "
	            + "S.SUBJECT_ID, CR.COURSE_ID "
	            + "FROM COURSE CR "
	            + "INNER JOIN SUBJECT S ON CR.SUBJECT_ID = S.SUBJECT_ID "
	            + "INNER JOIN CLASS CL ON CR.CLASS_ID = CL.CLASS_ID "
	            + "INNER JOIN TEACHER TC ON CR.TEACHER_ID = TC.TEACHER_ID "
	            + "INNER JOIN STUDENT_COURSE SC ON CR.COURSE_ID = SC.COURSE_ID "
	            + "INNER JOIN STUDENT ST ON SC.STUDENT_ID = ST.STUDENT_ID "
	            + "INNER JOIN USERS U ON ST.USER_ID = U.USER_ID "
	            + "LEFT JOIN COURSE_PAYMENT CP ON SC.STUDENT_COURSE_ID = CP.STUDENT_COURSE_ID "
	            + "LEFT JOIN SCHOOLYEAR SY ON SC.SCHOOLYEAR_ID = SY.SCHOOLYEAR_ID "
	            + "LEFT JOIN TERM TM ON SC.TERM_ID = TM.TERM_ID "
	            + "LEFT JOIN COURSE_GROUPE_CODE CG ON CR.COURSE_GROUPE_CODE_ID = CG.COURSE_GROUPE_CODE_ID "
	            + "WHERE CR.COURSE_ID = ? "
	            + "GROUP BY ST.MATRICULE, ST.LAST_NAME, ST.FIRST_NAME, CL.NAME, SC.STATUS, "
	            + "S.CODE, S.NAME, TC.FIRST_NAME, TC.LAST_NAME, CR.CREDIT, "
	            + "SC.STUDENT_COURSE_ID, CR.COST, SY.NAME, TM.NAME, CR.SESSION_TYPE, "
	            + "CG.NAME, CR.BEGIN_DATE, CR.END_DATE, S.SUBJECT_ID, CR.COURSE_ID "
	            + "ORDER BY ST.LAST_NAME, ST.FIRST_NAME";

	    Query query = session.createSQLQuery(sqlQuery);
	    query.setParameter(0, courseId);
	    List<Object[]> objects = query.list();

	    for (Object[] obj : objects) {
	        CourseView cv = new CourseView();
	        
	        // Informations étudiant avec vérifications null
	        cv.setStudentName(getSafeString(obj[1]) + " " + getSafeString(obj[2]));
	        cv.setCode(getSafeString(obj[0]));
	        cv.setClasse(getSafeString(obj[3]));
	        
	        if (obj[4] != null) {
	            cv.setStatus(Short.parseShort(obj[4].toString()));
	            cv.setCourseStatus(this.getCourseStatus(Integer.parseInt(obj[4].toString())));
	        }
	        
	        // Informations cours avec vérifications null
	        cv.setName(getSafeString(obj[6]));
	        cv.setTeacherName(getSafeString(obj[7]));
	        
	        if (obj[8] != null) cv.setCredit(Integer.parseInt(obj[8].toString()));
	        if (obj[9] != null) cv.setStudentCourseId(Long.parseLong(obj[9].toString()));
	        
	        // Initialiser cost et paid avec des valeurs par défaut
	        double cost = 0.0;
	        double paid = 0.0;
	        
	        if (obj[10] != null) cost = Double.parseDouble(obj[10].toString());
	        if (obj[11] != null) paid = Double.parseDouble(obj[11].toString());
	        
	        cv.setCost(cost);
	        cv.setPaid(paid);
	        cv.setToPay(cost - paid); 
	        
	        cv.setYear(getSafeString(obj[12]));
	        cv.setTermName(getSafeString(obj[13]));
	        
	        if (obj[14] != null) cv.setSessionType(Short.parseShort(obj[14].toString()));
	        
	        cv.setGroupeCode(getSafeString(obj[15]));
	        cv.setBeginDate((Date) obj[16]);
	        cv.setEndDate((Date) obj[17]);
	        
	  
	        // cv.setDescription(getSafeString(obj[18]));
	        
	        if (obj[18] != null) cv.setId(Long.parseLong(obj[18].toString()));
	        if (obj[19] != null) cv.setCourseId(Long.parseLong(obj[19].toString()));
	        
	        cv.setExam(getSafeString(obj[5]));
	        
	        sts.add(cv);
	    }
	    session.close();
	    return sts;
	}

	private String getSafeString(Object obj) {
	    return obj != null ? obj.toString() : "";
	}
	// liste des cours d'un étudiant pour lesquelles il n'a pas encore reussi (le status est différent de 3)
	
	public List<CourseView> getStudentCoursesNv(long studentId) {
	    List<CourseView> courses = new ArrayList<CourseView>();
	    Session session = null;
	    
	    try {
	        session = getHibernateTemplate().getSessionFactory().openSession();

	        String sql = "SELECT " +
	                 "S.CODE AS CODE, " + 
	                 "S.NAME AS NAME, " +
	                 "TM.NAME AS TERM, SY.NAME AS YEAR, " +
	                 "SC.STATUS AS STATUS, " +
	                 "MAX(CR.SESSION_TYPE) AS LAST_SESSION_TYPE " +
	                 "FROM STUDENT_COURSE SC " +
	                 "INNER JOIN COURSE CR ON SC.COURSE_ID = CR.COURSE_ID " +
	                 "INNER JOIN SUBJECT S ON S.SUBJECT_ID = CR.SUBJECT_ID " +
	                 "INNER JOIN TERM TM ON (TM.TERM_ID =SC.TERM_ID) " +
	                 "INNER JOIN SCHOOLYEAR SY ON (SC.SCHOOLYEAR_ID = SY.SCHOOLYEAR_ID)" +
	                 "WHERE SC.STUDENT_ID = ? " +
	                 "  AND S.SUBJECT_ID NOT IN ( " +
	                 "      SELECT DISTINCT C.SUBJECT_ID " +
	                 "      FROM STUDENT_COURSE SC " +
	                 "      INNER JOIN COURSE C ON C.COURSE_ID = SC.COURSE_ID " +
	                 "      INNER JOIN SUBJECT SUB ON SUB.SUBJECT_ID = C.SUBJECT_ID " +
	                 "      WHERE SC.STUDENT_ID = ? " +
	                 "        AND SC.STATUS = 3 " +
	                 "  ) " +
	                 "GROUP BY S.SUBJECT_ID, S.CODE, S.NAME, TM.NAME, SY.NAME, SC.STATUS";
	        
	        Query query = session.createSQLQuery(sql);
	        query.setParameter(0, studentId);
	        query.setParameter(1, studentId); 
	        
	        List<Object[]> objects = query.list();

	        for (Object[] obj : objects) {
	            CourseView cv = new CourseView();
	            cv.setCode((String) obj[0]);
	            cv.setName((String) obj[1]);
	            cv.setTermName((String) obj[2]);            
	            cv.setYear((String) obj[3]);

	            cv.setStatus(obj[4] != null ? ((Number) obj[4]).shortValue() : 0);
	            cv.setSessionType(obj[5] != null ? ((Number) obj[5]).shortValue() : 0);
	            
	            cv.setCourseStatus(this.getCourseStatus(cv.getStatus().intValue()));
	            
	            courses.add(cv);
	        }
	    } finally {
	        if (session != null && session.isOpen()) {
	            session.close();
	        }
	    }
	    return courses;
	}
	
	// obtenir les cours dans lesquels un étudiant est inscrit une année universitaire
	public List<CourseView> getUserCoursesBySchoolYear(Long userId, Long schoolyearId) {
		List<CourseView> courses = new ArrayList<CourseView>();

		Session session = getHibernateTemplate().getSessionFactory().openSession();

		String sqlQuery = "SELECT S.CODE,S.NAME, CR.BEGIN_DATE,CR.END_DATE,SC.STUDENT_COURSE_ID,CR.COST,SUM(CP.AMOUNT) AMOUNT, "
				+ "SY.NAME SYEAR, TM.NAME TERM, CONCAT_WS(' ', TC.FIRST_NAME, TC.LAST_NAME) TNAME, "
				+ "SC.STATUS, '', CR.CREDIT, S.DESCRIPTION, S.SUBJECT_ID, SC.COURSE_ID, CL.NAME CLASSE, CR.SESSION_TYPE, CG.NAME COURSEGROUPE "
				+ "FROM STUDENT_COURSE SC INNER JOIN COURSE CR ON (SC.COURSE_ID = CR.COURSE_ID) "
				+ "INNER JOIN SUBJECT S ON (S.SUBJECT_ID =CR.SUBJECT_ID )  "
				+ "INNER JOIN CLASS CL ON (CL.CLASS_ID =CR.CLASS_ID )  "
				+ "INNER JOIN STUDENT ST ON (ST.STUDENT_ID=SC.STUDENT_ID) "
				+ "INNER JOIN TEACHER TC ON (TC.TEACHER_ID=CR.TEACHER_ID) "
				+ "INNER JOIN USERS U ON (U.USER_ID=ST.USER_ID)  "
				+ "LEFT OUTER JOIN COURSE_PAYMENT CP ON (SC.STUDENT_COURSE_ID=CP.STUDENT_COURSE_ID) "
				+ "LEFT OUTER JOIN SCHOOLYEAR SY ON (SC.SCHOOLYEAR_ID = SY.SCHOOLYEAR_ID) "
				+ "LEFT OUTER JOIN TERM TM ON (TM.TERM_ID =SC.TERM_ID) " 
				+ "LEFT OUTER JOIN COURSE_GROUPE_CODE CG ON (CR.COURSE_GROUPE_CODE_ID = CG.COURSE_GROUPE_CODE_ID) " 
				+ "WHERE ST.USER_ID=? AND SY.SCHOOLYEAR_ID = ? "
				+ "GROUP  BY S.NAME, S.CODE,CR.BEGIN_DATE, CR.END_DATE, SC.STUDENT_COURSE_ID,  CR.CREDIT, CL.NAME,"
				+ "SC.STATUS, CR.COST, SY.NAME, TM.NAME,CONCAT_WS(' ', TC.FIRST_NAME, TC.LAST_NAME), S.DESCRIPTION, S.SUBJECT_ID";

		Query query = session.createSQLQuery(sqlQuery);

		query.setParameter(0, userId);
		query.setParameter(1, schoolyearId);
		List<Object[]> objects = query.list();

		for (Object[] obj : objects) {
			CourseView cv = new CourseView();
			cv.setCode((String) obj[0]);
			cv.setName((String) obj[1]);
			cv.setBeginDate((Date) obj[2]);
			cv.setEndDate((Date) obj[3]);
			cv.setStudentCourseId(new Long(obj[4].toString()));
			cv.setCost(obj[5] != null ? new Double(obj[5].toString()) : 0);
			cv.setPaid(obj[6] != null ? new Double(obj[6].toString()) : 0);
			cv.setToPay(cv.getCost() - cv.getPaid());
			cv.setYear((String) obj[7]);
			cv.setTermName((String) obj[8]);
			cv.setTeacherName((String) obj[9]);
			cv.setCourseStatus(this.getCourseStatus(Integer.parseInt("" + ((Byte) obj[10]))));
			cv.setStatus(Short.parseShort("" + ((Byte) obj[10])));
			cv.setPrereq((String) obj[11]);
			cv.setCredit((obj[12] != null ? new Integer(obj[12].toString()) : 0));
			cv.setDescription(obj[13] == null ? "" : obj[13].toString());
			cv.setId(((Integer) obj[14]).longValue());
			cv.setCourseId(((Integer) obj[15]).longValue());
			cv.setClasse((String) obj[16]);
			cv.setSessionType(Short.parseShort("" + ((Byte) obj[17])));
			cv.setGroupeCode((String) obj[18]);
			courses.add(cv);
		}
		session.close();
		return courses;
	}
	
	
	
	//Add by adabounou k.v to get one course which one student has enroll in one school year
	public CourseView getOneCourseByUserAndSchoolyearAndSubject(Long userId, Long schoolyearId, Long subjectId) {
		CourseView course = new CourseView();

		Session session = getHibernateTemplate().getSessionFactory().openSession();

		String sqlQuery = "SELECT S.CODE,S.NAME, CR.BEGIN_DATE,CR.END_DATE,SC.STUDENT_COURSE_ID,CR.COST,SUM(CP.AMOUNT) AMOUNT, "
				+ "SY.NAME SYEAR, TM.NAME TERM, CONCAT_WS(' ', TC.FIRST_NAME, TC.LAST_NAME) TNAME, "
				+ "SC.STATUS, '', CR.CREDIT, S.DESCRIPTION, S.SUBJECT_ID, SC.COURSE_ID, CL.NAME CLASSE, CR.SESSION_TYPE, CG.NAME COURSEGROUPE "
				+ "FROM STUDENT_COURSE SC INNER JOIN COURSE CR ON (SC.COURSE_ID = CR.COURSE_ID) "
				+ "INNER JOIN SUBJECT S ON (S.SUBJECT_ID =CR.SUBJECT_ID )  "
				+ "INNER JOIN CLASS CL ON (CL.CLASS_ID =CR.CLASS_ID )  "
				+ "INNER JOIN STUDENT ST ON (ST.STUDENT_ID=SC.STUDENT_ID) "
				+ "INNER JOIN TEACHER TC ON (TC.TEACHER_ID=CR.TEACHER_ID) "
				+ "INNER JOIN USERS U ON (U.USER_ID=ST.USER_ID)  "
				+ "LEFT OUTER JOIN COURSE_PAYMENT CP ON (SC.STUDENT_COURSE_ID=CP.STUDENT_COURSE_ID) "
				+ "LEFT OUTER JOIN SCHOOLYEAR SY ON (SC.SCHOOLYEAR_ID = SY.SCHOOLYEAR_ID) "
				+ "LEFT OUTER JOIN TERM TM ON (TM.TERM_ID =SC.TERM_ID) " 
				+ "LEFT OUTER JOIN COURSE_GROUPE_CODE CG ON (CR.COURSE_GROUPE_CODE_ID = CG.COURSE_GROUPE_CODE_ID) " 
				+ "WHERE ST.USER_ID=? AND SC.SCHOOLYEAR_ID=? AND S.SUBJECT_ID=? "
				+ "GROUP  BY S.NAME, S.CODE,CR.BEGIN_DATE, CR.END_DATE, SC.STUDENT_COURSE_ID,  CR.CREDIT, CL.NAME,"
				+ "SC.STATUS, CR.COST, SY.NAME, TM.NAME,CONCAT_WS(' ', TC.FIRST_NAME, TC.LAST_NAME), S.DESCRIPTION, S.SUBJECT_ID";

		Query query = session.createSQLQuery(sqlQuery);

		query.setParameter(0, userId);
		query.setParameter(1, schoolyearId);
		query.setParameter(2, subjectId);
		List<Object[]> objects = query.list();

		for (Object[] obj : objects) {
			CourseView cv = new CourseView();
			cv.setCode((String) obj[0]);
			cv.setName((String) obj[1]);
			cv.setBeginDate((Date) obj[2]);
			cv.setEndDate((Date) obj[3]);
			cv.setStudentCourseId(new Long(obj[4].toString()));
			cv.setCost(obj[5] != null ? new Double(obj[5].toString()) : 0);
			cv.setPaid(obj[6] != null ? new Double(obj[6].toString()) : 0);
			cv.setToPay(cv.getCost() - cv.getPaid());
			cv.setYear((String) obj[7]);
			cv.setTermName((String) obj[8]);
			cv.setTeacherName((String) obj[9]);
			cv.setCourseStatus(this.getCourseStatus(Integer.parseInt("" + ((Byte) obj[10]))));
			cv.setStatus(Short.parseShort("" + ((Byte) obj[10])));
			cv.setPrereq((String) obj[11]);
			cv.setCredit((obj[12] != null ? new Integer(obj[12].toString()) : 0));
			cv.setDescription(obj[13] == null ? "" : obj[13].toString());
			cv.setId(((Integer) obj[14]).longValue());
			cv.setCourseId(((Integer) obj[15]).longValue());
			cv.setClasse((String) obj[16]);
			cv.setSessionType(Short.parseShort("" + ((Byte) obj[17])));
			cv.setGroupeCode((String) obj[18]);
			course = cv;
		}
		session.close();
		return course;
	}

	public List<CourseView> getPendingCourses(Short status, Long userId) {
		List<CourseView> courses = new ArrayList<CourseView>();

		Session session = getHibernateTemplate().getSessionFactory().openSession();

		String sqlQuery = "SELECT S.CODE,S.NAME, CR.BEGIN_DATE,CR.END_DATE,SC.COURSE_REGISTRATION_ID, "
				+ "CR.COST, U.FIRST_NAME, U.LAST_NAME , U.PHONE, U.E_MAIL, CR.COURSE_ID, SC.STATUS, SC.COMMENTS, CR.SESSION_TYPE "
				+ "FROM COURSE_REGISTRATION SC INNER JOIN COURSE CR ON (SC.COURSE_ID = CR.COURSE_ID) "
				+ "INNER JOIN SUBJECT S ON (S.SUBJECT_ID =CR.SUBJECT_ID )  "
				+ "INNER JOIN USERS U ON (U.USER_ID=SC.USER_ID) " + "WHERE 1 = 1 ";

		if (userId != null) {
			sqlQuery += " AND U.USER_ID = ? ";
		}

		if (status == 0) {// included rejected
			sqlQuery += " AND SC.STATUS IN (0,2) ";
		} else if (status == 1) {
			sqlQuery += " AND SC.STATUS = 1 ";
		}

		Query query = session.createSQLQuery(sqlQuery);

		if (userId != null) {
			query.setParameter(0, userId);
		}

		List<Object[]> objects = query.list();

		for (Object[] obj : objects) {
			CourseView cv = new CourseView();
			cv.setCode((String) obj[0]);
			cv.setName((String) obj[1]);
			cv.setBeginDate((Date) obj[2]);
			cv.setEndDate((Date) obj[3]);
			cv.setCourseRegistrationId(new Long(obj[4].toString()));
			cv.setCost(obj[5] != null ? new Double(obj[5].toString()) : 0);
			cv.setStudentName((String) obj[6] + " " + (String) obj[7]);
			cv.setStudentPhone((String) obj[8]);
			cv.setStudentMail((String) obj[9]);
			cv.setId(obj[10] != null ? new Long(obj[10].toString()) : 0);
			cv.setStatus(obj[11] != null ? new Short(obj[11].toString()) : 0);
			cv.setDescription((String) obj[12]);
			cv.setSessionType(Short.parseShort("" + ((Byte) obj[13])));
			courses.add(cv);
		}
		session.close();
		return courses;
	}

	public List<TeamMemberVO> getTeamMembers() {
		List<TeamMemberVO> members = new ArrayList<TeamMemberVO>();

		Session session = getHibernateTemplate().getSessionFactory().openSession();

		String sqlQuery = "SELECT U.LAST_NAME, U.FIRST_NAME NAME, T.RESUME, U.PIC, P.NAME POSITION  FROM TEACHER T "
				+ "JOIN USERS U ON T.USER_ID = U.USER_ID  JOIN POSITION P ON T.POSITION_ID = P.POSITION_ID "
				+ "WHERE P.RANK > 0 AND T.STATUS = 1  ORDER BY P.RANK";

		Query query = session.createSQLQuery(sqlQuery);

		List<Object[]> objects = query.list();

		for (Object[] obj : objects) {
			TeamMemberVO member = new TeamMemberVO();
			member.setName((String) obj[0] + " " + obj[1]);
			member.setResume((String) obj[2]);
			member.setPic((String) obj[3]);
			member.setPosition((String) obj[4]);

			members.add(member);
		}
		session.close();

		return members;
	}

	@Override
	public Long getCourseId(Long subjectId, Long classId) {
		// TODO Auto-generated method stub
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();

			String sqlQuery = "SELECT  COURSE_ID FROM COURSE WHERE SUBJECT_ID = ? AND  CLASS_ID=? LIMIT 1";

			Query query = session.createSQLQuery(sqlQuery);
			query.setParameter(0, subjectId);
			query.setParameter(1, classId);

			List<Integer> objects = query.list();
			session.close();

			return new Long(objects.get(0).toString());
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}

	}

	public Long getCourseId(Exam exam) {

		Long subjectId = exam.getCourse().getSubject().getId();
		Long classId = exam.getCourse().getClasse().getId();
		Short sessionType = exam.getCourse().getSessionType();
		Long syId = exam.getSchoolYear() == null ? 0 : exam.getSchoolYear().getId();
		Long termId = exam.getTerm() == null ? 0 : exam.getTerm().getId();

		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();

			String sqlQuery = "SELECT  COURSE_ID FROM COURSE WHERE SUBJECT_ID = ? AND  CLASS_ID=? AND SESSION_TYPE=? "
					+ " AND SCHOOLYEAR_ID=? AND TERM_ID =? LIMIT 1";
			Query query = session.createSQLQuery(sqlQuery);
			query.setParameter(0, subjectId);
			query.setParameter(1, classId);
			query.setParameter(2, sessionType);
			query.setParameter(3, syId);
			query.setParameter(4, termId);

			List<Integer> objects = query.list();
			
			session.close();
			
			if(objects.size() != 0) {
				
				return new Long(objects.get(0).toString());
			}else {
				return null;
			}
			
			/*

			if (objects == null || objects.size() == 0) {
				String sqlQuery1 = "SELECT  COURSE_ID FROM COURSE WHERE SUBJECT_ID = ? AND  CLASS_ID=? AND SESSION_TYPE=? LIMIT 1";
				Query query1 = session.createSQLQuery(sqlQuery1);
				query1.setParameter(0, subjectId);
				query1.setParameter(1, classId);
				query1.setParameter(2, sessionType);
				objects = query1.list();
			}
			
			*/
			

			
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}

	}
	
	public Long getRatioSum(Long courseId) {

	    try {
	    	Session session = getHibernateTemplate().getSessionFactory().openSession();
	        
	        String sqlQuery = "SELECT SUM(RATIO) FROM EXAM WHERE COURSE_ID = ?";
	        Query query = session.createSQLQuery(sqlQuery);
	        query.setParameter(0, courseId);

	        Object result = query.uniqueResult();

	        if (result != null) {
	     
	            Double sum = ((Number) result).doubleValue();
	            return sum.longValue();
	        } else {
	            return (long) 0; 
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	        return null;
	     
	    }
	}
	
	public Long getExamsByCourseAndExamtype(Long courseId, Long examTypeId) {

	    try {
	    	Session session = getHibernateTemplate().getSessionFactory().openSession();
	        
	        String sqlQuery = "SELECT COUNT(*) FROM EXAM WHERE COURSE_ID = ? AND EXAM_TYPE_ID = ?";
	        Query query = session.createSQLQuery(sqlQuery);
	        query.setParameter(0, courseId);
	        query.setParameter(1, examTypeId);
	        Object result = query.uniqueResult();

	        if (result != null) {	     
	            Long number = ((BigInteger) result).longValue();
	            return number ;
	        } else {
	            return null; 
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	        return null;
	     
	    }
	}
	
	public Long getNumberOfExamsByYearAndExamtype(Long yearId, Long examTypeId) {

	    try {
	    	Session session = getHibernateTemplate().getSessionFactory().openSession();
	        
	        String sqlQuery = "SELECT NUMBER_OF_EXAMS FROM EXAM_CONFIGURATION WHERE SCHOOLYEAR_ID = ? AND EXAM_TYPE_ID = ?";
	        Query query = session.createSQLQuery(sqlQuery);
	        query.setParameter(0, yearId);
	        query.setParameter(1, examTypeId);
	        Object result = query.uniqueResult();

	        if (result != null) {	     
	            Long number = ((Integer) result).longValue();
	            return number ;
	        } else {
	            return null; 
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	        return null;
	     
	    }
	}



	@Override
	public List<MarkView> getMarks(Long examId, Long classId) {
		// TODO Auto-generated method stub
		List<MarkView> mvs = new ArrayList<MarkView>();
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();

			// LMD
			String sqlQuery1 = "SELECT SE.ENROLLMENT_ID, M.MARK_ID, ST.MATRICULE, CONCAT_WS(' ', U.LAST_NAME, U.FIRST_NAME) NAME,  "
					+ "M.MARK, G.NAME grade, U.USER_ID, EX.EXAM_DATE, SB.NAME SNAME, TM.NAME TNAME,EX.RATIO,  "
					+ "EX.MAX_MARK,ET.NAME ETNAME, U.FIRST_NAME, U.LAST_NAME, U.PIC,SC.STUDENT_COURSE_ID, TM.DESCRIPTION, "
					+ "ST.STUDENT_ID, ST.PRINT_DEGREE "
					+ "FROM STUDENT_COURSE SC   " + "INNER JOIN EXAM EX ON (EX.COURSE_ID = SC.COURSE_ID)  "
					+ "INNER JOIN STUDENT ST ON (ST.STUDENT_ID = SC.STUDENT_ID)  "
					+ "INNER JOIN COURSE CS ON (CS.COURSE_ID = EX.COURSE_ID)  "
					+ "INNER JOIN SUBJECT SB ON (SB.SUBJECT_ID = CS.SUBJECT_ID)  "
					+ "INNER JOIN TERM TM ON (TM.TERM_ID = SC.TERM_ID)  "
					+ "INNER JOIN USERS U ON (U.USER_ID = ST.USER_ID)  "
					+ "INNER JOIN EXAM_TYPE ET ON (ET.EXAM_TYPE_ID=EX.EXAM_TYPE_ID)  "
					+ "INNER JOIN SENROLLMENT SE ON (SE.STUDENT_ID = ST.STUDENT_ID AND SE.SCHOOLYEAR_ID=EX.SCHOOLYEAR_ID)  "
					+ "LEFT OUTER JOIN MARK M ON (M.STUDENT_COURSE_ID=SC.STUDENT_COURSE_ID AND M.EXAM_ID=EX.EXAM_ID)  "
					+ "LEFT OUTER JOIN GRADE G ON (G.GRADE_ID =M.GRADE_ID)   WHERE EX.EXAM_ID=?  ";
			// OTHER
			String sqlQuery2 = "	SELECT SE.ENROLLMENT_ID, M.MARK_ID, S.MATRICULE, CONCAT_WS(' ',U.LAST_NAME, U.FIRST_NAME) NAME,  "
					+ "M.MARK, G.NAME grade, U.USER_ID, EX.EXAM_DATE, SB.NAME SNAME, TM.NAME TNAME,EX.RATIO, EX.MAX_MARK,ET.NAME ETNAME, U.FIRST_NAME, U.LAST_NAME, U.PIC,  TM.DESCRIPTION, S.STUDENT_ID, S.PRINT_DEGREE FROM"
					+ "	STUDENT S, USERS U, EXAM EX,EXAM_TYPE ET, COURSE CS, TERM TM, SUBJECT SB, SENROLLMENT SE LEFT OUTER JOIN MARK M ON"
					+ "	(SE.ENROLLMENT_ID=M.ENROLLMENT_ID AND M.EXAM_ID = ?)"
					+ "	LEFT OUTER JOIN GRADE G ON (G.GRADE_ID =M.GRADE_ID) WHERE S.STUDENT_ID ="
					+ "	SE.STUDENT_ID AND S.USER_ID = U.USER_ID AND EX.EXAM_ID = ? "
					+ " AND SB.SUBJECT_ID = CS.SUBJECT_ID " + " AND EX.COURSE_ID = CS.COURSE_ID "
					+ " AND EX.TERM_ID = TM.TERM_ID " + " AND ET.EXAM_TYPE_ID=EX.EXAM_TYPE_ID "
					+ " AND EX.SCHOOLYEAR_ID=SE.SCHOOLYEAR_ID AND SE.CLASS_ID= ?";

			Query query = session.createSQLQuery(sqlQuery1);
			query.setParameter(0, examId);
			boolean first = false;

			List<Object[]> objects = query.list();

			if (objects != null && objects.size() > 0) {
				first = true;
			} else {
				Query query2 = session.createSQLQuery(sqlQuery2);
				query2.setParameter(0, examId);
				query2.setParameter(1, examId);
				query2.setParameter(2, classId);
				objects = query2.list();
			}

			for (Object[] obj : objects) {
				MarkView mv = new MarkView();
				mv.setEnrollmentId(new Long(obj[0].toString()));
				mv.setId(obj[1] == null ? null : new Long(obj[1].toString()));
				mv.setMatricule((String) obj[2]);
				mv.setName((String) obj[3]);
				mv.setMark(obj[4] == null ? null : new Double(obj[4].toString()));
				mv.setGrade(obj[5] == null ? null : (String) obj[5]);
				mv.setUserId(obj[6] == null ? null : new Long(obj[6].toString()));
				mv.setExamDate((Date) obj[7]);
				mv.setSubject((String) obj[8]);
				mv.setTerm((String) obj[9]);
				mv.setRatio(obj[10] == null ? null : new Double(obj[10].toString()));
				mv.setMaxMark(obj[11] == null ? null : new Double(obj[11].toString()));
				mv.setExamType((String) obj[12]);
				mv.setFirstName((String) obj[13]);
				mv.setLastName((String) obj[14]);
				mv.setPic((String) obj[15]);
				if (first) {
					mv.setStudentCourseId(obj[16] == null ? null : new Long(obj[16].toString()));
					mv.setTermDesc(obj[17] == null ? null : (String) obj[17]);
					mv.setStudentId(obj[18] == null ? null : new Long(obj[18].toString()));
					mv.setPrintDegree((Boolean)obj[19]);
				} else {
					mv.setTermDesc(obj[16] == null ? null : (String) obj[16]);
					mv.setStudentId(obj[17] == null ? null : new Long(obj[17].toString()));
					mv.setPrintDegree((Boolean)obj[18]);
				}
				mvs.add(mv);
			}
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return mvs;
		}

	}

	@Override
	public List<MarkView> getStudentMarks(Long schoolYearId, Long studentId) {
		// TODO Auto-generated method stub
		List<MarkView> mvs = new ArrayList<MarkView>();
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();

			/*
			String sqlQuery = "	SELECT SE.ENROLLMENT_ID, M.MARK_ID, S.MATRICULE, CONCAT_WS(' ', U.FIRST_NAME, U.LAST_NAME) NAME, "
					+ " M.MARK, G.NAME grade, ET.NAME ETNAME, CL.NAME CNAME, SB.NAME SNAME, TM.NAME TNAME,EX.RATIO, EX.MAX_MARK, EX.EXAM_DATE, TM.DESCRIPTION   FROM"
					+ "	STUDENT S, USERS U, EXAM EX, EXAM_TYPE ET, COURSE CS, CLASS CL, SUBJECT SB, TERM TM, SENROLLMENT SE, MARK M  "
					+ "	LEFT OUTER JOIN GRADE G ON (G.GRADE_ID =M.GRADE_ID) " + " WHERE S.STUDENT_ID = SE.STUDENT_ID "
					+ " AND S.STUDENT_ID =?" + " AND SE.ENROLLMENT_ID=M.ENROLLMENT_ID " + " AND S.USER_ID = U.USER_ID "
					+ " AND EX.SCHOOLYEAR_ID=SE.SCHOOLYEAR_ID " + " AND EX.SCHOOLYEAR_ID= ? AND EX.EVALUATION_TYPE = 0"
					+ " AND ET.EXAM_TYPE_ID=EX.EXAM_TYPE_ID AND EX.EXAM_ID = M.EXAM_ID AND EX.COURSE_ID = CS.COURSE_ID "
					+ " AND CS.CLASS_ID=CL.CLASS_ID" + " AND SB.SUBJECT_ID = CS.SUBJECT_ID"
					+ " AND EX.TERM_ID = TM.TERM_ID ORDER BY EX.EXAM_DATE DESC";
			*/

			/* Afficher les notes d'examen aux étudiants uniquement après la délibération du semestre */
			//19112020
//			String sqlQuery = "SELECT SE.ENROLLMENT_ID, M.MARK_ID, S.MATRICULE, CONCAT_WS(' ', U.FIRST_NAME, U.LAST_NAME) NAME, " + 
//					"M.MARK, G.NAME grade, ET.NAME ETNAME, CL.NAME CNAME, SB.NAME SNAME, TM.NAME TNAME,EX.RATIO, " + 
//					"EX.MAX_MARK, EX.EXAM_DATE, TM.DESCRIPTION " + 
//					"FROM STUDENT S " + 
//					"INNER JOIN USERS U ON (S.USER_ID = U.USER_ID) " + 
//					"INNER JOIN SENROLLMENT SE ON (S.STUDENT_ID = SE.STUDENT_ID AND S.STUDENT_ID = ?) " + 
//					"INNER JOIN MARK M ON (SE.ENROLLMENT_ID=M.ENROLLMENT_ID) " + 
//					"INNER JOIN EXAM EX ON (EX.EXAM_ID = M.EXAM_ID AND EX.SCHOOLYEAR_ID=SE.SCHOOLYEAR_ID AND EX.SCHOOLYEAR_ID= ?) " + 
//					"INNER JOIN EXAM_TYPE ET ON (ET.EXAM_TYPE_ID=EX.EXAM_TYPE_ID) " + 
//					"INNER JOIN COURSE CS ON (EX.COURSE_ID = CS.COURSE_ID) " + 
//					"INNER JOIN CLASS CL ON (CS.CLASS_ID=CL.CLASS_ID) " + 
//					"INNER JOIN SUBJECT SB ON (SB.SUBJECT_ID = CS.SUBJECT_ID) " + 
//					"INNER JOIN LEVELS LVL ON (CL.LEVEL_ID = LVL.LEVEL_ID) " + 
//					"INNER JOIN COLLEGE CLG ON (LVL.COLLEGE_ID = CLG.COLLEGE_ID) " + 
//					"INNER JOIN CYCLE CCL ON (CLG.CYCLE_ID = CCL.CYCLE_ID) " + 
//					"INNER JOIN TERM TM ON (EX.TERM_ID = TM.TERM_ID) " + 
//					"LEFT OUTER JOIN GRADE G ON (G.GRADE_ID =M.GRADE_ID) " + 
//					"WHERE EX.EVALUATION_TYPE = 0 OR " + 
//					"(EX.EVALUATION_TYPE = 1 AND EXISTS ( " + 
//					"SELECT CSG.CLOSE_SEMESTRE_GROUP_ID FROM CLOSE_SEMESTRE_GROUP CSG " + 
//					"INNER JOIN SEMESTRE_GROUP SGP ON (CSG.SEMESTRE_GROUP_ID = SGP.SEMESTRE_GROUP_ID) " + 
//					"WHERE CSG.SCHOOLYEAR_ID = EX.SCHOOLYEAR_ID AND CSG.CYCLE_ID = CCL.CYCLE_ID AND " + 
//					"SGP.SEMESTRES LIKE CONCAT('%',TM.NAME,'%')) " + 
//					") " + 
//					"ORDER BY EX.EXAM_DATE DESC";
			
			String sqlQuery = "SELECT SE.ENROLLMENT_ID, M.MARK_ID, S.MATRICULE, CONCAT_WS(' ', U.FIRST_NAME, U.LAST_NAME) NAME, " + 
					"M.MARK, G.NAME grade, ET.NAME ETNAME, CL.NAME CNAME, SB.NAME SNAME, TM.NAME TNAME,EX.RATIO, " + 
					"EX.MAX_MARK, EX.EXAM_DATE,EX.TP_TYPE, TM.DESCRIPTION " + 
					"FROM STUDENT S " + 
					"INNER JOIN USERS U ON (S.USER_ID = U.USER_ID) " + 
					"INNER JOIN SENROLLMENT SE ON (S.STUDENT_ID = SE.STUDENT_ID AND S.STUDENT_ID = ?) " + 
					"INNER JOIN MARK M ON (SE.ENROLLMENT_ID=M.ENROLLMENT_ID) " + 
					"INNER JOIN EXAM EX ON (EX.EXAM_ID = M.EXAM_ID AND EX.SCHOOLYEAR_ID=SE.SCHOOLYEAR_ID AND EX.SCHOOLYEAR_ID= ?) " + 
					"INNER JOIN EXAM_TYPE ET ON (ET.EXAM_TYPE_ID=EX.EXAM_TYPE_ID) " + 
					"INNER JOIN COURSE CS ON (EX.COURSE_ID = CS.COURSE_ID) " + 
					"INNER JOIN CLASS CL ON (CS.CLASS_ID=CL.CLASS_ID) " + 
					"INNER JOIN SUBJECT SB ON (SB.SUBJECT_ID = CS.SUBJECT_ID) " + 
					"INNER JOIN LEVELS LVL ON (CL.LEVEL_ID = LVL.LEVEL_ID) " + 
					"INNER JOIN COLLEGE CLG ON (LVL.COLLEGE_ID = CLG.COLLEGE_ID) " + 
					"INNER JOIN CYCLE CCL ON (CLG.CYCLE_ID = CCL.CYCLE_ID) " + 
					"INNER JOIN TERM TM ON (EX.TERM_ID = TM.TERM_ID) " + 
					"LEFT OUTER JOIN GRADE G ON (G.GRADE_ID =M.GRADE_ID) " +
					"WHERE EX.EVALUATION_TYPE = 0 OR " + ""
							+ "( EX.EVALUATION_TYPE = 1 AND EX.PUBLISH_EXAM_MARKS = 1 ) ";

			Query query = session.createSQLQuery(sqlQuery);
			query.setParameter(0, studentId);
			query.setParameter(1, schoolYearId);

			List<Object[]> objects = query.list();

			for (Object[] obj : objects) {
				MarkView mv = new MarkView();
				mv.setEnrollmentId(new Long(obj[0].toString()));
				mv.setId(obj[1] == null ? null : new Long(obj[1].toString()));
				mv.setMatricule((String) obj[2]);
				mv.setName((String) obj[3]);
				mv.setMark(obj[4] == null ? null : new Double(obj[4].toString()));
				mv.setGrade(obj[5] == null ? null : (String) obj[5]);
				mv.setExamType((String) obj[6]);
				mv.setClassName((String) obj[7]);
				mv.setSubject((String) obj[8]);
				mv.setTerm((String) obj[9]);
				mv.setRatio(obj[10] == null ? null : new Double(obj[10].toString()));
				mv.setMaxMark(obj[11] == null ? null : new Double(obj[11].toString()));
				mv.setExamDate((Date) obj[12]);
				mv.setTpType((String) obj[13]);
				mv.setTermDesc((String) obj[14]);
				mvs.add(mv);
			}
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return mvs;
		}

	}

	public List<Exam> findExam(String searchText) {

		if (searchText == null) {
			return null;
		} else {

			Long syId = 0L;
			Long termId = 0L;
			if (searchText.contains("|")) {
				String[] strs = searchText.split("\\|");
				syId = Long.parseLong(strs[0]);
				termId = Long.parseLong(strs[1]);
				if (strs.length > 2) {
					searchText = strs[2];
				} else {
					searchText = "";
				}

			}
			if (searchText.equals("undefined")) {
				searchText = "";
			}
			String additional = "";
			if (syId > 0) {
				additional = " E.schoolYear.id=" + syId;
				if (termId > 0) {
					additional += " AND E.term.id=" + termId;
				}
			} else if (termId > 0) {
				additional += " E.term.id=" + termId;
			}
			if (!additional.equals("")) {
				additional = " AND ( " + additional + " ) ";
			}

			String ab[] = searchText.split(" ");
			if (searchText.equals("")) {
				Session session = getHibernateTemplate().getSessionFactory().openSession();
				Query query = session.createQuery(" FROM Exam E WHERE 1=1  " + additional);
				return query.list();

			} else if (ab.length == 1) {
				Session session = getHibernateTemplate().getSessionFactory().openSession();
				Query query = session.createQuery(
						" FROM Exam E WHERE UPPER(E.name) LIKE ? OR UPPER(E.course.subject.name) like ? or UPPER(E.course.classe.name) like ? "
								+ additional);
				query.setParameter(0, "%" + searchText.toUpperCase() + "%");
				query.setParameter(1, "%" + searchText.toUpperCase() + "%");
				query.setParameter(2, "%" + searchText.toUpperCase() + "%");
				return query.list();

			} else {// take first 2

				Session session = getHibernateTemplate().getSessionFactory().openSession();
				Query query = session.createQuery(
						" FROM Exam E WHERE UPPER(E.name) LIKE ? OR UPPER(E.course.subject.name) like ? or UPPER(E.course.classe.name) like ? "
								+ " OR UPPER(E.name) LIKE ? OR UPPER(E.course.subject.name) like ? or UPPER(E.course.classe.name) like ? "
								+ additional);
				query.setParameter(0, "%" + ab[0].toUpperCase() + "%");
				query.setParameter(1, "%" + ab[0].toUpperCase() + "%");
				query.setParameter(2, "%" + ab[0].toUpperCase() + "%");

				query.setParameter(3, "%" + ab[1].toUpperCase() + "%");
				query.setParameter(4, "%" + ab[1].toUpperCase() + "%");
				query.setParameter(5, "%" + ab[1].toUpperCase() + "%");

				return query.list();

			}

		}
	}
	
	public List<Exam> findExamByTeacherId(String searchText, long teacherId) {
		
		if (searchText == null) {
			return null;
		} else {

			Long syId = 0L;
			Long termId = 0L;
			if (searchText.contains("|")) {
				String[] strs = searchText.split("\\|");
				syId = Long.parseLong(strs[0]);
				termId = Long.parseLong(strs[1]);
				if (strs.length > 2) {
					searchText = strs[2];
				} else {
					searchText = "";
				}

			}
			if (searchText.equals("undefined")) {
				searchText = "";
			}
			String additional = "";
			if (syId > 0) {
				additional = " E.schoolYear.id=" + syId;
				if (termId > 0) {
					additional += " AND E.term.id=" + termId;
				}
			} else if (termId > 0) {
				additional += " E.term.id=" + termId;
			}
			if (!additional.equals("")) {
				additional = " AND ( " + additional + " ) ";
			}

			String ab[] = searchText.split(" ");
			if (searchText.equals("")) {
				Session session = getHibernateTemplate().getSessionFactory().openSession();
				Query query = session.createQuery(
						 "SELECT E " +
								  "FROM Exam E " +
								    "JOIN E.course C " +
								    "JOIN C.teacher T " +
								    "JOIN T.user U " +
						" WHERE (1=1)  " + additional+
					    "AND U.id = ?");
				
				query.setParameter(0, teacherId);
				
				return query.list();

			} else if (ab.length == 1) {
	
				Session session = getHibernateTemplate().getSessionFactory().openSession();
				Query query = session.createQuery(
						 "SELECT E " +
								    "FROM Exam E " +
								    "JOIN E.course C " +
								    "JOIN C.teacher T " +
								    "JOIN T.user U " +
								   " WHERE (UPPER(E.name) LIKE ? OR UPPER(E.course.subject.name) like ? or UPPER(E.course.classe.name) like ?)"+
								    additional +
								    "AND U.id = ?"
					);
					query.setParameter(0, "%" + searchText.toUpperCase() + "%");
					query.setParameter(1, "%" + searchText.toUpperCase() + "%");
					query.setParameter(2, "%" + searchText.toUpperCase() + "%");
					query.setParameter(3, teacherId);

				return query.list();
	
			} else {// take first 2

				Session session = getHibernateTemplate().getSessionFactory().openSession();
				Query query = session.createQuery(
						 "SELECT E " +
								 "FROM Exam E " +
								    "JOIN E.course C " +
								    "JOIN C.teacher T " +
								    "JOIN T.user U " +
						" WHERE (UPPER(E.name) LIKE ? OR UPPER(E.course.subject.name) like ? or UPPER(E.course.classe.name) like ? "
								+ " OR UPPER(E.name) LIKE ? OR UPPER(E.course.subject.name) like ? or UPPER(E.course.classe.name) like ?)"
								+ additional+
							    "AND U.id = ?");
				query.setParameter(0, "%" + ab[0].toUpperCase() + "%");
				query.setParameter(1, "%" + ab[0].toUpperCase() + "%");
				query.setParameter(2, "%" + ab[0].toUpperCase() + "%");

				query.setParameter(3, "%" + ab[1].toUpperCase() + "%");
				query.setParameter(4, "%" + ab[1].toUpperCase() + "%");
				query.setParameter(5, "%" + ab[1].toUpperCase() + "%");
				
				query.setParameter(6, teacherId);

				return query.list();

			}

		}
	}


	public SchoolYear getCurrentSchoolYear() {

		Session session = getHibernateTemplate().getSessionFactory().openSession();
		Query query = session.createQuery(" FROM SchoolYear WHERE NOW() BETWEEN beginDate and endDate");

		List<SchoolYear> sys = (List) query.list();
		if (sys != null && sys.size() > 0) {
			return sys.get(0);
		}

		return null;
	}
	
	@Override
	public SchoolYear getLatestSchoolYear(String matricule) {
		Session session = getHibernateTemplate().getSessionFactory().openSession();
		Query query = session.createQuery(
			String.format(
				" FROM StudentEnrollment se "	
				+ "WHERE se.student.matricule = '%s' "
				+ "ORDER BY se.schoolYear.id DESC ", 
			matricule)
		);
		
		List<StudentEnrollment> res = (List) query.list();
		
		//Le premier élément est la dernier année d'inscription de l'étudiant
		if (res != null && res.size() > 0) {
			return res.get(0).getSchoolYear();
		}
		return null;
	}

	public List<SDMessage> getSDMessages(Long userId, int period, Integer msgType) {
		Session session = getHibernateTemplate().getSessionFactory().openSession();

		Query query = session.createQuery(
				" FROM SDMessage sd WHERE sd.status<2 AND sd.createDate  >=  DATE(:date) AND sd.recipient.id=" + userId
						+ " AND sd.msgType=" + msgType + " order by sd.createDate desc ");
		Calendar cal = Calendar.getInstance();
		cal.setTime(new Date());
		cal.add(Calendar.DATE, -period);
		query.setParameter("date", cal.getTime());
		query.setMaxResults(100);
		List<SDMessage> sdms = (List) query.list();
		return sdms;
	}

	public List<SDMessage> getSentSDMessages(Long userId, int period) {
		Session session = getHibernateTemplate().getSessionFactory().openSession();
		Query query = session.createQuery(" FROM SDMessage sd WHERE sd.createDate  >=  DATE(:date) AND sd.sender.id="
				+ userId + " order by sd.createDate desc");
		Calendar cal = Calendar.getInstance();
		cal.setTime(new Date());
		cal.add(Calendar.DATE, -period);
		query.setParameter("date", cal.getTime());
		query.setMaxResults(100);
		List<SDMessage> sdms = (List) query.list();
		return sdms;
	}

	@Override
	public Integer countSDMessages(Long userId, int period) {
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			String sqlQuery = "	SELECT COUNT(*) FROM SD_MESSAGE WHERE RECIPIENT_ID =? AND STATUS =0 "
					+ "AND DATE_ADD(CREATE_DATE, INTERVAL ? DAY) >= CURDATE()";
			Query query = session.createSQLQuery(sqlQuery);
			query.setParameter(0, userId);
			query.setParameter(1, period);
			List<Object> objects = query.list();
			session.close();
			return Integer.parseInt(objects.get(0).toString());
		} catch (Exception e) {
			e.printStackTrace();
			return 0;
		}
	}

	@Override
	public String countSDMessagesByType(Long userId, int period) {
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			String sqlQuery = "	SELECT CONCAT_WS(',',SUM( CASE MSG_TYPE WHEN 1 THEN 1 ELSE 0 END ) ,SUM( CASE MSG_TYPE WHEN 2 THEN 1 ELSE 0 END ))"
					+ " CCT FROM SD_MESSAGE WHERE RECIPIENT_ID =? AND STATUS =0"
					+ " AND DATE_ADD(CREATE_DATE, INTERVAL ? DAY) >= CURDATE()";
			Query query = session.createSQLQuery(sqlQuery);
			query.setParameter(0, userId);
			query.setParameter(1, period);
			List<Object> objects = query.list();
			session.close();
			return objects.get(0).toString();
		} catch (Exception e) {
			e.printStackTrace();
			return "0,0";
		}
	}

	@Override
	public List<TuitionView> getTuitions(Long schoolYearId, Long studentId, Long sEnrollmentId) {
		// TODO Auto-generated method stub
		List<TuitionView> mvs = new ArrayList<TuitionView>();
		String sqlQuery = ""; Query query ;
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();
	
			sqlQuery = " SELECT T.TUITION_ID, ST.STUDENT_ID, ST.STUDENT_TUITION_ID, TT.NAME, T.DUE_DATE,"
					+ " SUM(T.AMOUNT) AMOUNT_DUE, SUM(CASE WHEN P.AMOUNT IS NULL THEN 0 ELSE P.AMOUNT END) AMOUNT_PAID,"
					+ " SUM(CASE WHEN P.REBATE IS NULL THEN 0 ELSE P.REBATE END) REMISE, ST.ENABLE "
					+ " FROM TUITION T INNER JOIN TUITION_TYPE TT ON (TT.TUITION_TYPE_ID = T.TUITION_TYPE_ID) "
					+ " INNER JOIN SCHOOLYEAR SY ON (T.SCHOOLYEAR_ID=SY.SCHOOLYEAR_ID) "
					+ " INNER JOIN STUDENT_TUITION ST ON ( T.TUITION_ID =ST.TUITION_ID  AND ST.SENROLLMENT_ID = ?)"
					+ " LEFT OUTER JOIN ( SELECT SUM(AMOUNT) AMOUNT, SUM(REBATE) REBATE,  STUDENT_TUITION_ID "
					+ " FROM PAYMENT WHERE ENABLE=1 GROUP BY STUDENT_TUITION_ID) P ON (ST.STUDENT_TUITION_ID = P.STUDENT_TUITION_ID )"
					+ " WHERE  SY.SCHOOLYEAR_ID=?  AND ST.STUDENT_ID=? AND ST.SENROLLMENT_ID = ? "
					+ " GROUP BY T.TUITION_ID, ST.STUDENT_ID, ST.STUDENT_TUITION_ID,TT.NAME,T.DUE_DATE"
					+ " HAVING SUM(T.AMOUNT)>0" + " UNION ALL"
					+ " SELECT C.COURSE_ID, ST.STUDENT_ID, ST.STUDENT_TUITION_ID, S.NAME, C.DUE_DATE,"
					+ " SUM(C.COST) AMOUNT_DUE, SUM(CASE WHEN P.AMOUNT IS NULL THEN 0 ELSE P.AMOUNT END) AMOUNT_PAID,"
					+ " SUM(CASE WHEN P.REBATE IS NULL THEN 0 ELSE P.REBATE END) REMISE, ST.ENABLE " + " FROM COURSE C"
					+ " INNER JOIN SUBJECT S ON C.SUBJECT_ID = S.SUBJECT_ID"
					+ " INNER JOIN STUDENT_COURSE SC ON (SC.COURSE_ID = C.COURSE_ID AND SC.STUDENT_ID = ? ) "
					+ " INNER JOIN SCHOOLYEAR SY ON (C.SCHOOLYEAR_ID = SY.SCHOOLYEAR_ID) "
					+ " INNER JOIN STUDENT_TUITION ST ON ( SC.STUDENT_COURSE_ID = ST.STUDENT_COURSE_ID)"
					+ " LEFT OUTER JOIN ( SELECT SUM(AMOUNT) AMOUNT, SUM(REBATE) REBATE,  STUDENT_TUITION_ID "
					+ " FROM PAYMENT WHERE ENABLE=1 GROUP BY STUDENT_TUITION_ID) P ON (ST.STUDENT_TUITION_ID = P.STUDENT_TUITION_ID )"
					+ " WHERE  SY.SCHOOLYEAR_ID = ?  AND ST.STUDENT_ID = ? "
					+ " GROUP BY C.COURSE_ID, ST.STUDENT_ID, ST.STUDENT_TUITION_ID, S.NAME, C.DUE_DATE"
					+ " HAVING SUM(C.COST)>0";
		

			  if (studentId == 0) {
				sqlQuery = " SELECT C.CLASS_ID ,SY.SCHOOLYEAR_ID, SY.SCHOOLYEAR_ID AS DUMMY1,"
						+ " C.NAME, SY.SCHOOLYEAR_ID AS DUMMY2,SUM(T.AMOUNT) AMOUNT_DUE, SUM(CASE WHEN P.AMOUNT IS NULL THEN 0 ELSE P.AMOUNT END) AMOUNT_PAID,"
						+ " SUM(CASE WHEN P.REBATE IS NULL THEN 0 ELSE P.REBATE END) REMISE, ST.ENABLE "
						+ " FROM TUITION T INNER JOIN TUITION_TYPE TT ON (TT.TUITION_TYPE_ID = T.TUITION_TYPE_ID) "
						+ " INNER JOIN SCHOOLYEAR SY ON (T.SCHOOLYEAR_ID=SY.SCHOOLYEAR_ID) "
						+ " INNER JOIN STUDENT_TUITION ST ON ( T.TUITION_ID =ST.TUITION_ID)"
						+ " INNER JOIN SENROLLMENT PS ON (PS.STUDENT_ID = ST.STUDENT_ID AND SY.SCHOOLYEAR_ID =PS.SCHOOLYEAR_ID ) "
						+ " INNER JOIN CLASS C ON (C.CLASS_ID = PS.CLASS_ID)"
						+ " LEFT OUTER JOIN ( SELECT SUM(AMOUNT) AMOUNT, SUM(REBATE) REBATE,  STUDENT_TUITION_ID "
						+ " FROM PAYMENT WHERE ENABLE=1 GROUP BY STUDENT_TUITION_ID) P ON (ST.STUDENT_TUITION_ID = P.STUDENT_TUITION_ID )"
						+ " WHERE  SY.SCHOOLYEAR_ID=?" + " GROUP BY C.CLASS_ID, SY.SCHOOLYEAR_ID, C.NAME"
						+ " HAVING SUM(T.AMOUNT)>0";
			}
			query = session.createSQLQuery(sqlQuery);
		
				if(studentId == 0){
					query.setParameter(0, schoolYearId);
				}
		
				else if (studentId > 0) {
					query.setParameter(0, sEnrollmentId);
					query.setParameter(1, schoolYearId);
					query.setParameter(2, studentId);
					query.setParameter(3, sEnrollmentId);
					query.setParameter(4, studentId);
					query.setParameter(5, schoolYearId);
					query.setParameter(6, studentId);
			}
				List<Object[]> objects = query.list();
			if(objects.isEmpty()){
				sqlQuery = " SELECT T.TUITION_ID, ST.STUDENT_ID, ST.STUDENT_TUITION_ID, TT.NAME, T.DUE_DATE,"
						+ " SUM(T.AMOUNT) AMOUNT_DUE, SUM(CASE WHEN P.AMOUNT IS NULL THEN 0 ELSE P.AMOUNT END) AMOUNT_PAID,"
						+ " SUM(CASE WHEN P.REBATE IS NULL THEN 0 ELSE P.REBATE END) REMISE, ST.ENABLE   "
						+ " FROM TUITION T INNER JOIN TUITION_TYPE TT ON (TT.TUITION_TYPE_ID = T.TUITION_TYPE_ID) "
						+ " INNER JOIN SCHOOLYEAR SY ON (T.SCHOOLYEAR_ID=SY.SCHOOLYEAR_ID) "
						+ " INNER JOIN STUDENT_TUITION ST ON ( T.TUITION_ID =ST.TUITION_ID)"
						+ " LEFT OUTER JOIN ( SELECT SUM(AMOUNT) AMOUNT, SUM(REBATE) REBATE,  STUDENT_TUITION_ID "
						+ " FROM PAYMENT WHERE ENABLE=1 GROUP BY STUDENT_TUITION_ID) P ON (ST.STUDENT_TUITION_ID = P.STUDENT_TUITION_ID )"
						+ " WHERE  SY.SCHOOLYEAR_ID=?  AND ST.STUDENT_ID=? "
						+ " GROUP BY T.TUITION_ID, ST.STUDENT_ID, ST.STUDENT_TUITION_ID,TT.NAME,T.DUE_DATE"
						+ " HAVING SUM(T.AMOUNT)>0" + " UNION ALL"
						+ " SELECT C.COURSE_ID, ST.STUDENT_ID, ST.STUDENT_TUITION_ID, S.NAME, C.DUE_DATE,"
						+ " SUM(C.COST) AMOUNT_DUE, SUM(CASE WHEN P.AMOUNT IS NULL THEN 0 ELSE P.AMOUNT END) AMOUNT_PAID,"
						+ " SUM(CASE WHEN P.REBATE IS NULL THEN 0 ELSE P.REBATE END) REMISE, ST.ENABLE " + " FROM COURSE C"
						+ " INNER JOIN SUBJECT S ON C.SUBJECT_ID = S.SUBJECT_ID"
						+ " INNER JOIN STUDENT_COURSE SC ON (SC.COURSE_ID = C.COURSE_ID AND SC.STUDENT_ID = ? ) "
						+ " INNER JOIN SCHOOLYEAR SY ON (C.SCHOOLYEAR_ID = SY.SCHOOLYEAR_ID) "
						+ " INNER JOIN STUDENT_TUITION ST ON ( SC.STUDENT_COURSE_ID = ST.STUDENT_COURSE_ID)"
						+ " LEFT OUTER JOIN ( SELECT SUM(AMOUNT) AMOUNT, SUM(REBATE) REBATE,  STUDENT_TUITION_ID "
						+ " FROM PAYMENT WHERE ENABLE=1 GROUP BY STUDENT_TUITION_ID) P ON (ST.STUDENT_TUITION_ID = P.STUDENT_TUITION_ID )"
						+ " WHERE  SY.SCHOOLYEAR_ID = ?  AND ST.STUDENT_ID = ? "
						+ " GROUP BY C.COURSE_ID, ST.STUDENT_ID, ST.STUDENT_TUITION_ID, S.NAME, C.DUE_DATE"
						+ " HAVING SUM(C.COST)>0";
				query = session.createSQLQuery(sqlQuery);
				query.setParameter(0, schoolYearId);
				query.setParameter(1, studentId);
				query.setParameter(2, studentId);
				query.setParameter(3, schoolYearId);
				query.setParameter(4, studentId);
			}
			
			List<Object[]> oobjects = query.list();
			for (Object[] obj : oobjects) {
				TuitionView mv = new TuitionView();
				mv.setTuitionId(new Long(obj[0].toString()));
				mv.setStudentId(obj[1] == null ? null : new Long(obj[1].toString()));
				mv.setStudentTuitionId(obj[2] == null ? null : new Long(obj[2].toString()));
				mv.setName((String) obj[3]);
				if (studentId > 0)
					mv.setDueDate(obj[4] == null ? null : (Date) obj[4]);
				mv.setAmount(obj[5] == null ? 0.0 : new Double(obj[5].toString()));
				mv.setPaid(obj[6] == null ? 0.0 : new Double(obj[6].toString()));
				mv.setRebate(obj[7] == null ? 0.0 : new Double(obj[7].toString()));
				mv.setBalance(mv.getAmount() - mv.getPaid() - mv.getRebate());
				mv.setEnable((Byte) obj[8] == 0 ? false : true);
				mvs.add(mv);
			}
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return mvs;
		}

	}

	
	public List<TuitionView> getTuitionsByYearStudent(Long schoolYearId, Long studentId, Long sEnrollmentId) {
		// TODO Auto-generated method stub
		List<TuitionView> mvs = new ArrayList<TuitionView>();
		String sqlQuery = ""; Query query ;
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();
		
				sqlQuery = " SELECT T.TUITION_ID, ST.STUDENT_ID, ST.STUDENT_TUITION_ID, TT.NAME, T.DUE_DATE,"
						+ " SUM(T.AMOUNT) AMOUNT_DUE, SUM(CASE WHEN P.AMOUNT IS NULL THEN 0 ELSE P.AMOUNT END) AMOUNT_PAID,"
						+ " SUM(CASE WHEN P.REBATE IS NULL THEN 0 ELSE P.REBATE END) REMISE, ST.ENABLE   "
						+ " FROM TUITION T INNER JOIN TUITION_TYPE TT ON (TT.TUITION_TYPE_ID = T.TUITION_TYPE_ID) "
						+ " INNER JOIN SCHOOLYEAR SY ON (T.SCHOOLYEAR_ID=SY.SCHOOLYEAR_ID) "
						+ " INNER JOIN STUDENT_TUITION ST ON ( T.TUITION_ID =ST.TUITION_ID)"
						+ " LEFT OUTER JOIN ( SELECT SUM(AMOUNT) AMOUNT, SUM(REBATE) REBATE,  STUDENT_TUITION_ID "
						+ " FROM PAYMENT GROUP BY STUDENT_TUITION_ID) P ON (ST.STUDENT_TUITION_ID = P.STUDENT_TUITION_ID )"
						+ " WHERE  SY.SCHOOLYEAR_ID=?  AND ST.STUDENT_ID=? "
						+ " GROUP BY T.TUITION_ID, ST.STUDENT_ID, ST.STUDENT_TUITION_ID,TT.NAME,T.DUE_DATE"
						+ " HAVING SUM(T.AMOUNT)>0" + " UNION ALL"
						+ " SELECT C.COURSE_ID, ST.STUDENT_ID, ST.STUDENT_TUITION_ID, S.NAME, C.DUE_DATE,"
						+ " SUM(C.COST) AMOUNT_DUE, SUM(CASE WHEN P.AMOUNT IS NULL THEN 0 ELSE P.AMOUNT END) AMOUNT_PAID,"
						+ " SUM(CASE WHEN P.REBATE IS NULL THEN 0 ELSE P.REBATE END) REMISE, ST.ENABLE " + " FROM COURSE C"
						+ " INNER JOIN SUBJECT S ON C.SUBJECT_ID = S.SUBJECT_ID"
						+ " INNER JOIN STUDENT_COURSE SC ON (SC.COURSE_ID = C.COURSE_ID AND SC.STUDENT_ID = ? ) "
						+ " INNER JOIN SCHOOLYEAR SY ON (C.SCHOOLYEAR_ID = SY.SCHOOLYEAR_ID) "
						+ " INNER JOIN STUDENT_TUITION ST ON ( SC.STUDENT_COURSE_ID = ST.STUDENT_COURSE_ID)"
						+ " LEFT OUTER JOIN ( SELECT SUM(AMOUNT) AMOUNT, SUM(REBATE) REBATE,  STUDENT_TUITION_ID "
						+ " FROM PAYMENT GROUP BY STUDENT_TUITION_ID) P ON (ST.STUDENT_TUITION_ID = P.STUDENT_TUITION_ID )"
						+ " WHERE  SY.SCHOOLYEAR_ID = ?  AND ST.STUDENT_ID = ? "
						+ " GROUP BY C.COURSE_ID, ST.STUDENT_ID, ST.STUDENT_TUITION_ID, S.NAME, C.DUE_DATE"
						+ " HAVING SUM(C.COST)>0";
				query = session.createSQLQuery(sqlQuery);
				query.setParameter(0, schoolYearId);
				query.setParameter(1, studentId);
				query.setParameter(2, studentId);
				query.setParameter(3, schoolYearId);
				query.setParameter(4, studentId);
			
			
			List<Object[]> oobjects = query.list();
			for (Object[] obj : oobjects) {
				TuitionView mv = new TuitionView();
				mv.setTuitionId(new Long(obj[0].toString()));
				mv.setStudentId(obj[1] == null ? null : new Long(obj[1].toString()));
				mv.setStudentTuitionId(obj[2] == null ? null : new Long(obj[2].toString()));
				mvs.add(mv);
			}
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return mvs;
		}

	}

	@Override
	public List<TuitionView> getClassTuitions(Long schoolYearId, Long classId) {
		// TODO Auto-generated method stub
		List<TuitionView> mvs = new ArrayList<TuitionView>();
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();

			String sqlQuery = " SELECT C.CLASS_ID ,S.STUDENT_ID, SY.SCHOOLYEAR_ID AS DUMMY1,CONCAT_WS(' ', S.LAST_NAME, S.MIDDLE_NAME, S.FIRST_NAME) STUDENT_NAME,"
					+ " SY.SCHOOLYEAR_ID AS DUMMY2,SUM(T.AMOUNT) AMOUNT_DUE, SUM(CASE WHEN P.AMOUNT IS NULL THEN 0 ELSE P.AMOUNT END) AMOUNT_PAID,"
					+ " SUM(CASE WHEN P.REBATE IS NULL THEN 0 ELSE P.REBATE END) REMISE "
					+ " FROM TUITION T INNER JOIN TUITION_TYPE TT ON (TT.TUITION_TYPE_ID = T.TUITION_TYPE_ID) "
					+ " INNER JOIN SCHOOLYEAR SY ON (T.SCHOOLYEAR_ID=SY.SCHOOLYEAR_ID) "
					+ " INNER JOIN STUDENT_TUITION ST ON ( T.TUITION_ID =ST.TUITION_ID)"
					+ " INNER JOIN STUDENT S ON (S.STUDENT_ID =ST.STUDENT_ID)"
					+ " INNER JOIN SENROLLMENT PS ON (PS.STUDENT_ID = S.STUDENT_ID AND SY.SCHOOLYEAR_ID =PS.SCHOOLYEAR_ID) "
					+ " INNER JOIN CLASS C ON (C.CLASS_ID = PS.CLASS_ID)"
					+ " LEFT OUTER JOIN ( SELECT SUM(AMOUNT) AMOUNT, SUM(REBATE) REBATE,  STUDENT_TUITION_ID "
					+ " FROM PAYMENT GROUP BY STUDENT_TUITION_ID) P ON (ST.STUDENT_TUITION_ID = P.STUDENT_TUITION_ID )"
					+ " WHERE  SY.SCHOOLYEAR_ID=?  AND C.CLASS_ID =? "
					+ " GROUP BY C.CLASS_ID, S.STUDENT_ID, CONCAT_WS(' ',S.LAST_NAME,S.MIDDLE_NAME,S.FIRST_NAME)";

			Query query = session.createSQLQuery(sqlQuery);
			query.setParameter(0, schoolYearId);
			query.setParameter(1, classId);

			List<Object[]> objects = query.list();

			for (Object[] obj : objects) {
				TuitionView mv = new TuitionView();
				mv.setTuitionId(new Long(obj[0].toString()));
				mv.setStudentId(obj[1] == null ? null : new Long(obj[1].toString()));
				mv.setStudentTuitionId(obj[2] == null ? null : new Long(obj[2].toString()));
				mv.setName((String) obj[3]);
				// mv.setDueDate(obj[4] == null ? null : (Date) obj[4]);
				mv.setAmount(obj[5] == null ? 0.0 : new Double(obj[5].toString()));
				mv.setPaid(obj[6] == null ? 0.0 : new Double(obj[6].toString()));
				mv.setRebate(obj[7] == null ? 0.0 : new Double(obj[7].toString()));
				mv.setBalance(mv.getAmount() - mv.getPaid() - mv.getRebate());
				mvs.add(mv);
			}
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return mvs;
		}

	}

	private String getStringValue(Object in) {
		return in == null ? null : (String) in;
	}
	
	private Character getCharacterValue(Object in) {
		return in == null ? null : (Character) in;
	}

	private Long getLongValue(Object in) {
		return in == null ? null : new Long(in.toString());
	}
	
	private Integer getIntegerValue(Object in) {
		return in == null ? null : new Integer(in.toString());
	}
	
	

	private Double getDoubleValue(Object in) {
		return in == null ? 0 : new Double(in.toString());
	}

	private Date getDateValue(Object in) {
		return in == null ? null : (Date) in;
	}
	
	private Short getShortValue(Object in) {
		return in == null ? null : new Short(in.toString());
	}

	@Override
	public List<StudentTuitionVO> getPaymentDue(int remindType) {
		// TODO Auto-generated method stub
		List<StudentTuitionVO> stvos = new ArrayList<StudentTuitionVO>();
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();

			Long daysBetweenPayRemindEmailAlerts = Utils.getConfig("DAYS_BETWEEN_PAYMENT_REMIND_EMAIL_ALERT") != null
					? Long.valueOf(Utils.getConfig("DAYS_BETWEEN_PAYMENT_REMIND_EMAIL_ALERT"))
					: 0l;

			Long daysBetweenPayLateEmailAlerts = Utils.getConfig("DAYS_BETWEEN_PAYMENT_LATE_EMAIL_ALERT") != null
							? Long.valueOf(Utils.getConfig("DAYS_BETWEEN_PAYMENT_LATE_EMAIL_ALERT"))
							: 0l;
			
			Long daysBetweenPayRemindSMSAlerts = Utils.getConfig("DAYS_BETWEEN_PAYMENT_REMIND_SMS_ALERT") != null
									? Long.valueOf(Utils.getConfig("DAYS_BETWEEN_PAYMENT_REMIND_SMS_ALERT"))
									: 0l;

			Long daysBetweenPayLateSMSAlerts = Utils.getConfig("DAYS_BETWEEN_PAYMENT_LATE_SMS_ALERT") != null
											? Long.valueOf(Utils.getConfig("DAYS_BETWEEN_PAYMENT_LATE_SMS_ALERT"))
											: 0l;
			String sqlQuery = "SELECT STT.STUDENT_ID,  S.USER_ID AS S_USER_ID, S.FIRST_NAME S_FIRST_NAME, S.LAST_NAME AS S_LAST_NAME, "
					+ "S.MIDDLE_NAME AS S_MIDDLE_NAME, S.MATRICULE, ST_USER.E_MAIL AS S_EMAIL,  "
					+ "FT_USER.USER_ID AS F_USER_ID, FT_USER.FIRST_NAME AS F_FIRST_NAME, FT_USER.LAST_NAME AS F_LAST_NAME, "
					+ "FT_USER.MIDDLE_NAME AS F_MIDDLE_NAME, FT_USER.E_MAIL AS F_EMAIL,  "
					+ "MT_USER.USER_ID AS M_USER_ID, MT_USER.FIRST_NAME AS M_FIRST_NAME, MT_USER.LAST_NAME AS M_LAST_NAME,  "
					+ "MT_USER.MIDDLE_NAME AS M_MIDDLE_NAME, MT_USER.E_MAIL AS M_EMAIL,  "
					+ "TT_USER.USER_ID AS T_USER_ID, TT_USER.FIRST_NAME AS T_FIRST_NAME, TT_USER.LAST_NAME AS T_LAST_NAME,  "
					+ "TT_USER.MIDDLE_NAME AS T_MIDDLE_NAME, TT_USER.E_MAIL AS T_EMAIL, TT.TUITION_ID, TYPE.NAME,   "
					+ "IFNULL(PC.DUE_DATE, TT.DUE_DATE) DUE_DATE, TT.REMIND_DATE, MAX(IFNULL(PC.AMOUNT,TT.AMOUNT)) AMOUNT_DUE, "
					+ "SUM(IFNULL(PAY.AMOUNT_PAID,0) + IFNULL(PAY.REBATE,0)) AMOUNT_PAID ,  0 REBATE,  "
					+ "SY.SCHOOLYEAR_ID, SY.NAME AS SCHOOLYEAR_NAME, PC.PAYMENT_COMMITMENT_ID,  STT.STUDENT_TUITION_ID, FT_USER.PHONE FT_PHONE,MT_USER.PHONE MT_PHONE,ST_USER.PHONE ST_PHONE "
					+ "FROM STUDENT_TUITION STT INNER JOIN TUITION TT ON ( STT.TUITION_ID = TT.TUITION_ID  AND STT.ENABLE=1 )  "
					+ "JOIN TUITION_TYPE TYPE ON TT.TUITION_TYPE_ID = TYPE.TUITION_TYPE_ID JOIN SCHOOLYEAR SY ON SY.SCHOOLYEAR_ID = TT.SCHOOLYEAR_ID  "
					+ "INNER JOIN STUDENT S ON (S.STUDENT_ID = STT.STUDENT_ID) INNER JOIN USERS ST_USER ON (S.USER_ID = ST_USER.USER_ID) "
					+ "LEFT OUTER JOIN USERS FT_USER ON S.FATHER_ID = FT_USER.USER_ID LEFT OUTER JOIN USERS MT_USER ON S.MOTHER_ID = MT_USER.USER_ID "
					+ "LEFT OUTER JOIN USERS TT_USER ON S.TUTOR_ID = TT_USER.USER_ID LEFT OUTER JOIN   "
					+ " (SELECT PAYMENT_COMMITMENT_ID, STUDENT_TUITION_ID, SUM(AMOUNT) AMOUNT_PAID, SUM(REBATE) REBATE FROM PAYMENT GROUP BY  "
					+ "PAYMENT_COMMITMENT_ID,STUDENT_TUITION_ID)  PAY ON (STT.STUDENT_TUITION_ID = PAY.STUDENT_TUITION_ID)  "
					+ "LEFT OUTER JOIN PAYMENT_COMMITMENT PC ON (STT.STUDENT_TUITION_ID = PC.STUDENT_TUITION_ID AND PC.ENABLE=1)  "
					+ "WHERE JOB_TYPE_TYPE "
					+ "GROUP BY STT.STUDENT_ID,  S.USER_ID , S.FIRST_NAME  , S.LAST_NAME  , S.MIDDLE_NAME  , S.MATRICULE, ST_USER.E_MAIL  , "
					+ "FT_USER.USER_ID  , FT_USER.FIRST_NAME , FT_USER.LAST_NAME , FT_USER.MIDDLE_NAME  , FT_USER.E_MAIL ,  "
					+ "MT_USER.USER_ID , MT_USER.FIRST_NAME , MT_USER.LAST_NAME ,MT_USER.MIDDLE_NAME , MT_USER.E_MAIL ,  "
					+ "TT_USER.USER_ID , TT_USER.FIRST_NAME , TT_USER.LAST_NAME , TT_USER.MIDDLE_NAME , TT_USER.E_MAIL ,  TT.TUITION_ID, TYPE.NAME,  "
					+ "IFNULL(PC.DUE_DATE, TT.DUE_DATE)  , TT.REMIND_DATE,  STT.STUDENT_TUITION_ID, PC.PAYMENT_COMMITMENT_ID, PC.DUE_DATE, TT.DUE_DATE  "
					+ "HAVING MAX(IFNULL(PC.AMOUNT,TT.AMOUNT))> SUM(IFNULL(PAY.AMOUNT_PAID,0) + IFNULL(PAY.REBATE,0)) ";

			if (remindType ==0) { // remind E-mail
				sqlQuery = sqlQuery.replace("JOB_TYPE_TYPE",
						" (STT.LAST_REMIND_DATE IS NULL OR DATE_ADD(STT.LAST_REMIND_DATE, INTERVAL "
								+ daysBetweenPayRemindEmailAlerts
								+ " DAY) <= CURDATE()) AND TT.REMIND_DATE <= CURDATE() AND CURDATE() < IFNULL(PC.DUE_DATE, TT.DUE_DATE) ");
			} else if (remindType ==1) { // late E-mail
				sqlQuery = sqlQuery.replace("JOB_TYPE_TYPE",
						" (IFNULL(PC.DUE_DATE, TT.DUE_DATE) = CURDATE() OR IFNULL(PC.DUE_DATE, TT.DUE_DATE) < CURDATE()) AND (STT.LAST_REMIND_DATE IS NULL OR DATE_ADD(STT.LAST_REMIND_DATE, INTERVAL "
								+ daysBetweenPayLateEmailAlerts + " DAY) <= CURDATE()) ");
			} else if (remindType ==2) { // remind SMS
				sqlQuery = sqlQuery.replace("JOB_TYPE_TYPE",
						" (STT.SMS_REMIND_DATE IS NULL OR DATE_ADD(STT.SMS_REMIND_DATE, INTERVAL "
								+ daysBetweenPayRemindSMSAlerts
								+ " DAY) <= CURDATE()) AND TT.REMIND_DATE <= CURDATE() AND CURDATE() < IFNULL(PC.DUE_DATE, TT.DUE_DATE) ");
			} else if (remindType ==3) { // late E-mail
				sqlQuery = sqlQuery.replace("JOB_TYPE_TYPE",
						" (IFNULL(PC.DUE_DATE, TT.DUE_DATE) = CURDATE() OR  IFNULL(PC.DUE_DATE, TT.DUE_DATE) < CURDATE()) AND (STT.SMS_REMIND_DATE IS NULL OR DATE_ADD(STT.SMS_REMIND_DATE, INTERVAL "
								+ daysBetweenPayLateSMSAlerts + " DAY) <= CURDATE())  ");
			}

			Query query = session.createSQLQuery(sqlQuery);
			// query.setParameter(0, schoolYearId);

			List<Object[]> objects = query.list();

			for (Object[] obj : objects) {
				StudentTuitionVO stvo = new StudentTuitionVO();

				stvo.setStudentId(getLongValue(obj[0]));
				stvo.setStudentUserId(getLongValue(obj[1]));
				stvo.setStudentFirstName(getStringValue(obj[2]));
				stvo.setStudentLastName(getStringValue(obj[3]));
				stvo.setStudentMiddleName(getStringValue(obj[4]));
				stvo.setStudentMatricule(getStringValue(obj[5]));
				stvo.setStudentEmail(getStringValue(obj[6]));

				stvo.setFatherUserId(getLongValue(obj[7]));
				stvo.setFatherFirstName(getStringValue(obj[8]));
				stvo.setFatherLastName(getStringValue(obj[9]));
				stvo.setFatherMiddleName(getStringValue(obj[10]));
				stvo.setFatherEmail(getStringValue(obj[11]));

				stvo.setMotherUserId(getLongValue(obj[12]));
				stvo.setMotherFirstName(getStringValue(obj[13]));
				stvo.setMotherLastName(getStringValue(obj[14]));
				stvo.setMotherMiddleName(getStringValue(obj[15]));
				stvo.setMotherEmail(getStringValue(obj[16]));

				stvo.setTutorUserId(getLongValue(obj[17]));
				stvo.setTutorFirstName(getStringValue(obj[18]));
				stvo.setTutorLastName(getStringValue(obj[19]));
				stvo.setTutorMiddleName(getStringValue(obj[20]));
				stvo.setTutorEmail(getStringValue(obj[21]));

				stvo.setTuitionId(getLongValue(obj[22]));
				stvo.setTypeName(getStringValue(obj[23]));
				stvo.setDueDate(getDateValue(obj[24]));
				stvo.setRemindDate(getDateValue(obj[25]));
				stvo.setAmount(getDoubleValue(obj[26]));
				stvo.setPaid(getDoubleValue(obj[27]));
				stvo.setRebate(getDoubleValue(obj[28]));
				
				stvo.setSchoolYearId(getLongValue(obj[29]));
				stvo.setSchoolYear(getStringValue(obj[30]));
				stvo.setBalance(stvo.getAmount() - (stvo.getPaid() + stvo.getRebate()));

				stvo.setFatherPhone(getStringValue(obj[33]));
				stvo.setMotherPhone(getStringValue(obj[34]));
				stvo.setStudentPhone(getStringValue(obj[35]));
				stvos.add(stvo);
			}
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return stvos;
		}

	}

	public void updateStudentTuitionLatestRemindDate(List<StudentTuitionVO> studentTuitions, int reminderType) {
		Session session = getHibernateTemplate().getSessionFactory().openSession();
		session.doWork(new Work() {
			public void execute(Connection connection) throws SQLException {
				PreparedStatement ps = connection.prepareStatement(
						"UPDATE STUDENT_TUITION SET "+(reminderType<2?"LAST_REMIND_DATE":"SMS_REMIND_DATE") 
						+" = SYSDATE(), "+(reminderType<2?"REMIND_COUNT= REMIND_COUNT+1":"SMS_REMIND_COUNT= SMS_REMIND_COUNT+1") 
								+ " , REMIND_METHOD='MAIL' " + "WHERE STUDENT_ID = ? AND TUITION_ID = ? ");
				for (StudentTuitionVO stvo : studentTuitions) {
					ps.setLong(1, stvo.getStudentId());
					ps.setLong(2, stvo.getTuitionId());
					ps.executeUpdate();
				}
			}
		});
	}
	
	
	
	public TermResult fetchTermResults(SchoolYear schoolYear, Classe lclass, Term term) {

		TermResult termResult = null;
		//Probleme de multiplication des moyennes/notes
//		String sqlQuery = "SELECT SY.DESCRIPTION SCHOOLYEAR, TE.NAME TERMNAME, TE.TERM_ID, CL.NAME CLASSNAME, CL.NBR_STUDENTS NBR_OF_STUDENTS, SJ.NAME SUBJECTNAME, CONCAT_WS(' ',TC.LAST_NAME,TC.MIDDLE_NAME,TC.FIRST_NAME) "
//				+ "TEACHERNAME, ST.STUDENT_ID STUDENT_ID, TC.TEACHER_ID TEACHER_ID, '', SE.ENROLLMENT_ID, CONCAT_WS(' ',ST.LAST_NAME,ST.MIDDLE_NAME,ST.FIRST_NAME) STUDENTNAME, CR.MAX_MARK, SUM( CASE RAT.CLASSRATIO "
//				+ "WHEN 0 THEN 0 ELSE MEX.CLASSMARK * MEX.RATIO / RAT.CLASSRATIO END ) CLASSMARK, MAX(RAT.CLASSRATIO) CLASSRATIO, SUM( CASE RAT.EXAMRATIO WHEN 0 THEN 0 ELSE MEX.EXAMMARK * MEX.RATIO / RAT.EXAMRATIO END ) "
//				+ "EXAMMARK, MAX(RAT.EXAMRATIO) EXAMRATIO, SUM( CASE RAT.CLASSRATIO WHEN 0 THEN 0 ELSE MEX.CLASSMARK * MEX.RATIO / RAT.CLASSRATIO END ) * MAX(RAT.CLASSRATIO) / 100 + SUM( CASE RAT.EXAMRATIO WHEN 0 THEN 0 "
//				+ "ELSE MEX.EXAMMARK * MEX.RATIO / RAT.EXAMRATIO END ) * MAX(RAT.EXAMRATIO) / 100 MOYENNE FROM STUDENT ST, SENROLLMENT SE, TERM TE, CLASS CL, SUBJECT SJ, TEACHER TC, COURSE CR, SCHOOLYEAR SY, ( SELECT "
//				+ "E.EXAM_ID, ENROLLMENT_ID, E.TERM_ID, E.COURSE_ID, E.SCHOOLYEAR_ID, CASE EVALUATION_TYPE WHEN 0 THEN MARK*CRS.MAX_MARK/E.MAX_MARK ELSE 0 END AS CLASSMARK, CASE EVALUATION_TYPE WHEN 1 THEN MARK*CRS.MAX_MARK/E.MAX_MARK ELSE 0 END AS EXAMMARK, RATIO FROM MARK "
//				+ "M, EXAM E,COURSE CRS  WHERE M.EXAM_ID = E.EXAM_ID AND E.SCHOOLYEAR_ID =? AND E.TERM_ID =? AND CRS.COURSE_ID= E.COURSE_ID) MEX, ( SELECT TERM_ID, COURSE_ID, EXAM.SCHOOLYEAR_ID, SUM( CASE EVALUATION_TYPE WHEN 0 THEN RATIO ELSE 0 END ) "
//				+ "CLASSRATIO, SUM( CASE EVALUATION_TYPE WHEN 1 THEN RATIO ELSE 0 END ) EXAMRATIO FROM EXAM WHERE EXAM.SCHOOLYEAR_ID =? AND TERM_ID =? GROUP BY TERM_ID, COURSE_ID ) RAT WHERE MEX.ENROLLMENT_ID = "
//				+ "SE.ENROLLMENT_ID AND RAT.SCHOOLYEAR_ID = MEX.SCHOOLYEAR_ID AND ST.STUDENT_ID = SE.STUDENT_ID AND MEX.TERM_ID = TE.TERM_ID AND MEX.COURSE_ID = CR.COURSE_ID AND CR.CLASS_ID = CL.CLASS_ID AND CR.SUBJECT_ID "
//				+ "= SJ.SUBJECT_ID AND MEX.SCHOOLYEAR_ID = SY.SCHOOLYEAR_ID AND TC.TEACHER_ID = CR.TEACHER_ID AND RAT.TERM_ID = MEX.TERM_ID AND RAT.COURSE_ID = MEX.COURSE_ID AND SY.SCHOOLYEAR_ID =? AND TE.TERM_ID "
//				+ "=? AND CL.CLASS_ID =? GROUP BY SY.DESCRIPTION, TE.NAME, TE.TERM_ID, CL.NAME, CL.NBR_STUDENTS, SJ.NAME, CONCAT_WS(' 		',TC.LAST_NAME,TC.MIDDLE_NAME,TC.FIRST_NAME), ST.STUDENT_ID, "
//				+ "CONCAT_WS(' ',ST.LAST_NAME,ST.MIDDLE_NAME,ST.FIRST_NAME), SE.ENROLLMENT_ID, CR.MAX_MARK ORDER BY ST.STUDENT_ID ";
		
		
		
		//update the request to take back only course-average which the students enroll to resolve the problem multiplication average #03/2022
		
		//Update the request to return the value 0 of the CL.NBR_STUDENTS if it NULL to resolve the problem of the null contraint column NBR_STUDENTS 
		// of the table AVERAGE #08/04/2022
		String sqlQuery = "SELECT SY.DESCRIPTION SCHOOLYEAR, TE.NAME TERMNAME, TE.TERM_ID, CL.NAME CLASSNAME, IFNULL(CL.NBR_STUDENTS, 0) NBR_OF_STUDENTS, "
				+ "SJ.NAME SUBJECTNAME, CONCAT_WS(' ',TC.LAST_NAME,TC.MIDDLE_NAME,TC.FIRST_NAME) TEACHERNAME, ST.STUDENT_ID STUDENT_ID, "
				+ "TC.TEACHER_ID TEACHER_ID, '', SE.ENROLLMENT_ID, CONCAT_WS(' ',ST.LAST_NAME,ST.MIDDLE_NAME,ST.FIRST_NAME) STUDENTNAME, "
				+ "CR.MAX_MARK, SUM( CASE RAT.CLASSRATIO WHEN 0 THEN 0 ELSE MEX.CLASSMARK * MEX.RATIO / RAT.CLASSRATIO END ) CLASSMARK, "
				+ "MAX(RAT.CLASSRATIO) CLASSRATIO, SUM( CASE RAT.EXAMRATIO WHEN 0 THEN 0 ELSE MEX.EXAMMARK * MEX.RATIO / RAT.EXAMRATIO END ) EXAMMARK, "
				+ "MAX(RAT.EXAMRATIO) EXAMRATIO, "
				+ "SUM( CASE RAT.CLASSRATIO WHEN 0 THEN 0 ELSE MEX.CLASSMARK * MEX.RATIO / RAT.CLASSRATIO END ) * MAX(RAT.CLASSRATIO) / 100 + "
				+ "SUM( CASE RAT.EXAMRATIO WHEN 0 THEN 0 ELSE MEX.EXAMMARK * MEX.RATIO / RAT.EXAMRATIO END ) * MAX(RAT.EXAMRATIO) / 100 MOYENNE "
				+ "FROM STUDENT ST, SENROLLMENT SE, TERM TE, CLASS CL, SUBJECT SJ, TEACHER TC, COURSE CR, SCHOOLYEAR SY, "
				+ "( SELECT E.EXAM_ID, ENROLLMENT_ID, E.TERM_ID, E.COURSE_ID, E.SCHOOLYEAR_ID, "
				+ "CASE EVALUATION_TYPE WHEN 0 THEN MARK*CRS.MAX_MARK/E.MAX_MARK ELSE 0 END AS CLASSMARK, "
				+ "CASE EVALUATION_TYPE WHEN 1 THEN MARK*CRS.MAX_MARK/E.MAX_MARK ELSE 0 END AS EXAMMARK, RATIO "
				+ "FROM MARK M, EXAM E,COURSE CRS  "
				+ "WHERE M.EXAM_ID = E.EXAM_ID AND E.SCHOOLYEAR_ID =? AND E.TERM_ID =? AND CRS.COURSE_ID= E.COURSE_ID "
				+ "AND M.STUDENT_COURSE_ID IS NOT NULL) MEX, "
				+ "( SELECT TERM_ID, COURSE_ID, EXAM.SCHOOLYEAR_ID, SUM( CASE EVALUATION_TYPE WHEN 0 THEN RATIO ELSE 0 END ) CLASSRATIO, "
				+ "SUM( CASE EVALUATION_TYPE WHEN 1 THEN RATIO ELSE 0 END ) EXAMRATIO "
				+ "FROM EXAM WHERE EXAM.SCHOOLYEAR_ID =? AND TERM_ID =? GROUP BY TERM_ID, COURSE_ID ) RAT WHERE MEX.ENROLLMENT_ID = "
				+ "SE.ENROLLMENT_ID AND RAT.SCHOOLYEAR_ID = MEX.SCHOOLYEAR_ID AND ST.STUDENT_ID = SE.STUDENT_ID AND MEX.TERM_ID = TE.TERM_ID "
				+ "AND MEX.COURSE_ID = CR.COURSE_ID AND CR.CLASS_ID = CL.CLASS_ID AND CR.SUBJECT_ID "
				+ "= SJ.SUBJECT_ID AND MEX.SCHOOLYEAR_ID = SY.SCHOOLYEAR_ID AND TC.TEACHER_ID = CR.TEACHER_ID AND RAT.TERM_ID = MEX.TERM_ID "
				+ "AND RAT.COURSE_ID = MEX.COURSE_ID AND SY.SCHOOLYEAR_ID =? AND TE.TERM_ID "
				+ "=? AND CL.CLASS_ID =? GROUP BY SY.DESCRIPTION, TE.NAME, TE.TERM_ID, CL.NAME, CL.NBR_STUDENTS, SJ.NAME, "
				+ "CONCAT_WS(' ',TC.LAST_NAME,TC.MIDDLE_NAME,TC.FIRST_NAME), ST.STUDENT_ID, "
				+ "CONCAT_WS(' ',ST.LAST_NAME,ST.MIDDLE_NAME,ST.FIRST_NAME), SE.ENROLLMENT_ID, CR.MAX_MARK ORDER BY ST.STUDENT_ID ";

		Session session = getHibernateTemplate().getSessionFactory().openSession();
		Query query = session.createSQLQuery(sqlQuery);
		query.setParameter(0, schoolYear.getId());
		query.setParameter(1, term.getId());
		query.setParameter(2, schoolYear.getId());
		query.setParameter(3, term.getId());
		query.setParameter(4, schoolYear.getId());
		query.setParameter(5, term.getId());
		query.setParameter(6, lclass.getId());

		List<Object[]> objects = query.list();

		boolean first = true;
		Integer previousStudentId = 0;
		TermResultSummary trs = null;
		for (Object[] o : objects) {

			if (first) {
				termResult = new TermResult();
				String year = (String) o[0];
				String termName = (String) o[1];
				Integer termId = (Integer) o[2];
				String className = (String) o[3];
				Integer nbrOfStudent = (Integer) o[4];
				termResult.setClassName(className);
				termResult.setYearName(year);
				termResult.setTermId(termId);
				termResult.setNbrOfStudent(nbrOfStudent);
				termResult.setTermName(termName);
				first = false;
			}

			Integer studentId = ((java.math.BigInteger) o[7]).intValue();

			if (!previousStudentId.equals(studentId)) {
				String studentName = (String) o[11];
				Integer enrollmentId = (Integer) o[10];
				if (trs != null) {
					trs.calculateMoyenne();
				}
				trs = new TermResultSummary();
				trs.setStudentId(studentId);
				trs.setStudentName(studentName);
				trs.setEnrollmentId(enrollmentId);
				termResult.addSmry(trs);
				previousStudentId = studentId;

			}

			String subjectName = (String) o[5];
			String teacherName = (String) o[6];
			Integer maxMark = ((Double) o[12]).intValue();
			Double moyenneClasse = (Double) o[13];
			Double ratioClass = (Double) o[14];
			Double moyenneExam = (Double) o[15];
			Double ratioExam = (Double) o[16];
			Double moyenne = (Double) o[17];
			Integer teacherId = ((java.math.BigInteger) o[8]).intValue();

			TermResultDtl dtl = new TermResultDtl();
			dtl.setMoyenneClasse(moyenneClasse);
			dtl.setMoyenneExam(moyenneExam);
			dtl.setRatioClass(ratioClass);
			dtl.setRatioExam(ratioExam);
			dtl.setMoyenne(moyenne);
			dtl.setSubjectName(subjectName);
			dtl.setTeacherName(teacherName);
			dtl.setMaxMark(maxMark);
			dtl.setTeacherId(teacherId);
			trs.addDtl(dtl);
		}
		if (termResult != null)
			termResult.rank();

		return termResult;
	}
	

	public TermResult fetchTermResults(Course course) {
		
		//System.out.println("\n\n ************\n");

		TermResult termResult = null;
		//Probleme de multiplication des moyennes/notes
//		String sqlQuery = "SELECT SY.DESCRIPTION SCHOOLYEAR, TE.NAME TERMNAME, TE.TERM_ID, CL.NAME CLASSNAME, CL.NBR_STUDENTS NBR_OF_STUDENTS, SJ.NAME SUBJECTNAME, CONCAT_WS(' ',TC.LAST_NAME,TC.MIDDLE_NAME,TC.FIRST_NAME) "
//				+ "TEACHERNAME, ST.STUDENT_ID STUDENT_ID, TC.TEACHER_ID TEACHER_ID, '', SE.ENROLLMENT_ID, CONCAT_WS(' ',ST.LAST_NAME,ST.MIDDLE_NAME,ST.FIRST_NAME) STUDENTNAME, CR.MAX_MARK, SUM( CASE RAT.CLASSRATIO "
//				+ "WHEN 0 THEN 0 ELSE MEX.CLASSMARK * MEX.RATIO / RAT.CLASSRATIO END ) CLASSMARK, MAX(RAT.CLASSRATIO) CLASSRATIO, SUM( CASE RAT.EXAMRATIO WHEN 0 THEN 0 ELSE MEX.EXAMMARK * MEX.RATIO / RAT.EXAMRATIO END ) "
//				+ "EXAMMARK, MAX(RAT.EXAMRATIO) EXAMRATIO, SUM( CASE RAT.CLASSRATIO WHEN 0 THEN 0 ELSE MEX.CLASSMARK * MEX.RATIO / RAT.CLASSRATIO END ) * MAX(RAT.CLASSRATIO) / 100 + SUM( CASE RAT.EXAMRATIO WHEN 0 THEN 0 "
//				+ "ELSE MEX.EXAMMARK * MEX.RATIO / RAT.EXAMRATIO END ) * MAX(RAT.EXAMRATIO) / 100 MOYENNE FROM STUDENT ST, SENROLLMENT SE, TERM TE, CLASS CL, SUBJECT SJ, TEACHER TC, COURSE CR, SCHOOLYEAR SY, ( SELECT "
//				+ "E.EXAM_ID, ENROLLMENT_ID, E.TERM_ID, E.COURSE_ID, E.SCHOOLYEAR_ID, CASE EVALUATION_TYPE WHEN 0 THEN MARK*CRS.MAX_MARK/E.MAX_MARK ELSE 0 END AS CLASSMARK, CASE EVALUATION_TYPE WHEN 1 THEN MARK*CRS.MAX_MARK/E.MAX_MARK ELSE 0 END AS EXAMMARK, RATIO FROM MARK "
//				+ "M, EXAM E,COURSE CRS  WHERE M.EXAM_ID = E.EXAM_ID AND E.SCHOOLYEAR_ID =? AND E.TERM_ID =? AND CRS.COURSE_ID= E.COURSE_ID) MEX, ( SELECT TERM_ID, COURSE_ID, EXAM.SCHOOLYEAR_ID, SUM( CASE EVALUATION_TYPE WHEN 0 THEN RATIO ELSE 0 END ) "
//				+ "CLASSRATIO, SUM( CASE EVALUATION_TYPE WHEN 1 THEN RATIO ELSE 0 END ) EXAMRATIO FROM EXAM WHERE EXAM.SCHOOLYEAR_ID =? AND TERM_ID =? GROUP BY TERM_ID, COURSE_ID ) RAT WHERE MEX.ENROLLMENT_ID = "
//				+ "SE.ENROLLMENT_ID AND RAT.SCHOOLYEAR_ID = MEX.SCHOOLYEAR_ID AND ST.STUDENT_ID = SE.STUDENT_ID AND MEX.TERM_ID = TE.TERM_ID AND MEX.COURSE_ID = CR.COURSE_ID AND CR.CLASS_ID = CL.CLASS_ID AND CR.SUBJECT_ID "
//				+ "= SJ.SUBJECT_ID AND MEX.SCHOOLYEAR_ID = SY.SCHOOLYEAR_ID AND TC.TEACHER_ID = CR.TEACHER_ID AND RAT.TERM_ID = MEX.TERM_ID AND RAT.COURSE_ID = MEX.COURSE_ID AND SY.SCHOOLYEAR_ID =? AND TE.TERM_ID "
//				+ "=? AND CL.CLASS_ID =? AND CR.COURSE_ID=? GROUP BY SY.DESCRIPTION, TE.NAME, TE.TERM_ID, CL.NAME, CL.NBR_STUDENTS, SJ.NAME, CONCAT_WS(' 		',TC.LAST_NAME,TC.MIDDLE_NAME,TC.FIRST_NAME), ST.STUDENT_ID, "
//				+ "CONCAT_WS(' ',ST.LAST_NAME,ST.MIDDLE_NAME,ST.FIRST_NAME), SE.ENROLLMENT_ID, CR.MAX_MARK ORDER BY ST.STUDENT_ID ";
		
		
		
		//update the request to take back only course-average which the students enroll to resolve the problem multiplication average #03/2022
		
		//Update the request to return the value 0 of the CL.NBR_STUDENTS if it NULL to resolve the problem of the null contraint column NBR_STUDENTS 
		// of the table AVERAGE #08/04/2022
		String sqlQuery = "SELECT SY.DESCRIPTION SCHOOLYEAR, TE.NAME TERMNAME, TE.TERM_ID, CL.NAME CLASSNAME,  IFNULL(CL.NBR_STUDENTS, 0) NBR_OF_STUDENTS, "
				+ "SJ.NAME SUBJECTNAME, CONCAT_WS(' ',TC.LAST_NAME,TC.MIDDLE_NAME,TC.FIRST_NAME) TEACHERNAME, ST.STUDENT_ID STUDENT_ID, "
				+ "TC.TEACHER_ID TEACHER_ID, SE.ENROLLMENT_ID, CONCAT_WS(' ',ST.LAST_NAME,ST.MIDDLE_NAME,ST.FIRST_NAME) STUDENTNAME, "
				+ "CR.MAX_MARK, SUM( CASE RAT.CLASSRATIO WHEN 0 THEN 0 ELSE MEX.CLASSMARK * MEX.RATIO / RAT.CLASSRATIO END ) CLASSMARK, "
				+ "MAX(RAT.CLASSRATIO) CLASSRATIO, SUM( CASE RAT.EXAMRATIO WHEN 0 THEN 0 ELSE MEX.EXAMMARK * MEX.RATIO / RAT.EXAMRATIO END ) EXAMMARK, "
				+ "MAX(RAT.EXAMRATIO) EXAMRATIO, "
				+ "SUM( CASE RAT.CLASSRATIO WHEN 0 THEN 0 ELSE MEX.CLASSMARK * MEX.RATIO / RAT.CLASSRATIO END ) * MAX(RAT.CLASSRATIO) / 100 + "
				+ "SUM( CASE RAT.EXAMRATIO WHEN 0 THEN 0 ELSE MEX.EXAMMARK * MEX.RATIO / RAT.EXAMRATIO END ) * MAX(RAT.EXAMRATIO) / 100 MOYENNE "
				+ "FROM STUDENT ST, SENROLLMENT SE, TERM TE, CLASS CL, SUBJECT SJ, TEACHER TC, COURSE CR, SCHOOLYEAR SY, "
				+ "( SELECT E.EXAM_ID, ENROLLMENT_ID, E.TERM_ID, E.COURSE_ID, E.SCHOOLYEAR_ID, "
				+ "CASE EVALUATION_TYPE WHEN 0 THEN MARK*CRS.MAX_MARK/E.MAX_MARK ELSE 0 END AS CLASSMARK, "
				+ "CASE EVALUATION_TYPE WHEN 1 THEN MARK*CRS.MAX_MARK/E.MAX_MARK ELSE 0 END AS EXAMMARK, RATIO "
				+ "FROM MARK M, EXAM E,COURSE CRS  "
				+ "WHERE M.EXAM_ID = E.EXAM_ID AND E.SCHOOLYEAR_ID =? AND E.TERM_ID =? AND CRS.COURSE_ID= E.COURSE_ID "
				+ "AND M.STUDENT_COURSE_ID IS NOT NULL) MEX, "
				+ "( SELECT TERM_ID, COURSE_ID, EXAM.SCHOOLYEAR_ID, SUM( CASE EVALUATION_TYPE WHEN 0 THEN RATIO ELSE 0 END ) CLASSRATIO, "
				+ "SUM( CASE EVALUATION_TYPE WHEN 1 THEN RATIO ELSE 0 END ) EXAMRATIO "
				+ "FROM EXAM WHERE EXAM.SCHOOLYEAR_ID =? AND TERM_ID =? GROUP BY TERM_ID, COURSE_ID ) RAT "
				+ "WHERE MEX.ENROLLMENT_ID = SE.ENROLLMENT_ID AND RAT.SCHOOLYEAR_ID = MEX.SCHOOLYEAR_ID AND ST.STUDENT_ID = SE.STUDENT_ID "
				+ "AND MEX.TERM_ID = TE.TERM_ID AND MEX.COURSE_ID = CR.COURSE_ID AND CR.CLASS_ID = CL.CLASS_ID AND CR.SUBJECT_ID "
				+ "= SJ.SUBJECT_ID AND MEX.SCHOOLYEAR_ID = SY.SCHOOLYEAR_ID AND TC.TEACHER_ID = CR.TEACHER_ID AND RAT.TERM_ID = MEX.TERM_ID "
				+ "AND RAT.COURSE_ID = MEX.COURSE_ID AND SY.SCHOOLYEAR_ID =? AND TE.TERM_ID "
				+ "=? AND CL.CLASS_ID =? AND CR.COURSE_ID=? GROUP BY SY.DESCRIPTION, TE.NAME, TE.TERM_ID, CL.NAME, CL.NBR_STUDENTS, SJ.NAME, "
				+ "CONCAT_WS(' ',TC.LAST_NAME,TC.MIDDLE_NAME,TC.FIRST_NAME), ST.STUDENT_ID, "
				+ "CONCAT_WS(' ',ST.LAST_NAME,ST.MIDDLE_NAME,ST.FIRST_NAME), SE.ENROLLMENT_ID, CR.MAX_MARK ORDER BY ST.STUDENT_ID ";

		Session session = getHibernateTemplate().getSessionFactory().openSession();
		Query query = session.createSQLQuery(sqlQuery);
		query.setParameter(0, course.getSchoolYear().getId());
		query.setParameter(1, course.getTerm().getId());
		query.setParameter(2, course.getSchoolYear().getId());
		query.setParameter(3, course.getTerm().getId());
		query.setParameter(4, course.getSchoolYear().getId());
		query.setParameter(5, course.getTerm().getId());
		query.setParameter(6, course.getClasse().getId());
		query.setParameter(7, course.getId());

		List<Object[]> objects = query.list();
		System.out.println("objects : "+objects);
		boolean first = true;
		Integer previousStudentId = 0;
		TermResultSummary trs = null;
		for (Object[] o : objects) {

			if (first) {
				termResult = new TermResult();
				String year = (String) o[0];
				String termName = (String) o[1];
				Integer termId = (Integer) o[2];
				String className = (String) o[3];
				Integer nbrOfStudent = (Integer) o[4];
				System.out.println("nbrOfStudent first : "+nbrOfStudent);
				termResult.setClassName(className);
				termResult.setYearName(year);
				termResult.setTermId(termId);
				termResult.setNbrOfStudent(nbrOfStudent);
				termResult.setTermName(termName);
				first = false;
			}
			System.out.println("(Integer) o[4] : "+(Integer) o[4]);
			Integer studentId = ((java.math.BigInteger) o[7]).intValue();

			if (!previousStudentId.equals(studentId)) {
				String studentName = (String) o[10];
				Integer enrollmentId = (Integer) o[9];
				if (trs != null) {
					trs.calculateMoyenne();
				}
				trs = new TermResultSummary();
				trs.setStudentId(studentId);
				trs.setStudentName(studentName);
				trs.setEnrollmentId(enrollmentId);
				termResult.addSmry(trs);
				previousStudentId = studentId;

			}

			String subjectName = (String) o[5];
			String teacherName = (String) o[6];
			Integer maxMark = ((Double) o[11]).intValue();
			Double moyenneClasse = (Double) o[12];
			Double ratioClass = (Double) o[13];
			Double moyenneExam = (Double) o[14];
			Double ratioExam = (Double) o[15];
			Double moyenne = (Double) o[16];
			Integer teacherId = ((java.math.BigInteger) o[8]).intValue();

			TermResultDtl dtl = new TermResultDtl();
			dtl.setMoyenneClasse(moyenneClasse);
			dtl.setMoyenneExam(moyenneExam);
			dtl.setRatioClass(ratioClass);
			dtl.setRatioExam(ratioExam);
			dtl.setMoyenne(moyenne);
			dtl.setSubjectName(subjectName);
			dtl.setTeacherName(teacherName);
			dtl.setMaxMark(maxMark);
			dtl.setTeacherId(teacherId);
			trs.addDtl(dtl);
		}
		if (termResult != null)
			termResult.rank();

		return termResult;
	}
	
	
	public TermResult fetchTermResultsForStudent(Course course, Student student) {

	    if (course == null || student == null) {
	        throw new IllegalArgumentException("course et student ne doivent pas être null");
	    }

	    TermResult termResult = null;

	    String sqlQuery = "SELECT SY.DESCRIPTION SCHOOLYEAR, TE.NAME TERMNAME, TE.TERM_ID, CL.NAME CLASSNAME,  IFNULL(CL.NBR_STUDENTS, 0) NBR_OF_STUDENTS, "
	            + "SJ.NAME SUBJECTNAME, CONCAT_WS(' ',TC.LAST_NAME,TC.MIDDLE_NAME,TC.FIRST_NAME) TEACHERNAME, ST.STUDENT_ID STUDENT_ID, "
	            + "TC.TEACHER_ID TEACHER_ID, SE.ENROLLMENT_ID, CONCAT_WS(' ',ST.LAST_NAME,ST.MIDDLE_NAME,ST.FIRST_NAME) STUDENTNAME, "
	            + "CR.MAX_MARK, SUM( CASE RAT.CLASSRATIO WHEN 0 THEN 0 ELSE MEX.CLASSMARK * MEX.RATIO / RAT.CLASSRATIO END ) CLASSMARK, "
	            + "MAX(RAT.CLASSRATIO) CLASSRATIO, SUM( CASE RAT.EXAMRATIO WHEN 0 THEN 0 ELSE MEX.EXAMMARK * MEX.RATIO / RAT.EXAMRATIO END ) EXAMMARK, "
	            + "MAX(RAT.EXAMRATIO) EXAMRATIO, "
	            + "SUM( CASE RAT.CLASSRATIO WHEN 0 THEN 0 ELSE MEX.CLASSMARK * MEX.RATIO / RAT.CLASSRATIO END ) * MAX(RAT.CLASSRATIO) / 100 + "
	            + "SUM( CASE RAT.EXAMRATIO WHEN 0 THEN 0 ELSE MEX.EXAMMARK * MEX.RATIO / RAT.EXAMRATIO END ) * MAX(RAT.EXAMRATIO) / 100 MOYENNE "
	            + "FROM STUDENT ST, SENROLLMENT SE, TERM TE, CLASS CL, SUBJECT SJ, TEACHER TC, COURSE CR, SCHOOLYEAR SY, "
	            + "( SELECT E.EXAM_ID, ENROLLMENT_ID, E.TERM_ID, E.COURSE_ID, E.SCHOOLYEAR_ID, "
	            + "CASE EVALUATION_TYPE WHEN 0 THEN MARK*CRS.MAX_MARK/E.MAX_MARK ELSE 0 END AS CLASSMARK, "
	            + "CASE EVALUATION_TYPE WHEN 1 THEN MARK*CRS.MAX_MARK/E.MAX_MARK ELSE 0 END AS EXAMMARK, RATIO "
	            + "FROM MARK M, EXAM E, COURSE CRS  "
	            + "WHERE M.EXAM_ID = E.EXAM_ID AND E.SCHOOLYEAR_ID = ? AND E.TERM_ID = ? AND CRS.COURSE_ID = E.COURSE_ID "
	            + "AND M.STUDENT_COURSE_ID IS NOT NULL ) MEX, "
	            + "( SELECT TERM_ID, COURSE_ID, EXAM.SCHOOLYEAR_ID, SUM( CASE EVALUATION_TYPE WHEN 0 THEN RATIO ELSE 0 END ) CLASSRATIO, "
	            + "SUM( CASE EVALUATION_TYPE WHEN 1 THEN RATIO ELSE 0 END ) EXAMRATIO "
	            + "FROM EXAM WHERE EXAM.SCHOOLYEAR_ID = ? AND TERM_ID = ? GROUP BY TERM_ID, COURSE_ID ) RAT "
	            + "WHERE MEX.ENROLLMENT_ID = SE.ENROLLMENT_ID AND RAT.SCHOOLYEAR_ID = MEX.SCHOOLYEAR_ID AND ST.STUDENT_ID = SE.STUDENT_ID "
	            + "AND MEX.TERM_ID = TE.TERM_ID AND MEX.COURSE_ID = CR.COURSE_ID AND CR.CLASS_ID = CL.CLASS_ID AND CR.SUBJECT_ID = SJ.SUBJECT_ID "
	            + "AND MEX.SCHOOLYEAR_ID = SY.SCHOOLYEAR_ID AND TC.TEACHER_ID = CR.TEACHER_ID AND RAT.TERM_ID = MEX.TERM_ID AND RAT.COURSE_ID = MEX.COURSE_ID "
	            + "AND SY.SCHOOLYEAR_ID = ? AND TE.TERM_ID = ? AND CL.CLASS_ID = ? AND CR.COURSE_ID = ? "
	            + "AND ST.STUDENT_ID = ? " //  ici : on filtre sur un seul étudiant
	            + "GROUP BY SY.DESCRIPTION, TE.NAME, TE.TERM_ID, CL.NAME, CL.NBR_STUDENTS, SJ.NAME, "
	            + "CONCAT_WS(' ',TC.LAST_NAME,TC.MIDDLE_NAME,TC.FIRST_NAME), ST.STUDENT_ID, "
	            + "CONCAT_WS(' ',ST.LAST_NAME,ST.MIDDLE_NAME,ST.FIRST_NAME), SE.ENROLLMENT_ID, CR.MAX_MARK "
	            + "ORDER BY ST.STUDENT_ID ";

	    Session session = getHibernateTemplate().getSessionFactory().openSession();
	    Query query = session.createSQLQuery(sqlQuery);

	 
	    query.setParameter(0, course.getSchoolYear().getId());
	    query.setParameter(1, course.getTerm().getId());
	    query.setParameter(2, course.getSchoolYear().getId());
	    query.setParameter(3, course.getTerm().getId());
	    query.setParameter(4, course.getSchoolYear().getId());
	    query.setParameter(5, course.getTerm().getId());
	    query.setParameter(6, course.getClasse().getId());
	    query.setParameter(7, course.getId());
	    query.setParameter(8, student.getId()); //  l'étudiant

	    List<Object[]> objects = query.list();

	    boolean first = true;
	    TermResultSummary trs = null;
	    for (Object[] o : objects) {

	        if (first) {
	            termResult = new TermResult();
	            termResult.setClassName((String) o[3]);
	            termResult.setYearName((String) o[0]);
	            termResult.setTermId((Integer) o[2]);
	            termResult.setNbrOfStudent((Integer) o[4]);
	            termResult.setTermName((String) o[1]);
	            first = false;
	        }

	        TermResultDtl dtl = new TermResultDtl();
	        dtl.setSubjectName((String) o[5]);
	        dtl.setTeacherName((String) o[6]);
	        dtl.setTeacherId(((java.math.BigInteger) o[8]).intValue());
	        dtl.setMaxMark(((Double) o[11]).intValue());
	        dtl.setMoyenneClasse((Double) o[12]);
	        dtl.setRatioClass((Double) o[13]);
	        dtl.setMoyenneExam((Double) o[14]);
	        dtl.setRatioExam((Double) o[15]);
	        dtl.setMoyenne((Double) o[16]);

	        if (trs == null) {
	            trs = new TermResultSummary();
	            trs.setStudentId(((java.math.BigInteger) o[7]).intValue());
	            trs.setStudentName((String) o[10]);
	            trs.setEnrollmentId((Integer) o[9]);
	            termResult.addSmry(trs);
	        }

	        trs.addDtl(dtl);
	    }

	    if (termResult != null)
	        termResult.rank();

	    return termResult;
	}


	/*
	public TermResult fetchTermResults(Course course) {
		
		System.out.println("\n\n+++++++++");
	    TermResult termResult = null;

	    // Préparation de la requête SQL avec COALESCE pour éviter les nulls dans les concaténations
	    String sqlQuery = "SELECT SY.DESCRIPTION SCHOOLYEAR, TE.NAME TERMNAME, TE.TERM_ID, CL.NAME CLASSNAME, "
	            + "IFNULL(CL.NBR_STUDENTS, 0) NBR_OF_STUDENTS, COALESCE(SJ.NAME, '') SUBJECTNAME, "
	            + "COALESCE(CONCAT_WS(' ', TC.LAST_NAME, TC.MIDDLE_NAME, TC.FIRST_NAME), '') TEACHERNAME, "
	            + "ST.STUDENT_ID STUDENT_ID, TC.TEACHER_ID TEACHER_ID, '', SE.ENROLLMENT_ID, "
	            + "COALESCE(CONCAT_WS(' ', ST.LAST_NAME, ST.MIDDLE_NAME, ST.FIRST_NAME), '') STUDENTNAME, "
	            + "CR.MAX_MARK, SUM(CASE RAT.CLASSRATIO WHEN 0 THEN 0 ELSE MEX.CLASSMARK * MEX.RATIO / RAT.CLASSRATIO END) CLASSMARK, "
	            + "MAX(RAT.CLASSRATIO) CLASSRATIO, SUM(CASE RAT.EXAMRATIO WHEN 0 THEN 0 ELSE MEX.EXAMMARK * MEX.RATIO / RAT.EXAMRATIO END) EXAMMARK, "
	            + "MAX(RAT.EXAMRATIO) EXAMRATIO, "
	            + "SUM(CASE RAT.CLASSRATIO WHEN 0 THEN 0 ELSE MEX.CLASSMARK * MEX.RATIO / RAT.CLASSRATIO END) * MAX(RAT.CLASSRATIO) / 100 + "
	            + "SUM(CASE RAT.EXAMRATIO WHEN 0 THEN 0 ELSE MEX.EXAMMARK * MEX.RATIO / RAT.EXAMRATIO END) * MAX(RAT.EXAMRATIO) / 100 MOYENNE "
	            + "FROM STUDENT ST, SENROLLMENT SE, TERM TE, CLASS CL, SUBJECT SJ, TEACHER TC, COURSE CR, SCHOOLYEAR SY, "
	            + "(SELECT E.EXAM_ID, ENROLLMENT_ID, E.TERM_ID, E.COURSE_ID, E.SCHOOLYEAR_ID, "
	            + "CASE EVALUATION_TYPE WHEN 0 THEN MARK * CRS.MAX_MARK / E.MAX_MARK ELSE 0 END AS CLASSMARK, "
	            + "CASE EVALUATION_TYPE WHEN 1 THEN MARK * CRS.MAX_MARK / E.MAX_MARK ELSE 0 END AS EXAMMARK, RATIO "
	            + "FROM MARK M, EXAM E, COURSE CRS "
	            + "WHERE M.EXAM_ID = E.EXAM_ID AND E.SCHOOLYEAR_ID = ? AND E.TERM_ID = ? AND CRS.COURSE_ID = E.COURSE_ID "
	            + "AND M.STUDENT_COURSE_ID IS NOT NULL) MEX, "
	            + "(SELECT TERM_ID, COURSE_ID, EXAM.SCHOOLYEAR_ID, SUM(CASE EVALUATION_TYPE WHEN 0 THEN RATIO ELSE 0 END) CLASSRATIO, "
	            + "SUM(CASE EVALUATION_TYPE WHEN 1 THEN RATIO ELSE 0 END) EXAMRATIO "
	            + "FROM EXAM WHERE EXAM.SCHOOLYEAR_ID = ? AND TERM_ID = ? GROUP BY TERM_ID, COURSE_ID) RAT "
	            + "WHERE MEX.ENROLLMENT_ID = SE.ENROLLMENT_ID AND RAT.SCHOOLYEAR_ID = MEX.SCHOOLYEAR_ID AND ST.STUDENT_ID = SE.STUDENT_ID "
	            + "AND MEX.TERM_ID = TE.TERM_ID AND MEX.COURSE_ID = CR.COURSE_ID AND CR.CLASS_ID = CL.CLASS_ID AND CR.SUBJECT_ID = SJ.SUBJECT_ID "
	            + "AND MEX.SCHOOLYEAR_ID = SY.SCHOOLYEAR_ID AND TC.TEACHER_ID = CR.TEACHER_ID AND RAT.TERM_ID = MEX.TERM_ID "
	            + "AND RAT.COURSE_ID = MEX.COURSE_ID AND SY.SCHOOLYEAR_ID = ? AND TE.TERM_ID = ? AND CL.CLASS_ID = ? AND CR.COURSE_ID = ? "
	            + "GROUP BY SY.DESCRIPTION, TE.NAME, TE.TERM_ID, CL.NAME, CL.NBR_STUDENTS, SJ.NAME, "
	            + "COALESCE(CONCAT_WS(' ', TC.LAST_NAME, TC.MIDDLE_NAME, TC.FIRST_NAME), ''), ST.STUDENT_ID, "
	            + "COALESCE(CONCAT_WS(' ', ST.LAST_NAME, ST.MIDDLE_NAME, ST.FIRST_NAME), ''), SE.ENROLLMENT_ID, CR.MAX_MARK "
	            + "ORDER BY ST.STUDENT_ID";

	    // Ouverture de la session Hibernate et exécution de la requête
	    Session session = getHibernateTemplate().getSessionFactory().openSession();
	    Query query = session.createSQLQuery(sqlQuery);
	    query.setParameter(0, course.getSchoolYear().getId());
	    query.setParameter(1, course.getTerm().getId());
	    query.setParameter(2, course.getSchoolYear().getId());
	    query.setParameter(3, course.getTerm().getId());
	    query.setParameter(4, course.getSchoolYear().getId());
	    query.setParameter(5, course.getTerm().getId());
	    query.setParameter(6, course.getClasse().getId());
	    query.setParameter(7, course.getId());

	    List<Object[]> objects = query.list();

	    // Initialisation des variables
	    boolean first = true;
	    Integer previousStudentId = null;
	    TermResultSummary trs = null;

	    for (Object[] o : objects) {
	        // Initialisation du TermResult lors du premier tour
	        if (first) {
	            termResult = new TermResult();
	            String year = (String) o[0];
	            String termName = (String) o[1];
	            Integer termId = (Integer) o[2];
	            String className = (String) o[3];
	            Integer nbrOfStudent = (Integer) o[4];
	            termResult.setClassName(className);
	            termResult.setYearName(year);
	            termResult.setTermId(termId);
	            termResult.setNbrOfStudent(nbrOfStudent);
	            termResult.setTermName(termName);
	            first = false;
	        }

	        // Récupération de l'ID de l'élève pour vérifier les changements de ligne
	        Integer studentId = ((java.math.BigInteger) o[7]).intValue();

	        // Si l'élève est différent du précédent, création d'une nouvelle ligne dans TermResultSummary
	        if (previousStudentId == null || !previousStudentId.equals(studentId)) {
	            String studentName = (String) o[11];
	            Integer enrollmentId = (Integer) o[10];
	            if (trs != null) {
	                trs.calculateMoyenne();  // Sécurisation de l'utilisation de trs
	            }
	            trs = new TermResultSummary();
	            trs.setStudentId(studentId);
	            trs.setStudentName(studentName);
	            trs.setEnrollmentId(enrollmentId);
	            termResult.addSmry(trs);
	            previousStudentId = studentId;
	        }

	        // Récupération des autres données pour remplir les résultats détaillés
	        String subjectName = (String) o[5];
	        String teacherName = (String) o[6];
	        Integer maxMark = ((Double) o[12]).intValue();
	        Double moyenneClasse = (Double) o[13];
	        Double ratioClass = (Double) o[14];
	        Double moyenneExam = (Double) o[15];
	        Double ratioExam = (Double) o[16];
	        Double moyenne = (Double) o[17];
	        Integer teacherId = ((java.math.BigInteger) o[8]).intValue();

	        TermResultDtl dtl = new TermResultDtl();
	        dtl.setMoyenneClasse(moyenneClasse);
	        dtl.setMoyenneExam(moyenneExam);
	        dtl.setRatioClass(ratioClass);
	        dtl.setRatioExam(ratioExam);
	        dtl.setMoyenne(moyenne);
	        dtl.setSubjectName(subjectName);
	        dtl.setTeacherName(teacherName);
	        dtl.setMaxMark(maxMark);
	        dtl.setTeacherId(teacherId);
	        trs.addDtl(dtl);
	    }

	    // Calcul de la moyenne globale
	    if (trs != null) {
	        trs.calculateMoyenne();  // Sécurisation de l'utilisation de trs
	    }

	    // Classement final des résultats
	    if (termResult != null) {
	        termResult.rank();
	    }

	    return termResult;
	}
	*/

	public List<Bulletin> getAllBulletins(SchoolYear schoolYear) {
		// TODO Auto-generated method stub
		DetachedCriteria crit = DetachedCriteria.forClass(Bulletin.class);
		crit.createCriteria("schoolYear").add(Restrictions.eq("id", schoolYear.getId()));
		crit.addOrder(Order.asc("student.id"));
		List l = getHibernateTemplate().findByCriteria(crit);
		return l;
	}

	public List<Bulletin> getAllBulletins(SchoolYear schoolYear, String className) {
		List<Bulletin> bulletins = new ArrayList<Bulletin>();
		Query query = null;
		Session session = getHibernateTemplate().getSessionFactory().openSession();
		String sqlQuery = "SELECT B.BULLETIN_ID, B.CLASS_NAME, B.NBR_STUDENT, B.LEVEL_ID, B.STUDENT_ID, ROUND(B.MARK,2) "
				+ "FROM BULLETIN B " + "WHERE   B.SCHOOLYEAR_ID = ? ";

		if (StringUtils.isNotEmpty(className))
			sqlQuery += "AND B.CLASS_NAME = ? ";

		sqlQuery += "ORDER BY B.STUDENT_ID ";

		query = session.createSQLQuery(sqlQuery);
		query.setParameter(0, schoolYear.getId());

		if (StringUtils.isNotEmpty(className))
			query.setParameter(1, className);

		List<Object[]> objects = query.list();

		for (Object[] obj : objects) {
			Bulletin bulletin = new Bulletin();
			bulletin.setId(new Long(obj[0].toString()));
			bulletin.setClassName((String) obj[1]);
			bulletin.setNbrStudent(new Integer(obj[2].toString()));
			bulletin.setLevelId(new Long(obj[3].toString()));
			bulletin.setStudentId(new Long(obj[4].toString()));
			bulletin.setMark(new Double(obj[5].toString()));
			bulletins.add(bulletin);
		}
		session.close();
		return bulletins;
	}

	public List<ResultSummaryVO> getAllBulletins(SchoolYear schoolYear, Term term, String className,
			TermGroup termGroup, Long studentId) {
		List<ResultSummaryVO> bulletins = new ArrayList<>();
		Query query = null;

		String termGroupJoin = "";

		if (termGroup != null) {
			termGroupJoin = " JOIN TERM_GROUP TG ON T.TERM_GROUP_ID = TG.TERM_GROUP_ID ";
		}

		Session session = getHibernateTemplate().getSessionFactory().openSession();
		String sqlQuery = "SELECT B.BULLETIN_ID, ST.FIRST_NAME, ST.LAST_NAME, ST.MIDDLE_NAME, SY.NAME SCHOOL_YEAR, "
				+ " B.CLASS_NAME, ROUND(B.MARK,2), B.RANK_NBR, B.GRADE_NAME, B.SCHOOLYEAR_ID, B.TERM_ID, C.CLASS_ID, B.STUDENT_ID, B.DECISION, T.DESCRIPTION "
				+ " FROM BULLETIN B " + " JOIN STUDENT ST ON B.STUDENT_ID = ST.STUDENT_ID "
				+ " JOIN SCHOOLYEAR SY ON B.SCHOOLYEAR_ID = SY.SCHOOLYEAR_ID "
				+ " JOIN TERM T ON B.TERM_ID = T.TERM_ID " + termGroupJoin + " JOIN CLASS C ON B.CLASS_NAME = C.NAME "
				+ " WHERE B.SCHOOLYEAR_ID = ? ";

		if (StringUtils.isNotEmpty(className)) {
			sqlQuery += "AND B.CLASS_NAME = ? ";
		}
		if (term != null) {
			sqlQuery += "AND T.TERM_ID = ? ";
		}
		if (termGroup != null) {
			sqlQuery += "AND TG.TERM_GROUP_ID = ? ";
		}
		if (studentId != null) {
			sqlQuery += "AND B.STUDENT_ID = ? ";
			sqlQuery += " ORDER BY T.RANK ";
		} else {
			sqlQuery += " ORDER BY B.RANK_NBR, B.STUDENT_ID ";
		}

		query = session.createSQLQuery(sqlQuery);
		query.setParameter(0, schoolYear.getId());

		int i = 1;

		if (StringUtils.isNotEmpty(className)) {
			query.setParameter(i++, className);
		}
		if (term != null) {
			query.setParameter(i++, term.getId());
		}
		if (termGroup != null) {
			query.setParameter(i++, termGroup.getId());
		}
		if (studentId != null) {
			query.setParameter(i++, studentId);
		}

		List<Object[]> objects = query.list();

		for (Object[] obj : objects) {
			ResultSummaryVO bulletin = new ResultSummaryVO();
			bulletin.setId(new Long(obj[0].toString()));
			bulletin.setStudentFirstName((String) obj[1]);
			bulletin.setStudentLastName((String) obj[2]);
			bulletin.setStudentMiddleName((String) obj[3] == null ? "" : (String) obj[3]);
			bulletin.setSchoolYear((String) obj[4]);
			bulletin.setClassName((String) obj[5]);
			bulletin.setMark(new Double(obj[6].toString()));
			bulletin.setRankNbr(new Integer(obj[7].toString()));
			bulletin.setGradeName((String) obj[8]);
			bulletin.setSchoolYearId(new Long(obj[9].toString()));
			bulletin.setSummaryId(new Long(obj[10].toString()));
			bulletin.setClassId(new Long(obj[11].toString()));
			bulletin.setStudentId(new Long(obj[12].toString()));
			bulletin.setDecision((String) obj[13]);
			bulletin.setTerm((String) obj[14]);
			bulletins.add(bulletin);

		}
		session.close();
		return bulletins;
	}

	public List<Bulletin> getAllBulletins(SchoolYear schoolYear, TermGroup termGroup, String className) {
		List<Bulletin> bulletins = new ArrayList<Bulletin>();
		Query query = null;

		Session session = getHibernateTemplate().getSessionFactory().openSession();
		String sqlQuery = "SELECT B.BULLETIN_ID, B.CLASS_NAME, B.NBR_STUDENT, B.LEVEL_ID, B.STUDENT_ID, ROUND(B.MARK,2) "
				+ "FROM BULLETIN B " + "INNER JOIN TERM T ON B.TERM_ID = T.TERM_ID "
				+ "INNER JOIN TERM_GROUP TG ON T.TERM_GROUP_ID = TG.TERM_GROUP_ID "
				+ "WHERE B.SCHOOLYEAR_ID = ? AND TG.TERM_GROUP_ID = ? ";

		if (StringUtils.isNotEmpty(className))
			sqlQuery += "AND B.CLASS_NAME = ? ";

		sqlQuery += " ORDER BY B.STUDENT_ID ";

		query = session.createSQLQuery(sqlQuery);
		query.setParameter(0, schoolYear.getId());
		query.setParameter(1, termGroup.getId());

		if (StringUtils.isNotEmpty(className))
			query.setParameter(2, className);

		List<Object[]> objects = query.list();

		for (Object[] obj : objects) {
			Bulletin bulletin = new Bulletin();
			bulletin.setId(new Long(obj[0].toString()));
			bulletin.setClassName((String) obj[1]);
			bulletin.setNbrStudent(new Integer(obj[2].toString()));
			bulletin.setLevelId(new Long(obj[3].toString()));
			bulletin.setStudentId(new Long(obj[4].toString()));
			bulletin.setMark(new Double(obj[5].toString()));
			bulletins.add(bulletin);
		}
		session.close();
		return bulletins;
	}

	public List<ResultSummaryVO> getAllTermGroupSummarys(SchoolYear schoolYear, TermGroup termGroup, String className) {
		List<ResultSummaryVO> termGrpSmries = new ArrayList<>();
		Query query = null;

		Session session = getHibernateTemplate().getSessionFactory().openSession();
		String sqlQuery = "SELECT TGS.SUMMARY_ID, ST.FIRST_NAME, ST.LAST_NAME, ST.MIDDLE_NAME, SY.NAME SCHOOL_YEAR, "
				+ " TGS.CLASS_NAME, ROUND(TGS.MARK,2), TGS.RANK_NBR, TGS.GRADE_NAME, TGS.SCHOOLYEAR_ID, TGS.TERM_GROUP_ID, "
				+ "C.CLASS_ID, TGS.STUDENT_ID , TGS.DECISION, TG.NAME FROM TERM_GROUP_SUMMARY TGS "
				+ " JOIN STUDENT ST ON TGS.STUDENT_ID = ST.STUDENT_ID "
				+ " JOIN SCHOOLYEAR SY ON TGS.SCHOOLYEAR_ID = SY.SCHOOLYEAR_ID "
				+ " JOIN TERM_GROUP TG ON TGS.TERM_GROUP_ID = TG.TERM_GROUP_ID "
				+ " JOIN CLASS C ON TGS.CLASS_NAME = C.NAME "
				+ " WHERE TGS.SCHOOLYEAR_ID = ? AND TGS.TERM_GROUP_ID = ? ";

		if (StringUtils.isNotEmpty(className))
			sqlQuery += "AND TGS.CLASS_NAME = ? ";

		sqlQuery += " ORDER BY TGS.STUDENT_ID ";

		query = session.createSQLQuery(sqlQuery);
		query.setParameter(0, schoolYear.getId());
		query.setParameter(1, termGroup.getId());

		if (StringUtils.isNotEmpty(className))
			query.setParameter(2, className);

		List<Object[]> objects = query.list();

		for (Object[] obj : objects) {
			ResultSummaryVO termGrpSmry = new ResultSummaryVO();
			termGrpSmry.setId(new Long(obj[0].toString()));
			termGrpSmry.setStudentFirstName((String) obj[1]);
			termGrpSmry.setStudentLastName((String) obj[2]);
			termGrpSmry.setStudentMiddleName((String) obj[3] == null ? "" : (String) obj[3]);
			termGrpSmry.setSchoolYear((String) obj[4]);
			termGrpSmry.setClassName((String) obj[5]);
			termGrpSmry.setMark(new Double(obj[6].toString()));
			termGrpSmry.setRankNbr(new Integer(obj[7].toString()));
			termGrpSmry.setGradeName((String) obj[8]);
			termGrpSmry.setSchoolYearId(new Long(obj[9].toString()));
			termGrpSmry.setSummaryId(new Long(obj[10].toString()));
			termGrpSmry.setClassId(new Long(obj[11].toString()));
			termGrpSmry.setStudentId(new Long(obj[12].toString()));
			termGrpSmry.setDecision((String) obj[13]);
			termGrpSmry.setTerm((String) obj[14]);
			termGrpSmries.add(termGrpSmry);

		}
		session.close();
		return termGrpSmries;
	}

	public List<ResultSummaryVO> getAllYearSummarys(SchoolYear schoolYear, String className) {
		List<ResultSummaryVO> yearSmries = new ArrayList<>();
		Query query = null;

		Session session = getHibernateTemplate().getSessionFactory().openSession();
		String sqlQuery = "SELECT YS.SUMMARY_ID, ST.FIRST_NAME, ST.LAST_NAME, ST.MIDDLE_NAME, SY.NAME SCHOOL_YEAR, "
				+ " YS.CLASS_NAME, ROUND(YS.MARK,2), YS.RANK_NBR, YS.GRADE_NAME, YS.SCHOOLYEAR_ID, "
				+ "C.CLASS_ID, YS.STUDENT_ID, YS.DECISION FROM YEAR_SUMMARY YS "
				+ " JOIN STUDENT ST ON YS.STUDENT_ID = ST.STUDENT_ID "
				+ " JOIN SCHOOLYEAR SY ON YS.SCHOOLYEAR_ID = SY.SCHOOLYEAR_ID "
				+ " JOIN CLASS C ON YS.CLASS_NAME = C.NAME " + " WHERE YS.SCHOOLYEAR_ID = ? ";

		if (StringUtils.isNotEmpty(className))
			sqlQuery += "AND YS.CLASS_NAME = ? ";

		sqlQuery += " ORDER BY YS.STUDENT_ID ";

		query = session.createSQLQuery(sqlQuery);
		query.setParameter(0, schoolYear.getId());

		if (StringUtils.isNotEmpty(className))
			query.setParameter(1, className);

		List<Object[]> objects = query.list();

		for (Object[] obj : objects) {
			ResultSummaryVO yearSmry = new ResultSummaryVO();
			yearSmry.setId(new Long(obj[0].toString()));
			yearSmry.setStudentFirstName((String) obj[1]);
			yearSmry.setStudentLastName((String) obj[2]);
			yearSmry.setStudentMiddleName((String) obj[3] == null ? "" : (String) obj[3]);
			yearSmry.setSchoolYear((String) obj[4]);
			yearSmry.setClassName((String) obj[5]);
			yearSmry.setMark(new Double(obj[6].toString()));
			yearSmry.setRankNbr(new Integer(obj[7].toString()));
			yearSmry.setGradeName((String) obj[8]);
			yearSmry.setSchoolYearId(new Long(obj[9].toString()));
			yearSmry.setSummaryId(new Long(obj[9].toString()));
			yearSmry.setClassId(new Long(obj[10].toString()));
			yearSmry.setStudentId(new Long(obj[11].toString()));
			yearSmry.setDecision((String) obj[12]);
			yearSmries.add(yearSmry);

		}
		session.close();
		return yearSmries;
	}

	public int executeDeleteQuery(String sqlQuery) {
		Query query = getHibernateTemplate().getSessionFactory().getCurrentSession().createQuery(sqlQuery);
		return query.executeUpdate();
	}

	public void flush() {
		getHibernateTemplate().flush();
	}

	public List<Averages> getAverages(SchoolYear schoolYear, Classe lclass, Term term) {
		DetachedCriteria crit = DetachedCriteria.forClass(Averages.class);
		crit.createCriteria("schoolYear").add(Restrictions.eq("id", schoolYear.getId()));
		crit.createCriteria("term").add(Restrictions.eq("id", term.getId()));
		crit.add(Restrictions.eq("className", lclass.getName()));
		List l = getHibernateTemplate().findByCriteria(crit);
		return l;

	}

	public List<Averages> getAverages(SchoolYear schoolYear, Classe lclass, Term term, Long studentId) {
		DetachedCriteria crit = DetachedCriteria.forClass(Averages.class);
		crit.createCriteria("schoolYear").add(Restrictions.eq("id", schoolYear.getId()));
		crit.createCriteria("term").add(Restrictions.eq("id", term.getId()));
		crit.createCriteria("student").add(Restrictions.eq("id", studentId));
		List l = getHibernateTemplate().findByCriteria(crit);
		return l;
	}

	public List<Averages> getAverages(SchoolYear schoolYear, Classe lclass, Long studentId) {
		DetachedCriteria crit = DetachedCriteria.forClass(Averages.class);
		crit.createCriteria("schoolYear").add(Restrictions.eq("id", schoolYear.getId()));
		crit.add(Restrictions.eq("className", lclass.getName()));
		crit.createCriteria("student").add(Restrictions.eq("id", studentId));
		List l = getHibernateTemplate().findByCriteria(crit);
		return l;

	}
	
	

	public List<AverageVO> getAveragesVOs(Long schoolYearId, String className, Long termId, Long studentId) {
		List<AverageVO> averages = new ArrayList<>();
		Query query = null;

		Session session = getHibernateTemplate().getSessionFactory().openSession();
		String sqlQuery = "SELECT AV.AVERAGE_ID, SBJ.NAME SUBJECT_NAME, AV.MAX_MARK, ROUND(AV.CLASS_MARK,2), AV.CLASS_RATIO, ROUND(AV.EXAM_MARK,2), "
				+ " AV.EXAM_RATIO, ROUND(AV.AVERAGE_MARK,2), TEA.FIRST_NAME, TEA.MIDDLE_NAME, TEA.LAST_NAME "
				+ " FROM AVERAGES AV " + " JOIN SUBJECT SBJ ON AV.SUBJECT_ID = SBJ.SUBJECT_ID "
				+ " JOIN TEACHER TEA ON AV.TEACHER_ID = TEA.TEACHER_ID "
				+ " WHERE AV.SCHOOLYEAR_ID = ? AND AV.TERM_ID = ? AND AV.STUDENT_ID = ? ";

		if (StringUtils.isNotEmpty(className))
			sqlQuery += "AND AV.CLASS_NAME = ? ";

		sqlQuery += " ORDER BY AV.AVERAGE_ID ";

		query = session.createSQLQuery(sqlQuery);
		query.setParameter(0, schoolYearId);
		query.setParameter(1, termId);
		query.setParameter(2, studentId);

		if (StringUtils.isNotEmpty(className))
			query.setParameter(3, className);

		List<Object[]> objects = query.list();

		for (Object[] obj : objects) {
			AverageVO average = new AverageVO();
			average.setId(new Long(obj[0].toString()));
			average.setSubjectName((String) obj[1]);
			average.setMaxMark(new Double(obj[2].toString()));
			average.setClassMark(new Double(obj[3].toString()));
			average.setClassRatio(new Double(obj[4].toString()));
			average.setExamMark(new Double(obj[5].toString()));
			average.setExamRatio(new Double(obj[6].toString()));
			average.setAverageMark(new Double(obj[7].toString()));
			average.setTeacherFirstName((String) obj[8]);
			average.setTeacherMiddleName((String) obj[9]);
			average.setTeacherLastName((String) obj[10]);

			averages.add(average);

		}
		session.close();
		return averages;
	}

	public List<Bulletin> getBulletins(SchoolYear schoolYear, Classe lclass, Term term) {
		DetachedCriteria crit = DetachedCriteria.forClass(Bulletin.class);
		crit.createCriteria("schoolYear").add(Restrictions.eq("id", schoolYear.getId()));
		crit.createCriteria("term").add(Restrictions.eq("id", term.getId()));
		crit.add(Restrictions.eq("className", lclass.getName()));
		List l = getHibernateTemplate().findByCriteria(crit);
		return l;
	}

	public List<Object[]> getReportParameterValues(String sql) {
		List<Object[]> objects;
		objects = getHibernateTemplate().getSessionFactory().getCurrentSession().createSQLQuery(sql).list();

		return objects;
	}

	public ChartData getSessionChart() {

		ChartData data = new ChartData();
		Query query = null;

		Session session = getHibernateTemplate().getSessionFactory().openSession();
		String sqlQuery = "SELECT  MONTH(BEGIN_DATE), MONTHNAME(BEGIN_DATE), COUNT(*) FROM SESSION_HISTORY "
				+ " WHERE YEAR(BEGIN_DATE)= YEAR(NOW()) " + " GROUP BY  MONTH(BEGIN_DATE), MONTHNAME(BEGIN_DATE) "
				+ " order by  MONTH(BEGIN_DATE)";

		query = session.createSQLQuery(sqlQuery);

		List<Object[]> objects = query.list();

		Set<String> labels = new LinkedHashSet<String>();
		List<Double> data1 = new ArrayList<Double>();
		List<Dataset> datasets = new ArrayList<Dataset>();
		int i = 0;
		for (Object[] obj : objects) {
			labels.add((String) obj[1]);
			data1.add(new Double(obj[2].toString()));
		}
		data.setLabels(labels);
		Dataset ds = new Dataset();
		ds.setData(data1);
		ds.setLabel("Visites");
		datasets.add(ds);
		data.setDatasets(datasets);
		session.close();
		return data;
	}

	public ChartData getMarkProgress(SchoolYear schoolYear, Long studentId) {

		ChartData data = new ChartData();
		Query query = null;

		Session session = getHibernateTemplate().getSessionFactory().openSession();
		
		/*
		String sqlQuery = "SELECT  S.CODE,MONTH(E.EXAM_DATE),DATE_FORMAT(E.EXAM_DATE,'%d/%m/%y') THE_MONTH,ROUND(AVG(M.MARK*20/E.MAX_MARK),2) MARK FROM MARK M, EXAM E, COURSE C, SUBJECT S, SENROLLMENT SE "
				+ "WHERE M.EXAM_ID = E.EXAM_ID AND C.COURSE_ID = E.COURSE_ID AND S.SUBJECT_ID = C.SUBJECT_ID AND SE.ENROLLMENT_ID=M.ENROLLMENT_ID "
				+ "AND E.SCHOOLYEAR_ID=? " + "AND SE.STUDENT_ID=? "
				+ "GROUP BY S.CODE,MONTH(E.EXAM_DATE),DATE_FORMAT(E.EXAM_DATE,'%d/%m/%y') "
				+ "ORDER BY  S.CODE,E.EXAM_DATE ";
		*/
		
		/* Afficher les notes d'examen aux étudiants uniquement après la délibération du semestre */
		//19112020
		String sqlQuery = "SELECT  S.CODE,MONTH(E.EXAM_DATE),DATE_FORMAT(E.EXAM_DATE,'%d/%m/%y') THE_MONTH, " + 
				"ROUND(AVG(M.MARK*20/E.MAX_MARK),2) MARK " + 
				"FROM MARK M " + 
				"INNER JOIN EXAM E ON (M.EXAM_ID = E.EXAM_ID AND E.SCHOOLYEAR_ID=?) " + 
				"INNER JOIN COURSE C ON (C.COURSE_ID = E.COURSE_ID) " + 
				"INNER JOIN SUBJECT S ON (S.SUBJECT_ID = C.SUBJECT_ID) " + 
				"INNER JOIN SENROLLMENT SE ON (SE.ENROLLMENT_ID=M.ENROLLMENT_ID AND SE.STUDENT_ID=?) " + 
				"INNER JOIN EXAM_TYPE ET ON (ET.EXAM_TYPE_ID=E.EXAM_TYPE_ID) " + 
				"INNER JOIN CLASS CL ON (C.CLASS_ID=CL.CLASS_ID) " + 
				"INNER JOIN LEVELS LVL ON (CL.LEVEL_ID = LVL.LEVEL_ID) " + 
				"INNER JOIN COLLEGE CLG ON (LVL.COLLEGE_ID = CLG.COLLEGE_ID) " + 
				"INNER JOIN CYCLE CCL ON (CLG.CYCLE_ID = CCL.CYCLE_ID) " + 
				"INNER JOIN TERM TM ON (E.TERM_ID = TM.TERM_ID) " + 
				"WHERE E.EVALUATION_TYPE = 0 OR " + 
				"(E.EVALUATION_TYPE = 1 AND EXISTS ( " + 
				"SELECT CSG.CLOSE_SEMESTRE_GROUP_ID FROM CLOSE_SEMESTRE_GROUP CSG " + 
				"INNER JOIN SEMESTRE_GROUP SGP ON (CSG.SEMESTRE_GROUP_ID = SGP.SEMESTRE_GROUP_ID) " + 
				"WHERE CSG.SCHOOLYEAR_ID = E.SCHOOLYEAR_ID AND CSG.CYCLE_ID = CCL.CYCLE_ID AND " + 
				"SGP.SEMESTRES LIKE CONCAT('%',TM.NAME,'%')) " + 
				") " + 
				"GROUP BY S.CODE,MONTH(E.EXAM_DATE),DATE_FORMAT(E.EXAM_DATE,'%d/%m/%y') " + 
				"ORDER BY  S.CODE,E.EXAM_DATE";

		query = session.createSQLQuery(sqlQuery);

		query.setParameter(0, schoolYear.getId());
		query.setParameter(1, studentId);

		List<Object[]> objects = query.list();

		Set<String> labels = new LinkedHashSet<String>();
		List<Double> data1 = null;
		List<Dataset> datasets = new ArrayList<Dataset>();
		int i = 0;
		String sb = "";
		for (Object[] obj : objects) {

			if (!sb.equals((String) obj[0])) {
				Dataset ds = new Dataset();
				data1 = new ArrayList<Double>();
				ds.setData(data1);
				ds.setLabel((String) obj[0]);
				ds.setBorderColor(Constants.graphColors[i]);
				ds.setBackgroundColor(Constants.graphColors[i++]);
				datasets.add(ds);
				sb = (String) obj[0];
			}

			labels.add((String) obj[2]);
			data1.add(new Double(obj[3].toString()));
		}
		data.setLabels(labels);
		data.setDatasets(datasets);
		session.close();
		return data;
	}

	public ChartData getAvgProgress(Long studentId) {

		ChartData data = new ChartData();
		Query query = null;
		String st1 = "'Moyenne de l''etudiant'";
		String st2 = "'Moyenne de la classe'";
		if (Constants.LOCALE.getLanguage().equalsIgnoreCase("en")) {
			st1 = "'Student Average'";
			st2 = "'Class Average'";
		}

		Session session = getHibernateTemplate().getSessionFactory().openSession();
		String sqlQuery = "SELECT  " + st1
				+ " LABEL, CONCAT_WS('-',C.CODE,B.CODE)TERM,ROUND(MARK,2), C.CODE,B.RANK   FROM BULLETIN A, TERM B, SCHOOLYEAR C "
				+ "WHERE A.TERM_ID=B.TERM_ID " + "AND A.SCHOOLYEAR_ID =C.SCHOOLYEAR_ID " + "AND STUDENT_ID =? "
				+ "UNION " + "SELECT " + st2
				+ " LABEL, CONCAT_WS('-',C.CODE,B.CODE) TERM,ROUND(AVG(MARK),2) MARK, C.CODE,B.RANK  FROM BULLETIN A, TERM B, SCHOOLYEAR C "
				+ "WHERE A.TERM_ID=B.TERM_ID " + "AND A.SCHOOLYEAR_ID =C.SCHOOLYEAR_ID "
				+ "AND EXISTS (SELECT 1 FROM BULLETIN D WHERE STUDENT_ID =? AND A.SCHOOLYEAR_ID=D.SCHOOLYEAR_ID AND A.TERM_ID=D.TERM_ID) "
				+ "GROUP BY CONCAT_WS('-',C.CODE,B.CODE),  C.CODE,B.RANK   " + "ORDER BY 1,4,5 ";

		query = session.createSQLQuery(sqlQuery);

		query.setParameter(0, studentId);
		query.setParameter(1, studentId);

		List<Object[]> objects = query.list();

		Set<String> labels = new LinkedHashSet<String>();
		List<Double> data1 = null;
		List<Dataset> datasets = new ArrayList<Dataset>();
		int i = 0;
		String sb = "";
		for (Object[] obj : objects) {

			if (!sb.equals((String) obj[0])) {
				Dataset ds = new Dataset();
				data1 = new ArrayList<Double>();
				ds.setData(data1);
				ds.setLabel((String) obj[0]);
				ds.setBorderColor(Constants.graphColors[i]);
				ds.setBackgroundColor(Constants.graphColors[i++]);
				datasets.add(ds);
				sb = (String) obj[0];
			}

			labels.add((String) obj[1]);
			data1.add(new Double(obj[2].toString()));
		}
		data.setLabels(labels);
		data.setDatasets(datasets);
		session.close();
		return data;
	}

	public ChartData getPaymentGraph(SchoolYear schoolYear) {

		ChartData data = new ChartData();
		Query query = null;

		Session session = getHibernateTemplate().getSessionFactory().openSession();
		String sqlQuery = "SELECT C.NAME CLASSNAME, " + "SUM(T.AMOUNT)  AMOUNT_DUE, "
				+ "SUM(CASE WHEN P.AMOUNT IS NULL THEN 0 ELSE P.AMOUNT END) AMOUNT_PAID, "
				+ "SUM(CASE WHEN P.REBATE IS NULL THEN 0 ELSE P.REBATE END) REBATE,"
				+ "SUM(T.AMOUNT)-SUM(CASE WHEN P.AMOUNT IS NULL THEN 0 ELSE P.AMOUNT END) -SUM(CASE WHEN P.REBATE IS NULL THEN 0 ELSE P.REBATE END) RESTE "
				+ "FROM TUITION T INNER JOIN TUITION_TYPE TT ON (TT.TUITION_TYPE_ID = T.TUITION_TYPE_ID) INNER JOIN SCHOOLYEAR SY ON (T.SCHOOLYEAR_ID=SY.SCHOOLYEAR_ID) "
				+ "INNER JOIN  SENROLLMENT SE ON (SE.SCHOOLYEAR_ID=SY.SCHOOLYEAR_ID) "
				+ "INNER JOIN  CLASS C ON (C.CLASS_ID = SE.CLASS_ID AND SE.SCHOOLYEAR_ID=T.SCHOOLYEAR_ID) "
				+ "INNER JOIN STUDENT_TUITION ST ON (ST.STUDENT_ID =SE.STUDENT_ID AND T.TUITION_ID =ST.TUITION_ID) "
				+ "LEFT OUTER JOIN (SELECT SUM(AMOUNT) AMOUNT, SUM(REBATE) REBATE,  STUDENT_TUITION_ID FROM PAYMENT PP GROUP BY STUDENT_TUITION_ID) P "
				+ "ON (ST.STUDENT_TUITION_ID = P.STUDENT_TUITION_ID ) " + "WHERE  SY.SCHOOLYEAR_ID=? "
				+ "GROUP BY C.NAME ORDER BY 2 DESC ";

		query = session.createSQLQuery(sqlQuery);

		query.setParameter(0, schoolYear.getId());

		List<Object[]> objects = query.list();

		Set<String> labels = new LinkedHashSet<String>();
		List<Dataset> datasets = new ArrayList<Dataset>();
		// Amount due
		Dataset ds1 = new Dataset();
		List<Double> data1 = new ArrayList<Double>();
		ds1.setData(data1);
		if (Constants.LOCALE.getLanguage().equalsIgnoreCase("en")) {
			ds1.setLabel("Amount due");
		} else {
			ds1.setLabel("Montant du");
		}

		ds1.setBorderColor(Constants.graphColors[0]);
		ds1.setBackgroundColor(Constants.graphColors[0]);
		datasets.add(ds1);

		// Amount paid
		Dataset ds2 = new Dataset();
		List<Double> data2 = new ArrayList<Double>();
		ds2.setData(data2);
		if (Constants.LOCALE.getLanguage().equalsIgnoreCase("en")) {
			ds2.setLabel("Amount paid");
		} else {
			ds2.setLabel("Montant paye");
		}

		ds2.setBorderColor(Constants.graphColors[1]);
		ds2.setBackgroundColor(Constants.graphColors[1]);
		datasets.add(ds2);

		// Amount remise
		Dataset ds3 = new Dataset();
		List<Double> data3 = new ArrayList<Double>();
		ds3.setData(data3);
		if (Constants.LOCALE.getLanguage().equalsIgnoreCase("en")) {
			ds3.setLabel("Discount");
		} else {
			ds3.setLabel("Remise");
		}
		ds3.setBorderColor(Constants.graphColors[2]);
		ds3.setBackgroundColor(Constants.graphColors[2]);
		datasets.add(ds3);

		// Amount restant
		Dataset ds4 = new Dataset();
		List<Double> data4 = new ArrayList<Double>();
		ds4.setData(data4);
		if (Constants.LOCALE.getLanguage().equalsIgnoreCase("en")) {
			ds4.setLabel("Amount Remaining");
		} else {
			ds4.setLabel("Montant restant");
		}
		ds4.setBorderColor(Constants.graphColors[3]);
		ds4.setBackgroundColor(Constants.graphColors[3]);
		datasets.add(ds4);

		for (Object[] obj : objects) {

			labels.add((String) obj[0]);

			data1.add(new Double(obj[1].toString()));
			data2.add(new Double(obj[2].toString()));
			data3.add(new Double(obj[3].toString()));
			data4.add(new Double(obj[4].toString()));
		}
		data.setLabels(labels);
		data.setDatasets(datasets);
		session.close();
		return data;
	}

	public ChartData getPaymentGraphTotal(SchoolYear schoolYear) {

		ChartData data = new ChartData();
		Query query = null;

		Session session = getHibernateTemplate().getSessionFactory().openSession();
		String sqlQuery = "SELECT SY.NAME SYNAME, " + "SUM(T.AMOUNT)  AMOUNT_DUE, "
				+ "SUM(CASE WHEN P.AMOUNT IS NULL THEN 0 ELSE P.AMOUNT END) AMOUNT_PAID, "
				+ "SUM(CASE WHEN P.REBATE IS NULL THEN 0 ELSE P.REBATE END) REBATE,"
				+ "SUM(T.AMOUNT)-SUM(CASE WHEN P.AMOUNT IS NULL THEN 0 ELSE P.AMOUNT END) -SUM(CASE WHEN P.REBATE IS NULL THEN 0 ELSE P.REBATE END) RESTE "
				+ "FROM TUITION T INNER JOIN TUITION_TYPE TT ON (TT.TUITION_TYPE_ID = T.TUITION_TYPE_ID) INNER JOIN SCHOOLYEAR SY ON (T.SCHOOLYEAR_ID=SY.SCHOOLYEAR_ID) "
				+ "INNER JOIN  SENROLLMENT SE ON (SE.SCHOOLYEAR_ID=SY.SCHOOLYEAR_ID) "
				+ "INNER JOIN  CLASS C ON (C.CLASS_ID = SE.CLASS_ID AND SE.SCHOOLYEAR_ID=T.SCHOOLYEAR_ID) "
				+ "INNER JOIN STUDENT_TUITION ST ON (ST.STUDENT_ID =SE.STUDENT_ID AND T.TUITION_ID =ST.TUITION_ID) "
				+ "LEFT OUTER JOIN (SELECT SUM(AMOUNT) AMOUNT, SUM(REBATE) REBATE,  STUDENT_TUITION_ID FROM PAYMENT PP GROUP BY STUDENT_TUITION_ID) P "
				+ "ON (ST.STUDENT_TUITION_ID = P.STUDENT_TUITION_ID ) " + "WHERE  SY.SCHOOLYEAR_ID=? "
				+ "GROUP BY SY.NAME ORDER BY 2 DESC ";

		query = session.createSQLQuery(sqlQuery);

		query.setParameter(0, schoolYear.getId());

		List<Object[]> objects = query.list();

		Set<String> labels = new LinkedHashSet<String>();
		List<Dataset> datasets = new ArrayList<Dataset>();
		// Amount due
		Dataset ds1 = new Dataset();
		List<Double> data1 = new ArrayList<Double>();
		ds1.setData(data1);
		if (Constants.LOCALE.getLanguage().equalsIgnoreCase("en")) {
			ds1.setLabel("Amount due");
		} else {
			ds1.setLabel("Montant du");
		}

		ds1.setBorderColor(Constants.graphColors[0]);
		ds1.setBackgroundColor(Constants.graphColors[0]);
		datasets.add(ds1);

		// Amount paid
		Dataset ds2 = new Dataset();
		List<Double> data2 = new ArrayList<Double>();
		ds2.setData(data2);
		if (Constants.LOCALE.getLanguage().equalsIgnoreCase("en")) {
			ds2.setLabel("Amount paid");
		} else {
			ds2.setLabel("Montant paye");
		}

		ds2.setBorderColor(Constants.graphColors[1]);
		ds2.setBackgroundColor(Constants.graphColors[1]);
		datasets.add(ds2);

		// Amount remise
		Dataset ds3 = new Dataset();
		List<Double> data3 = new ArrayList<Double>();
		ds3.setData(data3);
		if (Constants.LOCALE.getLanguage().equalsIgnoreCase("en")) {
			ds3.setLabel("Discount");
		} else {
			ds3.setLabel("Remise");
		}
		ds3.setBorderColor(Constants.graphColors[2]);
		ds3.setBackgroundColor(Constants.graphColors[2]);
		datasets.add(ds3);

		// Amount restant
		Dataset ds4 = new Dataset();
		List<Double> data4 = new ArrayList<Double>();
		ds4.setData(data4);
		if (Constants.LOCALE.getLanguage().equalsIgnoreCase("en")) {
			ds4.setLabel("Amount Remaining");
		} else {
			ds4.setLabel("Montant restant");
		}
		ds4.setBorderColor(Constants.graphColors[3]);
		ds4.setBackgroundColor(Constants.graphColors[3]);
		datasets.add(ds4);

		for (Object[] obj : objects) {

			labels.add((String) obj[0]);

			data1.add(new Double(obj[1].toString()));
			data2.add(new Double(obj[2].toString()));
			data3.add(new Double(obj[3].toString()));
			data4.add(new Double(obj[4].toString()));
		}
		data.setLabels(labels);
		data.setDatasets(datasets);
		session.close();
		return data;
	}

	public List<TuitionView> getTuitionList(Long schoolYearId, Long studentId) {
		// TODO Auto-generated method stub
		List<TuitionView> mvs = new ArrayList<TuitionView>();
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();

			String sqlQuery = "SELECT STUDENT_TUITION_ID, STUDENT_ID,   B.TUITION_ID, NAME, AMOUNT  FROM  TUITION B "
					+ "LEFT OUTER JOIN STUDENT_TUITION C ON (B.TUITION_ID= C.TUITION_ID AND STUDENT_ID=?) "
					+ "INNER JOIN TUITION_TYPE A ON (A.TUITION_TYPE_ID = B.TUITION_TYPE_ID) "
					+ "WHERE B.SCHOOLYEAR_ID=? AND ( B.DISABLE_TUITION_GENERATION=0 OR B.DISABLE_TUITION_GENERATION IS NULL ) ";

			Query query = session.createSQLQuery(sqlQuery);
			query.setParameter(1, schoolYearId);
			query.setParameter(0, studentId);

			List<Object[]> objects = query.list();

			for (Object[] obj : objects) {
				TuitionView mv = new TuitionView();
				mv.setStudentTuitionId(obj[0] == null ? null : new Long(obj[0].toString()));
				mv.setStudentId(obj[1] == null ? null : new Long(obj[1].toString()));
				mv.setTuitionId(new Long(obj[2].toString()));
				mv.setName((String) obj[3]);
				mv.setAmount(obj[4] == null ? 0.0 : new Double(obj[4].toString()));
				mvs.add(mv);
			}
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return mvs;
		}

	}

	public Exam getExam(ExamType examType, Term term, SchoolYear schoolYear, Course course, Classe levelClass) {
		DetachedCriteria crit = DetachedCriteria.forClass(Exam.class);
		crit.createCriteria("schoolYear").add(Restrictions.eq("id", schoolYear.getId()));
		crit.createCriteria("term").add(Restrictions.eq("id", term.getId()));
		crit.createCriteria("course").add(Restrictions.eq("id", course.getId()));
		crit.createCriteria("examType").add(Restrictions.eq("id", examType.getId()));

		List l = getHibernateTemplate().findByCriteria(crit);

		if (l.size() > 0) {
			return (Exam) l.get(0);
		}
		return null;

	}

	public boolean userExists(String firstName, String lastName, Date birthDate) {
		DetachedCriteria crit = DetachedCriteria.forClass(User.class);
		Criterion c1 = Restrictions.eq("firstName", firstName == null ? "#" : firstName).ignoreCase();
		Criterion c2 = Restrictions.eq("lastName", lastName == null ? "#" : lastName).ignoreCase();
		Criterion c3 = Restrictions.eq("birthDate", birthDate == null ? "#" : birthDate);
		crit.add(Restrictions.and(c1, c2, c3));
		List<User> users = (List<User>) getHibernateTemplate().findByCriteria(crit);
		return users != null && users.size() > 0;
	}

	public List<SyllabusVO> getSyllabuses(Long courseId, Long levelId, Long subjectId) {
		// TODO Auto-generated method stub
		List<SyllabusVO> syllabuses = new ArrayList<SyllabusVO>();
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();

			String sqlQuery = "SELECT s.syllabus_id, c.course_id, ct.course_topic_id, s.syllabus_date, ct.description, "
					+ "s.status, s.comments, s.deleg_status " + "FROM COURSE_TOPIC ct "
					+ "JOIN COURSE c ON ct.subject_id = c.subject_id AND c.course_id = ? "
					+ "LEFT OUTER JOIN SYLLABUS s ON ct.course_topic_id = s.course_topic_id AND c.course_id = s.course_id "
					+ "WHERE ct.level_id = ? AND ct.subject_id = ? " + "ORDER BY rank ";

			Query query = session.createSQLQuery(sqlQuery);
			query.setParameter(0, courseId);
			query.setParameter(1, levelId);
			query.setParameter(2, subjectId);

			List<Object[]> objects = query.list();

			for (Object[] obj : objects) {
				SyllabusVO syllabus = new SyllabusVO();
				syllabus.setId(obj[0] == null ? null : new Long(obj[0].toString()));
				syllabus.setCourseId(obj[1] == null ? null : new Long(obj[1].toString()));
				syllabus.setCourseTopicId(obj[2] == null ? null : new Long(obj[2].toString()));
				syllabus.setSyllabusDate(obj[3] == null ? null : (Date) obj[3]);
				syllabus.setCourseTopicName(obj[4].toString());
				syllabus.setStatus(obj[5] != null ? (obj[5].toString().equals("1") ? true : false) : false);
				syllabus.setComments(obj[6] != null ? String.valueOf(obj[6]) : "");
				syllabus.setDelegStatus(obj[7] != null ? (obj[7].toString().equals("1") ? true : false) : false);
				if (syllabus.getSyllabusDate() != null) {
					SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");
					syllabus.setSyllabusDateStr(df.format(syllabus.getSyllabusDate()));
				}
				syllabuses.add(syllabus);
			}
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return syllabuses;
		}

	}

	public List<TimeTableVO> getTimeTables(Long courseId) {
		// TODO Auto-generated method stub
		List<TimeTableVO> timeTables = new ArrayList<TimeTableVO>();
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			String sqlQueryGroups = "SELECT group_students_class_id, name "
					+ "FROM GROUP_STUDENTS_CLASS";
			Query queryGroups = session.createSQLQuery(sqlQueryGroups);

			List<Object[]> objectsGroups = queryGroups.list();
			
			String sqlQuery = "SELECT tt.timetable_id, w.weekday_id, w.name, "
					+ "tp.time_period_id, tp.name as time_period_name, "
					+ "tp.begin_hour, tp.begin_minute, tp.end_hour, tp.end_minute, "
					+ "tt.course_id, tt.schoolyear_id, sy.name as school_year_name, tt.term_id, "
					+ "t.name as term_name, tt.group_students_class_id, tt.DATE_CATCH_UP_COURSE "
					+ "FROM TIMETABLE tt " + "JOIN WEEKDAY w ON tt.weekday_id = w.weekday_id "
					+ "JOIN TIME_PERIOD tp ON tt.time_period_id = tp.time_period_id "
					+ "JOIN COURSE c ON tt.course_id = c.course_id " + "JOIN TERM t ON tt.term_id = t.term_id "
					+ "LEFT OUTER JOIN SCHOOLYEAR sy ON tt.schoolyear_id = sy.schoolyear_id "
					+ "WHERE tt.course_id = ? "
					+ "ORDER BY w.weekday_id, tp.begin_hour, tp.begin_minute, tp.end_hour, tp.end_minute";

			Query query = session.createSQLQuery(sqlQuery);
			query.setParameter(0, courseId);

			List<Object[]> objects = query.list();

			for (Object[] obj : objects) {
				TimeTableVO timeTable = new TimeTableVO();
				String beginTime = StringUtils.leftPad(obj[5].toString(), 2, "0") + ":"
						+ StringUtils.leftPad(obj[6].toString(), 2, "0");
				String endTime = StringUtils.leftPad(obj[7].toString(), 2, "0") + ":"
						+ StringUtils.leftPad(obj[8].toString(), 2, "0");

				timeTable.setId(new Long(obj[0].toString()));
				timeTable.setWeekdayId(new Integer(obj[1].toString()));
				timeTable.setWeekdayName((String) obj[2]);
				timeTable.setTimePeriodId(new Integer(obj[3].toString()));
				timeTable.setBeginHour(new Integer(obj[5].toString()));
				timeTable.setBeginMinute(new Integer(obj[6].toString()));
				timeTable.setBeginTime(beginTime);
				timeTable.setEndHour(new Integer(obj[7].toString()));
				timeTable.setEndMinute(new Integer(obj[8].toString()));
				timeTable.setEndTime(endTime);
				timeTable.setTimePeriodDescription((String) obj[4] + " (" + beginTime + " - " + endTime + ")");
				timeTable.setCourseId(new Long(obj[9].toString()));
				// timeTable.setCourseName((String)obj[7]);
				timeTable.setSchoolYearId(obj[10] == null ? null : new Long(obj[10].toString()));
				timeTable.setSchoolYearName(obj[11] == null ? null : (String) obj[11]);
				timeTable.setTermId(new Long(obj[12].toString()));
				timeTable.setTermName((String) obj[13]);
				timeTable.setGroupStudentsClassId(getLongValue(obj[14]));
				timeTable.setDateCatchUpCourse((Date) obj[15]);
				
				timeTables.add(timeTable);
			}
			
			for(int i = 0; i < timeTables.size(); i++) {
				if(timeTables.get(i).getGroupStudentsClassId() != null && timeTables.get(i).getGroupStudentsClassId().intValue() > 0) {
					LOOP_FOR_GROUP: for (Object[] obj : objectsGroups) {
						if(timeTables.get(i).getGroupStudentsClassId().equals(new Long(obj[0].toString()))) {
							timeTables.get(i).setGroupStudentsClassName((String) obj[1]);
							break LOOP_FOR_GROUP;
						}
					}
				}else {
					timeTables.get(i).setGroupStudentsClassName("\t\t---");
				}
			}
			
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return timeTables;
		}

	}

	public List<ScheduleEventVO> getScheduleEvents(Long courseId) {
		// TODO Auto-generated method stub
		List<ScheduleEventVO> events = new ArrayList<ScheduleEventVO>();
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();

			String sqlQuery = "SELECT s.name AS subject_name, w.name AS weekday_name, tp.begin_hour, tp.begin_minute, tp.end_hour, tp.end_minute "
					+ "FROM TIMETABLE tt " + "JOIN WEEKDAY w ON tt.weekday_id = w.weekday_id "
					+ "JOIN TIME_PERIOD tp ON tt.time_period_id = tp.time_period_id "
					+ "JOIN COURSE c ON tt.course_id = c.course_id " + "JOIN SUBJECT s ON c.subject_id = s.subject_id "
					+ "JOIN (SELECT * FROM TERM WHERE START_DATE = (SELECT MIN(START_DATE) FROM TERM WHERE END_DATE > SYSDATE())) CT ON TT.TERM_ID = CT.TERM_ID "
					+ "WHERE tt.course_id = ? "
					+ "ORDER BY w.weekday_id, tp.begin_hour, tp.begin_minute, tp.end_hour, tp.end_minute";

			Query query = session.createSQLQuery(sqlQuery);
			query.setParameter(0, courseId);

			List<Object[]> objects = query.list();

			for (Object[] obj : objects) {
				ScheduleEventVO event = new ScheduleEventVO();
				event.setTitle((String) obj[0]);
				event.setStart(getDateString((String) obj[1]) + "T" + StringUtils.leftPad(obj[2].toString(), 2, "0")
						+ ":" + StringUtils.leftPad(obj[3].toString(), 2, "0"));
				event.setEnd(getDateString((String) obj[1]) + "T" + StringUtils.leftPad(obj[4].toString(), 2, "0") + ":"
						+ StringUtils.leftPad(obj[5].toString(), 2, "0"));

				events.add(event);
			}
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return events;
		}

	}

	public List<ScheduleEventVO> getScheduleEventsByTerm(Long courseId, Long termId) {
		// TODO Auto-generated method stub
		List<ScheduleEventVO> events = new ArrayList<ScheduleEventVO>();
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();

			String sqlQuery = "SELECT s.name AS subject_name, w.name AS weekday_name, tp.begin_hour, tp.begin_minute, tp.end_hour, tp.end_minute "
					+ "FROM TIMETABLE tt " + "JOIN WEEKDAY w ON tt.weekday_id = w.weekday_id "
					+ "JOIN TIME_PERIOD tp ON tt.time_period_id = tp.time_period_id "
					+ "JOIN COURSE c ON tt.course_id = c.course_id " + "JOIN SUBJECT s ON c.subject_id = s.subject_id "
					+ "JOIN TERM CT ON TT.TERM_ID = CT.TERM_ID " + "WHERE tt.course_id = ? AND CT.TERM_ID=? "
					+ "ORDER BY w.weekday_id, tp.begin_hour, tp.begin_minute, tp.end_hour, tp.end_minute";

			Query query = session.createSQLQuery(sqlQuery);
			query.setParameter(0, courseId);
			query.setParameter(1, termId);

			List<Object[]> objects = query.list();

			for (Object[] obj : objects) {
				ScheduleEventVO event = new ScheduleEventVO();
				event.setTitle((String) obj[0]);
				event.setStart(getDateString((String) obj[1]) + "T" + StringUtils.leftPad(obj[2].toString(), 2, "0")
						+ ":" + StringUtils.leftPad(obj[3].toString(), 2, "0"));
				event.setEnd(getDateString((String) obj[1]) + "T" + StringUtils.leftPad(obj[4].toString(), 2, "0") + ":"
						+ StringUtils.leftPad(obj[5].toString(), 2, "0"));

				events.add(event);
			}
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return events;
		}

	}

	public List<ScheduleEventVO> getScheduleEventsByClass(Long classId) {
		// TODO Auto-generated method stub
		List<ScheduleEventVO> events = new ArrayList<ScheduleEventVO>();
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();

			String sqlQuery = "SELECT S.NAME AS SUBJECT_NAME, W.NAME AS WEEKDAY_NAME, TP.BEGIN_HOUR, TP.BEGIN_MINUTE, "
					+ "TP.END_HOUR, TP.END_MINUTE " + "FROM TIMETABLE TT "
					+ "JOIN WEEKDAY W ON TT.WEEKDAY_ID = W.WEEKDAY_ID "
					+ "JOIN TIME_PERIOD TP ON TT.TIME_PERIOD_ID = TP.TIME_PERIOD_ID "
					+ "JOIN COURSE C ON TT.COURSE_ID = C.COURSE_ID " + "JOIN CLASS CL ON C.CLASS_ID = CL.CLASS_ID "
					+ "JOIN SUBJECT S ON C.SUBJECT_ID = S.SUBJECT_ID "
					+ "JOIN (SELECT * FROM TERM WHERE START_DATE = (SELECT MIN(START_DATE) FROM TERM WHERE END_DATE > SYSDATE())) CT ON TT.TERM_ID = CT.TERM_ID "
					+ "WHERE CL.CLASS_ID = ? "
					+ "ORDER BY W.WEEKDAY_ID, TP.BEGIN_HOUR, TP.BEGIN_MINUTE, TP.END_HOUR, TP.END_MINUTE";

			Query query = session.createSQLQuery(sqlQuery);
			query.setParameter(0, classId);

			List<Object[]> objects = query.list();

			Date startDate;
			Date endDate;

			for (Object[] obj : objects) {
				ScheduleEventVO event = new ScheduleEventVO();
				event.setTitle((String) obj[0]);
				event.setStart(getDateString((String) obj[1]) + "T" + StringUtils.leftPad(obj[2].toString(), 2, "0")
						+ ":" + StringUtils.leftPad(obj[3].toString(), 2, "0"));
				event.setEnd(getDateString((String) obj[1]) + "T" + StringUtils.leftPad(obj[4].toString(), 2, "0") + ":"
						+ StringUtils.leftPad(obj[5].toString(), 2, "0"));

				events.add(event);
			}
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return events;
		}

	}

	public List<ScheduleEventVO> getScheduleEventsByClassTerm(Long classId, Long termId) {
		// TODO Auto-generated method stub
		List<ScheduleEventVO> events = new ArrayList<ScheduleEventVO>();
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();

			String sqlQuery = "SELECT S.NAME AS SUBJECT_NAME, W.NAME AS WEEKDAY_NAME, TP.BEGIN_HOUR, TP.BEGIN_MINUTE, "
					+ "TP.END_HOUR, TP.END_MINUTE " + "FROM TIMETABLE TT "
					+ "JOIN WEEKDAY W ON TT.WEEKDAY_ID = W.WEEKDAY_ID "
					+ "JOIN TIME_PERIOD TP ON TT.TIME_PERIOD_ID = TP.TIME_PERIOD_ID "
					+ "JOIN COURSE C ON TT.COURSE_ID = C.COURSE_ID " + "JOIN CLASS CL ON C.CLASS_ID = CL.CLASS_ID "
					+ "JOIN SUBJECT S ON C.SUBJECT_ID = S.SUBJECT_ID " + "JOIN TERM CT ON TT.TERM_ID = CT.TERM_ID "
					+ "WHERE CL.CLASS_ID = ?  AND CT.TERM_ID =? "
					+ "ORDER BY W.WEEKDAY_ID, TP.BEGIN_HOUR, TP.BEGIN_MINUTE, TP.END_HOUR, TP.END_MINUTE";

			Query query = session.createSQLQuery(sqlQuery);
			query.setParameter(0, classId);
			query.setParameter(1, termId);

			List<Object[]> objects = query.list();

			Date startDate;
			Date endDate;

			for (Object[] obj : objects) {
				ScheduleEventVO event = new ScheduleEventVO();
				event.setTitle((String) obj[0]);
				event.setStart(getDateString((String) obj[1]) + "T" + StringUtils.leftPad(obj[2].toString(), 2, "0")
						+ ":" + StringUtils.leftPad(obj[3].toString(), 2, "0"));
				event.setEnd(getDateString((String) obj[1]) + "T" + StringUtils.leftPad(obj[4].toString(), 2, "0") + ":"
						+ StringUtils.leftPad(obj[5].toString(), 2, "0"));

				events.add(event);
			}
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return events;
		}

	}

	public List<ScheduleEventVO> getScheduleEventsByClassTerm(Long classId, Long schoolYearId, Long termId) {
		// TODO Auto-generated method stub
		List<ScheduleEventVO> events = new ArrayList<ScheduleEventVO>();
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();

			String sqlQuery = "SELECT S.NAME AS SUBJECT_NAME, W.NAME AS WEEKDAY_NAME, TP.BEGIN_HOUR, TP.BEGIN_MINUTE, "
					+ "TP.END_HOUR, TP.END_MINUTE " + "FROM TIMETABLE TT "
					+ "JOIN WEEKDAY W ON TT.WEEKDAY_ID = W.WEEKDAY_ID "
					+ "JOIN TIME_PERIOD TP ON TT.TIME_PERIOD_ID = TP.TIME_PERIOD_ID "
					+ "JOIN COURSE C ON TT.COURSE_ID = C.COURSE_ID " + "JOIN CLASS CL ON C.CLASS_ID = CL.CLASS_ID "
					+ "JOIN SUBJECT S ON C.SUBJECT_ID = S.SUBJECT_ID " + "JOIN TERM CT ON TT.TERM_ID = CT.TERM_ID "
					+ "JOIN SCHOOLYEAR SY ON C.SCHOOLYEAR_ID = SY.SCHOOLYEAR_ID "
					+ "WHERE CL.CLASS_ID = ? AND SY.SCHOOLYEAR_ID = ?  AND CT.TERM_ID =? "
					+ "ORDER BY W.WEEKDAY_ID, TP.BEGIN_HOUR, TP.BEGIN_MINUTE, TP.END_HOUR, TP.END_MINUTE";

			Query query = session.createSQLQuery(sqlQuery);
			query.setParameter(0, classId);
			query.setParameter(1, schoolYearId);
			query.setParameter(2, termId);

			List<Object[]> objects = query.list();

			Date startDate;
			Date endDate;

			for (Object[] obj : objects) {
				ScheduleEventVO event = new ScheduleEventVO();
				event.setTitle((String) obj[0]);
				event.setStart(getDateString((String) obj[1]) + "T" + StringUtils.leftPad(obj[2].toString(), 2, "0")
						+ ":" + StringUtils.leftPad(obj[3].toString(), 2, "0"));
				event.setEnd(getDateString((String) obj[1]) + "T" + StringUtils.leftPad(obj[4].toString(), 2, "0") + ":"
						+ StringUtils.leftPad(obj[5].toString(), 2, "0"));

				events.add(event);
			}
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return events;
		}

	}

	public List<ScheduleEventVO> getFullScheduleEventsByClass(Long classId) {

		String sqlQuery = "SELECT S.NAME AS SUBJECT_NAME, W.NAME AS WEEKDAY_NAME, TP.BEGIN_HOUR, TP.BEGIN_MINUTE, "
				+ "TP.END_HOUR, TP.END_MINUTE, T.START_DATE, T.END_DATE " + "FROM TIMETABLE TT "
				+ "JOIN WEEKDAY W ON TT.WEEKDAY_ID = W.WEEKDAY_ID "
				+ "JOIN TIME_PERIOD TP ON TT.TIME_PERIOD_ID = TP.TIME_PERIOD_ID "
				+ "JOIN COURSE C ON TT.COURSE_ID = C.COURSE_ID " + "JOIN CLASS CL ON C.CLASS_ID = CL.CLASS_ID "
				+ "JOIN SUBJECT S ON C.SUBJECT_ID = S.SUBJECT_ID " + "JOIN TERM T ON TT.TERM_ID = T.TERM_ID "
				+ "WHERE CL.CLASS_ID = ? AND T.START_DATE "
				+ "ORDER BY W.WEEKDAY_ID, TP.BEGIN_HOUR, TP.BEGIN_MINUTE, TP.END_HOUR, TP.END_MINUTE";

		return getFullScheduleEvents(sqlQuery, classId);
	}

	public List<ScheduleEventVO> getFullScheduleEventsByStudent(Long userId) {

		Integer collegeType = this.findUserCollegeType(userId);

		String sqlQuery = "";

		if (collegeType == 0) {
			sqlQuery = "SELECT DISTINCT S.NAME AS SUBJECT_NAME, W.NAME AS WEEKDAY_NAME, TP.BEGIN_HOUR, TP.BEGIN_MINUTE, "
					+ "TP.END_HOUR, TP.END_MINUTE, T.START_DATE, T.END_DATE " + "FROM TIMETABLE TT "
					+ "JOIN WEEKDAY W ON TT.WEEKDAY_ID = W.WEEKDAY_ID "
					+ "JOIN TIME_PERIOD TP ON TT.TIME_PERIOD_ID = TP.TIME_PERIOD_ID "
					+ "JOIN COURSE C ON TT.COURSE_ID = C.COURSE_ID " + "JOIN CLASS CL ON C.CLASS_ID = CL.CLASS_ID "
					+ "JOIN SENROLLMENT SE ON CL.CLASS_ID = SE.CLASS_ID "
					+ "JOIN STUDENT ST ON SE.STUDENT_ID = ST.STUDENT_ID "
					+ "JOIN SCHOOLYEAR SY ON SE.SCHOOLYEAR_ID = SY.SCHOOLYEAR_ID "
					+ "JOIN SUBJECT S ON C.SUBJECT_ID = S.SUBJECT_ID " + "JOIN TERM T ON TT.TERM_ID = T.TERM_ID "
					+ "WHERE ST.USER_ID = ? " + "AND NOW() BETWEEN SY.BEGIN_DATE AND SY.END_DATE "
					+ "ORDER BY W.WEEKDAY_ID, TP.BEGIN_HOUR, TP.BEGIN_MINUTE, TP.END_HOUR, TP.END_MINUTE";
		} else {
			sqlQuery = "SELECT DISTINCT S.NAME AS SUBJECT_NAME, W.NAME AS WEEKDAY_NAME, TP.BEGIN_HOUR, TP.BEGIN_MINUTE, "
					+ "TP.END_HOUR, TP.END_MINUTE, T.START_DATE, T.END_DATE " + "FROM TIMETABLE TT "
					+ "JOIN WEEKDAY W ON TT.WEEKDAY_ID = W.WEEKDAY_ID "
					+ "JOIN TIME_PERIOD TP ON TT.TIME_PERIOD_ID = TP.TIME_PERIOD_ID "
					+ "JOIN COURSE C ON TT.COURSE_ID = C.COURSE_ID "
					+ "JOIN STUDENT_COURSE SC ON C.COURSE_ID = SC.COURSE_ID "
					+ "JOIN STUDENT ST ON SC.STUDENT_ID = ST.STUDENT_ID "
					// + "JOIN SCHOOLYEAR SY ON SE.SCHOOLYEAR_ID = SY.SCHOOLYEAR_ID "
					+ "JOIN SUBJECT S ON C.SUBJECT_ID = S.SUBJECT_ID " + "JOIN TERM T ON TT.TERM_ID = T.TERM_ID "
					+ "WHERE ST.USER_ID = ? "
					+ "ORDER BY W.WEEKDAY_ID, TP.BEGIN_HOUR, TP.BEGIN_MINUTE, TP.END_HOUR, TP.END_MINUTE";
		}

		return getFullScheduleEvents(sqlQuery, userId);
	}

	public Integer findUserCollegeType(Long userId) {
		Session session = getHibernateTemplate().getSessionFactory().openSession();
		Query query = session.createSQLQuery("SELECT CG.COLLEGE_TYPE " + "FROM STUDENT S "
				+ "JOIN (SELECT STUDENT_ID, MAX(ENROLLMENT_ID) ENROLLMENT_ID  FROM SENROLLMENT GROUP BY STUDENT_ID) MAX_SE "
				+ "    ON S.STUDENT_ID = MAX_SE.STUDENT_ID " + "JOIN SENROLLMENT SE ON S.STUDENT_ID = SE.STUDENT_ID "
				+ "JOIN CLASS C ON SE.CLASS_ID = C.CLASS_ID " + "JOIN LEVELS L ON C.LEVEL_ID = L.LEVEL_ID "
				+ "JOIN COLLEGE CG ON L.COLLEGE_ID = CG.COLLEGE_ID " + "WHERE S.USER_ID = ?");
		query.setParameter(0, userId);
		List list = query.list();

		return list != null && list.size() > 0 ? Integer.valueOf(list.get(0).toString()) : 0;
	}

	public List<ScheduleEventVO> getFullScheduleEventsByTeacher(Long userId) {

		String sqlQuery = "SELECT DISTINCT S.NAME AS SUBJECT_NAME, W.NAME AS WEEKDAY_NAME, TP.BEGIN_HOUR, TP.BEGIN_MINUTE, "
				+ "TP.END_HOUR, TP.END_MINUTE, T.START_DATE, T.END_DATE " + "FROM TIMETABLE TT "
				+ "JOIN WEEKDAY W ON TT.WEEKDAY_ID = W.WEEKDAY_ID "
				+ "JOIN TIME_PERIOD TP ON TT.TIME_PERIOD_ID = TP.TIME_PERIOD_ID "
				+ "JOIN COURSE C ON TT.COURSE_ID = C.COURSE_ID " + "JOIN TEACHER TC ON TC.TEACHER_ID = C.TEACHER_ID "
				+ "JOIN SUBJECT S ON C.SUBJECT_ID = S.SUBJECT_ID " + "JOIN TERM T ON TT.TERM_ID = T.TERM_ID "
				+ "WHERE TC.USER_ID = ? "
				+ "ORDER BY W.WEEKDAY_ID, TP.BEGIN_HOUR, TP.BEGIN_MINUTE, TP.END_HOUR, TP.END_MINUTE";

		return getFullScheduleEvents(sqlQuery, userId);
	}

	public List<ScheduleEventVO> getFullScheduleEvents(String sqlQuery, Long classId) {
		// TODO Auto-generated method stub
		List<ScheduleEventVO> events = new ArrayList<ScheduleEventVO>();
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();

			Query query = session.createSQLQuery(sqlQuery);
			query.setParameter(0, classId);

			List<Object[]> objects = query.list();

			Date startDate;
			Date endDate;

			for (Object[] obj : objects) {
				LocalDate strDate = new LocalDate((Date) obj[6]);
				LocalDate enDate = new LocalDate((Date) obj[7]);
				String weekday = (String) obj[1];

				for (String dateStr : getDates(strDate, enDate, weekday)) {
					ScheduleEventVO event = new ScheduleEventVO();
					event.setTitle((String) obj[0]);
					event.setStart(dateStr + "T" + StringUtils.leftPad(obj[2].toString(), 2, "0") + ":"
							+ StringUtils.leftPad(obj[3].toString(), 2, "0"));
					event.setEnd(dateStr + "T" + StringUtils.leftPad(obj[4].toString(), 2, "0") + ":"
							+ StringUtils.leftPad(obj[5].toString(), 2, "0"));

					events.add(event);
				}
			}
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return events;
		}

	}

	private List<String> getDates(LocalDate startDate, LocalDate endDate, String weekDay) {
		List<String> days = new ArrayList<>();
		LocalDate thisDate = null;

		thisDate = this.getDate(weekDay, startDate);

		if (thisDate != null) {
			if (startDate.isAfter(thisDate)) {
				thisDate = thisDate.plusWeeks(1); // start on next week
			}

			while (thisDate.isBefore(endDate) || thisDate.isEqual(endDate)) {
				days.add(thisDate.toString());
				thisDate = thisDate.plusWeeks(1);
			}
		}
		return days;
	}

	private String getDateString(String weekDay) {
		LocalDate now = new LocalDate();
		return getDate(weekDay, now).toString();
	}

	private LocalDate getDate(String weekDay, LocalDate relativeDate) {

		LocalDate myDate = null;
		if ("LUNDI".equalsIgnoreCase(weekDay) || "MONDAY".equalsIgnoreCase(weekDay))
			myDate = relativeDate.withDayOfWeek(DateTimeConstants.MONDAY);
		else if ("MARDI".equalsIgnoreCase(weekDay) || "TUESDAY".equalsIgnoreCase(weekDay))
			myDate = relativeDate.withDayOfWeek(DateTimeConstants.TUESDAY);
		else if ("MERCREDI".equalsIgnoreCase(weekDay) || "WEDNESDAY".equalsIgnoreCase(weekDay))
			myDate = relativeDate.withDayOfWeek(DateTimeConstants.WEDNESDAY);
		else if ("JEUDI".equalsIgnoreCase(weekDay) || "THURSDAY".equalsIgnoreCase(weekDay))
			myDate = relativeDate.withDayOfWeek(DateTimeConstants.THURSDAY);
		else if ("VENDREDI".equalsIgnoreCase(weekDay) || "FRIDAY".equalsIgnoreCase(weekDay))
			myDate = relativeDate.withDayOfWeek(DateTimeConstants.FRIDAY);
		else if ("SAMEDI".equalsIgnoreCase(weekDay) || "SATURDAY".equalsIgnoreCase(weekDay))
			myDate = relativeDate.withDayOfWeek(DateTimeConstants.SATURDAY);
		else if ("DIMANCHE".equalsIgnoreCase(weekDay) || "SUNDAY".equalsIgnoreCase(weekDay))
			myDate = relativeDate.withDayOfWeek(DateTimeConstants.SUNDAY);

		return myDate;
	}

	public PieChartData getInscriptionChart(long cycleId) {

		PieChartData chartData = new PieChartData();
		Query query = null;
		String st0 = "'NOUVEAU'";
		String st1 = "'PRE-INSCRIT'";
		String st2 = "'REJETE'";
		String st3 = "'INSCRIT'";
		String st4 = "'ARCHIVE'";
		String st5 = "'INCONNU'";
		if (Constants.LOCALE.getLanguage().equalsIgnoreCase("en")) {
			st0 = "'NEW'";
			st1 = "'APPROVED'";
			st2 = "'REJECTED'";
			st3 = "'ENROLLED'";
			st4 = "'ARCHIVED'";
			st5 = "'UNKNOWN'";
		}

		Session session = getHibernateTemplate().getSessionFactory().openSession();
		String sqlQuery = "SELECT CASE STATUS WHEN 0 THEN " + st0 + " WHEN 1 THEN " + st1 + " WHEN 2 THEN " + st2
				+ " WHEN 3 THEN " + st3 + " WHEN 4 THEN " + st4 + " ELSE " + st5
				+ " END STATUS, COUNT(*) NBR FROM ONLINE_REGISTRATION GROUP BY STATUS";
		if (cycleId > 0) {
			sqlQuery = "SELECT CASE STATUS WHEN 0 THEN " + st0 + " WHEN 1 THEN " + st1 + " WHEN 2 THEN " + st2
					+ " WHEN 3 THEN " + st3 + " WHEN 4 THEN " + st4 + " ELSE " + st5
					+ " END STATUS, COUNT(*) NBR FROM ONLINE_REGISTRATION "
					+ " WHERE  LEVEL_ID IN (SELECT LV.LEVEL_ID FROM COLLEGE CG, CYCLE CC, LEVELS LV  WHERE LV.COLLEGE_ID=CG.COLLEGE_ID AND CG.CYCLE_ID = CC.CYCLE_ID AND CC.CYCLE_ID=?)"
					+ " GROUP BY STATUS";
		}

		query = session.createSQLQuery(sqlQuery);
		if (cycleId > 0) {
			query.setParameter(0, cycleId);
		}
		List<Object[]> objects = query.list();

		Set<String> labels = new LinkedHashSet<String>();
		List<String> bg = new ArrayList<String>();
		List<String> hbg = new ArrayList<String>();
		List<Double> data = new ArrayList<Double>();
		List<PieDataset> datasets = new ArrayList<PieDataset>();

		PieDataset ds = new PieDataset();
		ds.setBackgroundColor(bg);
		ds.setHoverBackgroundColor(hbg);
		ds.setData(data);
		datasets.add(ds);
		int i = 0;
		for (Object[] obj : objects) {
			bg.add(Constants.graphColors[i]);
			hbg.add(Constants.graphColors[i++]);
			labels.add((String) obj[0]);
			data.add(new Double(obj[1].toString()));
		}

		chartData.setLabels(labels);
		chartData.setDatasets(datasets);
		session.close();
		return chartData;
	}

	public PieChartData getInscriptionCountryChart(long cycleId) {

		PieChartData chartData = new PieChartData();
		Query query = null;
		String st0 = "'NON SPECIFIE'";
		if (Constants.LOCALE.getLanguage().equalsIgnoreCase("en")) {
			st0 = "'NOT SPECIFIED'";
		}

		Session session = getHibernateTemplate().getSessionFactory().openSession();
		String sqlQuery = "SELECT CASE  WHEN C.NAME IS NULL THEN " + st0
				+ " ELSE C.NAME END COUNTRY, COUNT(*) NBR FROM "
				+ "ONLINE_REGISTRATION A INNER JOIN USERS B ON (A.USER_ID=B.USER_ID) LEFT OUTER JOIN COUNTRY C  ON (B.COUNTRY_RESIDENCE=C.COUNTRY_ID) GROUP BY  C.NAME ";

		if (cycleId > 0) {
			sqlQuery = "SELECT CASE  WHEN C.NAME IS NULL THEN " + st0 + " ELSE C.NAME END COUNTRY, COUNT(*) NBR FROM "
					+ " ONLINE_REGISTRATION A INNER JOIN USERS B ON (A.USER_ID=B.USER_ID) LEFT OUTER JOIN COUNTRY C "
					+ " ON (B.COUNTRY_RESIDENCE=C.COUNTRY_ID) "
					+ " WHERE A.LEVEL_ID IN (SELECT LV.LEVEL_ID FROM COLLEGE CG, CYCLE CC, LEVELS LV  WHERE LV.COLLEGE_ID=CG.COLLEGE_ID AND CG.CYCLE_ID = CC.CYCLE_ID AND CC.CYCLE_ID=?)"
					+ " GROUP BY  C.NAME ";
		}

		query = session.createSQLQuery(sqlQuery);
		if (cycleId > 0) {
			query.setParameter(0, cycleId);
		}
		List<Object[]> objects = query.list();

		Set<String> labels = new LinkedHashSet<String>();
		List<String> bg = new ArrayList<String>();
		List<String> hbg = new ArrayList<String>();
		List<Double> data = new ArrayList<Double>();
		List<PieDataset> datasets = new ArrayList<PieDataset>();

		PieDataset ds = new PieDataset();
		ds.setBackgroundColor(bg);
		ds.setHoverBackgroundColor(hbg);
		ds.setData(data);
		datasets.add(ds);
		int i = 0;
		for (Object[] obj : objects) {
			bg.add(Constants.graphColors[i]);
			hbg.add(Constants.graphColors[i++]);
			labels.add((String) obj[0]);
			data.add(new Double(obj[1].toString()));
		}

		chartData.setLabels(labels);
		chartData.setDatasets(datasets);
		session.close();
		return chartData;
	}

	public PieChartData getInscriptioLevelChart(long cycleId) {

		PieChartData chartData = new PieChartData();
		Query query = null;
		String st0 = "'NON SPECIFIE'";
		if (Constants.LOCALE.getLanguage().equalsIgnoreCase("en")) {
			st0 = "'NOT SPECIFIED'";
		}

		Session session = getHibernateTemplate().getSessionFactory().openSession();
		String sqlQuery = "SELECT CASE  WHEN C.NAME IS NULL THEN " + st0
				+ " ELSE C.NAME END COUNTRY, COUNT(*) NBR FROM "
				+ "ONLINE_REGISTRATION A LEFT OUTER JOIN LEVELS B ON (A.LEVEL_ID=B.LEVEL_ID) "
				+ "LEFT OUTER JOIN COLLEGE C ON (C.COLLEGE_ID = B.COLLEGE_ID) GROUP BY  C.NAME ";

		if (cycleId > 0) {
			sqlQuery = "SELECT CASE  WHEN C.NAME IS NULL THEN " + st0 + " ELSE C.NAME END COUNTRY, COUNT(*) NBR FROM "
					+ " ONLINE_REGISTRATION A LEFT OUTER JOIN LEVELS B ON (A.LEVEL_ID=B.LEVEL_ID) "
					+ " LEFT OUTER JOIN COLLEGE C ON (C.COLLEGE_ID = B.COLLEGE_ID) "
					+ " WHERE A.LEVEL_ID IN (SELECT LV.LEVEL_ID FROM COLLEGE CG, CYCLE CC, LEVELS LV  WHERE LV.COLLEGE_ID=CG.COLLEGE_ID AND CG.CYCLE_ID = CC.CYCLE_ID AND CC.CYCLE_ID=?)"
					+ " GROUP BY  C.NAME ";
		}
		query = session.createSQLQuery(sqlQuery);

		if (cycleId > 0) {
			query.setParameter(0, cycleId);
		}

		List<Object[]> objects = query.list();

		Set<String> labels = new LinkedHashSet<String>();
		List<String> bg = new ArrayList<String>();
		List<String> hbg = new ArrayList<String>();
		List<Double> data = new ArrayList<Double>();
		List<PieDataset> datasets = new ArrayList<PieDataset>();

		PieDataset ds = new PieDataset();
		ds.setBackgroundColor(bg);
		ds.setHoverBackgroundColor(hbg);
		ds.setData(data);
		datasets.add(ds);
		int i = 0;
		for (Object[] obj : objects) {
			bg.add(Constants.graphColors[i]);
			hbg.add(Constants.graphColors[i++]);
			labels.add((String) obj[0]);
			data.add(new Double(obj[1].toString()));
		}

		chartData.setLabels(labels);
		chartData.setDatasets(datasets);
		session.close();
		return chartData;
	}

	public List<SubjectLevelVO> getSubjectLevels() {
		// TODO Auto-generated method stub
		List<SubjectLevelVO> sujectLevels = new ArrayList<SubjectLevelVO>();
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();

			String sqlQuery = "SELECT DISTINCT s.subject_id, s.name AS subject_name, l.level_id, l.name AS level_name "
					+ "FROM COURSE c " + "JOIN SUBJECT s ON c.subject_id = s.subject_id "
					+ "JOIN CLASS cl ON c.class_id = cl.class_id " + "JOIN LEVELS l ON cl.level_id = l.level_id ";

			Query query = session.createSQLQuery(sqlQuery);

			List<Object[]> objects = query.list();

			for (Object[] obj : objects) {
				SubjectLevelVO subjectLevel = new SubjectLevelVO();
				subjectLevel.setSubjectId(obj[0] == null ? null : new Long(obj[0].toString()));
				subjectLevel.setSubjectName(obj[1].toString());
				subjectLevel.setLevelId(obj[2] == null ? null : new Long(obj[2].toString()));
				subjectLevel.setLevelName(obj[3].toString());

				sujectLevels.add(subjectLevel);
			}
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return sujectLevels;
		}

	}

	@Override
	public List<OnlineRegistration> getOnlineRegistrationsByType(String theType, String theValue, long cycleId) {
		// TODO Auto-generated method stub
		List<OnlineRegistration> list = (List)this.loadAll(OnlineRegistration.class);
		
		if (theType == null || theValue == null) {
			return null;
		} else {

			DetachedCriteria crit = DetachedCriteria.forClass(OnlineRegistration.class);

			if (theType != null && theType.equals("status")) {
				short status = getStatus(theValue);
				//.out.println(status);
				Session session = getHibernateTemplate().getSessionFactory().openSession();
				Query query = null;
				if (status < 5) {
					System.out.println("Cycle id "+cycleId);
					if (cycleId == 0) {
						query = session.createQuery(" FROM OnlineRegistration O WHERE O.status=?");
						query.setParameter(0, getStatus(theValue));
					} else {
						query = session.createQuery(" FROM OnlineRegistration O WHERE O.status=?"
								+ " and O.level.id IN (SELECT LV.id FROM Level LV  WHERE LV.college.cycle.id=?)");
						query.setParameter(0, getStatus(theValue));
						query.setParameter(1, cycleId);
					}
				} else {
					if (cycleId == 0) {
						query = session.createQuery(" FROM OnlineRegistration O WHERE O.status>3 or O.status<0");
					} else {
						
						query = session.createQuery(" FROM OnlineRegistration O LEFT OUTER JOIN User U ON(U.id=O.user.id"
								+ "  WHERE O.status>3 or O.status<0 "
								+ " and O.level.id IN (SELECT LV.id FROM Level LV  WHERE LV.college.cycle.id=?)");
						query.setParameter(0, cycleId);
					}
				}
				//System.out.println(query.list());
				return query.list();

			} else if (theType != null && theType.equals("country")) {// take
																		// first
																		// 2
				Session session = getHibernateTemplate().getSessionFactory().openSession();
				Query query = null;
				if (theValue.equals("NON SPECIFIE") || theValue.equals("NOT SPECIFIED")) {
					if (cycleId == 0) {
						query = session.createQuery(" FROM OnlineRegistration O WHERE O.user.countryResidence is null");
					} else {
						query = session.createQuery(" FROM OnlineRegistration O WHERE O.user.countryResidence is null"
								+ " and O.level.id IN (SELECT LV.id FROM Level LV  WHERE LV.college.cycle.id=?)");
						query.setParameter(0, cycleId);
					}
				} else {
					if (cycleId == 0) {
						query = session.createQuery(" FROM OnlineRegistration O WHERE O.user.countryResidence.name=?");
						query.setParameter(0, theValue);
					} else {
						query = session.createQuery(" FROM OnlineRegistration O WHERE O.user.countryResidence.name=?"
								+ " and O.level.id IN (SELECT LV.id FROM Level LV  WHERE LV.college.cycle.id=?)");
						query.setParameter(0, theValue);
						query.setParameter(1, cycleId);
					}
				}

				return query.list();

			} else if (theType != null && theType.equals("college")) {// take
																		// first
																		// 2
				Session session = getHibernateTemplate().getSessionFactory().openSession();
				Query query = null;
				if (theValue.equals("NON SPECIFIE") || theValue.equals("NOT SPECIFIED")) {
					if (cycleId == 0) {
						query = session.createQuery(" FROM OnlineRegistration O WHERE O.level is null");
					} else {
						query = session.createQuery(" FROM OnlineRegistration O WHERE O.level is null"
								+ " and O.level.id IN (SELECT LV.id FROM Level LV  WHERE LV.college.cycle.id=?)");
						query.setParameter(0, cycleId);
					}
				} else {
					if (cycleId == 0) {
						query = session.createQuery(" FROM OnlineRegistration O WHERE O.level.college.name=?");
						query.setParameter(0, theValue);
					} else {
						query = session.createQuery(" FROM OnlineRegistration O WHERE O.level.college.name=?"
								+ " and O.level.id IN (SELECT LV.id FROM Level LV  WHERE LV.college.cycle.id=?)");
						query.setParameter(0, theValue);
						query.setParameter(1, cycleId);
					}
				}

				return query.list();

			} else {

				return null;
			}

		}
	}

	private short getStatus(String status) {
		if (status.equals("NOUVEAU") || status.equals("NEW")) {
			return 0;
		} else if (status.equals("PRE-INSCRIT") || status.equals("APPROVED")) {
			return 1;
		} else if (status.equals("REJETE") || status.equals("REJECTED")) {
			return 2;
		} else if (status.equals("INSCRIT") || status.equals("ENROLLED")) {
			return 3;
		} else if (status.equals("ARCHIVE") || status.equals("ARCHIVED")) {
			return 4;
		} else {
			return 5;
		}
	}

	private String getCourseStatus(Integer status) {
		if (status == 0) {
			return "NOUVEAU";
		} else if (status == 1) {
			return "INSCRIT";
		} else if (status == 2) {
			return "ABANDON";
		} else if (status == 3) {
			return "REUSSIT";
		} else if (status == 4) {
			return "ECHOUE";
		} else {
			return "INCONNU";
		}
	}

	@Override
	public int getMaxRank(Long subjectId, Long levelId) {
		// TODO Auto-generated method stub
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();

			String sqlQuery = "SELECT MAX(RANK) FROM COURSE_TOPIC WHERE SUBJECT_ID = ? AND  LEVEL_ID = ? ";

			Query query = session.createSQLQuery(sqlQuery);
			query.setParameter(0, subjectId);
			query.setParameter(1, levelId);

			List<Integer> objects = query.list();
			session.close();

			if (objects.size() > 0) {
				return objects.get(0) + 1;
			} else {
				return 1;
			}

		} catch (Exception e) {
			e.printStackTrace();
			return 1;
		}

	}

	@Override
	public String getEMails(Mail amail, int email) {
		// TODO Auto-generated method stub
		/**
		 * email = 1 ==> e-mail email = 2 ==> phone email = 3 ==> nothing
		 */
		Session session = getHibernateTemplate().getSessionFactory().openSession();
		/*
		 * Java 8 session.doWork(connection -> { try(Statement statement =
		 * connection.createStatement()) {
		 * statement.execute("SET GLOBAL group_concat_max_len=4294967295"); } });
		 */
		session.doWork(new Work() {
			@Override
			public void execute(Connection connection) throws SQLException {
				try (Statement statement = connection.createStatement()) {
					statement.execute("SET GLOBAL group_concat_max_len=4294967295");
				}
			}
		});

		String whatToPull = email == 1 ? " GROUP_CONCAT(E_MAIL, '') " : "GROUP_CONCAT(USER_ID, '')";
		String whatToCheck = email == 1 ? " (E_MAIL IS NOT NULL) "
				: (email == 2 ? " (CELL_PHONE IS NOT NULL) " : " (1=1) ");

		String sqlQuery = "SELECT  " + whatToPull + " FROM USERS WHERE " + whatToCheck + " AND STATUS <3 AND ROLE IN (";

		boolean added = false;
		for (String agrp : amail.getMailGrps()) {
			if (agrp.equals("1")) {// student
				if (!added) {
					sqlQuery += "3";
				} else {
					sqlQuery += ",3";
				}
				added = true;
			} else if (agrp.equals("2")) {// parent
				if (!added) {
					sqlQuery += "4";
				} else {
					sqlQuery += ",4";
				}
				added = true;
			} else if (agrp.equals("3")) {// teacher
				if (!added) {
					sqlQuery += "2";
				} else {
					sqlQuery += ",2";
				}
				added = true;
			}
		}
		if (added) {
			sqlQuery += ")";
			for (String agrp : amail.getMailGrps()) { // alumni
				if (agrp.equals("4")) {
					sqlQuery += " OR ( " + whatToCheck + "  AND  STATUS =3 AND ROLE=3) ";
					break;
				}
			}
			// check alumni

		} else {// standalone alumni

			for (String agrp : amail.getMailGrps()) { // alumni
				if (agrp.equals("4")) {
					sqlQuery = "SELECT   " + whatToPull + "  FROM USERS WHERE  " + whatToCheck
							+ "  AND STATUS =3 AND ROLE =3";
					break;
				}
			}
		}

		boolean classe = false;
		for (String agrp : amail.getMailGrps()) { // specific class
			if (agrp.equals("5")) {
				sqlQuery = "SELECT " + (email == 1 ? " GROUP_CONCAT(E_MAIL, '') " : "GROUP_CONCAT(A.USER_ID, '')")
						+ "  FROM USERS A, STUDENT B, SENROLLMENT C WHERE  " + whatToCheck + "  AND A.STATUS <3"
						+ " AND A.USER_ID = B.USER_ID " + " AND B.STUDENT_ID =C.STUDENT_ID" + " AND C.CLASS_ID = ?"
						+ " AND C.SCHOOLYEAR_ID=?";
				classe = true;
				break;
			}
		}

		Query query = session.createSQLQuery(sqlQuery);

		if (classe) {
			query.setParameter(0, amail.getClasse().getId());
			query.setParameter(1, amail.getSchoolYear().getId());
		}

		List<String> objects = query.list();
		session.close();

		if (objects.size() > 0) {
			return objects.get(0);
		} else {
			return null;
		}
	}

	public Classe getUserClasse(User user) {
		// TODO Auto-generated method stub
		DetachedCriteria crit = DetachedCriteria.forClass(StudentEnrollment.class);
		crit.createCriteria("student.user").add(Restrictions.eq("id", user.getId()));
		crit.createCriteria("schoolYear").addOrder(Order.desc("beginDate"));
		List l = getHibernateTemplate().findByCriteria(crit);
		if (l != null && l.size() > 0) {
			return ((StudentEnrollment) l.get(0)).getLevelClass();
		}
		return null;
	}

	@Override
	public List<Course> searchCourse(String searchText) {
		// TODO Auto-generated method stub
		if (searchText == null) {
			return null;
		} else {
			Long syId = 0L;
			Long termId = 0L;
			if (searchText.contains("|")) {
				String[] strs = searchText.split("\\|");
				try {
					syId = Long.parseLong(strs[0]);
				} catch (NumberFormatException e) {
					syId = 0L;
				}
				try {
					termId = Long.parseLong(strs[1]);
				} catch (NumberFormatException e) {
					syId = 0L;
				}
				if (strs.length > 2) {
					searchText = strs[2];
				} else {
					searchText = "";
				}
			}
			DetachedCriteria crit = DetachedCriteria.forClass(Course.class, "course");
			Criterion c1 = Restrictions.like("subject.name", "%" + searchText.trim().toLowerCase() + "%").ignoreCase();
			Criterion c2 = Restrictions.like("classe.name", "%" + searchText.trim().toLowerCase() + "%").ignoreCase();
			Criterion c3 = Restrictions.like("teacher.firstName", "%" + searchText.trim().toLowerCase() + "%")
					.ignoreCase();
			Criterion c4 = Restrictions.like("teacher.lastName", "%" + searchText.trim().toLowerCase() + "%")
					.ignoreCase();

			if (searchText != null && !searchText.trim().equals("") && !searchText.equals("undefined")) {
				crit.createAlias("course.teacher", "teacher");
				crit.createAlias("course.classe", "classe");
				crit.createAlias("course.subject", "subject");
				crit.add(Restrictions.or(c1, c2, c3, c4));

				/* Choisir seulement les cours de la session normale */
				/* Update 13112019 

				Criterion c7 = Restrictions.eq("course.sessionType", (short) 0);
				crit.add(Restrictions.and(c7)); */

				/* END Update 13112019 */
			}

			if (termId > 0) {
				crit.createAlias("course.term", "term");
				Criterion c5 = Restrictions.eq("term.id", termId);
				crit.add(Restrictions.and(c5));
			}

			if (syId > 0) {
				crit.createAlias("course.schoolYear", "schoolYear");
				Criterion c6 = Restrictions.eq("schoolYear.id", syId);
				crit.add(Restrictions.and(c6));
			}
			return (List<Course>) getHibernateTemplate().findByCriteria(crit);
		}

	}
	
	public List<LevelSubject> searchLevelSubject(String searchText) {
		List<LevelSubject> list = null;
		if (searchText == null) {
			return null;
		} else {
			Long syId = 0L;
			Long termId = 0L;
			if (searchText.contains("|")) {
				String[] strs = searchText.split("\\|");
				try {
					syId = Long.parseLong(strs[0]);
				} catch (NumberFormatException e) {
					syId = 0L;
				}
				try {
					termId = Long.parseLong(strs[1]);
				} catch (NumberFormatException e) {
					syId = 0L;
				}
				if (strs.length > 2) {
					searchText = strs[2];
				} else {
					searchText = "";
				}
			}
			DetachedCriteria crit = DetachedCriteria.forClass(LevelSubject.class, "levelSubject");
			Criterion c1 = Restrictions.like("subject.name", "%" + searchText.trim().toLowerCase() + "%").ignoreCase();
			
			

			if (searchText != null && !searchText.trim().equals("") && !searchText.equals("undefined")) {
				crit.createAlias("levelSubject.subject", "subject");
				crit.add(Restrictions.or(c1));
			}
			
			if (termId > 0) {
				crit.createAlias("levelSubject.term", "term");
				Criterion c5 = Restrictions.eq("term.id", termId);
				crit.add(Restrictions.and(c5));
			}

			if (syId > 0) {
				crit.createAlias("levelSubject.level", "level");
				Criterion c6 = Restrictions.eq("level.id", syId);
				crit.add(Restrictions.and(c6));
			}
//			Criterion c7 = Restrictions.eq("levelSubject.status", (short) 1);
//			crit.add(Restrictions.and(c7));
			list = (List<LevelSubject>) getHibernateTemplate().findByCriteria(crit);
			return list;
		}

	}

	public List<LevelSubjectPro> searchLevelSubjectPro(String searchText) {
		System.out.println(searchText);
		List<LevelSubjectPro> list = null;
		if (searchText == null) {
			return null;
		} else {
			Long syId = 0L;
			if (searchText.contains("|")) {
				String[] strs = searchText.split("\\|");
				try {
					syId = Long.parseLong(strs[0]);
				} catch (NumberFormatException e) {
					syId = 0L;
				}
				if (strs.length > 2) {
					searchText = strs[1];
				} else {
					searchText = "";
				}
				System.out.println(strs[0] + " new "+ strs[1]);
			}
			DetachedCriteria crit = DetachedCriteria.forClass(LevelSubjectPro.class, "levelSubject");
			Criterion c1 = Restrictions.like("subject.name", "%" + searchText.trim().toLowerCase() + "%").ignoreCase();
			
			

			if (searchText != null && !searchText.trim().equals("") && !searchText.equals("undefined")) {
				crit.createAlias("levelSubject.subject", "subject");
				crit.add(Restrictions.or(c1));
			}

			if (syId > 0) {
				crit.createAlias("levelSubject.level", "level");
				Criterion c6 = Restrictions.eq("level.id", syId);
				crit.add(Restrictions.and(c6));
			}
//			Criterion c7 = Restrictions.eq("levelSubject.status", (short) 1);
//			crit.add(Restrictions.and(c7));
			return (List<LevelSubjectPro>) getHibernateTemplate().findByCriteria(crit);
			
		}

	}

	
	public List<Subject> searchSubject(String searchText) {
		// TODO Auto-generated method stub
		if (searchText == null) {
			return null;
		} else {
			DetachedCriteria crit = DetachedCriteria.forClass(Subject.class, "subject");
			Criterion c1 = Restrictions.like("subject.name", "%" + searchText.trim().toLowerCase() + "%").ignoreCase();
			Criterion c2 = Restrictions.like("subject.code", "%" + searchText.trim().toLowerCase() + "%").ignoreCase();
			Criterion c3 = Restrictions.like("subject.description", "%" + searchText.trim().toLowerCase() + "%")
					.ignoreCase();
			crit.add(Restrictions.or(c1, c2, c3));

			return (List<Subject>) getHibernateTemplate().findByCriteria(crit);
		}

	}

	@Override
	public List<TeamMemberVO> getTeamMembers(Long dept) {
		// TODO Auto-generated method stub

		List<TeamMemberVO> members = new ArrayList<TeamMemberVO>();

		Session session = getHibernateTemplate().getSessionFactory().openSession();

		String sqlQuery = "SELECT U.LAST_NAME, U.FIRST_NAME NAME, T.RESUME, U.PIC, P.NAME POSITION  FROM TEACHER T "
				+ "JOIN USERS U ON T.USER_ID = U.USER_ID  JOIN POSITION P ON T.POSITION_ID = P.POSITION_ID"
				+ " JOIN DEPARTMENT D ON D.DEPARTMENT_ID = T.DEPARTMENT_ID "
				+ "WHERE P.RANK > 0 AND T.STATUS = 1 AND D.DISPLAY=1 AND D.RANK = ? ORDER BY P.RANK ";

		Query query = session.createSQLQuery(sqlQuery);
		query.setParameter(0, dept);
		List<Object[]> objects = query.list();

		for (Object[] obj : objects) {
			TeamMemberVO member = new TeamMemberVO();
			member.setName((String) obj[0] + " " + obj[1]);
			member.setResume((String) obj[2]);
			member.setPic((String) obj[3]);
			member.setPosition((String) obj[4]);

			members.add(member);
		}
		session.close();

		return members;
	}

	@Override
	public void createRattrapageGrades(Exam exam, Course course) {
		// TODO Auto-generated method stub
		Session session = getHibernateTemplate().getSessionFactory().openSession();

//		String sqlQuery = "INSERT INTO MARK ( EXAM_ID,ENROLLMENT_ID,STUDENT_COURSE_ID,COMMENTS,MAX_MARK, MARK,GRADE_ID,CREATE_DATE,MOD_DATE,MOD_BY,APPROVED_BY,SESSION_TYPE, SOURCE) "
//				+ "SELECT ? EXAM_ID, SE.ENROLLMENT_ID, SC.STUDENT_COURSE_ID,NULL COMMENTS,20 MAX_MARK, AV.CLASS_MARK*20/AV.MAX_MARK MARK, "
//				+ "(SELECT GRADE_ID FROM GRADE WHERE AV.CLASS_MARK*20/AV.MAX_MARK BETWEEN BEGIN_RANGE AND END_RANGE LIMIT 1) GRADE,NOW() CREATE_DATE,NOW() MOD_DATE,1 MOD_BY,1 APPROVED_BY, "
//				+ "1 SESSION_TYPE, 'SYSTEM' FROM AVERAGES AV INNER JOIN  STUDENT_COURSE SC ON (AV.STUDENT_ID=SC.STUDENT_ID) "
//				+ "INNER JOIN COURSE CR ON (CR.COURSE_ID=AV.COURSE_ID AND CR.SESSION_TYPE<>1 AND CR.SCHOOLYEAR_ID =SC.SCHOOLYEAR_ID) "
//				+ "LEFT OUTER JOIN SENROLLMENT SE ON (SE.STUDENT_ID =SC.STUDENT_ID AND SE.SCHOOLYEAR_ID=SC.SCHOOLYEAR_ID  AND SE.CLASS_ID = CR.CLASS_ID) WHERE AV.SUBJECT_ID=? AND  SC.COURSE_ID=? ";
		
		
		String sqlQuery = "INSERT INTO MARK ( EXAM_ID,ENROLLMENT_ID,STUDENT_COURSE_ID,COMMENTS,MAX_MARK, MARK,GRADE_ID,CREATE_DATE,MOD_DATE,MOD_BY,APPROVED_BY,SESSION_TYPE, SOURCE) "
				+ "SELECT ? EXAM_ID, SE.ENROLLMENT_ID, SC.STUDENT_COURSE_ID,NULL COMMENTS,20 MAX_MARK, AV.CLASS_MARK*20/AV.MAX_MARK MARK, "
				+ "(SELECT GRADE_ID FROM GRADE WHERE AV.CLASS_MARK*20/AV.MAX_MARK BETWEEN BEGIN_RANGE AND END_RANGE LIMIT 1) GRADE,NOW() CREATE_DATE,NOW() MOD_DATE,1 MOD_BY,1 APPROVED_BY, "
				+ "1 SESSION_TYPE, 'SYSTEM' FROM AVERAGES AV INNER JOIN  STUDENT_COURSE SC ON (AV.STUDENT_ID=SC.STUDENT_ID) "
				+ "INNER JOIN COURSE CR ON (CR.COURSE_ID=AV.COURSE_ID AND CR.SESSION_TYPE<>1 AND CR.SCHOOLYEAR_ID =SC.SCHOOLYEAR_ID) "
				+ "LEFT OUTER JOIN SENROLLMENT SE ON (SE.STUDENT_ID =SC.STUDENT_ID AND SE.SCHOOLYEAR_ID=SC.SCHOOLYEAR_ID ) WHERE AV.SUBJECT_ID=? AND  SC.COURSE_ID=? ";
		
		

		//String sqlQuery = "INSERT INTO MARK ( EXAM_ID,ENROLLMENT_ID,STUDENT_COURSE_ID,COMMENTS,MAX_MARK, MARK,GRADE_ID,CREATE_DATE,MOD_DATE,MOD_BY,APPROVED_BY,SESSION_TYPE, SOURCE) "
		//	+ "SELECT ? EXAM_ID, SE.ENROLLMENT_ID, SC.STUDENT_COURSE_ID,NULL COMMENTS,20 MAX_MARK, AV.CLASS_MARK*20/AV.MAX_MARK MARK, "
		//		+ "(SELECT GRADE_ID FROM GRADE WHERE AV.CLASS_MARK*20/AV.MAX_MARK BETWEEN BEGIN_RANGE AND END_RANGE LIMIT 1) GRADE,NOW() CREATE_DATE,NOW() MOD_DATE,1 MOD_BY,1 APPROVED_BY, "
		//		+ "1 SESSION_TYPE, 'SYSTEM' FROM AVERAGES AV INNER JOIN  STUDENT_COURSE SC ON (AV.STUDENT_ID=SC.STUDENT_ID) "
		//		+ "INNER JOIN COURSE CR ON (CR.COURSE_ID=AV.COURSE_ID AND CR.SESSION_TYPE=1 AND CR.SCHOOLYEAR_ID =SC.SCHOOLYEAR_ID) "
		//		+ "LEFT OUTER JOIN SENROLLMENT SE ON (SE.STUDENT_ID =SC.STUDENT_ID AND SE.SCHOOLYEAR_ID=SC.SCHOOLYEAR_ID ) WHERE AV.SUBJECT_ID=? AND  SC.COURSE_ID=? ";


		Query query = session.createSQLQuery(sqlQuery);
		query.setParameter(0, exam.getId());
		query.setParameter(1, course.getSubject().getId());
		query.setParameter(2, course.getId());
		int result = query.executeUpdate();
	}
	
	@Override
	public void createRattrapageGradeForStudent(Exam exam, Course course, Student student, Long studentCourseId) {
	    Session session = null;
	    try {
	        session = getHibernateTemplate().getSessionFactory().openSession();
	        
	        this.deleteMarksByExamAndStudentCourse(exam.getId(), studentCourseId);

	        String sqlQuery = "INSERT INTO MARK (EXAM_ID, ENROLLMENT_ID, STUDENT_COURSE_ID, COMMENTS, MAX_MARK, MARK, GRADE_ID, CREATE_DATE, MOD_DATE, MOD_BY, APPROVED_BY, SESSION_TYPE, SOURCE) "
	                + "SELECT :examId, SE.ENROLLMENT_ID, SC.STUDENT_COURSE_ID, NULL, 20, AV.CLASS_MARK * 20 / AV.MAX_MARK, "
	                + "(SELECT GRADE_ID FROM GRADE WHERE AV.CLASS_MARK * 20 / AV.MAX_MARK BETWEEN BEGIN_RANGE AND END_RANGE LIMIT 1), "
	                + "NOW(), NOW(), 1, 1, 1, 'SYSTEM' "
	                + "FROM AVERAGES AV "
	                + "INNER JOIN STUDENT_COURSE SC ON (AV.STUDENT_ID = SC.STUDENT_ID) "
	                + "LEFT JOIN SENROLLMENT SE ON (SE.STUDENT_ID = SC.STUDENT_ID AND SE.SCHOOLYEAR_ID = SC.SCHOOLYEAR_ID) "
	                + "INNER JOIN COURSE C ON C.COURSE_ID = AV.COURSE_ID "
	                + "WHERE AV.SUBJECT_ID = :subjectId AND AV.COURSE_ID = :courseId AND AV.STUDENT_ID = :studentId AND SC.STUDENT_COURSE_ID = :stCourse "
	                + "AND C.SESSION_TYPE = 1 ORDER BY AV.MOD_DATE DESC LIMIT 1";

	        Query query = session.createSQLQuery(sqlQuery);
	        query.setParameter("examId", exam.getId());
	        query.setParameter("subjectId", course.getSubject().getId());
	        query.setParameter("courseId", course.getId());
	        query.setParameter("studentId", student.getId());
	        query.setParameter("stCourse", student.getId());

	        int result = query.executeUpdate();
	       
	    } finally {
	        if (session != null && session.isOpen()) session.close();
	    }
	}
	
	public void deleteMarksByExamAndStudentCourse(Long examId, Long studentCourseId){
		try{
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			String sqlQuery = "DELETE FROM MARK M WHERE M.EXAM_ID = ? AND M.STUDENT_COURSE_ID = ?";
			Query query = session.createSQLQuery(sqlQuery);
			query.setParameter(0, examId);
			query.setParameter(1, studentCourseId);
			int result = query.executeUpdate();
		}catch(Exception e){
			e.printStackTrace();
		}
	} 


	public List<String> getInvoiceNumbers() {
		List<String> numbers = new ArrayList<String>();

		Session session = getHibernateTemplate().getSessionFactory().openSession();

		String sqlQuery = "SELECT NUMBER FROM INVOICE ";
		Query query = session.createSQLQuery(sqlQuery);
		List<String> objects = query.list();

		for (String obj : objects) {
			numbers.add((String) obj);
		}
		session.close();

		return numbers;
	}

	public List<String> getInvoiceNumbers(int currentYearPart) {
		List<String> numbers = new ArrayList<String>();

		Session session = getHibernateTemplate().getSessionFactory().openSession();

		String sqlQuery = "SELECT NUMBER FROM INVOICE WHERE SUBSTR(NUMBER, 6, 7) = ?";
		Query query = session.createSQLQuery(sqlQuery);
		query.setParameter(0, currentYearPart);
		List<String> objects = query.list();

		for (String obj : objects) {
			numbers.add((String) obj);
		}
		session.close();

		return numbers;
	}

	public List<String> getProformaNumbers() {
		List<String> numbers = new ArrayList<String>();

		Session session = getHibernateTemplate().getSessionFactory().openSession();

		String sqlQuery = "SELECT NUMBER FROM PROFORMA ";
		Query query = session.createSQLQuery(sqlQuery);
		List<String> objects = query.list();

		for (String obj : objects) {
			numbers.add((String) obj);
		}
		session.close();

		return numbers;
	}

	public List<String> getProformaNumbers(int currentYearPart) {
		List<String> numbers = new ArrayList<String>();

		Session session = getHibernateTemplate().getSessionFactory().openSession();

		String sqlQuery = "SELECT NUMBER FROM PROFORMA WHERE SUBSTR(NUMBER, 6, 7) = ?";
		Query query = session.createSQLQuery(sqlQuery);
		query.setParameter(0, currentYearPart);
		List<String> objects = query.list();

		for (String obj : objects) {
			numbers.add((String) obj);
		}
		session.close();

		return numbers;
	}

	public List<InvoiceVO> getInvoices() {
		List<InvoiceVO> invoices = new ArrayList<InvoiceVO>();
		List<Object[]> objects = new ArrayList<>();

		Session session = getHibernateTemplate().getSessionFactory().openSession();
		String sqlQuery = null;

		sqlQuery = " SELECT  I.INVOICE_ID,NULL,U.USER_ID, I.PROFORMA_ID,I.DESCRIPTION, I.TTC_TO_LETTER, I.NUMBER,I.REFERENCE, "
				+ "I.INVOICE_DATE, I.SALE_COND,I.TAX, I.DISCOUNT_PERC,I.COST_HT, I.COST_TAX, I.COST_TTC,I.STATUS, "
				+ "CONCAT_WS(' ', U.FIRST_NAME, U.LAST_NAME) NAME, CONCAT_WS(' ', V.FIRST_NAME, V.LAST_NAME) VNAME, I.PAYMENT_DATE "
				+ "FROM USERS U INNER JOIN INVOICE I ON (U.USER_ID = I.USER_ID) "
				+ "LEFT JOIN USERS V ON (I.VENDEUR = V.USER_ID)" + "UNION ALL "
				+ "SELECT  I.INVOICE_ID,C.COMPANY_ID,NULL,I.PROFORMA_ID,I.DESCRIPTION,I.TTC_TO_LETTER,I.NUMBER,I.REFERENCE, "
				+ "I.INVOICE_DATE, I.SALE_COND,I.TAX,I.DISCOUNT_PERC,I.COST_HT,I.COST_TAX, I.COST_TTC, I.STATUS, C.NAME, "
				+ "CONCAT_WS(' ', V.FIRST_NAME, V.LAST_NAME) VNAME, I.PAYMENT_DATE "
				+ "FROM COMPANY C INNER JOIN INVOICE I ON(C.COMPANY_ID = I.COMPANY_ID) "
				+ "LEFT JOIN USERS V ON (I.VENDEUR = V.USER_ID)";
		Query query = session.createSQLQuery(sqlQuery);
		objects = query.list();
		for (Object[] obj : objects) {
			InvoiceVO iv = new InvoiceVO();
			iv.setInvoiceId(obj[0] != null ? new Long(obj[0].toString()) : null);
			iv.setCompanyId(obj[1] != null ? new Long(obj[1].toString()) : null);
			iv.setUserId(obj[2] != null ? new Long(obj[2].toString()) : null);
			iv.setProformaId(obj[3] != null ? new Long(obj[3].toString()) : null);
			iv.setDescription(obj[4] != null ? (String) obj[4] : null);
			iv.setTtcToLetter(obj[5] != null ? (String) obj[5] : null);
			iv.setNumber(obj[6] != null ? (String) obj[6] : null);
			iv.setReference(obj[7] != null ? (String) obj[7] : null);
			iv.setInvoiceDate(obj[8] != null ? (Date) obj[8] : null);
			iv.setSaleCond(obj[9] != null ? (String) obj[9] : null);
			iv.setTax(obj[10] != null ? new Double(obj[10].toString()) : null);
			iv.setDiscountPerc(obj[11] != null ? new Double(obj[11].toString()) : null);
			iv.setCostHt(obj[12] != null ? new Double(obj[12].toString()) : null);
			iv.setCostTax(obj[13] != null ? new Double(obj[13].toString()) : null);
			iv.setCostTtc(obj[14] != null ? new Double(obj[14].toString()) : null);
			iv.setStatus(obj[15] != null ? Short.parseShort("" + (Byte) obj[15]) : null);
			iv.setStatusDescription(
					this.getInvoiceStatus(obj[15] != null ? Short.parseShort("" + (Byte) obj[15]) : (short) 0));
			iv.setcustomerName(obj[16] != null ? (String) obj[16] : null);
			iv.setVendeurName(obj[17] != null ? (String) obj[17] : null);
			iv.setPaymentDate(obj[18] != null ? (Date) obj[18] : null);
			invoices.add(iv);
		}
		session.close();
		return invoices;
	}

	public List<ProformaVO> getProformas() {
		List<ProformaVO> proformas = new ArrayList<ProformaVO>();
		List<Object[]> objects = new ArrayList<>();
		Session session = getHibernateTemplate().getSessionFactory().openSession();
		String sqlQuery = null;

		sqlQuery = "SELECT  P.PROFORMA_ID,NULL,P.USER_ID, P.DESCRIPTION, P.NUMBER,P.REFERENCE, "
				+ "P.INVOICE_DATE, P.SALE_COND,P.TAX, P.DISCOUNT_PERC,P.COST_HT, P.COST_TAX, P.COST_TTC,P.STATUS, "
				+ "CONCAT_WS(' ', U.FIRST_NAME, U.LAST_NAME) NAME , P.TTC_TO_LETTER "
				+ "FROM USERS U INNER JOIN PROFORMA P ON (U.USER_ID = P.USER_ID) " + "UNION ALL "
				+ "SELECT P.PROFORMA_ID,P.COMPANY_ID,NULL,P.DESCRIPTION,P.NUMBER,P.REFERENCE, "
				+ "P.INVOICE_DATE, P.SALE_COND,P.TAX,P.DISCOUNT_PERC,P.COST_HT,P.COST_TAX, P.COST_TTC, P.STATUS , C.NAME, P.TTC_TO_LETTER "
				+ "FROM COMPANY C INNER JOIN PROFORMA P ON(C.COMPANY_ID = P.COMPANY_ID) ";
		Query query = session.createSQLQuery(sqlQuery);
		objects = query.list();
		for (Object[] obj : objects) {
			ProformaVO pv = new ProformaVO();
			pv.setProformaId(obj[0] != null ? new Long(obj[0].toString()) : null);
			pv.setCompanyId(obj[1] != null ? new Long(obj[1].toString()) : null);
			pv.setUserId(obj[2] != null ? new Long(obj[2].toString()) : null);
			pv.setDescription(obj[3] != null ? (String) obj[3] : null);
			pv.setNumber(obj[4] != null ? (String) obj[4] : null);
			pv.setReference(obj[5] != null ? (String) obj[5] : null);
			pv.setInvoiceDate(obj[6] != null ? (Date) obj[6] : null);
			pv.setSaleCond(obj[7] != null ? (String) obj[7] : null);
			pv.setTax(obj[8] != null ? new Double(obj[8].toString()) : null);
			pv.setDiscountPerc(obj[9] != null ? new Double(obj[9].toString()) : null);
			pv.setCostHt(obj[10] != null ? new Double(obj[10].toString()) : null);
			pv.setCostTax(obj[11] != null ? new Double(obj[11].toString()) : null);
			pv.setCostTtc(obj[12] != null ? new Double(obj[12].toString()) : null);
			pv.setStatus(obj[13] != null ? Short.parseShort("" + (Byte) obj[13]) : null);
			pv.setStatusDescription(
					this.getInvoiceStatus(obj[13] != null ? Short.parseShort("" + (Byte) obj[13]) : (short) 0));
			pv.setTtcToLetter(obj[15] != null ? (String) obj[15] : null);
			pv.setcustomerName(obj[14] != null ? (String) obj[14] : null);
			proformas.add(pv);
		}
		session.close();
		return proformas;
	}

	public ProformaVO getProformaById(Long proformaId) {
		List<Object[]> objects = new ArrayList<>();
		Session session = getHibernateTemplate().getSessionFactory().openSession();
		String sqlQuery = null;
		ProformaVO pv = new ProformaVO();

		sqlQuery = "SELECT  P.PROFORMA_ID,NULL,P.USER_ID, P.DESCRIPTION, P.NUMBER,P.REFERENCE, "
				+ "P.INVOICE_DATE, P.SALE_COND,P.TAX, P.DISCOUNT_PERC,P.COST_HT, P.COST_TAX, P.COST_TTC,P.STATUS, "
				+ "CONCAT_WS(' ', U.FIRST_NAME, U.LAST_NAME) NAME , P.TTC_TO_LETTER "
				+ "FROM USERS U INNER JOIN PROFORMA P ON (U.USER_ID = P.USER_ID) " + "WHERE P.PROFORMA_ID = ? "
				+ "UNION ALL " + "SELECT P.PROFORMA_ID,P.COMPANY_ID,NULL,P.DESCRIPTION,P.NUMBER,P.REFERENCE, "
				+ "P.INVOICE_DATE, P.SALE_COND,P.TAX,P.DISCOUNT_PERC,P.COST_HT,P.COST_TAX, P.COST_TTC, P.STATUS , C.NAME, P.TTC_TO_LETTER "
				+ "FROM COMPANY C INNER JOIN PROFORMA P ON(C.COMPANY_ID = P.COMPANY_ID) " + "WHERE P.PROFORMA_ID = ? ";
		Query query = session.createSQLQuery(sqlQuery);
		query.setParameter(0, proformaId.longValue());
		query.setParameter(1, proformaId.longValue());
		objects = query.list();
		for (Object[] obj : objects) {
			pv.setProformaId(obj[0] != null ? new Long(obj[0].toString()) : null);
			pv.setCompanyId(obj[1] != null ? new Long(obj[1].toString()) : null);
			pv.setUserId(obj[2] != null ? new Long(obj[2].toString()) : null);
			pv.setDescription(obj[3] != null ? (String) obj[3] : null);
			pv.setNumber(obj[4] != null ? (String) obj[4] : null);
			pv.setReference(obj[5] != null ? (String) obj[5] : null);
			pv.setInvoiceDate(obj[6] != null ? (Date) obj[6] : null);
			pv.setSaleCond(obj[7] != null ? (String) obj[7] : null);
			pv.setTax(obj[8] != null ? new Double(obj[8].toString()) : null);
			pv.setDiscountPerc(obj[9] != null ? new Double(obj[9].toString()) : null);
			pv.setCostHt(obj[10] != null ? new Double(obj[10].toString()) : null);
			pv.setCostTax(obj[11] != null ? new Double(obj[11].toString()) : null);
			pv.setCostTtc(obj[12] != null ? new Double(obj[12].toString()) : null);
			pv.setStatus(obj[13] != null ? Short.parseShort("" + (Byte) obj[13]) : null);
			pv.setStatusDescription(
					this.getInvoiceStatus(obj[13] != null ? Short.parseShort("" + (Byte) obj[13]) : (short) 0));
			pv.setTtcToLetter(obj[15] != null ? (String) obj[15] : null);
			pv.setcustomerName(obj[14] != null ? (String) obj[14] : null);

		}
		session.close();
		return pv;
	}

	private String getInvoiceStatus(Short status) {
		if (status == 0) {
			return "NOUVEAU";
		} else if (status == 1) {
			return "ENVOYE AU CLIENT";
		} else if (status == 2) {
			return "APPROUVE";
		} else if (status == 3) {
			return "REJETE";
		} else if (status == 4) {
			return "OUVERT";
		}else if (status == 5) {
			return "PAYEE";
		}else{
			return "INCONNU";
		}
	}

	public List<Invoice> searchInvoice(SearchInvoice searchInvoice) {
		List<Invoice> invoices = new ArrayList<Invoice>();
		if (searchInvoice == null) {
			return null;
		} else {

			if (searchInvoice.getSearchText() == null && searchInvoice.getBeginDate() != null
					&& searchInvoice.getEndDate() != null) {
				DetachedCriteria crit = DetachedCriteria.forClass(Invoice.class, "invoice").add(
						Restrictions.between("invoiceDate", searchInvoice.getBeginDate(), searchInvoice.getEndDate()));
				invoices = (List) getHibernateTemplate().findByCriteria(crit);
			}
			if (searchInvoice.getSearchText() != null && searchInvoice.getBeginDate() == null
					&& searchInvoice.getEndDate() == null) {

				DetachedCriteria crit = DetachedCriteria.forClass(Invoice.class, "invoice");
				crit.createAlias("invoice.user", "user");
				Criterion c1 = Restrictions
						.like("user.lastName", "%" + searchInvoice.getSearchText().trim().toLowerCase() + "%")
						.ignoreCase();
				Criterion c2 = Restrictions
						.like("user.firstName", "%" + searchInvoice.getSearchText().trim().toLowerCase() + "%")
						.ignoreCase();
				crit.add(Restrictions.or(c1, c2));
				invoices = (List) getHibernateTemplate().findByCriteria(crit);
			}
			if (searchInvoice.getSearchText() != null && searchInvoice.getBeginDate() != null
					&& searchInvoice.getEndDate() != null) {

				DetachedCriteria crit = DetachedCriteria.forClass(Invoice.class, "invoice");
				crit.createAlias("invoice.user", "user");
				Criterion c1 = Restrictions
						.like("user.lastName", "%" + searchInvoice.getSearchText().trim().toLowerCase() + "%")
						.ignoreCase();
				Criterion c2 = Restrictions
						.like("user.firstName", "%" + searchInvoice.getSearchText().trim().toLowerCase() + "%")
						.ignoreCase();
				Criterion c3 = Restrictions.between("invoiceDate", searchInvoice.getBeginDate(),
						searchInvoice.getEndDate());
				crit.add(Restrictions.or(c1, c2));
				crit.add(Restrictions.and(c3));
				invoices = (List) getHibernateTemplate().findByCriteria(crit);

			}

		}
		if (invoices.size() == 0) {
			invoices = searchInvoicePerCompany(searchInvoice);
		}

		return invoices;

	}

	private List<Invoice> searchInvoicePerCompany(SearchInvoice searchInvoice) {
		List<Invoice> invoices = new ArrayList<Invoice>();
		if (searchInvoice == null) {
			return null;
		} else {

			if (searchInvoice.getSearchText() == null && searchInvoice.getBeginDate() != null
					&& searchInvoice.getEndDate() != null) {
				DetachedCriteria crit = DetachedCriteria.forClass(Invoice.class, "invoice").add(
						Restrictions.between("invoiceDate", searchInvoice.getBeginDate(), searchInvoice.getEndDate()));
				invoices = (List) getHibernateTemplate().findByCriteria(crit);
			}
			if (searchInvoice.getSearchText() != null && searchInvoice.getBeginDate() == null
					&& searchInvoice.getEndDate() == null) {

				DetachedCriteria crit = DetachedCriteria.forClass(Invoice.class, "invoice");
				crit.createAlias("invoice.company", "company");
				Criterion c1 = Restrictions
						.like("company.name", "%" + searchInvoice.getSearchText().trim().toLowerCase() + "%")
						.ignoreCase();
				crit.add(Restrictions.or(c1));
				invoices = (List) getHibernateTemplate().findByCriteria(crit);
			}
			if (searchInvoice.getSearchText() != null && searchInvoice.getBeginDate() != null
					&& searchInvoice.getEndDate() != null) {

				DetachedCriteria crit = DetachedCriteria.forClass(Invoice.class, "invoice");
				crit.createAlias("invoice.company", "company");
				Criterion c1 = Restrictions
						.like("company.name", "%" + searchInvoice.getSearchText().trim().toLowerCase() + "%")
						.ignoreCase();
				Criterion c3 = Restrictions.between("invoiceDate", searchInvoice.getBeginDate(),
						searchInvoice.getEndDate());
				crit.add(Restrictions.or(c1));
				crit.add(Restrictions.and(c3));
				invoices = (List) getHibernateTemplate().findByCriteria(crit);

			}

		}

		return invoices;

	}

	public List<Proforma> searchProforma(SearchInvoice searchInvoice) {
		List<Proforma> invoices = new ArrayList<Proforma>();
		if (searchInvoice == null) {
			return null;
		} else {

			if (searchInvoice.getSearchText() == null && searchInvoice.getBeginDate() != null
					&& searchInvoice.getEndDate() != null) {
				DetachedCriteria crit = DetachedCriteria.forClass(Proforma.class, "invoice").add(
						Restrictions.between("invoiceDate", searchInvoice.getBeginDate(), searchInvoice.getEndDate()));
				invoices = (List) getHibernateTemplate().findByCriteria(crit);
			}
			if (searchInvoice.getSearchText() != null && searchInvoice.getBeginDate() == null
					&& searchInvoice.getEndDate() == null) {

				DetachedCriteria crit = DetachedCriteria.forClass(Proforma.class, "invoice");
				crit.createAlias("invoice.user", "user");
				Criterion c1 = Restrictions
						.like("user.lastName", "%" + searchInvoice.getSearchText().trim().toLowerCase() + "%")
						.ignoreCase();
				Criterion c2 = Restrictions
						.like("user.firstName", "%" + searchInvoice.getSearchText().trim().toLowerCase() + "%")
						.ignoreCase();
				crit.add(Restrictions.or(c1, c2));
				invoices = (List) getHibernateTemplate().findByCriteria(crit);

			}
			if (searchInvoice.getSearchText() != null && searchInvoice.getBeginDate() != null
					&& searchInvoice.getEndDate() != null) {

				DetachedCriteria crit = DetachedCriteria.forClass(Proforma.class, "invoice");
				crit.createAlias("invoice.user", "user");
				Criterion c1 = Restrictions
						.like("user.lastName", "%" + searchInvoice.getSearchText().trim().toLowerCase() + "%")
						.ignoreCase();
				Criterion c2 = Restrictions
						.like("user.firstName", "%" + searchInvoice.getSearchText().trim().toLowerCase() + "%")
						.ignoreCase();
				Criterion c3 = Restrictions.between("invoiceDate", searchInvoice.getBeginDate(),
						searchInvoice.getEndDate());
				crit.add(Restrictions.or(c1, c2));
				crit.add(Restrictions.and(c3));
				invoices = (List) getHibernateTemplate().findByCriteria(crit);
			}

		}
		if (invoices.size() == 0)
			invoices = searchProformaPerCompany(searchInvoice);

		return invoices;

	}

	private List<Proforma> searchProformaPerCompany(SearchInvoice searchInvoice) {
		List<Proforma> invoices = new ArrayList<Proforma>();
		if (searchInvoice == null) {
			return null;
		} else {

			if (searchInvoice.getSearchText() == null && searchInvoice.getBeginDate() != null
					&& searchInvoice.getEndDate() != null) {
				DetachedCriteria crit = DetachedCriteria.forClass(Proforma.class, "invoice").add(
						Restrictions.between("invoiceDate", searchInvoice.getBeginDate(), searchInvoice.getEndDate()));
				invoices = (List) getHibernateTemplate().findByCriteria(crit);
			}
			if (searchInvoice.getSearchText() != null && searchInvoice.getBeginDate() == null
					&& searchInvoice.getEndDate() == null) {

				DetachedCriteria crit = DetachedCriteria.forClass(Proforma.class, "invoice");
				crit.createAlias("invoice.company", "company");
				Criterion c1 = Restrictions
						.like("company.name", "%" + searchInvoice.getSearchText().trim().toLowerCase() + "%")
						.ignoreCase();
				crit.add(Restrictions.or(c1));
				invoices = (List) getHibernateTemplate().findByCriteria(crit);

			}
			if (searchInvoice.getSearchText() != null && searchInvoice.getBeginDate() != null
					&& searchInvoice.getEndDate() != null) {

				DetachedCriteria crit = DetachedCriteria.forClass(Proforma.class, "invoice");
				crit.createAlias("invoice.company", "company");
				Criterion c1 = Restrictions
						.like("company.name", "%" + searchInvoice.getSearchText().trim().toLowerCase() + "%")
						.ignoreCase();
				Criterion c3 = Restrictions.between("invoiceDate", searchInvoice.getBeginDate(),
						searchInvoice.getEndDate());
				crit.add(Restrictions.or(c1));
				crit.add(Restrictions.and(c3));
				invoices = (List) getHibernateTemplate().findByCriteria(crit);
			}

		}
		return invoices;

	}

	public List<Company> getCompany(String searchText) {
		List<Company> companies = new ArrayList<>();
		if (searchText == null) {
			companies = null;
		} else {
			DetachedCriteria crit = DetachedCriteria.forClass(Company.class)
					.add(Restrictions.like("name", "%" + searchText.trim().toLowerCase() + "%"));
			companies = (List<Company>) getHibernateTemplate().findByCriteria(crit);

		}
		return companies;

	}

	public List<InvoiceContact> getInvoiceContact(String searchText) {
		List<InvoiceContact> contacts = new ArrayList<>();
		if (searchText == null) {
			contacts = null;
		} else {
			DetachedCriteria crit = DetachedCriteria.forClass(InvoiceContact.class, "contact");
			Criterion c1 = Restrictions.like("contact.lastName", "%" + searchText.trim().toLowerCase() + "%")
					.ignoreCase();
			Criterion c2 = Restrictions.like("contact.firstName", "%" + searchText.trim().toLowerCase() + "%")
					.ignoreCase();
			crit.add(Restrictions.or(c1, c2));
			contacts = (List<InvoiceContact>) getHibernateTemplate().findByCriteria(crit);

		}
		return contacts;

	}

	public List<ProformaVO> getProformasSearch(SearchInvoice searchInvoice) {
		List<Object[]> objects = new ArrayList<>();
		List<ProformaVO> proformas = new ArrayList<ProformaVO>();
		String sqlQuery = "";
		if (searchInvoice.getSearchText() != null && searchInvoice.getBeginDate() != null
				&& searchInvoice.getEndDate() != null) {
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			sqlQuery = "SELECT  P.PROFORMA_ID,NULL,P.USER_ID, P.DESCRIPTION, P.NUMBER,P.REFERENCE, "
					+ "P.INVOICE_DATE, P.SALE_COND,P.TAX, P.DISCOUNT_PERC,P.COST_HT, P.COST_TAX, P.COST_TTC,P.STATUS, "
					+ "CONCAT_WS(' ', U.FIRST_NAME, U.LAST_NAME) NAME , P.TTC_TO_LETTER "
					+ "FROM USERS U INNER JOIN PROFORMA P ON (U.USER_ID = P.USER_ID) "
					+ "WHERE U.FIRST_NAME LIKE ? OR U.LAST_NAME LIKE ? AND P.INVOICE_DATE BETWEEN ? AND ? "
					+ "UNION ALL " + "SELECT P.PROFORMA_ID,P.COMPANY_ID,NULL,P.DESCRIPTION,P.NUMBER,P.REFERENCE, "
					+ "P.INVOICE_DATE, P.SALE_COND,P.TAX,P.DISCOUNT_PERC,P.COST_HT,P.COST_TAX, P.COST_TTC, P.STATUS , C.NAME, P.TTC_TO_LETTER "
					+ "FROM COMPANY C INNER JOIN PROFORMA P ON(C.COMPANY_ID = P.COMPANY_ID) "
					+ "WHERE C.NAME LIKE ? AND P.INVOICE_DATE BETWEEN ? AND ? ";
			Query query = session.createSQLQuery(sqlQuery);

			query.setParameter(0, "%" + searchInvoice.getSearchText().toUpperCase() + "%");
			query.setParameter(1, "%" + searchInvoice.getSearchText().toUpperCase() + "%");
			query.setParameter(2, searchInvoice.getBeginDate());
			query.setParameter(3, searchInvoice.getEndDate());
			query.setParameter(4, "%" + searchInvoice.getSearchText().toUpperCase() + "%");
			query.setParameter(5, searchInvoice.getBeginDate());
			query.setParameter(6, searchInvoice.getEndDate());

			objects = query.list();
		}
		if (searchInvoice.getSearchText() == null && searchInvoice.getBeginDate() != null
				&& searchInvoice.getEndDate() != null) {
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			sqlQuery = "SELECT  P.PROFORMA_ID,NULL,P.USER_ID, P.DESCRIPTION, P.NUMBER,P.REFERENCE, "
					+ "P.INVOICE_DATE, P.SALE_COND,P.TAX, P.DISCOUNT_PERC,P.COST_HT, P.COST_TAX, P.COST_TTC,P.STATUS, "
					+ "CONCAT_WS(' ', U.FIRST_NAME, U.LAST_NAME) NAME , P.TTC_TO_LETTER "
					+ "FROM USERS U INNER JOIN PROFORMA P ON (U.USER_ID = P.USER_ID) "
					+ "WHERE P.INVOICE_DATE BETWEEN ? AND ? " + "UNION ALL "
					+ "SELECT P.PROFORMA_ID,P.COMPANY_ID,NULL,P.DESCRIPTION,P.NUMBER,P.REFERENCE, "
					+ "P.INVOICE_DATE, P.SALE_COND,P.TAX,P.DISCOUNT_PERC,P.COST_HT,P.COST_TAX, P.COST_TTC, P.STATUS , C.NAME, P.TTC_TO_LETTER "
					+ "FROM COMPANY C INNER JOIN PROFORMA P ON(C.COMPANY_ID = P.COMPANY_ID) "
					+ "WHERE P.INVOICE_DATE BETWEEN ? AND ? ";
			Query query1 = session.createSQLQuery(sqlQuery);
			query1.setParameter(0, searchInvoice.getBeginDate());
			query1.setParameter(1, searchInvoice.getEndDate());
			query1.setParameter(2, searchInvoice.getBeginDate());
			query1.setParameter(3, searchInvoice.getEndDate());
			objects = query1.list();
		}
		if (searchInvoice.getSearchText() != null && searchInvoice.getBeginDate() == null
				&& searchInvoice.getEndDate() == null) {
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			sqlQuery = "SELECT  P.PROFORMA_ID,NULL,P.USER_ID, P.DESCRIPTION, P.NUMBER,P.REFERENCE, "
					+ "P.INVOICE_DATE, P.SALE_COND,P.TAX, P.DISCOUNT_PERC,P.COST_HT, P.COST_TAX, P.COST_TTC,P.STATUS, "
					+ "CONCAT_WS(' ', U.FIRST_NAME, U.LAST_NAME) NAME , P.TTC_TO_LETTER "
					+ "FROM USERS U INNER JOIN PROFORMA P ON (U.USER_ID = P.USER_ID) "
					+ "WHERE U.FIRST_NAME LIKE ? OR U.LAST_NAME LIKE ? " + "UNION ALL "
					+ "SELECT P.PROFORMA_ID,P.COMPANY_ID,NULL,P.DESCRIPTION,P.NUMBER,P.REFERENCE, "
					+ "P.INVOICE_DATE, P.SALE_COND,P.TAX,P.DISCOUNT_PERC,P.COST_HT,P.COST_TAX, P.COST_TTC, P.STATUS , C.NAME, P.TTC_TO_LETTER "
					+ "FROM COMPANY C INNER JOIN PROFORMA P ON(C.COMPANY_ID = P.COMPANY_ID) " + "WHERE C.NAME LIKE ? ";
			Query query2 = session.createSQLQuery(sqlQuery);

			query2.setParameter(0, "%" + searchInvoice.getSearchText().toUpperCase() + "%");
			query2.setParameter(1, "%" + searchInvoice.getSearchText().toUpperCase() + "%");
			query2.setParameter(2, "%" + searchInvoice.getSearchText().toUpperCase() + "%");
			objects = query2.list();
		}

		for (Object[] obj : objects) {
			ProformaVO pv = new ProformaVO();
			pv.setProformaId(obj[0] != null ? new Long(obj[0].toString()) : null);
			pv.setCompanyId(obj[1] != null ? new Long(obj[1].toString()) : null);
			pv.setUserId(obj[2] != null ? new Long(obj[2].toString()) : null);
			pv.setDescription(obj[3] != null ? (String) obj[3] : null);
			pv.setNumber(obj[4] != null ? (String) obj[4] : null);
			pv.setReference(obj[5] != null ? (String) obj[5] : null);
			pv.setInvoiceDate(obj[6] != null ? (Date) obj[6] : null);
			pv.setSaleCond(obj[7] != null ? (String) obj[7] : null);
			pv.setTax(obj[8] != null ? new Double(obj[8].toString()) : null);
			pv.setDiscountPerc(obj[9] != null ? new Double(obj[9].toString()) : null);
			pv.setCostHt(obj[10] != null ? new Double(obj[10].toString()) : null);
			pv.setCostTax(obj[11] != null ? new Double(obj[11].toString()) : null);
			pv.setCostTtc(obj[12] != null ? new Double(obj[12].toString()) : null);
			pv.setStatus(obj[13] != null ? Short.parseShort("" + (Byte) obj[13]) : null);
			pv.setStatusDescription(
					this.getInvoiceStatus(obj[13] != null ? Short.parseShort("" + (Byte) obj[13]) : (short) 0));
			pv.setTtcToLetter(obj[15] != null ? (String) obj[15] : null);
			pv.setcustomerName(obj[14] != null ? (String) obj[14] : null);
			proformas.add(pv);
		}
		return proformas;
	}
	

	public List<InvoiceVO> getInvoicesSearch(SearchInvoice searchInvoice) {
		List<Object[]> objects = new ArrayList<>();
		List<InvoiceVO> invoices = new ArrayList<InvoiceVO>();
		String sqlQuery = "";
		if (searchInvoice.getSearchText() != null && searchInvoice.getBeginDate() != null
				&& searchInvoice.getEndDate() != null) {
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			sqlQuery = " SELECT  I.INVOICE_ID,NULL,U.USER_ID, I.PROFORMA_ID,I.DESCRIPTION, I.TTC_TO_LETTER, I.NUMBER,I.REFERENCE, "
					+ "I.INVOICE_DATE, I.SALE_COND,I.TAX, I.DISCOUNT_PERC,I.COST_HT, I.COST_TAX, I.COST_TTC,I.STATUS, "
					+ "CONCAT_WS(' ', U.FIRST_NAME, U.LAST_NAME) NAME, CONCAT_WS(' ', V.FIRST_NAME, V.LAST_NAME) VNAME, I.PAYMENT_DATE "
					+ "FROM USERS U INNER JOIN INVOICE I ON (U.USER_ID = I.USER_ID) LEFT JOIN USERS V ON (I.VENDEUR = V.USER_ID) "
					+ "WHERE UPPER(U.FIRST_NAME) LIKE ? OR  UPPER(U.LAST_NAME) LIKE ? AND I.INVOICE_DATE BETWEEN ? AND ?"
					+ "UNION ALL "
					+ "SELECT  I.INVOICE_ID,C.COMPANY_ID,NULL,I.PROFORMA_ID,I.DESCRIPTION,I.TTC_TO_LETTER,I.NUMBER,I.REFERENCE, "
					+ "I.INVOICE_DATE, I.SALE_COND,I.TAX,I.DISCOUNT_PERC,I.COST_HT,I.COST_TAX, I.COST_TTC, I.STATUS, C.NAME, "
					+ "CONCAT_WS(' ', V.FIRST_NAME, V.LAST_NAME) VNAME , I.PAYMENT_DATE "
					+ "FROM COMPANY C INNER JOIN INVOICE I ON(C.COMPANY_ID = I.COMPANY_ID) LEFT JOIN USERS V ON (I.VENDEUR = V.USER_ID)"
					+ "WHERE UPPER( C.NAME) LIKE ? AND AND I.INVOICE_DATE BETWEEN ? AND ?";
			Query query = session.createSQLQuery(sqlQuery);

			query.setParameter(0, "%" + searchInvoice.getSearchText().toUpperCase() + "%");
			query.setParameter(1, "%" + searchInvoice.getSearchText().toUpperCase() + "%");
			query.setParameter(2, searchInvoice.getBeginDate());
			query.setParameter(3, searchInvoice.getEndDate());
			query.setParameter(4, "%" + searchInvoice.getSearchText().toUpperCase() + "%");
			query.setParameter(5, searchInvoice.getBeginDate());
			query.setParameter(6, searchInvoice.getEndDate());

			objects = query.list();
		}
		if (searchInvoice.getSearchText() == null && searchInvoice.getBeginDate() != null
				&& searchInvoice.getEndDate() != null) {
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			sqlQuery = " SELECT  I.INVOICE_ID,NULL,U.USER_ID, I.PROFORMA_ID,I.DESCRIPTION, I.TTC_TO_LETTER, I.NUMBER,I.REFERENCE, "
					+ "I.INVOICE_DATE, I.SALE_COND,I.TAX, I.DISCOUNT_PERC,I.COST_HT, I.COST_TAX, I.COST_TTC,I.STATUS, "
					+ "CONCAT_WS(' ', U.FIRST_NAME, U.LAST_NAME) NAME, CONCAT_WS(' ', V.FIRST_NAME, V.LAST_NAME) VNAME, I.PAYMENT_DATE  "
					+ "FROM USERS U INNER JOIN INVOICE I ON (U.USER_ID = I.USER_ID) LEFT JOIN USERS V ON (I.VENDEUR = V.USER_ID)  "
					+ "WHERE I.INVOICE_DATE BETWEEN ? AND ? " + "UNION ALL "
					+ "SELECT  I.INVOICE_ID,C.COMPANY_ID,NULL,I.PROFORMA_ID,I.DESCRIPTION,I.TTC_TO_LETTER,I.NUMBER,I.REFERENCE, "
					+ "I.INVOICE_DATE, I.SALE_COND,I.TAX,I.DISCOUNT_PERC,I.COST_HT,I.COST_TAX, I.COST_TTC, I.STATUS, C.NAME, "
					+ "CONCAT_WS(' ', V.FIRST_NAME, V.LAST_NAME) VNAME   , I.PAYMENT_DATE"
					+ "FROM COMPANY C INNER JOIN INVOICE I ON(C.COMPANY_ID = I.COMPANY_ID) LEFT JOIN USERS V ON (I.VENDEUR = V.USER_ID)   "
					+ "WHERE I.INVOICE_DATE BETWEEN ? AND ? ";
			Query query1 = session.createSQLQuery(sqlQuery);
			query1.setParameter(0, searchInvoice.getBeginDate());
			query1.setParameter(1, searchInvoice.getEndDate());
			query1.setParameter(2, searchInvoice.getBeginDate());
			query1.setParameter(3, searchInvoice.getEndDate());
			objects = query1.list();
		}
		if (searchInvoice.getSearchText() != null && searchInvoice.getBeginDate() == null
				&& searchInvoice.getEndDate() == null) {
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			sqlQuery = " SELECT  I.INVOICE_ID,NULL,U.USER_ID, I.PROFORMA_ID,I.DESCRIPTION, I.TTC_TO_LETTER, I.NUMBER,I.REFERENCE, "
					+ "I.INVOICE_DATE, I.SALE_COND,I.TAX, I.DISCOUNT_PERC,I.COST_HT, I.COST_TAX, I.COST_TTC,I.STATUS, "
					+ "CONCAT_WS(' ', U.FIRST_NAME, U.LAST_NAME) NAME, CONCAT_WS(' ', V.FIRST_NAME, V.LAST_NAME) VNAME , I.PAYMENT_DATE "
					+ "FROM USERS U INNER JOIN INVOICE I ON (U.USER_ID = I.USER_ID) LEFT JOIN USERS V ON (I.VENDEUR = V.USER_ID) "
					+ "WHERE UPPER(U.FIRST_NAME) LIKE ? OR  UPPER(U.LAST_NAME) LIKE ? " + "UNION ALL "
					+ "SELECT  I.INVOICE_ID,C.COMPANY_ID,NULL,I.PROFORMA_ID,I.DESCRIPTION,I.TTC_TO_LETTER,I.NUMBER,I.REFERENCE, "
					+ "I.INVOICE_DATE, I.SALE_COND,I.TAX,I.DISCOUNT_PERC,I.COST_HT,I.COST_TAX, I.COST_TTC, I.STATUS, C.NAME,"
					+ "CONCAT_WS(' ', V.FIRST_NAME, V.LAST_NAME) VNAME, I.PAYMENT_DATE "
					+ "FROM COMPANY C INNER JOIN INVOICE I ON(C.COMPANY_ID = I.COMPANY_ID) LEFT JOIN USERS V ON (I.VENDEUR = V.USER_ID) "
					+ "WHERE UPPER( C.NAME) LIKE ? ";
			Query query2 = session.createSQLQuery(sqlQuery);

			query2.setParameter(0, "%" + searchInvoice.getSearchText().toUpperCase() + "%");
			query2.setParameter(1, "%" + searchInvoice.getSearchText().toUpperCase() + "%");
			query2.setParameter(2, "%" + searchInvoice.getSearchText().toUpperCase() + "%");
			objects = query2.list();
		}

		for (Object[] obj : objects) {
			InvoiceVO iv = new InvoiceVO();
			iv.setInvoiceId(obj[0] != null ? new Long(obj[0].toString()) : null);
			iv.setCompanyId(obj[1] != null ? new Long(obj[1].toString()) : null);
			iv.setUserId(obj[2] != null ? new Long(obj[2].toString()) : null);
			iv.setProformaId(obj[3] != null ? new Long(obj[3].toString()) : null);
			iv.setDescription(obj[4] != null ? (String) obj[4] : null);
			iv.setTtcToLetter(obj[5] != null ? (String) obj[5] : null);
			iv.setNumber(obj[6] != null ? (String) obj[6] : null);
			iv.setReference(obj[7] != null ? (String) obj[7] : null);
			iv.setInvoiceDate(obj[8] != null ? (Date) obj[8] : null);
			iv.setSaleCond(obj[9] != null ? (String) obj[9] : null);
			iv.setTax(obj[10] != null ? new Double(obj[10].toString()) : null);
			iv.setDiscountPerc(obj[11] != null ? new Double(obj[11].toString()) : null);
			iv.setCostHt(obj[12] != null ? new Double(obj[12].toString()) : null);
			iv.setCostTax(obj[13] != null ? new Double(obj[13].toString()) : null);
			iv.setCostTtc(obj[14] != null ? new Double(obj[14].toString()) : null);
			iv.setStatus(obj[15] != null ? Short.parseShort("" + (Byte) obj[15]) : null);
			iv.setStatusDescription(
					this.getInvoiceStatus(obj[15] != null ? Short.parseShort("" + (Byte) obj[15]) : (short) 0));
			iv.setcustomerName(obj[16] != null ? (String) obj[16] : null);
			iv.setVendeurName(obj[17] != null ? (String) obj[17] : null);
			invoices.add(iv);
		}
		return invoices;
	}

	public InvoiceVO getInvoicesById(Long searchInvoice) {
		List<Object[]> objects = new ArrayList<>();
		InvoiceVO iv = new InvoiceVO();
		String sqlQuery = "";

		Session session = getHibernateTemplate().getSessionFactory().openSession();
		sqlQuery = " SELECT  I.INVOICE_ID,NULL,U.USER_ID, I.PROFORMA_ID,I.DESCRIPTION, I.TTC_TO_LETTER, I.NUMBER,I.REFERENCE, "
				+ "I.INVOICE_DATE, I.SALE_COND,I.TAX, I.DISCOUNT_PERC,I.COST_HT, I.COST_TAX, I.COST_TTC,I.STATUS, "
				+ "CONCAT_WS(' ', U.FIRST_NAME, U.LAST_NAME) NAME "
				+ "FROM USERS U INNER JOIN INVOICE I ON (U.USER_ID = I.USER_ID) " + "WHERE  I.INVOICE_ID =? "
				+ "UNION ALL "
				+ "SELECT  I.INVOICE_ID,C.COMPANY_ID,NULL,I.PROFORMA_ID,I.DESCRIPTION,I.TTC_TO_LETTER,I.NUMBER,I.REFERENCE, "
				+ "I.INVOICE_DATE, I.SALE_COND,I.TAX,I.DISCOUNT_PERC,I.COST_HT,I.COST_TAX, I.COST_TTC, I.STATUS, C.NAME "
				+ "FROM COMPANY C INNER JOIN INVOICE I ON(C.COMPANY_ID = I.COMPANY_ID) " + "WHERE  I.INVOICE_ID =? ";
		Query query = session.createSQLQuery(sqlQuery);

		query.setParameter(0, searchInvoice.longValue());
		query.setParameter(1, searchInvoice.longValue());
		objects = query.list();

		for (Object[] obj : objects) {
			iv = new InvoiceVO();
			iv.setInvoiceId(obj[0] != null ? new Long(obj[0].toString()) : null);
			iv.setCompanyId(obj[1] != null ? new Long(obj[1].toString()) : null);
			iv.setUserId(obj[2] != null ? new Long(obj[2].toString()) : null);
			iv.setProformaId(obj[3] != null ? new Long(obj[3].toString()) : null);
			iv.setDescription(obj[4] != null ? (String) obj[4] : null);
			iv.setTtcToLetter(obj[5] != null ? (String) obj[5] : null);
			iv.setNumber(obj[6] != null ? (String) obj[6] : null);
			iv.setReference(obj[7] != null ? (String) obj[7] : null);
			iv.setInvoiceDate(obj[8] != null ? (Date) obj[8] : null);
			iv.setSaleCond(obj[9] != null ? (String) obj[9] : null);
			iv.setTax(obj[10] != null ? new Double(obj[10].toString()) : null);
			iv.setDiscountPerc(obj[11] != null ? new Double(obj[11].toString()) : null);
			iv.setCostHt(obj[12] != null ? new Double(obj[12].toString()) : null);
			iv.setCostTax(obj[13] != null ? new Double(obj[13].toString()) : null);
			iv.setCostTtc(obj[14] != null ? new Double(obj[14].toString()) : null);
			iv.setStatus(obj[15] != null ? Short.parseShort("" + (Byte) obj[15]) : null);
			iv.setStatusDescription(
					this.getInvoiceStatus(obj[15] != null ? Short.parseShort("" + (Byte) obj[15]) : (short) 0));
			iv.setcustomerName(obj[16] != null ? (String) obj[16] : null);

		}
		return iv;
	}

	public List<StudentProjectPhaseVO> getProjectPhases(Long studentProjectId) {
		// TODO Auto-generated method stub
		List<StudentProjectPhaseVO> mvs = new ArrayList<StudentProjectPhaseVO>();
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();

			String sqlQuery = "SELECT SPTP.STUDENTS_PROJECTS_TOPICS_PHASES_ID, SPP.STUDENTS_PROJECTS_PHASES_ID, "
					+ "SPP.NAME, SPP.PERCENTAGE, SPP.ORDRE_EXECUTION  FROM  STUDENTS_PROJECTS_PHASES SPP "
					+ "LEFT OUTER JOIN STUDENTS_PROJECTS_TOPICS_PHASES SPTP ON "
					+ "(SPP.STUDENTS_PROJECTS_PHASES_ID= SPTP.STUDENT_PROJECT_PHASE_ID AND STUDENT_PROJECT_ID=?) "
					+ "ORDER BY SPP.ORDRE_EXECUTION ASC";

			Query query = session.createSQLQuery(sqlQuery);
			// query.setParameter(1, schoolYearId);
			query.setParameter(0, studentProjectId);

			List<Object[]> objects = query.list();

			for (Object[] obj : objects) {
				StudentProjectPhaseVO mv = new StudentProjectPhaseVO();
				mv.setStudentProjectTopicPhaseId(obj[0] == null ? null : new Long(obj[0].toString()));
				mv.setStudentProjectPhaseId(obj[1] == null ? null : new Long(obj[1].toString()));
				mv.setName((String) obj[2]);
				mv.setPercentage((int) obj[3]);
				mv.setOrdreExecution((int) obj[4]);
				mvs.add(mv);
			}
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return mvs;
		}

	}

	public List<StudentProjectPhaseVO> getProjectCollegePhases(Long studentProjectCollegeId, Long studentProjectId) {
		// TODO Auto-generated method stub
		List<StudentProjectPhaseVO> mvs = new ArrayList<StudentProjectPhaseVO>();
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();

			String sqlQuery = "SELECT SPTP.STUDENTS_PROJECTS_TOPICS_PHASES_ID, SPP.STUDENTS_PROJECTS_PHASES_ID, "
					+ "SPP.NAME, SPP.PERCENTAGE, SPP.ORDRE_EXECUTION,SPCP.STATUS, SPCP.STUDENTS_PROJECTS_COLLEGE_PHASE_ID  "
					+ "FROM  STUDENTS_PROJECTS_PHASES SPP " + "LEFT OUTER JOIN STUDENTS_PROJECTS_TOPICS_PHASES SPTP ON "
					+ "(SPP.STUDENTS_PROJECTS_PHASES_ID= SPTP.STUDENT_PROJECT_PHASE_ID AND STUDENT_PROJECT_ID=?) "
					+ "LEFT OUTER JOIN STUDENTS_PROJECTS_COLLEGE_PHASE SPCP ON "
					+ "(SPTP.STUDENTS_PROJECTS_TOPICS_PHASES_ID= SPCP.STUDENT_PROJECT_TOPIC_PHASE_ID AND SPCP.STUDENT_PROJECT_COLLEGE_ID=?) "
					+ "WHERE SPTP.STUDENTS_PROJECTS_TOPICS_PHASES_ID IS NOT NULL ORDER BY SPP.ORDRE_EXECUTION ASC";

			Query query = session.createSQLQuery(sqlQuery);
			query.setParameter(0, studentProjectId);
			query.setParameter(1, studentProjectCollegeId);

			List<Object[]> objects = query.list();

			for (Object[] obj : objects) {
				StudentProjectPhaseVO mv = new StudentProjectPhaseVO();
				mv.setStudentProjectTopicPhaseId(obj[0] == null ? null : new Long(obj[0].toString()));
				mv.setStudentProjectPhaseId(obj[1] == null ? null : new Long(obj[1].toString()));
				mv.setName((String) obj[2]);
				mv.setPercentage((int) obj[3]);
				mv.setOrdreExecution((int) obj[4]);
				mv.setStudentProjectCollegePhaseStatus(obj[6] == null ? false : true);
				mv.setStudentProjectCollegePhaseId(obj[6] == null ? null : new Long(obj[6].toString()));
				mvs.add(mv);
			}
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return mvs;
		}

	}

	public List<StudentProjectPhaseVO> getProjectCollegePhases(Long studentProjectId) {
		// TODO Auto-generated method stub
		List<StudentProjectPhaseVO> mvs = new ArrayList<StudentProjectPhaseVO>();
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();

			String sqlQuery = "SELECT SPTP.STUDENTS_PROJECTS_TOPICS_PHASES_ID, SPP.STUDENTS_PROJECTS_PHASES_ID, "
					+ "SPP.NAME, SPP.PERCENTAGE, SPP.ORDRE_EXECUTION,SPCP.STATUS, SPCP.STUDENTS_PROJECTS_COLLEGE_PHASE_ID  "
					+ "FROM  STUDENTS_PROJECTS_PHASES SPP " + "LEFT OUTER JOIN STUDENTS_PROJECTS_TOPICS_PHASES SPTP ON "
					+ "(SPP.STUDENTS_PROJECTS_PHASES_ID= SPTP.STUDENT_PROJECT_PHASE_ID AND STUDENT_PROJECT_ID=?) "
					+ "LEFT OUTER JOIN STUDENTS_PROJECTS_COLLEGE_PHASE SPCP ON "
					+ "(SPTP.STUDENTS_PROJECTS_TOPICS_PHASES_ID= SPCP.STUDENT_PROJECT_TOPIC_PHASE_ID) "
					+ "WHERE SPTP.STUDENTS_PROJECTS_TOPICS_PHASES_ID IS NOT NULL ORDER BY SPP.ORDRE_EXECUTION ASC";

			Query query = session.createSQLQuery(sqlQuery);
			query.setParameter(0, studentProjectId);

			List<Object[]> objects = query.list();

			for (Object[] obj : objects) {
				StudentProjectPhaseVO mv = new StudentProjectPhaseVO();
				mv.setStudentProjectTopicPhaseId(obj[0] == null ? null : new Long(obj[0].toString()));
				mv.setStudentProjectPhaseId(obj[1] == null ? null : new Long(obj[1].toString()));
				mv.setName((String) obj[2]);
				mv.setPercentage((int) obj[3]);
				mv.setOrdreExecution((int) obj[4]);
				mv.setStudentProjectCollegePhaseStatus(obj[6] == null ? false : true);
				mv.setStudentProjectCollegePhaseId(obj[6] == null ? null : new Long(obj[6].toString()));
				mvs.add(mv);
			}
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return mvs;
		}

	}

	public List<StudentProjectCategoryVO> getStudentProjectTopicsByCategory() {
		// TODO Auto-generated method stub
		List<StudentProjectCategoryVO> mvs = new ArrayList<StudentProjectCategoryVO>();
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();

			String sqlQuery = "SELECT SPC.STUDENTS_PROJECTS_CATEGORIES_ID AS CATEGORY_ID, SPC.NAME AS CATEGORY_NAME, SPC.CATEGORY_ORDER AS CATEGORY_ORDER, "
					+ "SP.STUDENTS_PROJECTS_ID AS PROJECT_ID, SP.NAME AS PROJECT_NAME, SP.DESCRIPTION AS PROJECT_DESCRIPTION, SP.DESCRIPTION_DOCUMENT AS PROJECT_DOCUMENT "
					+ "FROM STUDENTS_PROJECTS_CATEGORIES SPC "
					+ "LEFT JOIN STUDENTS_PROJECTS SP ON (SPC.STUDENTS_PROJECTS_CATEGORIES_ID = SP.STUDENTS_PROJECTS_CATEGORIES_ID) "
					+ "ORDER BY SPC.CATEGORY_ORDER";

			Query query = session.createSQLQuery(sqlQuery);
			// query.setParameter(0, studentProjectId);

			List<Object[]> objects = query.list();

			for (Object[] obj : objects) {
				StudentProjectCategoryVO mv = new StudentProjectCategoryVO();
				mv.setProjectCategoryId(obj[0] == null ? null : new Long(obj[0].toString()));
				mv.setProjectCategoryName((String) obj[1]);
				mv.setProjectCategoryOrder((int) obj[2]);
				mv.setProjectId(obj[3] == null ? null : new Long(obj[3].toString()));
				mv.setProjectName((String) obj[4]);
				mv.setProjectDescription((String) obj[5]);
				mv.setProjectDescriptionDocument((String) obj[6]);
				mvs.add(mv);
			}
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return mvs;
		}

	}

	public List<StudentProjectStudentVO> getProjectCollegeStudents(Long studentProjectId) {
		// TODO Auto-generated method stub
		List<StudentProjectStudentVO> mvs = new ArrayList<StudentProjectStudentVO>();
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();

			String sqlQuery = "SELECT SPC.STUDENTS_PROJECTS_COLLEGE_ID, SPC.NAME AS PROJECT_COLLEGE_NAME, SPC.START_DATE AS PROJECT_COLLEGE_START_DATE, "
					+ "SPC.END_DATE AS PROJECT_COLLEGE_END_DATE, SPC.COLLEGE_ID AS COLLEGE_ID, SP.STUDENTS_PROJECTS_ID AS PROJECT_ID, "
					+ "U.USER_ID AS USER_ID, CONCAT_WS(' ', U.FIRST_NAME, U.LAST_NAME) AS STUDENT_NAME, U.E_MAIL AS STUDENT_EMAIL, U.SEX AS STUDENT_SEX, "
					+ "LV.NAME AS LEVEL, SY.NAME AS SCHOOLYEAR, U.PHONE, PR.NAME" + "FROM STUDENTS_PROJECTS_COLLEGE SPC "
					+ "LEFT JOIN STUDENTS_PROJECTS SP ON (SPC.STUDENT_PROJECT_ID = SP.STUDENTS_PROJECTS_ID) "
					+ "LEFT JOIN USERS U ON (SPC.STUDENTS_PROJECTS_COLLEGE_ID = U.STUDENTS_PROJECTS_COLLEGE_ID ) "
					+ "INNER JOIN STUDENT ST ON (U.USER_ID = ST.USER_ID) "
					+ "INNER JOIN SENROLLMENT SE ON (SE.STUDENT_ID = ST.STUDENT_ID) "
					+ "INNER JOIN SCHOOLYEAR SY ON (SE.SCHOOLYEAR_ID = SY.SCHOOLYEAR_ID) "
					+ "INNER JOIN CLASS CL ON (SE.CLASS_ID = CL.CLASS_ID) "
					+ "INNER JOIN LEVELS LV ON (CL.LEVEL_ID = LV.LEVEL_ID) "
					+ "LEFT JOIN STUDENTS_PROJECTS_PROMOTION PR ON(PR.STUDENTS_PROJECTS_PROMOTION_ID = SPC.STUDENTS_PROJECTS_PROMOTION_ID) "
					+ "WHERE SPC.STUDENT_PROJECT_ID=? AND SUBSTR(SY.NAME, 6, 4)=YEAR(CURDATE()) GROUP BY U.USER_ID "
					+ "ORDER BY SPC.STUDENTS_PROJECTS_COLLEGE_ID ASC";

			Query query = session.createSQLQuery(sqlQuery);
			// query.setParameter(1, schoolYearId);
			query.setParameter(0, studentProjectId);

			List<Object[]> objects = query.list();

			for (Object[] obj : objects) {
				StudentProjectStudentVO mv = new StudentProjectStudentVO();
				mv.setProjectCollegeId(obj[0] == null ? null : new Long(obj[0].toString()));
				mv.setProjectCollegeName((String) obj[1]);
				mv.setProjectCollegeStartDate((Date) obj[2]);
				mv.setProjectCollegeEndDate((Date) obj[3]);
				mv.setCollegeId(obj[4] == null ? null : new Long(obj[4].toString()));
				mv.setProjectId(obj[5] == null ? null : new Long(obj[5].toString()));
				mv.setUserId(obj[6] == null ? null : new Long(obj[6].toString()));
				mv.setStudentName((String) obj[7]);
				mv.setStudentEmail((String) obj[8]);
				mv.setStudentSex((Character) obj[9]);
				mv.setStudentLevel((String) obj[10]);
				mv.setStudentCurrentSchoolYear((String) obj[11]);
				mv.setStudentPhone((String) obj[12]);
				mv.setStudentProjectPromotion( (String) obj[13]);
				mvs.add(mv);
			}
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return mvs;
		}
	}

	
	public List<StudentProjectStudentVO> getProjectCollegeStudents(Long studentProjectCollegeId,
			Long studentProjectId) {
		// TODO Auto-generated method stub
		List<StudentProjectStudentVO> mvs = new ArrayList<StudentProjectStudentVO>();
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();

			/*
			String sqlQuery = "SELECT SPC.STUDENTS_PROJECTS_COLLEGE_ID, SPC.NAME AS PROJECT_COLLEGE_NAME, SPC.START_DATE AS PROJECT_COLLEGE_START_DATE, "
					+ "SPC.END_DATE AS PROJECT_COLLEGE_END_DATE, SPC.COLLEGE_ID AS COLLEGE_ID, SP.STUDENTS_PROJECTS_ID AS PROJECT_ID, "
					+ "U.USER_ID AS USER_ID, CONCAT_WS(' ', U.FIRST_NAME, U.LAST_NAME) AS STUDENT_NAME, U.E_MAIL AS STUDENT_EMAIL, U.SEX AS STUDENT_SEX, "
					+ "LV.NAME AS LEVEL, SY.NAME AS SCHOOLYEAR,  U.PHONE, PR.NAME " + "FROM STUDENTS_PROJECTS_COLLEGE SPC "
					+ "LEFT JOIN STUDENTS_PROJECTS SP ON (SPC.STUDENT_PROJECT_ID = SP.STUDENTS_PROJECTS_ID) "
				
					+ "LEFT JOIN STUDENTS_PROJECTS_COLLEGE_TEAM SPCT ON (SPC.STUDENTS_PROJECTS_COLLEGE_ID = SPCT.STUDENTS_PROJECTS_COLLEGE_ID AND SPCT.STATUS = 1) "
					+ "LEFT JOIN STUDENT ST ON (SPCT.STUDENT_ID = ST.STUDENT_ID) "
					+ "INNER JOIN USERS U ON (ST.USER_ID = U.USER_ID)"
					+ "INNER JOIN SENROLLMENT SE ON (SE.STUDENT_ID = ST.STUDENT_ID) "
					+ "INNER JOIN SCHOOLYEAR SY ON (SE.SCHOOLYEAR_ID = SY.SCHOOLYEAR_ID) "
					+ "INNER JOIN CLASS CL ON (SE.CLASS_ID = CL.CLASS_ID) "
					+ "INNER JOIN LEVELS LV ON (CL.LEVEL_ID = LV.LEVEL_ID) " 
					+ "LEFT JOIN STUDENTS_PROJECTS_PROMOTION PR ON(PR.STUDENTS_PROJECTS_PROMOTION_ID = SPC.STUDENTS_PROJECTS_PROMOTION_ID) "
					+ "WHERE SPC.STUDENT_PROJECT_ID=?  "
					+ "AND SPC.STUDENTS_PROJECTS_COLLEGE_ID=? "
					+ "GROUP BY U.USER_ID " 
					+ "ORDER BY SPC.STUDENTS_PROJECTS_COLLEGE_ID ASC";
					
					*/
			
			String sqlQuery = "SELECT " 
				    + "SPC.STUDENTS_PROJECTS_COLLEGE_ID, " 
				    + "SPC.NAME AS PROJECT_COLLEGE_NAME, " 
				    + "SPC.START_DATE AS PROJECT_COLLEGE_START_DATE, " 
				    + "SPC.END_DATE AS PROJECT_COLLEGE_END_DATE, " 
				    + "SPC.COLLEGE_ID AS COLLEGE_ID, " 
				    + "SP.STUDENTS_PROJECTS_ID AS PROJECT_ID, " 
				    + "U.USER_ID AS USER_ID, " 
				    + "CONCAT_WS(' ', U.FIRST_NAME, U.LAST_NAME) AS STUDENT_NAME, " 
				    + "U.E_MAIL AS STUDENT_EMAIL, " 
				    + "U.SEX AS STUDENT_SEX, " 
				    + "MAX(LV.NAME) AS LEVEL, " 
				    + "MAX(SY.NAME) AS SCHOOLYEAR, "  
				    + "MAX(U.PHONE) AS PHONE, " 
				    + "MAX(PR.NAME) AS PROMOTION_NAME " 
				    + "FROM STUDENTS_PROJECTS_COLLEGE SPC " 
				    + "LEFT JOIN STUDENTS_PROJECTS SP ON SPC.STUDENT_PROJECT_ID = SP.STUDENTS_PROJECTS_ID " 
				    + "LEFT JOIN STUDENTS_PROJECTS_COLLEGE_TEAM SPCT ON SPC.STUDENTS_PROJECTS_COLLEGE_ID = SPCT.STUDENTS_PROJECTS_COLLEGE_ID " 
				    + "AND SPCT.STATUS = 1 " 
				    + "LEFT JOIN STUDENT ST ON SPCT.STUDENT_ID = ST.STUDENT_ID " 
				    + "INNER JOIN USERS U ON ST.USER_ID = U.USER_ID " 
				    + "INNER JOIN SENROLLMENT SE ON SE.STUDENT_ID = ST.STUDENT_ID " 
				    + "INNER JOIN SCHOOLYEAR SY ON SE.SCHOOLYEAR_ID = SY.SCHOOLYEAR_ID " 
				    + "INNER JOIN CLASS CL ON SE.CLASS_ID = CL.CLASS_ID " 
				    + "INNER JOIN LEVELS LV ON CL.LEVEL_ID = LV.LEVEL_ID " 
				    + "LEFT JOIN STUDENTS_PROJECTS_PROMOTION PR ON PR.STUDENTS_PROJECTS_PROMOTION_ID = SPC.STUDENTS_PROJECTS_PROMOTION_ID " 
				    + "WHERE SPC.STUDENT_PROJECT_ID = ? "  
				    + "AND SPC.STUDENTS_PROJECTS_COLLEGE_ID = ? " 
				    + "GROUP BY SPC.STUDENTS_PROJECTS_COLLEGE_ID, " 
				    + "SPC.NAME, " 
				    + "SPC.START_DATE, " 
				    + "SPC.END_DATE, " 
				    + "SPC.COLLEGE_ID, " 
				    + "SP.STUDENTS_PROJECTS_ID, " 
				    + "U.USER_ID, " 
				    + "U.FIRST_NAME, " 
				    + "U.LAST_NAME, " 
				    + "U.E_MAIL, " 
				    + "U.SEX " 
				    + "ORDER BY SPC.STUDENTS_PROJECTS_COLLEGE_ID ASC;";

			Query query = session.createSQLQuery(sqlQuery);
			query.setParameter(0, studentProjectId);
			query.setParameter(1, studentProjectCollegeId);

			List<Object[]> objects = query.list();

			for (Object[] obj : objects) {
				StudentProjectStudentVO mv = new StudentProjectStudentVO();
				mv.setProjectCollegeId(obj[0] == null ? null : new Long(obj[0].toString()));
				mv.setProjectCollegeName((String) obj[1]);
				mv.setProjectCollegeStartDate((Date) obj[2]);
				mv.setProjectCollegeEndDate((Date) obj[3]);
				mv.setCollegeId(obj[4] == null ? null : new Long(obj[4].toString()));
				mv.setProjectId(obj[5] == null ? null : new Long(obj[5].toString()));
				mv.setUserId(obj[6] == null ? null : new Long(obj[6].toString()));
				mv.setStudentName((String) obj[7]);
				mv.setStudentEmail((String) obj[8]);
				mv.setStudentSex((Character) obj[9]);
				mv.setStudentLevel((String) obj[10]);
				mv.setStudentCurrentSchoolYear((String) obj[11]);
				mv.setStudentPhone((String) obj[12]);
				mv.setStudentProjectPromotion( (String) obj[13]);
				mvs.add(mv);
			}
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return mvs;
		}
	}

	public int getTotalPercentagePhaseOK(Long studentProjectCollegeId, Long studentProjectId) {
		// TODO Auto-generated method stub
		int totalPercentagePhaseOK = 0;
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();

			String sqlQuery = "SELECT SUM(SPP.PERCENTAGE) AS TOTAL_PERCENTAGE  " + "FROM  STUDENTS_PROJECTS_PHASES SPP "
					+ "LEFT OUTER JOIN STUDENTS_PROJECTS_TOPICS_PHASES SPTP ON "
					+ "(SPP.STUDENTS_PROJECTS_PHASES_ID= SPTP.STUDENT_PROJECT_PHASE_ID AND STUDENT_PROJECT_ID=?) "
					+ "LEFT OUTER JOIN STUDENTS_PROJECTS_COLLEGE_PHASE SPCP ON "
					+ "(SPTP.STUDENTS_PROJECTS_TOPICS_PHASES_ID= SPCP.STUDENT_PROJECT_TOPIC_PHASE_ID AND SPCP.STUDENT_PROJECT_COLLEGE_ID=?) "
					+ "WHERE SPTP.STUDENTS_PROJECTS_TOPICS_PHASES_ID IS NOT NULL "
					+ "AND SPCP.STUDENTS_PROJECTS_COLLEGE_PHASE_ID IS NOT NULL  ORDER BY SPP.ORDRE_EXECUTION ASC";

			Query query = session.createSQLQuery(sqlQuery);
			query.setParameter(0, studentProjectId);
			query.setParameter(1, studentProjectCollegeId);

			List<Object> objects = query.list();

			if(objects.get(0) != null) {
				totalPercentagePhaseOK = Integer.parseInt(objects.get(0).toString());
			}

			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return totalPercentagePhaseOK;
		}

	}

	@Override
	public List<StudentProjectCollege> getProjectCollegeByTopicId(Long topicId) {
		// TODO Auto-generated method stub
		List<StudentProjectCollege> mvs = new ArrayList<StudentProjectCollege>();
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();

			String sqlQuery = "SELECT SPC.STUDENTS_PROJECTS_COLLEGE_ID, SPC.NAME FROM STUDENTS_PROJECTS_COLLEGE SPC "
					+ "INNER JOIN STUDENTS_PROJECTS SP ON (SPC.STUDENT_PROJECT_ID = SP.STUDENTS_PROJECTS_ID AND SPC.STUDENT_PROJECT_ID=?) "
					+ "WHERE SPC.STATUS = 1";

			Query query = session.createSQLQuery(sqlQuery);
			// query.setParameter(1, schoolYearId);
			query.setParameter(0, topicId);

			List<Object[]> objects = query.list();

			for (Object[] obj : objects) {
				StudentProjectCollege mv = new StudentProjectCollege();
				mv.setId(obj[0] == null ? null : new Long(obj[0].toString()));
				/*
				 * mv.setCode((String) obj[1]); mv.setName((String) obj[2]);
				 */
				mvs.add(mv);
			}
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return mvs;
		}

	}

	@Override
	public List<StudentProjectCollege> getProjectCollegeByTopicIdAndCodeCycle(Long topicId, String codeCycle) {
		// TODO Auto-generated method stub
		List<StudentProjectCollege> mvs = new ArrayList<StudentProjectCollege>();
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();

			String sqlQuery = "SELECT SPC.STUDENTS_PROJECTS_COLLEGE_ID, SPC.NAME FROM STUDENTS_PROJECTS_COLLEGE SPC " + 
					"INNER JOIN STUDENTS_PROJECTS SP ON (SPC.STUDENT_PROJECT_ID = SP.STUDENTS_PROJECTS_ID AND SPC.STUDENT_PROJECT_ID=?) " + 
					"INNER JOIN COLLEGE CLG ON (SPC.COLLEGE_ID = CLG.COLLEGE_ID) " + 
					"INNER JOIN CYCLE CCL ON (CLG.CYCLE_ID = CCL.CYCLE_ID) " + 
					"WHERE SPC.STATUS = 1 AND CCL.CODE = ?";

			Query query = session.createSQLQuery(sqlQuery);
			query.setParameter(0, topicId);
			query.setParameter(1, codeCycle);

			List<Object[]> objects = query.list();

			for (Object[] obj : objects) {
				StudentProjectCollege mv = new StudentProjectCollege();
				mv.setId(obj[0] == null ? null : new Long(obj[0].toString()));
				/*
				 * mv.setCode((String) obj[1]); mv.setName((String) obj[2]);
				 */
				mvs.add(mv);
			}
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return mvs;
		}

	}

	@Override
	public List<StudentProjectCollege> searchStudentProjects(String searchText) {
		// TODO Auto-generated method stub
		if (searchText == null) {
			return null;
		} else {
			Long collegeId = 0L;
			Long studentProjectId = 0L;
			if (searchText.contains("|")) {
				String[] strs = searchText.split("\\|");
				try {
					collegeId = Long.parseLong(strs[0]);
				} catch (NumberFormatException e) {
					collegeId = 0L;
				}
				try {
					studentProjectId = Long.parseLong(strs[1]);
				} catch (NumberFormatException e) {
					studentProjectId = 0L;
				}
				if (strs.length > 2) {
					searchText = strs[2];
				} else {
					searchText = "";
				}
			}
			
			DetachedCriteria crit = DetachedCriteria.forClass(StudentProjectCollege.class, "studentProjectCollege");
			
			Criterion c1 = Restrictions.like("studentProjectCollege.name", "%" + searchText.trim().toLowerCase() + "%").ignoreCase();
			Criterion c2 = Restrictions.like("teacher.firstName", "%" + searchText.trim().toLowerCase() + "%")
					.ignoreCase();
			Criterion c3 = Restrictions.like("teacher.lastName", "%" + searchText.trim().toLowerCase() + "%")
					.ignoreCase();

			if (searchText != null && !searchText.trim().equals("") && !searchText.equals("undefined")) {
				crit.createAlias("studentProjectCollege.responsable", "teacher");
				//crit.createAlias("studentProjectCollege.name", "name");
				crit.add(Restrictions.or(c1, c2, c3));
			}

			if (collegeId > 0) {
				crit.createAlias("studentProjectCollege.college", "college");
				Criterion c8 = Restrictions.eq("college.id", collegeId);
				crit.add(Restrictions.and(c8));
			}

			if (studentProjectId > 0) {
				crit.createAlias("studentProjectCollege.studentProject", "studentProject");
				Criterion c9 = Restrictions.eq("studentProject.id", studentProjectId);
				crit.add(Restrictions.and(c9));
			}
			return (List<StudentProjectCollege>) getHibernateTemplate().findByCriteria(crit);
		}

	}

	@Override
	public List<SubjectInvoiceVO> getUserSubjects(Long userId) {
		// TODO Auto-generated method stub
		List<SubjectInvoiceVO> mvs = new ArrayList<SubjectInvoiceVO>();
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();

			String sqlQuery = "SELECT US.USER_SUBJECT_ID, S.CODE, S.NAME, IC.NAME AS INFORMATION_CHANNEL , US.USER_ID, US.SUBJECT_ID, "
					+ "US.VISIT_DATE "
					+ "FROM USER_SUBJECT US " + "INNER JOIN SUBJECT S ON (US.SUBJECT_ID = S.SUBJECT_ID) "
					+ "LEFT JOIN INFORMATION_CHANNEL IC ON (US.INFORMATION_CHANNEL_ID = IC.INFORMATION_CHANNEL_ID) "
					+ "WHERE US.USER_ID=?";

			Query query = session.createSQLQuery(sqlQuery);
			// query.setParameter(1, schoolYearId);
			query.setParameter(0, userId);

			List<Object[]> objects = query.list();

			for (Object[] obj : objects) {
				SubjectInvoiceVO mv = new SubjectInvoiceVO();
				mv.setId(obj[0] == null ? null : new Long(obj[0].toString()));
				mv.setCode((String) obj[1]);
				mv.setName((String) obj[2]);
				mv.setInformationChannel((String) obj[3]);
				mv.setVisitDate(this.getDateValue(obj[6]));
				mvs.add(mv);
			}
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return mvs;
		}

	}

	@Override
	public List<YearData> getYearTuition(Long id) {
		// TODO Auto-generated method stub
		// TODO Auto-generated method stub
		List<YearData> yds = new ArrayList<YearData>();
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();

			String sqlQuery = "SELECT SY.SCHOOLYEAR_ID, SY.NAME AS YEAR, SUM(T.AMOUNT) AMOUNT_DUE, SUM(CASE WHEN P.AMOUNT IS NULL THEN 0 ELSE P.AMOUNT END) AMOUNT_PAID, "
					+ "SUM(CASE WHEN P.REBATE IS NULL THEN 0 ELSE P.REBATE END) REMISE  "
					+ "FROM TUITION T INNER JOIN TUITION_TYPE TT ON (TT.TUITION_TYPE_ID = T.TUITION_TYPE_ID)  "
					+ "INNER JOIN SCHOOLYEAR SY ON (T.SCHOOLYEAR_ID=SY.SCHOOLYEAR_ID)  "
					+ "INNER JOIN STUDENT_TUITION ST ON ( T.TUITION_ID =ST.TUITION_ID) "
					+ "INNER JOIN SENROLLMENT PS ON (PS.STUDENT_ID = ST.STUDENT_ID AND SY.SCHOOLYEAR_ID =PS.SCHOOLYEAR_ID )  "
					+ "INNER JOIN CLASS C ON (C.CLASS_ID = PS.CLASS_ID) "
					+ "LEFT OUTER JOIN ( SELECT SUM(AMOUNT) AMOUNT, SUM(REBATE) REBATE,  STUDENT_TUITION_ID  "
					+ "FROM PAYMENT GROUP BY STUDENT_TUITION_ID) P ON (ST.STUDENT_TUITION_ID = P.STUDENT_TUITION_ID ) "
					+ "GROUP BY  SY.SCHOOLYEAR_ID,SY.NAME  ORDER BY SY.NAME DESC";

			if (id > 0) {
				sqlQuery = "SELECT SY.SCHOOLYEAR_ID, SY.NAME AS YEAR, SUM(T.AMOUNT) AMOUNT_DUE, SUM(CASE WHEN P.AMOUNT IS NULL THEN 0 ELSE P.AMOUNT END) AMOUNT_PAID, "
						+ "SUM(CASE WHEN P.REBATE IS NULL THEN 0 ELSE P.REBATE END) REMISE  "
						+ "FROM TUITION T INNER JOIN TUITION_TYPE TT ON (TT.TUITION_TYPE_ID = T.TUITION_TYPE_ID)  "
						+ "INNER JOIN SCHOOLYEAR SY ON (T.SCHOOLYEAR_ID=SY.SCHOOLYEAR_ID)  "
						+ "INNER JOIN STUDENT_TUITION ST ON ( T.TUITION_ID =ST.TUITION_ID) "
						+ "INNER JOIN SENROLLMENT PS ON (PS.STUDENT_ID = ST.STUDENT_ID AND SY.SCHOOLYEAR_ID =PS.SCHOOLYEAR_ID )  "
						+ "INNER JOIN CLASS C ON (C.CLASS_ID = PS.CLASS_ID) "
						+ "LEFT OUTER JOIN ( SELECT SUM(AMOUNT) AMOUNT, SUM(REBATE) REBATE,  STUDENT_TUITION_ID  "
						+ "FROM PAYMENT GROUP BY STUDENT_TUITION_ID) P ON (ST.STUDENT_TUITION_ID = P.STUDENT_TUITION_ID ) "
						+ "WHERE ST.STUDENT_ID=? " + "GROUP BY  SY.SCHOOLYEAR_ID,SY.NAME ORDER BY SY.NAME DESC";
			}

			Query query = session.createSQLQuery(sqlQuery);
			if (id > 0) {
				query.setParameter(0, id);
			}

			List<Object[]> objects = query.list();

			for (Object[] obj : objects) {
				YearData yd = new YearData();
				SchoolYear sy = new SchoolYear();
				sy.setId(new Long(obj[0].toString()));
				sy.setYear((String) obj[1]);
				yd.setYear(sy);

				yd.setDim1(obj[2] == null ? 0.0 : new Double(obj[2].toString()));
				yd.setDim2(obj[3] == null ? 0.0 : new Double(obj[3].toString()));
				yd.setDim3(obj[4] == null ? 0.0 : new Double(obj[4].toString()));
				yd.setDim4(yd.getDim1() - yd.getDim2() - yd.getDim3());
				yds.add(yd);
			}
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return yds;
		}
	}

	@Override
	public List<YearData> getYearMarks(Long id) {
		// TODO Auto-generated method stub
		// TODO Auto-generated method stub
		List<YearData> yds = new ArrayList<YearData>();
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();

			String sqlQuery = "SELECT SY.SCHOOLYEAR_ID,SY.NAME,  COUNT(*) MC, MIN(MARK*20/M.MAX_MARK) MINM,"
					+ "MAX(MARK*20/M.MAX_MARK) MAXM, AVG(MARK*20/M.MAX_MARK) MOYM  "
					+ "FROM STUDENT S,SENROLLMENT SE, MARK M, SCHOOLYEAR SY, EXAM E  "
					+ "WHERE S.STUDENT_ID = SE.STUDENT_ID  " + "AND E.EXAM_ID = M.EXAM_ID "
					+ "AND SE.ENROLLMENT_ID=M.ENROLLMENT_ID " + "AND SY.SCHOOLYEAR_ID=SE.SCHOOLYEAR_ID  "
					+ "AND S.STUDENT_ID =?  " + "GROUP BY SY.SCHOOLYEAR_ID,SY.NAME " + "ORDER BY   SY.NAME    DESC ";

			Query query = session.createSQLQuery(sqlQuery);

			query.setParameter(0, id);

			List<Object[]> objects = query.list();

			for (Object[] obj : objects) {
				YearData yd = new YearData();
				SchoolYear sy = new SchoolYear();
				sy.setId(new Long(obj[0].toString()));
				sy.setYear((String) obj[1]);
				yd.setYear(sy);

				yd.setDim1(obj[2] == null ? 0.0 : new Double(obj[2].toString()));
				yd.setDim2(obj[3] == null ? 0.0 : new Double(obj[3].toString()));
				yd.setDim3(obj[4] == null ? 0.0 : new Double(obj[4].toString()));
				yd.setDim4(obj[5] == null ? 0.0 : new Double(obj[5].toString()));
				yds.add(yd);
			}
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return yds;
		}
	}

	@Override
	public List<YearData> getYearAttendance(Long id) {
		// TODO Auto-generated method stub
		// TODO Auto-generated method stub
		List<YearData> yds = new ArrayList<YearData>();
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();

			String sqlQuery = "SELECT SY.SCHOOLYEAR_ID, SY.NAME, COUNT(*) SCCT FROM SCHOOLING SC, SCHOOLYEAR SY "
					+ "WHERE SY.SCHOOLYEAR_ID = SC.SCHOOLYEAR_ID " + "AND SC.STUDENT_ID=? "
					+ "GROUP BY SY.SCHOOLYEAR_ID, SY.NAME " + "ORDER BY SY.NAME DESC";

			Query query = session.createSQLQuery(sqlQuery);

			query.setParameter(0, id);

			List<Object[]> objects = query.list();

			for (Object[] obj : objects) {
				YearData yd = new YearData();
				SchoolYear sy = new SchoolYear();
				sy.setId(new Long(obj[0].toString()));
				sy.setYear((String) obj[1]);
				yd.setYear(sy);

				yd.setDim1(obj[2] == null ? 0.0 : new Double(obj[2].toString()));
				yds.add(yd);
			}
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return yds;
		}
	}

	public List<TuitionView> getTuitionCommitment(Long studentTuitionId) {
		// TODO Auto-generated method stub
		List<TuitionView> mvs = new ArrayList<TuitionView>();
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();

			String sqlQuery = "SELECT ST.STUDENT_TUITION_ID, STU.STUDENT_ID, T.TUITION_ID, TT.NAME, PC.AMOUNT, PC.PAYMENT_COMMITMENT_ID "
					+ "FROM PAYMENT_COMMITMENT PC "
					+ "INNER JOIN STUDENT_TUITION ST ON (PC.STUDENT_TUITION_ID = ST.STUDENT_TUITION_ID) "
					+ "INNER JOIN TUITION T ON (ST.TUITION_ID = T.TUITION_ID) "
					+ "INNER JOIN TUITION_TYPE TT ON (T.TUITION_TYPE_ID = TT.TUITION_TYPE_ID) "
					+ "INNER JOIN STUDENT STU ON (ST.STUDENT_ID = STU.STUDENT_ID) "
					+ "WHERE PC.STUDENT_TUITION_ID=? AND PC.STATUS=0";

			Query query = session.createSQLQuery(sqlQuery);
			query.setParameter(0, studentTuitionId);

			List<Object[]> objects = query.list();

			for (Object[] obj : objects) {
				TuitionView mv = new TuitionView();
				mv.setStudentTuitionId(obj[0] == null ? null : new Long(obj[0].toString()));
				mv.setStudentId(obj[1] == null ? null : new Long(obj[1].toString()));
				mv.setTuitionId(new Long(obj[2].toString()));
				mv.setName((String) obj[3]);
				mv.setAmount(obj[4] == null ? 0.0 : new Double(obj[4].toString()));
				mv.setPaymentCommitmentId(obj[5] == null ? null : new Long(obj[5].toString()));
				mvs.add(mv);
			}
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return mvs;
		}

	}

	/* Liste des engagements d'une tranche avec les paiements de ces engagements */
	public List<PaymentCommitmentVO> getCommitmentPayment(Long studentTuitionId) {
		// TODO Auto-generated method stub
		List<PaymentCommitmentVO> paymentCommitments = new ArrayList<PaymentCommitmentVO>();
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();

			String sqlQuery = "SELECT PC.PAYMENT_COMMITMENT_ID, " + 
					"SUM(CASE WHEN P.AMOUNT IS NULL THEN 0 ELSE P.AMOUNT END) AMOUNT_PAID, " + 
					"SUM(CASE WHEN P.REBATE IS NULL THEN 0 ELSE P.REBATE END) REBATE " + 
					"FROM PAYMENT_COMMITMENT PC " + 
					"INNER JOIN STUDENT_TUITION ST ON (PC.STUDENT_TUITION_ID = ST.STUDENT_TUITION_ID) " + 
					"LEFT OUTER JOIN PAYMENT P ON (P.PAYMENT_COMMITMENT_ID = PC.PAYMENT_COMMITMENT_ID) " + 
					"WHERE PC.STUDENT_TUITION_ID = ? " + 
					"GROUP BY PC.PAYMENT_COMMITMENT_ID " + 
					"ORDER BY PC.DUE_DATE ASC";

			Query query = session.createSQLQuery(sqlQuery);
			query.setParameter(0, studentTuitionId);

			List<Object[]> objects = query.list();

			for (Object[] obj : objects) {
				PaymentCommitmentVO paymentCommitmentVO = new PaymentCommitmentVO();
				Long paymentCommitmentId = obj[0] == null ? null : new Long(obj[0].toString());
				paymentCommitmentVO.setPaid(obj[1] == null ? 0.0 : new Double(obj[1].toString()));
				paymentCommitmentVO.setRebate(obj[2] == null ? 0.0 : new Double(obj[2].toString()));
				try {
					PaymentCommitment paymentCommitment = (PaymentCommitment) this.getById(PaymentCommitment.class, paymentCommitmentId);
					paymentCommitmentVO.setPaymentCommitment(paymentCommitment);
					paymentCommitmentVO.setBalance(paymentCommitmentVO.getPaymentCommitment().getAmount() - paymentCommitmentVO.getPaid());
				} catch(Exception e) {
					e.printStackTrace();
				}
				paymentCommitments.add(paymentCommitmentVO);
			}
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return paymentCommitments;
		}

	}
	
	/* Somme des montants des engagements actifs sur une tranche de paiement */
	public Double getSumAmountCommitmentPaymentActiveByStudentTuition(Long studentTuitionId) {
		Double sumAmount = 0.0;
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();

			String sqlQuery = "SELECT SUM(PC.AMOUNT) FROM PAYMENT_COMMITMENT PC " + 
						"INNER JOIN STUDENT_TUITION ST ON (PC.STUDENT_TUITION_ID = ST.STUDENT_TUITION_ID) " + 
						"WHERE PC.STUDENT_TUITION_ID = ? AND PC.ENABLE = 1";

			Query query = session.createSQLQuery(sqlQuery);
			query.setParameter(0, studentTuitionId);

			//List<Object[]> objects = query.list();
			List<Object> objects = query.list();

			if(objects.get(0) != null) {
				sumAmount = new Double(objects.get(0).toString());
			}
			
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return sumAmount;
		}
	}
	
	/* Somme des remises effectuées sur une tranche de paiement */
	public Double getSumAmountRebateStudentTuition(Long studentTuitionId) {
		Double sumRebate = 0.0;
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();

			String sqlQuery = "SELECT SUM(P.REBATE) FROM PAYMENT P " + 
					"INNER JOIN STUDENT_TUITION ST ON (P.STUDENT_TUITION_ID = ST.STUDENT_TUITION_ID) " + 
					"WHERE ST.STUDENT_TUITION_ID = ?";

			Query query = session.createSQLQuery(sqlQuery);
			query.setParameter(0, studentTuitionId);

			List<Object> objects = query.list();

			if(objects.get(0) != null) {
				sumRebate = new Double(objects.get(0).toString());
			}
			
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return sumRebate;
		}
	}

	public List<TuitionView> getTuitionCommitmentNew(Long studentTuitionId) {
		// TODO Auto-generated method stub
		List<TuitionView> mvs = new ArrayList<TuitionView>();
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();

			String sqlQuery = "SELECT ST.STUDENT_TUITION_ID, ST.STUDENT_ID, PCMT.PAYMENT_COMMITMENT_ID, PCMT.DUE_DATE, "
					+ "SUM(PCMT.AMOUNT) AMOUNT_DUE, SUM(CASE WHEN P.AMOUNT IS NULL THEN 0 ELSE P.AMOUNT END) AMOUNT_PAID "
					+ "FROM PAYMENT_COMMITMENT PCMT "
					+ "INNER JOIN STUDENT_TUITION ST ON (PCMT.STUDENT_TUITION_ID =ST.STUDENT_TUITION_ID) "
					+ "LEFT OUTER JOIN (SELECT SUM(AMOUNT) AMOUNT, SUM(REBATE) REBATE,  PAYMENT_COMMITMENT_ID "
					+ "FROM PAYMENT GROUP BY PAYMENT_COMMITMENT_ID) P ON (PCMT.PAYMENT_COMMITMENT_ID = P.PAYMENT_COMMITMENT_ID) "
					+ "WHERE ST.STUDENT_TUITION_ID=? AND PCMT.ENABLE = 1 "
					+ "GROUP BY PCMT.PAYMENT_COMMITMENT_ID, ST.STUDENT_ID, ST.STUDENT_TUITION_ID, PCMT.DUE_DATE "
					+ "ORDER BY PCMT.DUE_DATE";

			Query query = session.createSQLQuery(sqlQuery);
			query.setParameter(0, studentTuitionId);

			List<Object[]> objects = query.list();

			for (Object[] obj : objects) {
				TuitionView mv = new TuitionView();
				mv.setStudentTuitionId(obj[0] == null ? null : new Long(obj[0].toString()));
				mv.setStudentId(obj[1] == null ? null : new Long(obj[1].toString()));
				mv.setPaymentCommitmentId(obj[2] == null ? null : new Long(obj[2].toString()));
				// mv.setTuitionId(new Long(obj[2].toString()));
				// mv.setName((String) obj[3]);
				mv.setDueDate((Date) obj[3]);
				mv.setAmount(obj[4] == null ? 0.0 : new Double(obj[4].toString()));
				mv.setPaid(obj[5] == null ? 0.0 : new Double(obj[5].toString()));
				mv.setBalance(mv.getAmount() - mv.getPaid());
				mvs.add(mv);
			}
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return mvs;
		}

	}

	@Override
	public List<DepartmentVO> getActiveDepartment() {

		List<DepartmentVO> depts = new ArrayList<DepartmentVO>();
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();

			String sqlQuery = "SELECT `DEPARTMENT_ID`, `NAME`, `DISPLAY`, `RANK` "
					+ "FROM `DEPARTMENT` " + "WHERE `DISPLAY`=?";

			Query query = session.createSQLQuery(sqlQuery);
		
			query.setParameter(0, 1);
			System.out.println("requete "+query.list());
			List<Object[]> objects = query.list();

			for (Object[] obj : objects) {
				DepartmentVO dpt = new DepartmentVO();
				dpt.setId(obj[0] == null ? null : new Long(obj[0].toString()));
				dpt.setName(obj[1] == null ? null : new String(obj[1].toString()));
				dpt.setDisplay(Integer.parseInt(obj[2].toString()) == 1 ? true : false);
				dpt.setRank(obj[3] == null ? null : new Integer(obj[3].toString()));
				depts.add(dpt);
			}
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return depts;
		}
	}

	@Override
	public List<StudentTuitionVO> getPaymentDue() {
		// TODO Auto-generated method stub
		List<StudentTuitionVO> stvos = new ArrayList<StudentTuitionVO>();
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();

			String sqlQuery = "SELECT STT.STUDENT_ID,  S.USER_ID AS S_USER_ID, S.FIRST_NAME S_FIRST_NAME, S.LAST_NAME AS S_LAST_NAME, "
					+ "S.MIDDLE_NAME AS S_MIDDLE_NAME, S.MATRICULE, ST_USER.E_MAIL AS S_EMAIL,  "
					+ "FT_USER.USER_ID AS F_USER_ID, FT_USER.FIRST_NAME AS F_FIRST_NAME, FT_USER.LAST_NAME AS F_LAST_NAME, "
					+ "FT_USER.MIDDLE_NAME AS F_MIDDLE_NAME, FT_USER.E_MAIL AS F_EMAIL,  "
					+ "MT_USER.USER_ID AS M_USER_ID, MT_USER.FIRST_NAME AS M_FIRST_NAME, MT_USER.LAST_NAME AS M_LAST_NAME,  "
					+ "MT_USER.MIDDLE_NAME AS M_MIDDLE_NAME, MT_USER.E_MAIL AS M_EMAIL,  "
					+ "TT_USER.USER_ID AS T_USER_ID, TT_USER.FIRST_NAME AS T_FIRST_NAME, TT_USER.LAST_NAME AS T_LAST_NAME,  "
					+ "TT_USER.MIDDLE_NAME AS T_MIDDLE_NAME, TT_USER.E_MAIL AS T_EMAIL, TT.TUITION_ID, TYPE.NAME,   "
					+ "IFNULL(PC.DUE_DATE, TT.DUE_DATE) DUE_DATE, TT.REMIND_DATE, MAX(IFNULL(PC.AMOUNT,TT.AMOUNT)) AMOUNT_DUE, "
					+ "SUM(IFNULL(PAY.AMOUNT_PAID,0) + IFNULL(PAY.REBATE,0)) AMOUNT_PAID ,  0 REBATE,  "
					+ "SY.SCHOOLYEAR_ID, SY.NAME AS SCHOOLYEAR_NAME, PC.PAYMENT_COMMITMENT_ID,  STT.STUDENT_TUITION_ID, "
					+ "ST_USER.PHONE P1, FT_USER.PHONE P2, MT_USER.PHONE P3, TT_USER.PHONE P4  "
					+ "FROM STUDENT_TUITION STT INNER JOIN TUITION TT ON ( STT.TUITION_ID = TT.TUITION_ID )  "
					+ "JOIN TUITION_TYPE TYPE ON TT.TUITION_TYPE_ID = TYPE.TUITION_TYPE_ID JOIN SCHOOLYEAR SY ON SY.SCHOOLYEAR_ID = TT.SCHOOLYEAR_ID  "
					+ "INNER JOIN STUDENT S ON (S.STUDENT_ID = STT.STUDENT_ID) INNER JOIN USERS ST_USER ON (S.USER_ID = ST_USER.USER_ID) "
					+ "LEFT OUTER JOIN USERS FT_USER ON S.FATHER_ID = FT_USER.USER_ID LEFT OUTER JOIN USERS MT_USER ON S.MOTHER_ID = MT_USER.USER_ID "
					+ "LEFT OUTER JOIN USERS TT_USER ON S.TUTOR_ID = TT_USER.USER_ID LEFT OUTER JOIN   "
					+ " (SELECT PAYMENT_COMMITMENT_ID, STUDENT_TUITION_ID, SUM(AMOUNT) AMOUNT_PAID, SUM(REBATE) REBATE FROM PAYMENT "
					+ " WHERE ENABLE = 1 GROUP BY  "
					+ "PAYMENT_COMMITMENT_ID,STUDENT_TUITION_ID)  PAY ON (STT.STUDENT_TUITION_ID = PAY.STUDENT_TUITION_ID)  "
					+ "LEFT OUTER JOIN PAYMENT_COMMITMENT PC ON (STT.STUDENT_TUITION_ID = PC.STUDENT_TUITION_ID AND PC.ENABLE = 1)  "
					+ "WHERE IFNULL(PC.DUE_DATE, TT.DUE_DATE) < CURDATE()  AND STT.ENABLE = 1 "
					+ "GROUP BY STT.STUDENT_ID,  S.USER_ID , S.FIRST_NAME  , S.LAST_NAME  , S.MIDDLE_NAME  , S.MATRICULE, ST_USER.E_MAIL  , "
					+ "FT_USER.USER_ID  , FT_USER.FIRST_NAME , FT_USER.LAST_NAME , FT_USER.MIDDLE_NAME  , FT_USER.E_MAIL ,  "
					+ "MT_USER.USER_ID , MT_USER.FIRST_NAME , MT_USER.LAST_NAME ,MT_USER.MIDDLE_NAME , MT_USER.E_MAIL ,  "
					+ "TT_USER.USER_ID , TT_USER.FIRST_NAME , TT_USER.LAST_NAME , TT_USER.MIDDLE_NAME , TT_USER.E_MAIL ,  TT.TUITION_ID, TYPE.NAME,  "
					+ "IFNULL(PC.DUE_DATE, TT.DUE_DATE)  , TT.REMIND_DATE,  STT.STUDENT_TUITION_ID, PC.PAYMENT_COMMITMENT_ID, PC.DUE_DATE, TT.DUE_DATE  "
					+ "HAVING MAX(IFNULL(PC.AMOUNT,TT.AMOUNT))> SUM(IFNULL(PAY.AMOUNT_PAID,0) + IFNULL(PAY.REBATE,0)) ";

			Query query = session.createSQLQuery(sqlQuery);
			// query.setParameter(0, schoolYearId);

			List<Object[]> objects = query.list();

			for (Object[] obj : objects) {

				StudentTuitionVO stvo = new StudentTuitionVO();

				stvo.setStudentId(getLongValue(obj[0]));
				stvo.setStudentUserId(getLongValue(obj[1]));
				stvo.setStudentFirstName(getStringValue(obj[2]));
				stvo.setStudentLastName(getStringValue(obj[3]));
				stvo.setStudentMiddleName(getStringValue(obj[4]));
				stvo.setStudentMatricule(getStringValue(obj[5]));
				stvo.setStudentEmail(getStringValue(obj[6]));
				stvo.setStudentPhone(getStringValue(obj[33]));

				stvo.setFatherUserId(getLongValue(obj[7]));
				stvo.setFatherFirstName(getStringValue(obj[8]));
				stvo.setFatherLastName(getStringValue(obj[9]));
				stvo.setFatherMiddleName(getStringValue(obj[10]));
				stvo.setFatherEmail(getStringValue(obj[11]));
				stvo.setFatherPhone(getStringValue(obj[34]));

				stvo.setMotherUserId(getLongValue(obj[12]));
				stvo.setMotherFirstName(getStringValue(obj[13]));
				stvo.setMotherLastName(getStringValue(obj[14]));
				stvo.setMotherMiddleName(getStringValue(obj[15]));
				stvo.setMotherEmail(getStringValue(obj[16]));
				stvo.setMotherPhone(getStringValue(obj[35]));

				stvo.setTutorUserId(getLongValue(obj[17]));
				stvo.setTutorFirstName(getStringValue(obj[18]));
				stvo.setTutorLastName(getStringValue(obj[19]));
				stvo.setTutorMiddleName(getStringValue(obj[20]));
				stvo.setTutorEmail(getStringValue(obj[21]));
				stvo.setTutorPhone(getStringValue(obj[36]));

				stvo.setTuitionId(getLongValue(obj[22]));
				stvo.setTypeName(getStringValue(obj[23]));
				stvo.setDueDate(getDateValue(obj[24]));
				stvo.setRemindDate(getDateValue(obj[25]));
				stvo.setAmount(getDoubleValue(obj[26]));
				stvo.setPaid(getDoubleValue(obj[27]));
				stvo.setRebate(getDoubleValue(obj[28]));

				stvo.setSchoolYearId(getLongValue(obj[29]));
				stvo.setSchoolYear(getStringValue(obj[30]));
				stvo.setBalance(stvo.getAmount() - (stvo.getPaid() + stvo.getRebate()));

				stvos.add(stvo);
			}
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return stvos;
		}

	}

	@Override
	public List<StudentTuitionVO> getLatePaymentsBySchoolYear(SchoolYear schoolYear) {
		// TODO Auto-generated method stub
		List<StudentTuitionVO> stvos = new ArrayList<StudentTuitionVO>();
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();

			/*
			String sqlQuery = "SELECT STT.STUDENT_ID,  S.USER_ID AS S_USER_ID, S.FIRST_NAME S_FIRST_NAME, S.LAST_NAME AS S_LAST_NAME, "
					+ "S.MIDDLE_NAME AS S_MIDDLE_NAME, S.MATRICULE, ST_USER.E_MAIL AS S_EMAIL,  "
					+ "FT_USER.USER_ID AS F_USER_ID, FT_USER.FIRST_NAME AS F_FIRST_NAME, FT_USER.LAST_NAME AS F_LAST_NAME, "
					+ "FT_USER.MIDDLE_NAME AS F_MIDDLE_NAME, FT_USER.E_MAIL AS F_EMAIL,  "
					+ "MT_USER.USER_ID AS M_USER_ID, MT_USER.FIRST_NAME AS M_FIRST_NAME, MT_USER.LAST_NAME AS M_LAST_NAME,  "
					+ "MT_USER.MIDDLE_NAME AS M_MIDDLE_NAME, MT_USER.E_MAIL AS M_EMAIL,  "
					+ "TT_USER.USER_ID AS T_USER_ID, TT_USER.FIRST_NAME AS T_FIRST_NAME, TT_USER.LAST_NAME AS T_LAST_NAME,  "
					+ "TT_USER.MIDDLE_NAME AS T_MIDDLE_NAME, TT_USER.E_MAIL AS T_EMAIL, TT.TUITION_ID, TYPE.NAME,   "
					+ "IFNULL(PC.DUE_DATE, TT.DUE_DATE) DUE_DATE, TT.REMIND_DATE, MAX(IFNULL(PC.AMOUNT,TT.AMOUNT)) AMOUNT_DUE, "
					+ "SUM(IFNULL(PAY.AMOUNT_PAID,0) + IFNULL(PAY.REBATE,0)) AMOUNT_PAID ,  0 REBATE,  "
					+ "SY.SCHOOLYEAR_ID, SY.NAME AS SCHOOLYEAR_NAME, PC.PAYMENT_COMMITMENT_ID,  STT.STUDENT_TUITION_ID, "
					+ "ST_USER.PHONE P1, FT_USER.PHONE P2, MT_USER.PHONE P3, TT_USER.PHONE P4  "
					+ "FROM STUDENT_TUITION STT INNER JOIN TUITION TT ON ( STT.TUITION_ID = TT.TUITION_ID )  "
					+ "JOIN TUITION_TYPE TYPE ON TT.TUITION_TYPE_ID = TYPE.TUITION_TYPE_ID "
					+ "JOIN SCHOOLYEAR SY ON SY.SCHOOLYEAR_ID = TT.SCHOOLYEAR_ID AND TT.SCHOOLYEAR_ID = ? "
					+ "INNER JOIN STUDENT S ON (S.STUDENT_ID = STT.STUDENT_ID) INNER JOIN USERS ST_USER ON (S.USER_ID = ST_USER.USER_ID) "
					+ "LEFT OUTER JOIN USERS FT_USER ON S.FATHER_ID = FT_USER.USER_ID LEFT OUTER JOIN USERS MT_USER ON S.MOTHER_ID = MT_USER.USER_ID "
					+ "LEFT OUTER JOIN USERS TT_USER ON S.TUTOR_ID = TT_USER.USER_ID LEFT OUTER JOIN   "
					+ " (SELECT PAYMENT_COMMITMENT_ID, STUDENT_TUITION_ID, SUM(AMOUNT) AMOUNT_PAID, SUM(REBATE) REBATE FROM PAYMENT GROUP BY  "
					+ "PAYMENT_COMMITMENT_ID,STUDENT_TUITION_ID)  PAY ON (STT.STUDENT_TUITION_ID = PAY.STUDENT_TUITION_ID)  "
					+ "LEFT OUTER JOIN PAYMENT_COMMITMENT PC ON (STT.STUDENT_TUITION_ID = PC.STUDENT_TUITION_ID)  "
					+ "WHERE IFNULL(PC.DUE_DATE, TT.DUE_DATE) < CURDATE()  "
					+ "GROUP BY STT.STUDENT_ID,  S.USER_ID , S.FIRST_NAME  , S.LAST_NAME  , S.MIDDLE_NAME  , S.MATRICULE, ST_USER.E_MAIL  , "
					+ "FT_USER.USER_ID  , FT_USER.FIRST_NAME , FT_USER.LAST_NAME , FT_USER.MIDDLE_NAME  , FT_USER.E_MAIL ,  "
					+ "MT_USER.USER_ID , MT_USER.FIRST_NAME , MT_USER.LAST_NAME ,MT_USER.MIDDLE_NAME , MT_USER.E_MAIL ,  "
					+ "TT_USER.USER_ID , TT_USER.FIRST_NAME , TT_USER.LAST_NAME , TT_USER.MIDDLE_NAME , TT_USER.E_MAIL ,  TT.TUITION_ID, TYPE.NAME,  "
					+ "IFNULL(PC.DUE_DATE, TT.DUE_DATE)  , TT.REMIND_DATE,  STT.STUDENT_TUITION_ID, PC.PAYMENT_COMMITMENT_ID, PC.DUE_DATE, TT.DUE_DATE  "
					+ "HAVING MAX(IFNULL(PC.AMOUNT,TT.AMOUNT))> SUM(IFNULL(PAY.AMOUNT_PAID,0) + IFNULL(PAY.REBATE,0)) ";
			*/
			
			// 09/04/2021
			String sqlQuery = "SELECT ST_PC.STUDENT_ID,  S.USER_ID AS S_USER_ID, S.FIRST_NAME S_FIRST_NAME, S.LAST_NAME AS S_LAST_NAME, " + 
					"S.MIDDLE_NAME AS S_MIDDLE_NAME, S.MATRICULE, ST_USER.E_MAIL AS S_EMAIL, " + 
					"FT_USER.USER_ID AS F_USER_ID, FT_USER.FIRST_NAME AS F_FIRST_NAME, FT_USER.LAST_NAME AS F_LAST_NAME, " + 
					"FT_USER.MIDDLE_NAME AS F_MIDDLE_NAME, FT_USER.E_MAIL AS F_EMAIL, " + 
					"MT_USER.USER_ID AS M_USER_ID, MT_USER.FIRST_NAME AS M_FIRST_NAME, MT_USER.LAST_NAME AS M_LAST_NAME, " + 
					"MT_USER.MIDDLE_NAME AS M_MIDDLE_NAME, MT_USER.E_MAIL AS M_EMAIL, " + 
					"TT_USER.USER_ID AS T_USER_ID, TT_USER.FIRST_NAME AS T_FIRST_NAME, TT_USER.LAST_NAME AS T_LAST_NAME, " + 
					"TT_USER.MIDDLE_NAME AS T_MIDDLE_NAME, TT_USER.E_MAIL AS T_EMAIL, ST_PC.TUITION_ID, ST_PC.TUITION_NAME, " + 
					"ST_PC.DUE_DATE, ST_PC.REMIND_DATE, ST_PC.AMOUNT_DUE, ST_PC.AMOUNT_PAID, ST_PC.REBATE AS REMISE, " + 
					"SY.SCHOOLYEAR_ID, SY.NAME AS SCHOOLYEAR_NAME, ST_PC.PAYMENT_COMMITMENT_ID, ST_PC.STUDENT_TUITION_ID, " + 
					"ST_USER.PHONE P1, FT_USER.PHONE P2, MT_USER.PHONE P3, TT_USER.PHONE P4 " + 
					"FROM (" + 
					"	SELECT ST.STUDENT_TUITION_ID, NULL AS PAYMENT_COMMITMENT_ID, T.TUITION_ID, T.SCHOOLYEAR_ID, ST.STUDENT_ID, " + 
					"	TT.NAME AS TUITION_NAME, T.AMOUNT AS AMOUNT_DUE, T.DUE_DATE AS DUE_DATE, " + 
					"   T.REMIND_DATE AS REMIND_DATE, " + 
					"	IFNULL(PAY.AMOUNT_PAID, 0) AMOUNT_PAID, IFNULL(PAY.REBATE, 0) REBATE, " + 
					"	(IFNULL(T.AMOUNT, 0) - (IFNULL(PAY.AMOUNT_PAID, 0) + IFNULL(PAY.REBATE, 0))) RESTE " + 
					"	FROM STUDENT_TUITION ST " + 
					"	INNER JOIN TUITION T ON (ST.TUITION_ID = T.TUITION_ID AND T.SCHOOLYEAR_ID = ? ) " + 
					"	INNER JOIN TUITION_TYPE TT ON (T.TUITION_TYPE_ID = TT.TUITION_TYPE_ID) " + 
					"	LEFT OUTER JOIN (" + 
					"		SELECT IFNULL(SUM(P.AMOUNT), 0) AMOUNT_PAID, IFNULL(SUM(P.REBATE), 0) REBATE, P.STUDENT_TUITION_ID " + 
					"		FROM PAYMENT P " + 
					"		WHERE P.ENABLE = 1 " + 
					"		GROUP BY P.STUDENT_TUITION_ID " + 
					"	) PAY ON (PAY.STUDENT_TUITION_ID = ST.STUDENT_TUITION_ID) " + 
					"	WHERE ST.ENABLE = 1 AND T.DUE_DATE < CURDATE() AND " + 
					"	NOT EXISTS (" + 
					"		SELECT STUDENT_TUITION_ID FROM PAYMENT_COMMITMENT PC WHERE ST.STUDENT_TUITION_ID = PC.STUDENT_TUITION_ID " + 
					"	) " + 
					"	UNION ALL " + 
					"	SELECT ST.STUDENT_TUITION_ID, PC.PAYMENT_COMMITMENT_ID, T.TUITION_ID, T.SCHOOLYEAR_ID, ST.STUDENT_ID, " + 
					"	CONCAT_WS(' ', TT.NAME, ' - Engagement - Echance : ', DATE_FORMAT(PC.DUE_DATE,'%d/%m/%Y')) AS TUITION_NAME, " + 
					"	PC.AMOUNT AS AMOUNT_DUE, PC.DUE_DATE AS DUE_DATE, " + 
					"   PC.REMIND_DATE AS REMIND_DATE, " + 
					"	IFNULL(PAY.AMOUNT_PAID, 0) AMOUNT_PAID, IFNULL(PAY.REBATE, 0) REBATE, " + 
					"	(IFNULL(PC.AMOUNT, 0) - (IFNULL(PAY.AMOUNT_PAID, 0) + IFNULL(PAY.REBATE, 0))) RESTE " + 
					"	FROM STUDENT_TUITION ST " + 
					"	INNER JOIN TUITION T ON (ST.TUITION_ID = T.TUITION_ID AND T.SCHOOLYEAR_ID = ? ) " + 
					"	INNER JOIN TUITION_TYPE TT ON (T.TUITION_TYPE_ID = TT.TUITION_TYPE_ID) " + 
					"	INNER JOIN PAYMENT_COMMITMENT PC ON (PC.STUDENT_TUITION_ID = ST.STUDENT_TUITION_ID AND PC.ENABLE = 1) " + 
					"	LEFT OUTER JOIN ( " + 
					"		SELECT IFNULL(SUM(P.AMOUNT), 0) AMOUNT_PAID, IFNULL(SUM(P.REBATE), 0) REBATE, P.PAYMENT_COMMITMENT_ID " + 
					"		FROM PAYMENT P " + 
					"		WHERE P.ENABLE = 1 " + 
					"		GROUP BY P.PAYMENT_COMMITMENT_ID " + 
					"	) PAY ON (PAY.PAYMENT_COMMITMENT_ID = PC.PAYMENT_COMMITMENT_ID) " + 
					"	WHERE ST.ENABLE = 1 AND PC.DUE_DATE < CURDATE() " + 
					") AS ST_PC " + 
					"INNER JOIN SCHOOLYEAR SY ON (SY.SCHOOLYEAR_ID = ST_PC.SCHOOLYEAR_ID AND SY.SCHOOLYEAR_ID = ? ) " + 
					"INNER JOIN STUDENT S ON (S.STUDENT_ID = ST_PC.STUDENT_ID) " + 
					"INNER JOIN SENROLLMENT SENR ON (SENR.ENROLLMENT_ID IN " + 
					"(SELECT ENROLLMENT_ID FROM SENROLLMENT WHERE STUDENT_ID=S.STUDENT_ID AND SCHOOLYEAR_ID = ? ) " + 
					") " + 
					"INNER JOIN CLASS C ON (SENR.CLASS_ID = C.CLASS_ID) " + 
					"INNER JOIN USERS ST_USER ON (S.USER_ID = ST_USER.USER_ID) " + 
					"LEFT OUTER JOIN USERS FT_USER ON S.FATHER_ID = FT_USER.USER_ID " + 
					"LEFT OUTER JOIN USERS MT_USER ON S.MOTHER_ID = MT_USER.USER_ID " + 
					"LEFT OUTER JOIN USERS TT_USER ON S.TUTOR_ID = TT_USER.USER_ID " + 
					"WHERE IFNULL(ST_PC.AMOUNT_DUE, 0) > (IFNULL(ST_PC.AMOUNT_PAID, 0) + IFNULL(ST_PC.REBATE, 0)) ";

			Query query = session.createSQLQuery(sqlQuery);
			query.setParameter(0, schoolYear.getId());
			query.setParameter(1, schoolYear.getId());
			query.setParameter(2, schoolYear.getId());
			query.setParameter(3, schoolYear.getId());

			List<Object[]> objects = query.list();

			for (Object[] obj : objects) {

				StudentTuitionVO stvo = new StudentTuitionVO();

				stvo.setStudentId(getLongValue(obj[0]));
				stvo.setStudentUserId(getLongValue(obj[1]));
				stvo.setStudentFirstName(getStringValue(obj[2]));
				stvo.setStudentLastName(getStringValue(obj[3]));
				stvo.setStudentMiddleName(getStringValue(obj[4]));
				stvo.setStudentMatricule(getStringValue(obj[5]));
				stvo.setStudentEmail(getStringValue(obj[6]));
				stvo.setStudentPhone(getStringValue(obj[33]));

				stvo.setFatherUserId(getLongValue(obj[7]));
				stvo.setFatherFirstName(getStringValue(obj[8]));
				stvo.setFatherLastName(getStringValue(obj[9]));
				stvo.setFatherMiddleName(getStringValue(obj[10]));
				stvo.setFatherEmail(getStringValue(obj[11]));
				stvo.setFatherPhone(getStringValue(obj[34]));

				stvo.setMotherUserId(getLongValue(obj[12]));
				stvo.setMotherFirstName(getStringValue(obj[13]));
				stvo.setMotherLastName(getStringValue(obj[14]));
				stvo.setMotherMiddleName(getStringValue(obj[15]));
				stvo.setMotherEmail(getStringValue(obj[16]));
				stvo.setMotherPhone(getStringValue(obj[35]));

				stvo.setTutorUserId(getLongValue(obj[17]));
				stvo.setTutorFirstName(getStringValue(obj[18]));
				stvo.setTutorLastName(getStringValue(obj[19]));
				stvo.setTutorMiddleName(getStringValue(obj[20]));
				stvo.setTutorEmail(getStringValue(obj[21]));
				stvo.setTutorPhone(getStringValue(obj[36]));

				stvo.setTuitionId(getLongValue(obj[22]));
				stvo.setTypeName(getStringValue(obj[23]));
				stvo.setDueDate(getDateValue(obj[24]));
				stvo.setRemindDate(getDateValue(obj[25]));
				stvo.setAmount(getDoubleValue(obj[26]));
				stvo.setPaid(getDoubleValue(obj[27]));
				stvo.setRebate(getDoubleValue(obj[28]));

				stvo.setSchoolYearId(getLongValue(obj[29]));
				stvo.setSchoolYear(getStringValue(obj[30]));
				stvo.setBalance(stvo.getAmount() - (stvo.getPaid() + stvo.getRebate()));

				stvos.add(stvo);
			}
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return stvos;
		}

	}

	@Override
	public Object executeSelectQuery(String sqlQuery) {
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			Query query = session.createSQLQuery(sqlQuery);
			List<Object> objects = query.list();
			session.close();
			return objects.get(0);
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
	public List<BaseEntity> findByParentsIds(Class<? extends BaseEntity> c, String firstParentName,
			Long firstParentId){
		BaseEntity entity = null;
		DetachedCriteria crit = DetachedCriteria.forClass(c);

		if (firstParentName != null)
			crit.createCriteria(firstParentName).add(Restrictions.eq("id", firstParentId));
		
		List l = getHibernateTemplate().findByCriteria(crit);

		return l;
	}
	

	public List<StudentTranscript> getStudentTranscript(String matricule){
		List<StudentTranscript> sts = new ArrayList<StudentTranscript>();
		try{
			
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			String sqlQuery =  " SELECT  SC.SLOGAN, SC.INSPECTOR INSPECTOR, CONCAT_WS(' - ',SY.NAME,TE.DESCRIPTION) YEARTERM," 
					+" COLG.NAME FILIERE, SJ.CODE, SJ.NAME SUBJECTNAME,AVGS.SUBJECT_GROUP,AVGS.CREDIT,ST.MATRICULE,U.BIRTH_DATE,U.CITY_OF_BIRTH,"
					+" CONCAT_WS(' ',TC.LAST_NAME,TC.MIDDLE_NAME, TC.FIRST_NAME) TEACHERNAME," 
					+" CONCAT_WS(' ', TRIM(ST.LAST_NAME),TRIM(ST.MIDDLE_NAME),TRIM(ST.FIRST_NAME)) STUDENTNAME," 
					+" AVGS.GRADE_NAME, AVGS.AVERAGE_MARK*20/AVGS.MAX_MARK  MOYENNE,CASE STC.STATUS WHEN 3 THEN 'OUI' ELSE 'NON' END REUSSI, U.PIC,"
					+" CASE STC.STATUS WHEN 3 THEN AVGS.CREDIT ELSE 0 END CREDIT_VALIDE,"
					+" CASE STC.STATUS WHEN 3 THEN 1 ELSE 0 END COMPTEUR,"
					+" CASE STC.STATUS WHEN 3 THEN AVGS.AVERAGE_MARK*20/AVGS.MAX_MARK ELSE 0.0 END MOYENNE_VALIDE,"
					+" CASE CS.SESSION_TYPE WHEN 0 THEN 'Normale' ELSE 'Rattrapage' END SESSION_TYPE, SY.NAME SYNAME,TE.CODE TCODE, SY.NAME SCHOOLYEAR,"
					+" CS.COURSE_ID, SC.DEP_GRADE, SC.DIRECTOR, TE.DESCRIPTION TERM_DESCRIPTION, COLG.CYCLE_ID, AVGS.AVERAGE_ID AS AVGS_AVERAGE_ID, "
					+ " TE.NAME AS TERM_NAME "
					+" FROM  STUDENT ST,TERM TE,SUBJECT SJ, TEACHER TC,   SCHOOLYEAR SY, AVERAGES AVGS, SCHOOL SC, USERS U, COLLEGE COLG, LEVELS LVL," 
					+" COURSE CS, STUDENT_COURSE STC WHERE AVGS.SCHOOLYEAR_ID=SY.SCHOOLYEAR_ID"
					+" AND ST.STUDENT_ID = AVGS.STUDENT_ID AND U.USER_ID=ST.USER_ID AND AVGS.TERM_ID = TE.TERM_ID"
					+" AND AVGS.SUBJECT_ID =SJ.SUBJECT_ID AND AVGS.TEACHER_ID = TC.TEACHER_ID  AND AVGS.LEVEL_ID = LVL.LEVEL_ID"
					+" AND COLG.COLLEGE_ID = LVL.COLLEGE_ID AND CS.COURSE_ID = AVGS.COURSE_ID AND STC.STUDENT_ID = AVGS.STUDENT_ID"
					+" AND STC.COURSE_ID =AVGS.COURSE_ID AND SC.SCHOOL_ID = ? AND ST.MATRICULE= ? "
					+" AND CS.SUBJECT_ID =SJ.SUBJECT_ID"
					+" ORDER BY TE.NAME ASC ";
			 
			//Melange de cours de differentes annees
//			String sqlQuery =  " SELECT  SC.SLOGAN, SC.INSPECTOR INSPECTOR, CONCAT_WS(' - ',SY.NAME,TE.DESCRIPTION) YEARTERM," 
//					+" COLG.NAME FILIERE, SJ.CODE, SJ.NAME SUBJECTNAME,AVGS.SUBJECT_GROUP,AVGS.CREDIT,ST.MATRICULE,U.BIRTH_DATE,U.CITY_OF_BIRTH,"
//					+" CONCAT_WS(' ',TC.LAST_NAME,TC.MIDDLE_NAME, TC.FIRST_NAME) TEACHERNAME," 
//					+" CONCAT_WS(' ', TRIM(ST.LAST_NAME),TRIM(ST.MIDDLE_NAME),TRIM(ST.FIRST_NAME)) STUDENTNAME," 
//					+" AVGS.GRADE_NAME, AVGS.AVERAGE_MARK*20/AVGS.MAX_MARK  MOYENNE,CASE STC.STATUS WHEN 3 THEN 'OUI' ELSE 'NON' END REUSSI, U.PIC,"
//					+" CASE STC.STATUS WHEN 3 THEN AVGS.CREDIT ELSE 0 END CREDIT_VALIDE,"
//					+" CASE STC.STATUS WHEN 3 THEN 1 ELSE 0 END COMPTEUR,"
//					+" CASE STC.STATUS WHEN 3 THEN AVGS.AVERAGE_MARK*20/AVGS.MAX_MARK ELSE 0.0 END MOYENNE_VALIDE,"
//					+" CASE CS.SESSION_TYPE WHEN 0 THEN 'Normale' ELSE 'Rattrapage' END SESSION_TYPE, SY.NAME SYNAME,TE.CODE TCODE, SY.NAME SCHOOLYEAR,"
//					+" CS.COURSE_ID, SC.DEP_GRADE,  SC.DIRECTOR, TE.DESCRIPTION TERM_DESCRIPTION, COLG.CYCLE_ID, AVGS.AVERAGE_ID AS AVGS_AVERAGE_ID, "
//					+ " TE.NAME AS TERM_NAME "
//					+" FROM  STUDENT ST,TERM TE,SUBJECT SJ, TEACHER TC,   SCHOOLYEAR SY, AVERAGES AVGS, SCHOOL SC, USERS U, COLLEGE COLG, LEVELS LVL," 
//					+" COURSE CS, STUDENT_COURSE STC WHERE AVGS.SCHOOLYEAR_ID=SY.SCHOOLYEAR_ID"
//					+" AND ST.STUDENT_ID = AVGS.STUDENT_ID AND U.USER_ID=ST.USER_ID AND AVGS.TERM_ID = TE.TERM_ID"
//					+" AND AVGS.SUBJECT_ID =SJ.SUBJECT_ID AND AVGS.TEACHER_ID = TC.TEACHER_ID  AND AVGS.LEVEL_ID = LVL.LEVEL_ID"
//					+" AND COLG.COLLEGE_ID = LVL.COLLEGE_ID AND CS.COURSE_ID = AVGS.COURSE_ID AND STC.STUDENT_ID = AVGS.STUDENT_ID"
//					+" AND STC.COURSE_ID =AVGS.COURSE_ID  AND SC..SCHOOL_ID = ? AND ST.MATRICULE= ? AND CS.SCHOOLYEAR_ID = SY.SCHOOLYEAR_ID"
//					+ " ORDER BY TE.NAME ASC ";
//			String sqlQuery =  " SELECT  SC.SLOGAN, SC.INSPECTOR INSPECTOR, CONCAT_WS(' - ',SY.NAME,TE.DESCRIPTION) YEARTERM," 
//					+" COLG.NAME FILIERE, SJ.CODE, SJ.NAME SUBJECTNAME,AVGS.SUBJECT_GROUP,AVGS.CREDIT,ST.MATRICULE,U.BIRTH_DATE,U.CITY_OF_BIRTH,"
//					+" CONCAT_WS(' ',TC.LAST_NAME,TC.MIDDLE_NAME, TC.FIRST_NAME) TEACHERNAME," 
//					+" CONCAT_WS(' ', TRIM(ST.LAST_NAME),TRIM(ST.MIDDLE_NAME),TRIM(ST.FIRST_NAME)) STUDENTNAME," 
//					+" AVGS.GRADE_NAME, AVGS.AVERAGE_MARK*20/AVGS.MAX_MARK  MOYENNE,CASE STC.STATUS WHEN 3 THEN 'OUI' ELSE 'NON' END REUSSI, U.PIC,"
//					+" CASE STC.STATUS WHEN 3 THEN AVGS.CREDIT ELSE 0 END CREDIT_VALIDE,"
//					+" CASE STC.STATUS WHEN 3 THEN 1 ELSE 0 END COMPTEUR,"
//					+" CASE STC.STATUS WHEN 3 THEN AVGS.AVERAGE_MARK*20/AVGS.MAX_MARK ELSE 0.0 END MOYENNE_VALIDE,"
//					+" CASE CS.SESSION_TYPE WHEN 0 THEN 'Normale' ELSE 'Rattrapage' END SESSION_TYPE, SY.NAME SYNAME,TE.CODE TCODE, SY.NAME SCHOOLYEAR,"
//					+" CS.COURSE_ID, SC.DEP_GRADE,  SC.DIRECTOR, TE.DESCRIPTION TERM_DESCRIPTION, COLG.CYCLE_ID, AVGS.AVERAGE_ID AS AVGS_AVERAGE_ID "
//					+" FROM AVERAGES AVGS "
//					+ " INNER JOIN STUDENT ST ON AVGS.STUDENT_ID = ST.STUDENT_ID"
//					+ " INNER JOIN TERM TE ON AVGS.TERM_ID = TE.TERM_ID"
//					+ " INNER JOIN SUBJECT SJ ON AVGS.SUBJECT_ID = SJ.SUBJECT_ID"
//					+ " INNER JOIN TEACHER TC ON AVGS.TEACHER_ID = TC.TEACHER_ID"
//					+ " INNER JOIN  SCHOOLYEAR SY ON AVGS.SCHOOLYEAR_ID = SY.SCHOOLYEAR_ID"
//					+ " INNER JOIN USERS U ON ST.USER_ID = U.USER_ID"
//					+ " INNER JOIN LEVELS LVL ON AVGS.LEVEL_ID = LVL.LEVEL_ID" 
//					+ " INNER JOIN COLLEGE COLG ON LVL.COLLEGE_ID = COLG.COLLEGE_ID"
//					+ " LEFT JOIN COURSE CS ON AVGS.COURSE_ID = CS.COURSE_ID"
//					+ " LEFT JOIN STUDENT_COURSE STC ON AVGS.STUDENT_ID = STC.STUDENT_ID AND AVGS.COURSE_ID = STC.COURSE_ID"
//					+ " INNER JOIN SCHOOL SC ON SC.SCHOOL_ID = ?"
//					+ " WHERE ST.MATRICULE= ? ";
			Query query = session.createSQLQuery(sqlQuery); 
			query.setParameter(0, new Long(1));
			query.setParameter(1, matricule);
			
			List<Object[]> objects = query.list();
			for (Object[] obj : objects) {
				StudentTranscript st = new StudentTranscript();
				st.setSlogan(getStringValue(obj[0]));
				st.setInspector(getStringValue(obj[1]));
				st.setYearTerm(getStringValue(obj[2]));
				st.setFiliere(getStringValue(obj[3]));
				st.setCode(getStringValue(obj[4]));
				st.setSubjectName(getStringValue(obj[5]));
				st.setSubjectGroup(getStringValue(obj[6]));
				st.setCredit(getIntegerValue(obj[7]));
				st.setMatricule(getStringValue(obj[8]));
				st.setBirthDate(getDateValue(obj[9]));
				st.setCityOfBirth(getStringValue(obj[10]));
				st.setTeacherName(getStringValue(obj[11]));
				st.setStudentName(getStringValue(obj[12]));
				st.setGradeName(getStringValue(obj[13]));
				st.setMoyenne(getDoubleValue(obj[14]));
				st.setReussi(getStringValue(obj[15]));
				st.setPic(getStringValue(obj[16]));
				st.setCreditValide(getIntegerValue(obj[17]));
				st.setCompteur(getIntegerValue(obj[18]));
				st.setMoyenneValide(getDoubleValue(obj[19]));
				st.setSessionType(getStringValue(obj[20]));
				st.setSyName(getStringValue(obj[21]));
				st.settCode(getStringValue(obj[22]));
				st.setSchoolYear(getStringValue(obj[23]));
				st.setCoursId(getLongValue(obj[24]));
				st.setDepGrade(getStringValue(obj[25]));
				st.setDirector(getStringValue(obj[26]));
				st.setTermDescription(getStringValue(obj[27]));
				st.setCollege_id(getLongValue(obj[28]));
				st.setAverage_id(getLongValue(obj[29]));
				st.setTermName(getStringValue(obj[30]));
				sts.add(st);
			}
			session.close();
		}catch(Exception e){
			e.printStackTrace();
		}finally{
			return sts;
		}
	}
	
	public void deleteStudentTranscript(String matricule){
		try{
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			String sqlQuery = "DELETE FROM STUDENT_TRANSCRIPT WHERE MATRICULE = ?";
			Query query = session.createSQLQuery(sqlQuery);
			query.setParameter(0, matricule);
			int result = query.executeUpdate();
		}catch(Exception e){
			e.printStackTrace();
		}
	} 
	
	public void deleteStudentTranscriptByCode(String code){
		try{
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			String sqlQuery = "DELETE FROM STUDENT_TRANSCRIPT WHERE CODE = ?";
			Query query = session.createSQLQuery(sqlQuery);
			query.setParameter(0, code);
			int result = query.executeUpdate();
		}catch(Exception e){
			e.printStackTrace();
		}
	} 
	
	/* Get CloseSemestreGroup by Cycle and SchoolYear */
	public CloseSemestreGroup getCloseSemestreGroupBySemestreGroupAndCycleAndSchoolYear(SemestreGroup semestreGroup, Cycle cycle, SchoolYear schoolYear) {

		CloseSemestreGroup closeSemestreGroup = new CloseSemestreGroup();
		
		List<CloseSemestreGroup> csgs = new ArrayList<CloseSemestreGroup>();
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();

			String sqlQuery = "SELECT CSG.CLOSE_SEMESTRE_GROUP_ID, CSG.SEMESTRE_GROUP_ID, CSG.CYCLE_ID, CSG.SCHOOLYEAR_ID"
							  + " FROM CLOSE_SEMESTRE_GROUP CSG " 
							  + "WHERE CSG.SEMESTRE_GROUP_ID=? AND CSG.CYCLE_ID=? AND CSG.SCHOOLYEAR_ID=?";

			Query query = session.createSQLQuery(sqlQuery);

			query.setParameter(0, semestreGroup.getId());
			query.setParameter(1, cycle.getId());
			query.setParameter(2, schoolYear.getId());

			List<Object[]> objects = query.list();

			if(objects.size() > 0)
			{
				for (Object[] obj : objects) {
					CloseSemestreGroup csg = new CloseSemestreGroup();
					csg.setId(obj[0] == null ? null : new Long(obj[0].toString()));
					csgs.add(csg);
				}
			}
			
			if(csgs.size() > 0)
			{
				closeSemestreGroup = csgs.get(0);
			}
			
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} 
		
		return closeSemestreGroup;
	}


	/* Get Course list not clotured by term and SchoolYear */
	@Override
	public List<Course> getListCoursesNotCloturedByTermAndSchoolYear(Term term, SchoolYear schoolYear) {
		// TODO Auto-generated method stub
		
		DetachedCriteria crit = DetachedCriteria.forClass(Course.class, "course");
		
		if (term.getId() > 0) {
			crit.createAlias("course.term", "term");
			Criterion c1 = Restrictions.eq("term.id", term.getId());
			crit.add(Restrictions.and(c1));
		}

		if (schoolYear.getId() > 0) {
			crit.createAlias("course.schoolYear", "schoolYear");
			Criterion c2 = Restrictions.eq("schoolYear.id", schoolYear.getId());
			crit.add(Restrictions.and(c2));
		}
		
		crit.add(Restrictions.eq("status", (short) 0));
		
		return (List<Course>) getHibernateTemplate().findByCriteria(crit);

	}
	
	public List<ParentVO> getStudentParent(Long studentId){
		List<ParentVO> pts = new ArrayList<ParentVO>();
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();

			String sqlQuery = "SELECT U.LAST_NAME, CONCAT_WS(' ', U.FIRST_NAME, U.MIDDLE_NAME) F_NAME, U.E_MAIL, U.SEX,"
					+" CONCAT_WS(' / ', U.PHONE, U.CELL_PHONE)"
					+" FROM USERS U INNER JOIN STUDENT S ON (U.USER_ID = S.FATHER_ID)"
					+" LEFT JOIN USERS MOT ON (S.MOTHER_ID = MOT.USER_ID)"
					+" LEFT JOIN USERS TUT ON (S.TUTOR_ID = TUT.USER_ID)"
					+" WHERE S.STUDENT_ID = ?";

			Query query = session.createSQLQuery(sqlQuery);

			query.setParameter(0, studentId);

			List<Object[]> objects = query.list();

			for (Object[] obj : objects) {
				ParentVO pt = new ParentVO();
				pt.setLastName(getStringValue(obj[0]));
				pt.setFirstName(getStringValue(obj[1]));
				pt.seteMail(getStringValue(obj[2]));
				pt.setSex(getCharacterValue(obj[3]));
				pt.setPhone(getStringValue(obj[4]));
				pts.add(pt);
			}
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return pts;
		}
	}

	public List<LetterContentVo> getLetterContent(){
		List<LetterContentVo> pts = new ArrayList<LetterContentVo>();
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();

			String sqlQuery ="SELECT LC.LETTER_CONTENT_ID, LNR.LETTER_NUMERO_REF_ID, LO.LETTER_OBJECT_ID, AN.ACCOUNT_NUMBER_ID, C.CIVILITY_ID," 
					+" LC.AMOUNT_IN_LETTER, LNR.NAME REFERENCE, LO.NAME OBJECT, AN.NUMBER, C.NAME CIVILITY, SB.NAME BANK"
					+" FROM SOCIETY_BANK SB, LETTER_NUMERO_REF LNR, LETTER_OBJECT LO, CIVILITY C, ACCOUNT_NUMBER AN, LETTER_CONTENT LC"
					+" WHERE SB.SOCIETY_BANK_ID = AN.SOCIETY_BANK_ID"
					+" AND AN.ACCOUNT_NUMBER_ID = LC.ACCOUNT_NUMBER_ID"
					+" AND LC.LETTER_NUMERO_REF_ID = LNR.LETTER_NUMERO_REF_ID"
					+" AND LC.LETTER_OBJECT_ID = LO.LETTER_OBJECT_ID"
					+" AND LC.CIVILITY_ID = C.CIVILITY_ID";

			Query query = session.createSQLQuery(sqlQuery);

			List<Object[]> objects = query.list();

			for (Object[] obj : objects) {
				LetterContentVo lc = new LetterContentVo();
				lc.setId(getLongValue(obj[0]));
				lc.setLetterNumeroRefId(getLongValue(obj[1]));
				lc.setLetterObjectId(getLongValue(obj[2]));
				lc.setAccountNumberId(getLongValue(obj[3]));
				lc.setCivilityId(getLongValue(obj[4]));
				lc.setAmountInLetter(getStringValue(obj[5]));
				lc.setLetterNumeroRef(getStringValue(obj[6]));
				lc.setLetterObject(getStringValue(obj[7]));
				lc.setAccountNumber(getStringValue(obj[8]));
				lc.setCivility(getStringValue(obj[9]));
				lc.setBank(getStringValue(obj[10]));
				pts.add(lc);
			}
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return pts;
		}
	}
	
	public List<EmployeeDocumentType> getEmployeeAnotherDocument(Long empId){
		List<EmployeeDocumentType> empds = new ArrayList<EmployeeDocumentType>();
		DetachedCriteria crit = DetachedCriteria.forClass(EmployeeDocumentType.class);
		crit.createCriteria("emp").add(Restrictions.eq("id", empId));
		crit.add(Restrictions.eq("anotherDocumentType", (short)1));
		empds = (List)getHibernateTemplate().findByCriteria(crit);
		return empds;
	}
	
	public List<EmployeeDocument> getEmployeeAnotherDocumentDocument(Long empId){
		List<EmployeeDocument> empds = new ArrayList<EmployeeDocument>();
		DetachedCriteria crit = DetachedCriteria.forClass(EmployeeDocument.class);
		crit.createCriteria("employee").add(Restrictions.eq("id", empId));
		crit.add(Restrictions.eq("anotherDocument", 1L));
		empds = (List)getHibernateTemplate().findByCriteria(crit);
		return empds;
	}
	
	
	
//	public List<UserSubjectVO> searchUserSubject(SearchInvoice searchInvoice, Long vendeureId){
//		List<UserSubjectVO> uss = new ArrayList<UserSubjectVO>();
//		try {
//			Session session = getHibernateTemplate().getSessionFactory().openSession();
//			String sqlQuery1 = "";
//			Query query = null;
//			// Long vendeureId = 0l;
//			Boolean isNumber=true;
//            if(vendeureId==0l)
//            	vendeureId = null;
//			String sqlQuery ="SELECT CONCAT_WS(' ', P.LAST_NAME, P.FIRST_NAME) PROSPECT, P.E_MAIL, P.PHONE," 
//					+" CONCAT_WS(' ', V.LAST_NAME, V.FIRST_NAME) VENDEUR, S.NAME"
//					+" FROM USER_SUBJECT US INNER JOIN USERS P ON(US.USER_ID = P.USER_ID)"
//					+" INNER JOIN USERS V ON (P.SELLER = V.USER_ID)"
//					+" INNER JOIN SUBJECT S ON (S.SUBJECT_ID = US.SUBJECT_ID) ";
//			
//			
//		if(searchInvoice.getBeginDate() != null && searchInvoice.getEndDate()!= null &&
//					searchInvoice.getSearchText() != null && vendeureId != null){
//			System.out.println("tout");
//			System.out.println(vendeureId);
//			System.out.println(searchInvoice.getSearchText());
//				sqlQuery1 = " WHERE VISIT_DATE BETWEEN ? AND ? AND V.USER_ID = ? AND "
//						    +" ( P.FIRST_NAME LIKE  ? OR  P.LAST_NAME LIKE ?  OR S.NAME LIKE ? ) ";
//				sqlQuery += sqlQuery1;
//				query = session.createSQLQuery(sqlQuery);
//				query.setParameter(0, searchInvoice.getBeginDate());
//				query.setParameter(1, searchInvoice.getEndDate());
//				query.setParameter(2, vendeureId);
//				query.setParameter(3,  searchInvoice.getSearchText().toLowerCase());
//				query.setParameter(4,  searchInvoice.getSearchText().toLowerCase());
//				query.setParameter(5,  searchInvoice.getSearchText().toLowerCase());
//				
//			}else if(searchInvoice.getBeginDate() != null && searchInvoice.getEndDate()!= null ){
//				sqlQuery1 = " WHERE VISIT_DATE BETWEEN ? AND ?";
//				sqlQuery += sqlQuery1;
//				query = session.createSQLQuery(sqlQuery);
//				query.setParameter(0, searchInvoice.getBeginDate());
//				query.setParameter(1, searchInvoice.getEndDate());
//				
//			}else 	if((searchInvoice.getBeginDate() == null && searchInvoice.getEndDate()== null) && 
//					(searchInvoice.getSearchText() != null || vendeureId != null)){
//				if(searchInvoice.getSearchText() != null){
//					sqlQuery1 = " WHERE  ( P.FIRST_NAME LIKE  ? OR  P.LAST_NAME LIKE ?  OR S.NAME LIKE ? )";
//					sqlQuery += sqlQuery1;
//					query = session.createSQLQuery(sqlQuery);
//					query.setParameter(0, searchInvoice.getSearchText().toLowerCase());
//					query.setParameter(1, searchInvoice.getSearchText().toLowerCase());
//					query.setParameter(2, searchInvoice.getSearchText().toLowerCase());
//				}if(vendeureId != null){
//					sqlQuery1 = " WHERE V.USER_ID = ?";
//					sqlQuery += sqlQuery1;
//					query = session.createSQLQuery(sqlQuery);
//					query.setParameter(0, vendeureId);
//				}
//			}
//			
//			
//
//			List<Object[]> objects = query.list();
//
//			for (Object[] obj : objects) {
//				UserSubjectVO us = new UserSubjectVO();
//				us.setProspectName(getStringValue(obj[0]));
//				us.setProspectEmail(getStringValue(obj[1]));
//				us.setProspectPhone(getStringValue(obj[2]));
//				us.setVendeurtName(getStringValue(obj[3]));
//				us.setSubjectName(getStringValue(obj[4]));
//				
//				uss.add(us);
//			}
//			session.close();
//
//		} catch (Exception e) {
//			e.printStackTrace();
//		} finally {
//			return uss;
//		}
//	}
	
	public List<Level> searchLevel(String searchText){
		System.out.println("dao "+ searchText);
		List<Level> lvs = new ArrayList<Level>();
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			
			String sqlQuery ="SELECT LEVEL_ID, NAME FROM LEVELS WHERE NAME LIKE ?";
		
				Query query = session.createSQLQuery(sqlQuery);
				query.setParameter(0, "%"+ searchText.toLowerCase()+"%");
				List<Object[]> objects = query.list();

				for (Object[] obj : objects) {
					Level lv = new Level();
					lv.setId(getLongValue(obj[0]));
					lv.setName(getStringValue(obj[1]));
					lvs.add(lv);
				}
				session.close();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return lvs;
		}
	}
	
//	/* Recupération de tous les Levels qui n'ont pas Licence et Master dans leur nom 24092020 */
//	public List<Level> searchLevelNotLicenceOrMaster(){
//		System.out.println("dao ");
//		List<Level> lvs = new ArrayList<Level>();
//		try {
//			Session session = getHibernateTemplate().getSessionFactory().openSession();
//			
//			String sqlQuery ="SELECT LEVEL_ID, NAME FROM LEVELS WHERE NAME NOT LIKE ? OR NAME NOT LIKE ?";
//		
//				Query query = session.createSQLQuery(sqlQuery);
//				String searchText1 = "Licence";
//				query.setParameter(0, "%"+ searchText1.toLowerCase()+"%");
//				String searchText2 = "Master";
//				query.setParameter(1, "%"+ searchText2.toLowerCase()+"%");
//				List<Object[]> objects = query.list();
//
//				for (Object[] obj : objects) {
//					Level lv = new Level();
//					lv.setId(getLongValue(obj[0]));
//					lv.setName(getStringValue(obj[1]));
//					lvs.add(lv);
//				}
//				session.close();
//		} catch (Exception e) {
//			e.printStackTrace();
//		} finally {
//			return lvs;
//		}
//	}
	
	
	public  List<OnlineRegistration> searchUserOnlineRegistration(Long userId) {
		// TODO Auto-generated method stub
		DetachedCriteria crit = DetachedCriteria.forClass(OnlineRegistration.class);
		crit.createCriteria("user").add(Restrictions.eq("id",userId));
		List l = getHibernateTemplate().findByCriteria(crit);
	
			return l;
		
	}
	
	public List<UserOnlineRegistrationVO> getOlineUserRegistrationVO(SearchInvoice searchInvoice){
		List<UserOnlineRegistrationVO> pts = new ArrayList<UserOnlineRegistrationVO>();
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();

			String sqlQuery ="SELECT O.LEVEL_ID, L.NAME, COUNT(CASE WHEN O.STATUS = 0 THEN  USER_ID END) AS Attente, "
	                 +" COUNT(CASE WHEN O.STATUS = 1 THEN  USER_ID END) AS Approuvée,"
	                 +" COUNT(CASE WHEN O.STATUS = 2 THEN  USER_ID END) AS Rejeté,"
	                 +" COUNT(CASE WHEN O.STATUS = 3 THEN  USER_ID END) AS Inscrit"
					 +" FROM LEVELS L LEFT JOIN ONLINE_REGISTRATION O ON(L.LEVEL_ID = O.LEVEL_ID)"
					 +" WHERE O.VISITE_DATE BETWEEN ? AND ? OR O.CREATE_DATE BETWEEN ? AND ? GROUP BY LEVEL_ID, L.NAME";

			Query query = session.createSQLQuery(sqlQuery);
			query.setParameter(0, searchInvoice.getBeginDate());
			query.setParameter(1, searchInvoice.getEndDate());
			query.setParameter(2, searchInvoice.getBeginDate());
			query.setParameter(3, searchInvoice.getEndDate());
			List<Object[]> objects = query.list();

			for (Object[] obj : objects) {
				UserOnlineRegistrationVO lc = new UserOnlineRegistrationVO();
				lc.setId(getLongValue(obj[0]));
				lc.setLevelName(getStringValue(obj[1]));
				lc.setStatus1(getLongValue(obj[2]));
				lc.setStatus2(getLongValue(obj[3]));
				lc.setStatus3(getLongValue(obj[4]));
				lc.setStatus4(getLongValue(obj[5]));
				
				pts.add(lc);
			}
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return pts;
		}
	}
	
	public List<UserSubjectVO> getOlineRegistrationUsers(SearchInvoice searchInvoice){
		List<UserSubjectVO> pts = new ArrayList<UserSubjectVO>();
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();

			String sqlQuery ="SELECT CONCAT_WS(' ', P.LAST_NAME, P.FIRST_NAME) PROSPECT, P.E_MAIL, P.PHONE,"
					+" CONCAT_WS(' ', V.LAST_NAME, V.FIRST_NAME) VENDEUR, O.STATUS "
					+" FROM ONLINE_REGISTRATION O LEFT JOIN USERS P ON (O.USER_ID = P.USER_ID)"
					+" LEFT JOIN USERS V ON (V.USER_ID = P.SELLER)" 
					+" WHERE (O.VISITE_DATE BETWEEN ? AND ? OR O.CREATE_DATE BETWEEN ? AND ?) AND  O.LEVEL_ID = ?";

			Query query = session.createSQLQuery(sqlQuery);
			query.setParameter(0, searchInvoice.getBeginDate());
			query.setParameter(1, searchInvoice.getEndDate());
			query.setParameter(2, searchInvoice.getBeginDate());
			query.setParameter(3, searchInvoice.getEndDate());
			query.setParameter(4, searchInvoice.getId());
			List<Object[]> objects = query.list();

			for (Object[] obj : objects) {
				UserSubjectVO lc = new UserSubjectVO();
				lc.setProspectName(getStringValue(obj[0]));
				lc.setProspectEmail(getStringValue(obj[1]));
				lc.setProspectPhone(getStringValue(obj[2]));
				lc.setVendeurtName(getStringValue(obj[3]));
				lc.setStatus(getLongValue(obj[4]));
				lc.setStatusDescription(statusDescription(getLongValue(obj[4])));	
				pts.add(lc);
			}
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return pts;
		}
	}
	
	private String statusDescription(Long status){
		if(status==0)
			return "Prospect";
		else if(status==1)
			return "Pré-inscrit"; 
		else if(status==2)
			return "Rejeté";
		else if(status==3)
			return "Inscrit";
		else if(status==4)
			return "Archivé";
		else if(status==5)
			return "Dem Pré";
		else
			return "Inconnu";
	}
	
	public List<AnyVO> getCyclesBySchoolyear(Long schoolYearId){
		List<AnyVO> pts = new ArrayList<AnyVO>();
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();

			String sqlQuery = "SELECT DISTINCT CY.CYCLE_ID, SCY.SCHOOLYEAR_ID, CONCAT_WS(' ', CY.NAME, SCY.NAME) LEVELSCHOOLYEAR"
					+" FROM CYCLE CY INNER JOIN COLLEGE CO ON(CO.CYCLE_ID = CY.CYCLE_ID)"
					+" INNER JOIN LEVELS L ON(CO.COLLEGE_ID = L.COLLEGE_ID)"
					+" INNER JOIN ONLINE_REGISTRATION O ON(O.LEVEL_ID = L.LEVEL_ID)"
					+" LEFT OUTER JOIN SCHOOLYEAR SCY ON(O.SCHOOLYEAR_ID = SCY.SCHOOLYEAR_ID)"
					+" WHERE O.SCHOOLYEAR_ID = ? ORDER BY LEVELSCHOOLYEAR DESC";

			Query query = session.createSQLQuery(sqlQuery);
			query.setParameter(0, schoolYearId);
			
			List<Object[]> objects = query.list();

			for (Object[] obj : objects) {
				AnyVO lc = new AnyVO();
				lc.setId1(getLongValue(obj[0]));
				lc.setId2(getLongValue(obj[1]));
				lc.setString1(getStringValue(obj[2]));	
				pts.add(lc);
			}
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return pts;
		}
	}
	

	public List<AnyVO> getLevelsBySchoolyearAndCycle(Long schoolYearId, Long cycleId){
		List<AnyVO> pts = new ArrayList<AnyVO>();
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			System.out.println("here we are "+schoolYearId + " "+ cycleId);

			String sqlQuery = " SELECT O.LEVEL_ID, L.NAME,COUNT(CASE WHEN O.STATUS = 3 THEN  USER_ID END) AS INSCRIT,"
					+" COUNT(CASE WHEN O.STATUS = 1 THEN  USER_ID END) AS PREINSCRIPTION,CAST(NULL AS CHAR) N1,"
					+" COUNT(CASE WHEN O.STATUS = 5 THEN  USER_ID END) AS DEMPRE,"
					+" COUNT(CASE WHEN O.STATUS = 0 THEN  USER_ID END) AS PROSPECT,"
					+" COUNT(CASE WHEN O.STATUS = 2 THEN  USER_ID END) AS REJETE"
					+" FROM ONLINE_REGISTRATION O INNER JOIN LEVELS L ON(O.LEVEL_ID=L.LEVEL_ID)"
					+" INNER JOIN COLLEGE CO ON(L.COLLEGE_ID = CO.COLLEGE_ID)"
					+" INNER JOIN CYCLE CY ON (CO.CYCLE_ID = CY.CYCLE_ID)"
					+" WHERE O.SCHOOLYEAR_ID = ? AND CY.CYCLE_ID = ?"
					+" GROUP BY  O.LEVEL_ID,L.NAME " ;

			Query query = session.createSQLQuery(sqlQuery);
			query.setParameter(0, schoolYearId);
			query.setParameter(1, cycleId);
			
			
			List<Object[]> objects = query.list();

			for (Object[] obj : objects) {
				AnyVO lc = new AnyVO();
				lc.setId1(getLongValue(obj[0]));
				lc.setString1(getStringValue(obj[1]));	
				lc.setStatus1(getLongValue(obj[2]));
				lc.setStatus2(getLongValue(obj[3]));
				lc.setStatus3(getLongValue(obj[4]));
				lc.setStatus4(getLongValue(obj[5]));
				lc.setStatus5(getLongValue(obj[6]));
				lc.setStatus6(getLongValue(obj[7]));
				lc.setStatus7((obj[2]==null?0:new Long(obj[2].toString()))
						+(obj[3]==null?0:new Long(obj[3].toString()) )
						+(obj[4]==null?0:new Long(obj[4].toString()) )
						+(obj[5]==null?0:new Long(obj[5].toString()) )
						+(obj[6]==null?0:new Long(obj[6].toString()) )
						+(obj[7]==null?0:new Long(obj[7].toString()) ));
				pts.add(lc);
			}
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return pts;
		}
	}

	
	public List<AnyVO> getLevelsBySchoolyearAndCycleFromScoolday(Long schoolYearId, Long cycleId){
		List<AnyVO> pts = new ArrayList<AnyVO>();
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			System.out.println(schoolYearId + " "+ cycleId);

			String sqlQuery =" SELECT O.LEVEL_ID, L.NAME,COUNT(CASE WHEN STATUS = 3 THEN  STATUS END) AS INSCRIT,"
					+" COUNT(CASE WHEN STATUS = 1 THEN  STATUS END) AS PREINSCRIPTION,"
					+" COUNT(CASE WHEN STATUS = 5 THEN  STATUS END) AS DEMPREINSCSCOOLDAY,"
					+" COUNT(CASE WHEN STATUS = 5 THEN  STATUS END) AS DEMPREINS,"
					+" COUNT(CASE WHEN STATUS = 0 THEN  STATUS END) AS PROSPECT,"
					+" COUNT(CASE WHEN STATUS = 2 THEN  STATUS END) AS REJETE"
					+" FROM ONLINE_REGISTRATION O INNER JOIN LEVELS L ON(O.LEVEL_ID=L.LEVEL_ID)"
					+" INNER JOIN COLLEGE CO ON(L.COLLEGE_ID = CO.COLLEGE_ID)"
					+" INNER JOIN CYCLE CY ON (CO.CYCLE_ID = CY.CYCLE_ID)"
					+" WHERE O.SCHOOLYEAR_ID = ? AND CY.CYCLE_ID = ? AND UPPER(O.EVENT) NOT LIKE ?"
					+" GROUP BY 1,2";

			Query query = session.createSQLQuery(sqlQuery);
			query.setParameter(0, schoolYearId);
			query.setParameter(1, cycleId);
			query.setParameter(2, "%"+ "SAISIE".toUpperCase() + "%" );
			List<Object[]> objects = query.list();

			for (Object[] obj : objects) {
				AnyVO lc = new AnyVO();
				lc.setId1(getLongValue(obj[0]));
				lc.setString1(getStringValue(obj[1]));	
				lc.setStatus1(getLongValue(obj[2]));
				lc.setStatus2(getLongValue(obj[3]));
				lc.setStatus3(getLongValue(obj[4]));
				lc.setStatus4(getLongValue(obj[5]));
				lc.setStatus5(getLongValue(obj[6]));
				lc.setStatus6(getLongValue(obj[7]));
				lc.setStatus7((obj[2]==null?0:new Long(obj[2].toString()))
						+(obj[3]==null?0:new Long(obj[3].toString()) )
						+(obj[4]==null?0:new Long(obj[4].toString()) )
						+(obj[5]==null?0:new Long(obj[5].toString()) )
						+(obj[6]==null?0:new Long(obj[6].toString()) )
						+(obj[7]==null?0:new Long(obj[7].toString()) ));
				pts.add(lc);
			}
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return pts;
		}
	}
	
	public List<AnyVO> getLevelsBySchoolyearAndCycleOnSite(Long schoolYearId, Long cycleId){
		List<AnyVO> pts = new ArrayList<AnyVO>();
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			System.out.println(schoolYearId + " "+ cycleId);

			String sqlQuery =" SELECT O.LEVEL_ID, L.NAME,COUNT(CASE WHEN STATUS = 3 THEN  STATUS END) AS INSCRIT,"
					+" COUNT(CASE WHEN STATUS = 1 THEN  STATUS END) AS PREINSCRIPTION,"
					+" COUNT(CASE WHEN STATUS = 4 THEN  STATUS END) AS DEMPREINSCSCOOLDAY,"
					+" COUNT(CASE WHEN STATUS = 4 THEN  STATUS END) AS DEMPREINS,"
					+" COUNT(CASE WHEN STATUS = 0 THEN  STATUS END) AS PROSPECT,"
					+" COUNT(CASE WHEN STATUS = 2 THEN  STATUS END) AS REJETE"
					+" FROM ONLINE_REGISTRATION O INNER JOIN LEVELS L ON(O.LEVEL_ID=L.LEVEL_ID)"
					+" INNER JOIN COLLEGE CO ON(L.COLLEGE_ID = CO.COLLEGE_ID)"
					+" INNER JOIN CYCLE CY ON (CO.CYCLE_ID = CY.CYCLE_ID)"
					+" WHERE O.SCHOOLYEAR_ID = ? AND CY.CYCLE_ID = ? AND UPPER(O.EVENT) LIKE ?"
					+" GROUP BY 1,2";

			Query query = session.createSQLQuery(sqlQuery);
			query.setParameter(0, schoolYearId);
			query.setParameter(1, cycleId);
			query.setParameter(2, "%"+ "SAISIE".toUpperCase() + "%" );
			List<Object[]> objects = query.list();

			for (Object[] obj : objects) {
				AnyVO lc = new AnyVO();
				lc.setId1(getLongValue(obj[0]));
				lc.setString1(getStringValue(obj[1]));	
				lc.setStatus1(getLongValue(obj[2]));
				lc.setStatus2(getLongValue(obj[3]));
				lc.setStatus3(getLongValue(obj[4]));
				lc.setStatus4(getLongValue(obj[5]));
				lc.setStatus5(getLongValue(obj[6]));
				lc.setStatus6(getLongValue(obj[7]));
				lc.setStatus7((obj[2]==null?0:new Long(obj[2].toString()))
						+(obj[3]==null?0:new Long(obj[3].toString()) )
						+(obj[4]==null?0:new Long(obj[4].toString()) )
						+(obj[5]==null?0:new Long(obj[5].toString()) )
						+(obj[6]==null?0:new Long(obj[6].toString()) )
						+(obj[7]==null?0:new Long(obj[7].toString()) ));
				pts.add(lc);
			}
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return pts;
		}
	}
	
	public List<AnyVO> getProspectByStatusAndLevel(AnyVO any){
		List<AnyVO> pts = new ArrayList<AnyVO>();
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			System.out.println("annee "+ any.getId3() + " Niveau"+ any.getId4()+" flag"+ any.getFlag());

			String sqlQuery =" SELECT CONCAT_WS(' ', P.LAST_NAME, P.FIRST_NAME) PROSPECT, P.E_MAIL, P.PHONE, "
					+" P.CITY_RESIDENCE, P.ADDRESS, P.SEX,"
					+" CONCAT_WS(' ', V.LAST_NAME, V.FIRST_NAME) VENDEUR, O.STATUS,  O.LEVEL_ID"
					+" FROM ONLINE_REGISTRATION O LEFT JOIN USERS P ON (O.USER_ID = P.USER_ID)"
					+" LEFT JOIN USERS V ON (V.USER_ID = P.SELLER) "
					+" WHERE  O.LEVEL_ID = ? AND O.SCHOOLYEAR_ID = ?";
			String sqlQ = "";
			if(any.getFlag().equals("SC"))
				sqlQ = " AND UPPER(O.EVENT) NOT LIKE ?";
			if(any.getFlag().equals("SITE"))
				sqlQ = " AND UPPER(O.EVENT) LIKE ?";
			
			sqlQuery += sqlQ;
			Query query = session.createSQLQuery(sqlQuery);
			
			//query.setParameter(2, "%"+ "SAISIE".toUpperCase() + "%" );
			query.setParameter(0, any.getId4());
			query.setParameter(1, any.getId3());
			if(any.getFlag().equals("SC")){
//				query.setParameter(0, any.getId4());
//				query.setParameter(1, any.getId3());
				query.setParameter(2, "%"+ "SAISIE".toUpperCase() + "%" );
			}
			else if(any.getFlag().equals("SITE")){
//				query.setParameter(0, any.getId4());
//				query.setParameter(1, any.getId3());
				query.setParameter(2, "%"+ "SAISIE".toUpperCase() + "%" );
			}
			
			
			List<Object[]> objects = query.list();

			for (Object[] obj : objects) {
				AnyVO lc = new AnyVO();
				lc.setString1(getStringValue(obj[0]));
				lc.setString2(getStringValue(obj[1]));	
				lc.setString3(getStringValue(obj[2]));
				lc.setString4(getStringValue(obj[3]));	
				lc.setString5(getStringValue(obj[4]));	
				lc.setString6(getStringValue(obj[5].toString()));	
				lc.setString7(getStringValue(obj[6]));	
				lc.setStatus1(getLongValue(obj[7]));
				lc.setId1(getLongValue(obj[8]));
				lc.setString8(getStringValue(statusDescription(getLongValue(obj[7]))));
				
				pts.add(lc);
			}
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return pts;
		}
	}
	
	public List<AnyVO> getStudentBySchoolYearAndClass(AnyVO any){
		List<AnyVO> pts = new ArrayList<AnyVO>();
		String sqlQ = " ";
		try {
			System.out.println("classe "+ any.getId1());
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			

			String sqlQuery ="SELECT U.LAST_NAME, U.FIRST_NAME, U.E_MAIL, U.SEX, U.PHONE, U.USER_ID "
					+" FROM USERS U INNER JOIN STUDENT ST ON(U.USER_ID = ST.USER_ID)"
					+" INNER JOIN SENROLLMENT SE ON (SE.STUDENT_ID = ST.STUDENT_ID)"
					;
			if(any.getId1() != null && any.getId2() != null)
				sqlQ += " WHERE SE.CLASS_ID = ? AND SCHOOLYEAR_ID = ?" ;
			else if(any.getId1() == null  && any.getId2() != null)
				sqlQ += " WHERE SCHOOLYEAR_ID = ?" ;
			else if( any.getId2() == null && any.getId1() != null)
				sqlQ += " WHERE SE.CLASS_ID = ? " ;
			sqlQuery += sqlQ;
			Query query = session.createSQLQuery(sqlQuery);
			if(any.getId1() != null && any.getId2() != null){
				query.setParameter(0, any.getId1());
				query.setParameter(1, any.getId2());
			}
			else if(any.getId1() == null  && any.getId2() != null){
				query.setParameter(0, any.getId2());
			}
			else if( any.getId2() == null && any.getId1() != null){
				query.setParameter(0, any.getId1());
			}
			
			
			List<Object[]> objects = query.list();

			for (Object[] obj : objects) {
				AnyVO lc = new AnyVO();
				lc.setString1(getStringValue(obj[0]));
				lc.setString2(getStringValue(obj[1]));	
				lc.setString3(getStringValue(obj[2]));
				lc.setString4(getStringValue(obj[3].toString()));	
				lc.setString5(getStringValue(obj[4]));	
				lc.setId1(this.getLongValue(obj[5]));
				
				pts.add(lc);
			}
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return pts;
		}
	}
	
	public List<AnyVO> adminKiosk(){
		List<AnyVO> pts = new ArrayList<AnyVO>();
		String sqlQ = " ";
		try {
			
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			

			String sqlQuery ="SELECT U.LAST_NAME, U.FIRST_NAME, U.PHONE, CI ARRIVE, CO DEPART "
					+" FROM USERS U INNER JOIN CICO C ON(U.USER_ID = C.USER_ID) WHERE ROLE != 7"
					+" ORDER BY  ARRIVE DESC, U.LAST_NAME" ;
		
			Query query = session.createSQLQuery(sqlQuery);
			
			
			List<Object[]> objects = query.list();

			for (Object[] obj : objects) {
				AnyVO lc = new AnyVO();
				lc.setString1(getStringValue(obj[0]));
				lc.setString2(getStringValue(obj[1]));	
				lc.setString3(getStringValue(obj[2]));
				lc.setDate1(getDateValue(obj[3]));	
				lc.setDate2(getDateValue(obj[4]));	
				
				
				pts.add(lc);
			}
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return pts;
		}
	}
	
	public List<GetConge> getEmployeeAllConge(Long empId){
		List<GetConge> pts = new ArrayList<GetConge>();
		String sqlQ = " ";
		try {
			
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			

			String sqlQuery =" SELECT GETCONGE_ID, EMPLOYEE_ID, NUMBER_OF_DAY, START_DATE, END_DATE, STATUS, "
							+ " COMMENTAIRE, CLOSE,NUMBER_OF_DAY_EFFECTIVE FROM GETCONGE WHERE EMPLOYEE_ID = ?" ;
		
			Query query = session.createSQLQuery(sqlQuery);
			query.setParameter(0, empId);
			
			List<Object[]> objects = query.list();

			for (Object[] obj : objects) {
				GetConge lc = new GetConge();
				lc.setId(getLongValue(obj[0]));
				lc.setEmpId(getLongValue(obj[1]));
				lc.setNumberOfDay(getDoubleValue(obj[2]));
				lc.setStartDate(getDateValue(obj[3]));	
				lc.setEndDate(getDateValue(obj[4]));
				lc.setStatus(obj[5]==null?0:new Short(obj[5].toString()));
				lc.setStatuDescription(congeState(obj[5]==null?0:new Short(obj[5].toString())));
				lc.setCommentaire(getStringValue(obj[6]));
				lc.setClose(obj[7]==null?0:new Short(obj[7].toString()));
				lc.setNumberOfDayEffective(getDoubleValue(obj[8]));
				lc.setCloseDescription(closeState(obj[7]==null?0:new Short(obj[7].toString())));
				
				
				pts.add(lc);
			}
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return pts;
		}
	}
	
	private String congeState(Short st){
		if(st==0)
			return "Demandé";
			else if(st==1)
				return "Jouit";
			else return "Inconnu";
	}
	
	private Boolean closeState(Short st){
		if(st==0)
			return false;
			else if(st==1)
				return true;
			else return false;
	}
	
	public List<CongeHistory> getEmployeeCongeHistory(Long empId){
		List<CongeHistory> pts = new ArrayList<CongeHistory>();
		String sqlQ = " ";
		try {		
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			String sqlQuery =" SELECT TIMESTAMPDIFF(MONTH,C.START_DATE, CURDATE())*2.5 AJOUIR, SUM(G.NUMBER_OF_DAY_EFFECTIVE) JOUI, "
							+" (TIMESTAMPDIFF(MONTH,C.START_DATE, CURDATE())*2.5) - SUM(G.NUMBER_OF_DAY_EFFECTIVE) REST "
							+" FROM CONTRACT C INNER JOIN EMPLOYEE E ON(C.EMPLOYEE_ID = E.EMPLOYEE_ID) "
							+" INNER JOIN GETCONGE G ON(G.EMPLOYEE_ID = E.EMPLOYEE_ID) "
							+" WHERE E.EMPLOYEE_ID = ? AND G.STATUS = ? ";
			Query query = session.createSQLQuery(sqlQuery);
			query.setParameter(0, empId);
			query.setParameter(1, 1);
			List<Object[]> objects = query.list();
			for (Object[] obj : objects) {
				CongeHistory lc = new CongeHistory();
				lc.setaJouir(getDoubleValue(obj[0]));
				lc.setJoui(getDoubleValue(obj[1]));
				lc.setRestAJouir(getDoubleValue(obj[2]));
				pts.add(lc);
			}
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return pts;
		}
	}
	
	/* Mise à jour de la paie d'une période - Recupération de la liste des employés actifs qui n'étaient pas pris en compte avant */
	public List<Employee> findNewActiveEmployeesPeriode(Periode periode) {
		List<Employee> newEmployeesId = new ArrayList<Employee>();
		String sqlQ = " ";
		try {		
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			String sqlQuery =" SELECT E.EMPLOYEE_ID, E.LAST_NAME, E.FIRST_NAME FROM EMPLOYEE E " + 
					"WHERE E.STATUS = 1 " + 
					"AND " + 
					"NOT EXISTS (SELECT PS.EMPLOYEE_ID FROM PAY_SLIP PS WHERE PS.EMPLOYEE_ID = E.EMPLOYEE_ID AND PS.PERIODE_ID=?)";
			
			Query query = session.createSQLQuery(sqlQuery);
			query.setParameter(0, periode.getId());
			
			List<Object[]> objects = query.list();
			for (Object[] obj : objects) {
				Employee emp = new Employee();
				emp.setId(getLongValue(obj[0]));
				newEmployeesId.add(emp);
			}
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return newEmployeesId;
		}
	}

	public List<Level> searchLevelNotLicenceOrMaster(){
		System.out.println("dao ");
		List<Level> lvs = new ArrayList<Level>();
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			
			String sqlQuery ="SELECT LEVEL_ID, NAME FROM LEVELS WHERE NAME NOT LIKE ? OR NAME NOT LIKE ?";
		
				Query query = session.createSQLQuery(sqlQuery);
				String searchText1 = "Licence";
				query.setParameter(0, "%"+ searchText1.toLowerCase()+"%");
				String searchText2 = "Master";
				query.setParameter(1, "%"+ searchText2.toLowerCase()+"%");
				List<Object[]> objects = query.list();

				for (Object[] obj : objects) {
					Level lv = new Level();
					lv.setId(getLongValue(obj[0]));
					lv.setName(getStringValue(obj[1]));
					lvs.add(lv);
				}
				session.close();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return lvs;
		}
	}
	
	public List<College> getActiveCollegeFormationsProfessionnelles(){
		List<College> colleges = new ArrayList<>();
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			
			String sqlQuery ="SELECT COLLEGE_ID, NAME, COLLEGE_TYPE FROM COLLEGE WHERE COLLEGE_TYPE = 1 AND STATUS = 1";
		
				Query query = session.createSQLQuery(sqlQuery);

				List<Object[]> objects = query.list();

				for (Object[] obj : objects) {
					College clg = new College();
					clg.setId(getLongValue(obj[0]));
					clg.setName(getStringValue(obj[1]));
					clg.setCollegeType(new Short(obj[2].toString()));
					clg.setStatus(true);
					colleges.add(clg);
				}
				session.close();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return colleges;
		}
	}
	
	public List<College> getActiveCollegeFormationsProfessionnellesEtEcolesByCycle(Cycle cycle){
		List<College> colleges = new ArrayList<>();
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			
			String sqlQuery ="SELECT COLLEGE_ID, NAME, COLLEGE_TYPE, DESCRIPTION FROM COLLEGE WHERE CYCLE_ID = ? AND STATUS = 1 "
								+" ORDER BY ORDREAFFICHAGEMENUSITEWEB DESC";
		
				Query query = session.createSQLQuery(sqlQuery);
				query.setParameter(0, cycle.getId());
				List<Object[]> objects = query.list();

				for (Object[] obj : objects) {
					College clg = new College();
					clg.setId(getLongValue(obj[0]));
					clg.setName(getStringValue(obj[1]));
					clg.setCollegeType(new Short(obj[2].toString()));
					clg.setDescription(getStringValue(obj[3]));
					clg.setStatus(true);
					colleges.add(clg);
				}
				session.close();
				
					
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return colleges;
		}
	}
	
	public List<Level> getActiveLevelsByCollege(College college){

		List<Level> lvs = new ArrayList<Level>();
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			
			String sqlQuery ="SELECT LEVEL_ID, NAME FROM LEVELS WHERE COLLEGE_ID = ? AND STATUS = 1";
		
				Query query = session.createSQLQuery(sqlQuery);
				query.setParameter(0, college.getId());
				List<Object[]> objects = query.list();

				for (Object[] obj : objects) {
					Level lv = new Level();
					lv.setId(getLongValue(obj[0]));
					lv.setName(getStringValue(obj[1]));
					lvs.add(lv);
				}
				session.close();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return lvs;
		}
	}
	
	public List<StudentEnrollment> getStudentEnrollmentsBySchoolYearAndClass(Long schoolYearId, Long classeId) {
		List<StudentEnrollment> studentEnrollments=new ArrayList<>();
		
		DetachedCriteria crit = DetachedCriteria.forClass(StudentEnrollment.class);
		crit.add(Restrictions.eq("schoolYear.id", schoolYearId));
		crit.add(Restrictions.eq("levelClass.id", classeId));

		studentEnrollments = (List<StudentEnrollment>) getHibernateTemplate().findByCriteria(crit);
		
		return studentEnrollments;
	}
	
	public List<StudentVO> getStudentVOBySchoolYearAndClass(Long schoolYearId, Long classeId){
		Session session = getHibernateTemplate().getSessionFactory().openSession();
		List<StudentVO> students=new ArrayList<>();
		try {
			String sql = "SELECT ST.STUDENT_ID, ST.MATRICULE, U.FIRST_NAME, U.LAST_NAME " + 
					"FROM  STUDENT ST INNER JOIN SENROLLMENT SRL ON (ST.STUDENT_ID=SRL.STUDENT_ID) " + 
					"INNER JOIN CLASS CL ON (SRL.CLASS_ID = CL.CLASS_ID AND CL.CLASS_ID = ? ) " + 
					"INNER JOIN LEVELS LVL ON (CL.LEVEL_ID = LVL.LEVEL_ID)  " + 
					"INNER JOIN COLLEGE COLG ON LVL.COLLEGE_ID = COLG.COLLEGE_ID  " + 
					"INNER JOIN CYCLE CYC ON (COLG.CYCLE_ID = CYC.CYCLE_ID ) " + 
					"INNER JOIN USERS U ON (ST.USER_ID = U.USER_ID)  " + 
					"INNER JOIN SCHOOLYEAR SY ON (SRL.SCHOOLYEAR_ID = SY.SCHOOLYEAR_ID AND SY.SCHOOLYEAR_ID= ? ) " + 
					"LEFT OUTER JOIN  COUNTRY C ON ( C.COUNTRY_ID=U.COUNTRY_ORIGIN)  " + 
					"LEFT OUTER JOIN SCHOOL SC ON 1 = 1  " + 
					"WHERE CL.CLASS_ID NOT IN   " + 
					"(SELECT SENROLL.CLASS_ID  " + 
					"FROM SENROLLMENT SENROLL  " + 
					"WHERE SENROLL.STUDENT_ID=SRL.STUDENT_ID AND SENROLL.ENROLLMENT_DATE < SRL.ENROLLMENT_DATE  " + 
					"AND SENROLL.SCHOOLYEAR_ID != SRL.SCHOOLYEAR_ID " + 
					") " + 
					"ORDER BY CL.NAME, COLG.NAME, U.LAST_NAME, U.FIRST_NAME";
			
			Query query = session.createSQLQuery(sql);
			
			query.setParameter(0, classeId);
			query.setParameter(1, schoolYearId);
	
			List<Object[]> objects = query.list();
	
			for (Object[] obj : objects) {
				StudentVO s = new StudentVO();
				s.setId(getLongValue(obj[0]));
				s.setMatricule((String) obj[1]);
				s.setFirstName((String) obj[2]);
				s.setLastName((String) obj[3]);
				
				students.add(s);
			}
			System.out.println(students.size());
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return students;
		}

	}
	
	
	public List<Course> getCoursesBySchoolYearAndClassAndTermAndSessionType(Long schoolYearId, Long classeId, Long termId, Short sessionTypeId) {
		List<Course> courses=new ArrayList<>();
		
		DetachedCriteria crit = DetachedCriteria.forClass(Course.class);
		crit.add(Restrictions.eq("schoolYear.id", schoolYearId));
		crit.add(Restrictions.eq("classe.id", classeId));
		crit.add(Restrictions.eq("term.id", termId));
		crit.add(Restrictions.eq("sessionType", sessionTypeId));

		courses = (List<Course>) getHibernateTemplate().findByCriteria(crit);
		
		return courses;
	}
	
	public List<StudentCourse> getResgisteredCourseByStudent(Student student, Course course) {
		List<StudentCourse> studentCourses = new ArrayList<>();
		
		DetachedCriteria crit = DetachedCriteria.forClass(StudentCourse.class);
		crit.add(Restrictions.eq("student.id", student.getId()));
		crit.add(Restrictions.eq("course.id", course.getId()));

		studentCourses = (List<StudentCourse>) getHibernateTemplate().findByCriteria(crit);
		
		return studentCourses;
	}
	

	
//	//Implement method to find the information about the course which the teacher has now
//	@Override
//	public Map<String, Object> getTeacherInfosCourseNow(Cico cico) {
//		Date date = new Date();//cico.getCi();//new Date();
//		SimpleDateFormat sdf = new SimpleDateFormat("yyyy MM dd hh:mm:ss", Locale.FRENCH);
//
//		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy MM dd HH:mm:ss", new Locale("fr", "DK"));
//		
//		java.time.LocalDateTime lclDatetime = java.time.LocalDateTime.now();
//		List<CourseVO> listCourseToDoVo = new ArrayList<CourseVO>();
//		List<TimeSheetEntryDetail> listTimeSheetEntryDetail = new ArrayList<TimeSheetEntryDetail>();
//		Map<String, Object> mapData = new HashMap<String, Object>();
//		mapData.put("timeSheetEntryDetail", null);
//		mapData.put("listTimeSheetEntryDetail", new ArrayList<TimeSheetEntryDetail>());
//		mapData.put("listCourseToDoVo", new ArrayList<CourseVO>());
//	
//		mapData.put("arriveOrGo", "");
//		
//		mapData.put("cicoId", cico.getId());
//		
//		mapData.put("statusLatente", "ok");
//		try {
//			
////			Session session = getHibernateTemplate().getSessionFactory().openSession();
//			
//			if (cico.getCo() != null) {//Depart du prof
//				/*String sqlQuery = "SELECT TSD.TIME_SHEET_ENTRY_DETAIL_ID, "
//						+ "TP.END_HOUR, TP.END_MINUTE, C.COURSE_ID, C.TEACHER_ID, "
//						+ "TSD.TIME_SHEET_DATE, TSD.START_TIME, TP.BEGIN_HOUR, TP.BEGIN_MINUTE, "
//						+ "TSE.TIME_SHEET_ENTRY_ID, TSE.HOURS, TSD.CICO_ID "
//						+ "FROM TIME_SHEET_ENTRY_DETAIL TSD "
//						+ "INNER JOIN CICO CC ON TSD.CICO_ID = CC.CICO_ID "
//						+ "INNER JOIN TIME_SHEET_ENTRY TSE ON TSD.TIME_SHEET_ENTRY_ID = TSE.TIME_SHEET_ENTRY_ID "
//						+ "INNER JOIN COURSE C ON TSE.COURSE_ID = C.COURSE_ID "
//						+ "INNER JOIN TIMETABLE TT ON C.COURSE_ID = TT.COURSE_ID "
//						+ "INNER JOIN WEEKDAY W ON TT.WEEKDAY_ID = W.WEEKDAY_ID "
//						+ "INNER JOIN TIME_PERIOD TP ON TT.TIME_PERIOD_ID = TP.TIME_PERIOD_ID "
//						+ "AND TSD.BEGIN_NORMAL_HOURS_COURS = TP.BEGIN_HOUR AND TSD.BEGIN_NORMAL_MINUTES_COURS = TP.BEGIN_MINUTE "
//						+ "WHERE TSD.CICO_ID = ? "
//						+ "GROUP BY TSD.TIME_SHEET_ENTRY_DETAIL_ID";
//				
//				Query query = session.createSQLQuery(sqlQuery);
//				query.setParameter(0, cico.getId());
//
//				List<Object[]> objects = query.list();
//				
//				List<TimeSheetEntryDetail> timeSDetails = new ArrayList<TimeSheetEntryDetail>();
//				int index = -1;
//				Date normalDateFinish = null;
//				Date dateScanContinueOrEndCourse = null;
//				for(Object[] obj : objects) {
//					
//						TimeSheetEntryDetail timeSD = new TimeSheetEntryDetail();
//						timeSD.setId(getLongValue(obj[0]));
//						timeSD.setStartTime((Date) obj[6]);
//						timeSD.setTimeSheetEntryId(getLongValue(obj[9]));
//						timeSD.setId(getLongValue(obj[0]));
//						timeSD.setStartTime((Date) obj[6]);
//						TimeSheetEntry tse = new TimeSheetEntry();
//						tse.setHours(new Double(obj[10].toString()));
//						timeSD.setTimeSheetEntry(tse);
//						
//						normalDateFinish = Date.from(
//								lclDatetime
//									.withHour(new Integer(obj[1].toString()).intValue())
//									.withMinute(new Integer(obj[2].toString()).intValue())
//									.withSecond(59)
//									.atZone(ZoneId.systemDefault()).toInstant()
//								);
//						dateScanContinueOrEndCourse = null;
//						if(this.getTimeLocal(normalDateFinish).compareTo(this.getTimeLocal(date)) <= 0) {//Verifier si le cours est deja fini
//							dateScanContinueOrEndCourse = normalDateFinish;
//						}else {
//							dateScanContinueOrEndCourse = date;
//						}
//						timeSD.setEndTime(dateScanContinueOrEndCourse);
//						
//						listTimeSheetEntryDetail.add(timeSD);
//				}*/
//				listTimeSheetEntryDetail = this.getListTimeSheetEntryDetailNotCloseWhenTeacherGo(cico, lclDatetime, date);
//				mapData.replace("listTimeSheetEntryDetail", listTimeSheetEntryDetail);
//
//				if(listTimeSheetEntryDetail.isEmpty()){
//					mapData.replace("arriveOrGo", "go");
//				}
//				
////				session.close();
//			}
//			else {//Arrivé du prof
//				/*String sqlQuery = "SELECT * FROM (( SELECT C.COURSE_ID, C.TEACHER_ID, C.BEGIN_DATE, C.END_DATE, "
//						+ "SCY.NAME AS SCY_NAME, W.NAME, TP.TIME_PERIOD_ID, TP.BEGIN_HOUR, TP.BEGIN_MINUTE, "
//						+ "TP.END_HOUR, TP.END_MINUTE, C.SUBJECT_ID "
//						+ "FROM COURSE C "
//						+ "INNER JOIN TEACHER T ON C.TEACHER_ID = T.TEACHER_ID "
//						+ "INNER JOIN USERS U ON T.USER_ID = U.USER_ID "
//						+ "INNER JOIN TIMETABLE TT ON C.COURSE_ID = TT.COURSE_ID "
//						+ "INNER JOIN WEEKDAY W ON TT.WEEKDAY_ID = W.WEEKDAY_ID "
//						+ "INNER JOIN TIME_PERIOD TP ON TT.TIME_PERIOD_ID = TP.TIME_PERIOD_ID "
//						+ "INNER JOIN SCHOOLYEAR SCY ON C.SCHOOLYEAR_ID = SCY.SCHOOLYEAR_ID "
//						+ "WHERE U.USER_ID = ? AND W.NAME = ? AND NOW() BETWEEN SCY.BEGIN_DATE AND SCY.END_DATE "
//						+ "AND NOW() BETWEEN C.BEGIN_DATE AND C.END_DATE "
//						+ "AND TP.END_HOUR >= ? "
//						+ " ) "
//						+ "UNION DISTINCT "
//						+ "( SELECT C.COURSE_ID, C.TEACHER_ID, C.BEGIN_DATE, C.END_DATE, "
//						+ "SCY.NAME AS SCY_NAME, W.NAME, TP.TIME_PERIOD_ID, TP.BEGIN_HOUR, TP.BEGIN_MINUTE, "
//						+ "TP.END_HOUR, TP.END_MINUTE, C.SUBJECT_ID "
//						+ "FROM COURSE C "
//						+ "INNER JOIN TEACHER T ON C.TEACHER_ID = T.TEACHER_ID "
//						+ "INNER JOIN USERS U ON T.USER_ID = U.USER_ID "
//						+ "INNER JOIN TIMETABLE TT ON C.COURSE_ID = TT.COURSE_ID "
//						+ "INNER JOIN WEEKDAY W ON TT.WEEKDAY_ID = W.WEEKDAY_ID "
//						+ "INNER JOIN TIME_PERIOD TP ON TT.TIME_PERIOD_ID = TP.TIME_PERIOD_ID "
//						+ "INNER JOIN SCHOOLYEAR SCY ON C.SCHOOLYEAR_ID = SCY.SCHOOLYEAR_ID "
//						+ "WHERE U.USER_ID = ? AND W.NAME = ? AND NOW() BETWEEN SCY.BEGIN_DATE and SCY.END_DATE "
//						
//						+ "AND TP.END_HOUR >= ? AND YEAR(NOW()) = YEAR(TT.DATE_CATCH_UP_COURSE) "
//						+ "AND MONTH(NOW()) = MONTH(TT.DATE_CATCH_UP_COURSE) "
//						+ "AND DAY(NOW()) = DAY(TT.DATE_CATCH_UP_COURSE) "
//						+ " )) RSU "
//						+ "ORDER BY RSU.BEGIN_HOUR, RSU.BEGIN_MINUTE";
//
//				Query query = session.createSQLQuery(sqlQuery);
//				query.setParameter(0, cico.getUser().getId());
//				query.setParameter(1, new SimpleDateFormat("EEEE", new Locale("fr", "DK")).format(new Date()).toUpperCase());
//				query.setParameter(2, new Long(java.time.LocalDateTime.now().getHour()));
//				query.setParameter(3, cico.getUser().getId());
//				query.setParameter(4, new SimpleDateFormat("EEEE", new Locale("fr", "DK")).format(new Date()).toUpperCase());
//				query.setParameter(5, new Long(java.time.LocalDateTime.now().getHour()));
//				
//				List<Object[]> objects = query.list();
//				
//				for (Object[] obj : objects) {
//					CourseVO lc = new CourseVO();
//					lc.setId(getLongValue(obj[0]));
//					lc.setTeacherId(getLongValue(obj[1]));
//					lc.setBeginDate((Date) obj[2]);
//					lc.setEndDate((Date)  obj[3]);	
//					lc.setSchoolYearName((String) obj[4]);
//					lc.setWeekdayName((String) obj[5]);
//					lc.setTimePeriodId(new Long(obj[6].toString()));
//					lc.setBeginHourTimePeriod(new Integer(obj[7].toString()));
//					lc.setBeginMinuteTimePeriod(new Integer(obj[8].toString()));
//					lc.setEndHourTimePeriod(new Integer(obj[9].toString()));
//					lc.setEndMinuteTimePeriod(new Integer(obj[10].toString()));
//					lc.setSubjectId(new Long(obj[11].toString()));
//					listCourseToDoVo.add(lc);
//				}
//				
//				Collections.sort(listCourseToDoVo, new Comparator<CourseVO>() {
//				    @Override
//				    public int compare(CourseVO o1, CourseVO o2) {  
//				        return o1.getBeginHourTimePeriod().intValue() - o2.getBeginHourTimePeriod().intValue();  
//				    }
//				});*/
//				listCourseToDoVo = this.getListCourseVOTeacherToDoNowByMatricule(cico.getMatricule());
//				
//				if(listCourseToDoVo.isEmpty()) {
//					mapData.replace("arriveOrGo", "arrive");
//				}
//				Date normalDateBegin = null;
//				Date dateScanContinueOrEndCourse = null;
//				java.time.LocalDateTime lDT = null;
//				List<CourseVO> listCourseToDoVoNew = new ArrayList<CourseVO>();
//				for(int i = 0; i < listCourseToDoVo.size(); i++)  {
//					if(listCourseToDoVo.get(i).getBeginDate() != null && listCourseToDoVo.get(i).getEndDate() != null) {
//						lDT = java.time.LocalDateTime.now().withHour(listCourseToDoVo.get(i).getEndHourTimePeriod().intValue()).withMinute(listCourseToDoVo.get(i).getEndMinuteTimePeriod().intValue());
//						if(lDT.isAfter(date.toInstant()
//								.atZone(ZoneId.systemDefault())
//								.toLocalDateTime())) {
//							
//							normalDateBegin = Date.from(
//									lclDatetime
//										.withHour(listCourseToDoVo.get(i).getBeginHourTimePeriod().intValue())
//										.withMinute(listCourseToDoVo.get(i).getBeginMinuteTimePeriod().intValue())
//										.withSecond(0)
//										.atZone(ZoneId.systemDefault()).toInstant());
//							
//							if(this.getTimeLocal(normalDateBegin).compareTo(this.getTimeLocal(date)) >= 0) {//Verifier si le cours n'est pas encore commenecé
//								dateScanContinueOrEndCourse = normalDateBegin;
//							}else {
//								dateScanContinueOrEndCourse = date;
//							}
//
//							listCourseToDoVo.get(i).setBeginDate(dateScanContinueOrEndCourse);
//							listCourseToDoVoNew.add(listCourseToDoVo.get(i));
//							mapData.replace("listCourseToDoVo", listCourseToDoVoNew);
//
//						}
//					}
//				
//					
//					
//				}
//				
////				session.close();
//			}
//			
//			return mapData;
//		} catch (Exception e) {
//			e.printStackTrace();
//		} finally {
//			return mapData;
//		}
//	}
	
	private String getTimeLocal(Date date) {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy MM dd hh:mm:ss", Locale.FRENCH);
		Calendar cal = Calendar.getInstance();
		cal.setTime(date);
		
		String str = sdf.format(date);
		
		//yyyy MM dd HH:mm:ss
		String yyyy = str.split(" ")[0];
		String MM = str.split(" ")[1];
		String dd = str.split(" ")[2];
		
		int HH = new Integer(str.split(" ")[3].split(":")[0]).intValue();
		
		String mm = str.split(" ")[3].split(":")[1];
		String ss = str.split(" ")[3].split(":")[2];
		
		if(cal.get(Calendar.AM_PM) == Calendar.PM) {
			if(HH < 12) {
				HH += 12;
			}
		}else if(cal.get(Calendar.AM_PM) == Calendar.AM) {
			if(HH == 12){
				HH = 0;
			}
		} 
		String h = ""+HH;
		if(HH < 10) {
			h = "0" + HH;
		}
		return yyyy + " " + MM + " " + dd + " " + h + ":" + mm + ":" + ss;
	}

    private static Map<String, String> okEndCourseInTime(String dateStringOfCourse, String dateStringOfBeEndTeacher){
        //yyyy + " " + MM + " " + dd + " " + h + ":" + mm + ":" + ss
        int HHLimit = 0;
        int mmLimit = 0;
        String HHLimitString = "";
        String mmLimitString =  "";

		String tempsStringOfCourse = dateStringOfCourse.split(" ")[3];
		int HHStringOfCourse =  new Integer(tempsStringOfCourse.split(":")[0]).intValue();
		int mmStringOfCourse =  new Integer(tempsStringOfCourse.split(":")[1]).intValue();

        int minAfterAdd30 = mmStringOfCourse + 30;
        if(minAfterAdd30 >= 60){
            HHLimit = HHStringOfCourse + 1;
            if(HHStringOfCourse == 24) HHLimit = 0;
            mmLimit = minAfterAdd30 - 60;
            
        }else{
            HHLimit = HHStringOfCourse;
            mmLimit = minAfterAdd30;
        }

        if(HHLimit < 10) {
            HHLimitString = "0" + HHLimit;
        }else{
            HHLimitString = "" + HHLimit;
        }
        if(mmLimit < 10) {
            mmLimitString = "0" + mmLimit;
        }else{
            mmLimitString = "" + mmLimit;
        }
        System.out.println(HHLimitString+"h "+ mmLimitString +"min");

        String dateStringLimitStart = dateStringOfCourse.split(" ")[0] + " " + dateStringOfCourse.split(" ")[1] 
                        + " " + dateStringOfCourse.split(" ")[2] + " " + HHLimitString + ":" 
                        + mmLimitString + ":" + tempsStringOfCourse.split(":")[2];

        Map<String, String> result = new HashMap<String, String>();
        if(dateStringLimitStart.compareTo(dateStringOfBeEndTeacher) >= 0){
            System.out.println("Dans le temps END");
            result.put("message", "Vous etes dans le temps... votre cours est pris en compte... Aurevoir.");
            result.put("status", "true");
        }else{
            System.out.println("Pas dans le temps END");
            result.put("message", "Votre cours était fini depuis il y a plus de 30 minutes. Le cours n'est pas pris en compte... Veuillez allez voir l'administration pour plus d'éclaircissement. Merci!!!");
            result.put("status", "false");
        }


		return result;
	}

    private static Map<String, String> okStartCourseInTime(String dateStringOfCourse, String dateStringOfBeComeTeacher){
        //yyyy + " " + MM + " " + dd + " " + h + ":" + mm + ":" + ss
        int HHLimit = 0;
        int mmLimit = 0;
        String HHLimitString = "";
        String mmLimitString =  "";

		String tempsStringOfCourse = dateStringOfCourse.split(" ")[3];
		int HHStringOfCourse =  new Integer(tempsStringOfCourse.split(":")[0]).intValue();
		int mmStringOfCourse =  new Integer(tempsStringOfCourse.split(":")[1]).intValue();

        int diff = mmStringOfCourse - 30;
        if(diff < 0){
            HHLimit = HHStringOfCourse - 1;
            if(HHStringOfCourse == -1) HHLimit = 23;
            mmLimit = 60 + diff;
            
        }else{
            HHLimit = HHStringOfCourse;
            mmLimit = diff;
        }
        
        if(HHLimit < 10) {
            HHLimitString = "0" + HHLimit;
        }else{
            HHLimitString = "" + HHLimit;
        }
        if(mmLimit < 10) {
            mmLimitString = "0" + mmLimit;
        }else{
            mmLimitString = "" + mmLimit;
        }
        System.out.println(HHLimitString+"h "+ mmLimitString +"min");

        String dateStringLimitStart = dateStringOfCourse.split(" ")[0] + " " + dateStringOfCourse.split(" ")[1] 
                        + " " + dateStringOfCourse.split(" ")[2] + " " + HHLimitString + ":" 
                        + mmLimitString + ":" + tempsStringOfCourse.split(":")[2];

        Map<String, String> result = new HashMap<String, String>();
        if(dateStringLimitStart.compareTo(dateStringOfBeComeTeacher) <= 0){
            System.out.println("Dans le temps");
            result.put("message", "Vous etes dans le temps... Bonne arrivée");
            result.put("status", "true");
        }else{
            System.out.println("Pas dans le temps");
            result.put("message", "Il reste plus de 30 minutes avant que votre cours prochain ne commence... Pour conseil, veuillez rebadger et attendre qu'il reste au moins 30 minutes avant que vous ne rebadger encore. Merci!!!");
            result.put("status", "false");
        }

        return result;
	}
    
    //16-05-2022
    public List<TimeSheetEntryDetail> getTimeSheetEntryDetailsByYearIdAndMonthIdWithCourseId(Long yearId, Long monthId, Long courseId){

		List<TimeSheetEntryDetail> tsds = new ArrayList<TimeSheetEntryDetail>();
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();

			String sqlQuery ="SELECT * FROM ("
					+ "(SELECT TSED.TIME_SHEET_ENTRY_DETAIL_ID, TSED.START_TIME, "
					+ "CASE TSED.END_TIME WHEN \"0000-00-00 00:00:00\" THEN NULL ELSE TSED.END_TIME END AS ENDTIME, "
					+ "TSED.HOURS, TSED.END_NORMAL_HOURS_COURS, TSED.END_NORMAL_MINUTES_COURS, "
					+ "TSED.TIME_SHEET_ENTRY_ID, TSE.HOURS AS TSE_HOURS, TSE.COURSE_ID "
					+ "FROM TIME_SHEET_ENTRY_DETAIL TSED "
					+ "LEFT OUTER JOIN TIME_SHEET_ENTRY TSE ON TSED.TIME_SHEET_ENTRY_ID = TSE.TIME_SHEET_ENTRY_ID "
					+ "WHERE (YEAR(TSED.CREATE_DATE) = ? OR YEAR(TSED.CREATE_DATE) = ?) AND MONTH(TSED.CREATE_DATE) = ? "
					+ "AND DATEDIFF(NOW(), TSED.TIME_SHEET_DATE) != 0 "
					+ "AND TSED.CICO_ID IS NOT NULL AND TSED.CICO_ID != 0 ) "
					+ "UNION DISTINCT " 
					+ "(SELECT TSED.TIME_SHEET_ENTRY_DETAIL_ID, TSED.START_TIME, "
					+ "CASE TSED.END_TIME WHEN \"0000-00-00 00:00:00\" THEN NULL ELSE TSED.END_TIME END AS ENDTIME, "
					+ "TSED.HOURS, TSED.END_NORMAL_HOURS_COURS, TSED.END_NORMAL_MINUTES_COURS, "
					+ "TSED.TIME_SHEET_ENTRY_ID, TSE.HOURS AS TSE_HOURS, TSE.COURSE_ID "
					+ "FROM TIME_SHEET_ENTRY_DETAIL TSED "
					+ "LEFT OUTER JOIN TIME_SHEET_ENTRY TSE ON TSED.TIME_SHEET_ENTRY_ID = TSE.TIME_SHEET_ENTRY_ID "
					+ "WHERE (YEAR(TSED.CREATE_DATE) = ? OR YEAR(TSED.CREATE_DATE) = ?) AND MONTH(TSED.CREATE_DATE) = ? "
					+ "AND TIMESTAMPDIFF(SECOND, NOW(), CONCAT(TSED.TIME_SHEET_DATE, ' ', TSED.END_NORMAL_HOURS_COURS, ':', TSED.END_NORMAL_MINUTES_COURS, ':00')) < 0 "
					+ "AND TSED.CICO_ID IS NOT NULL AND TSED.CICO_ID != 0 ) "
					+ ") TSEDD ";
				
				if(courseId != null) {
					sqlQuery += "WHERE TSEDD.COURSE_ID  = ? ";
				}
				Query query = session.createSQLQuery(sqlQuery);
				
				Query queryYear = session.createSQLQuery("SELECT SCHOOLYEAR_ID, NAME FROM SCHOOLYEAR WHERE SCHOOLYEAR_ID = ?");
				queryYear.setParameter(0, yearId);
				List<Object[]> objectsYear = queryYear.list();
				SchoolYear yr = new SchoolYear();
				yr.setYear("0000-0000");
				for (Object[] obj : objectsYear) {
					yr.setYear(getStringValue(obj[1]) != null ? getStringValue(obj[1]) : "0000-0000");
				}
				
				query.setParameter(0, Integer.parseInt(yr.getYear().substring(0, 4)));
				query.setParameter(1, Integer.parseInt(yr.getYear().substring(5, 9)));
				query.setParameter(2, monthId);
				query.setParameter(3, Integer.parseInt(yr.getYear().substring(0, 4)));
				query.setParameter(4, Integer.parseInt(yr.getYear().substring(5, 9)));
				query.setParameter(5, monthId);
				if(courseId != null) {
					query.setParameter(6, courseId);
				}
				List<Object[]> objects = query.list();

				for (Object[] obj : objects) {
					TimeSheetEntryDetail t = new TimeSheetEntryDetail();
					t.setId(getLongValue(obj[0]));
					t.setStartTime( (Date) obj[1]);
					t.setEndTime( obj[2] == null ? null : (Date) obj[2]);
					
					t.setHours(getDoubleValue(obj[3]));
					t.setTimeSheetEntryId(getLongValue(obj[6]));
					
					TimeSheetEntry tse = new TimeSheetEntry();
					tse.setHours(new Double(obj[7].toString()));
					t.setTimeSheetEntry(tse);
					
					try {
						if(t.getEndTime() == null) {//Si l'enseignant n'a pas badge à la fin du cours
							java.time.LocalDateTime lclDatetime = java.time.LocalDateTime.of(
									t.getStartTime().getYear()+1900, t.getStartTime().getMonth()+1, 
									t.getStartTime().getDate(), getIntegerValue(obj[4]).intValue(), 
									getIntegerValue(obj[5]).intValue(), 59
								);
							Date normalDateFinish = Date.from(
									lclDatetime
										.atZone(ZoneId.systemDefault()).toInstant()
									);
							t.setEndTime(normalDateFinish);
							
							
							Query queryUpdateDetail = session.createSQLQuery("UPDATE TIME_SHEET_ENTRY_DETAIL "
									+ "SET HOURS = ?, END_TIME = ? "
									+ "WHERE TIME_SHEET_ENTRY_DETAIL_ID = ? ");
							int mins = 0;
							List<Integer> hourMinutesSecond = t.getHourMinutesSecond(t.getStartTime(), t.getEndTime());
							if(hourMinutesSecond.get(0).intValue() >= 0 && hourMinutesSecond.get(1).intValue() >= 0) {
								mins = hourMinutesSecond.get(0).intValue()*60 + hourMinutesSecond.get(1).intValue();
							}

							queryUpdateDetail.setParameter(0, new Double((double)mins/(double)60));
							queryUpdateDetail.setParameter(1, t.getEndTime());
							queryUpdateDetail.setParameter(2, t.getId());
							int result = queryUpdateDetail.executeUpdate();
							
							//Update time_sheet_entry
							try {
								Query queryTimeSheetEntryUpdate = session.createSQLQuery("UPDATE TIME_SHEET_ENTRY "
										+ "SET HOURS = ? "
										+ "WHERE TIME_SHEET_ENTRY_ID = ?");
								Double h = new Double((t.getTimeSheetEntry().getHours()).doubleValue() + (double)mins/(double)60) - t.getHours();
								queryTimeSheetEntryUpdate.setParameter(0, h);
								queryTimeSheetEntryUpdate.setParameter(1, t.getTimeSheetEntryId());
								
								result = queryTimeSheetEntryUpdate.executeUpdate();
								
							}catch(Exception e) {
								System.out.println("Probleme de la mise a jour de la totalite des heures!!!");
								e.printStackTrace();
							}
							
						}
						
						
					} catch (Exception e) {
						e.printStackTrace();
					}
					
					
					tsds.add(t);
				}
				session.close();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return tsds;
		}
	}

	@Override
	public Map<String, Object> saveTimeSheetEntryDetailAutomatic(Map<String, Object> mapData) {
		TimeSheetPeriod timeSheetPeriod = new TimeSheetPeriod();
		String message = "";
		Map<String, Object> infos = new HashMap<String, Object>();
		infos.put("message", null);
		infos.put("timeSheetEntryDetail", null);
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			List<CourseVO> listCourseToDoVo = (List<CourseVO>) mapData.get("listCourseToDoVo");
			List<TimeSheetEntryDetail> listTimeSheetEntryDetail = (List<TimeSheetEntryDetail>) mapData.get("listTimeSheetEntryDetail");
			if(!listTimeSheetEntryDetail.isEmpty()) {//Depart du prof
				
				//listTimeSheetEntryDetail
				int countDeleteDetail = 0;
				for(int i = 0; i < listTimeSheetEntryDetail.size(); i++) {
					TimeSheetEntryDetail timeSheetEntryDetail = listTimeSheetEntryDetail.get(i);
					List<Integer> hourMinutesSecond = timeSheetEntryDetail.getHourMinutesSecond(timeSheetEntryDetail.getStartTime(), timeSheetEntryDetail.getEndTime());
					
						int mins = 0;
						if(hourMinutesSecond.get(0).intValue() >= 0 && hourMinutesSecond.get(1).intValue() >= 0) {
							mins = hourMinutesSecond.get(0).intValue()*60 + hourMinutesSecond.get(1).intValue();
							
							Query queryUpdateDetail = session.createSQLQuery("UPDATE TIME_SHEET_ENTRY_DETAIL "
									+ "SET END_TIME = ?, MOD_DATE = NOW(),"
									+ "HOURS = ? "
									+ "WHERE TIME_SHEET_ENTRY_DETAIL_ID = ? ");
							queryUpdateDetail.setParameter(0, timeSheetEntryDetail.getEndTime());
							
							
							queryUpdateDetail.setParameter(1, new Double((double)mins/(double)60));
							queryUpdateDetail.setParameter(2, timeSheetEntryDetail.getId());
							int result = queryUpdateDetail.executeUpdate();
							try {
								Query query = session.createSQLQuery("UPDATE TIME_SHEET_ENTRY "
										+ "SET HOURS = ? "
										+ "WHERE TIME_SHEET_ENTRY_ID = ?");

								query.setParameter(0, new Double((timeSheetEntryDetail.getTimeSheetEntry().getHours()).doubleValue() + (double)mins/(double)60));
								query.setParameter(1, timeSheetEntryDetail.getTimeSheetEntryId());
								
								result = query.executeUpdate();
								
							}catch(Exception e) {
								System.out.println("Probleme de la mise a jour de la totalite des heures!!!");
							}
						}else {
							Query queryUpdateDetail = session.createSQLQuery("DELETE FROM TIME_SHEET_ENTRY_DETAIL "
									+ "WHERE TIME_SHEET_ENTRY_DETAIL_ID = ? ");
							queryUpdateDetail.setParameter(0, timeSheetEntryDetail.getId());
							int result = queryUpdateDetail.executeUpdate();
							countDeleteDetail++;
						}
					
				}
				
				if(((String) mapData.get("statusLatente")).equals("noOk") && ((String) mapData.get("arriveOrGo")).equals("goLatenteTime")) {
					message = "Votre cours était fini depuis il y a plus de 30 minutes. Le cours n'est pas pris en compte... Veuillez allez voir l'administration pour plus d'éclaircissement. Merci!!!";
				}else {
					//message = "Depart du Professeur";
					if(listTimeSheetEntryDetail.size() == countDeleteDetail) {
						message = "Vous n'avez pas fait cours!";
					}else {
						message = "vos interventions sont prises en compte!";
					}
					
				}

				
			}else if(listCourseToDoVo.isEmpty() || ((String) mapData.get("statusLatente")).equals("noOk")) {//Aucun cours en programme
				if(((String) mapData.get("arriveOrGo")).equals("arrive")) message = "Vous n'avez pas cours!";
				else if(((String) mapData.get("arriveOrGo")).equals("go")) message = "Vous n'avez pas fait cours!";
				else if(((String) mapData.get("arriveOrGo")).equals("arriveLatenteTime")) message = "Il reste plus de 30 minutes avant que votre cours prochain ne commence... Pour conseil, veuillez rebadger et attendre qu'il reste au moins 30 minutes avant que vous ne rebadger encore. Merci!!!";
				else if(((String) mapData.get("arriveOrGo")).equals("goLatenteTime")) message = "Votre cours était fini depuis il y a plus de 30 minutes. Le cours n'est pas pris en compte.";
				else message = "Rien n'a été programmé!";
			}
			else {//Arrivé du prof
				Query query = session.createSQLQuery("SELECT TIME_SHEET_PERIOD_ID, START_DATE, END_DATE "
						+ "FROM TIME_SHEET_PERIOD "
						+ "WHERE NOW() BETWEEN START_DATE AND END_DATE ");

				List<Object[]> objects = query.list();
				
				if(!objects.isEmpty()) {
					timeSheetPeriod.setId(getLongValue(objects.get(0)[0]));
					timeSheetPeriod.setStartDate((Date)  objects.get(0)[1]);
					timeSheetPeriod.setEndDate((Date)  objects.get(0)[2]);
				}else {
					//Save Time sheet period
					Calendar cal = Calendar.getInstance();
					DayOfWeek firstDayOfWeek, lastDayOfWeek;
					ZoneId defaultZoneId;
					try {
						int firstDayOfWeekN = cal.getFirstDayOfWeek() - 1;
						defaultZoneId = ZoneId.systemDefault();
						firstDayOfWeek = DayOfWeek.of(firstDayOfWeekN);
						lastDayOfWeek = DayOfWeek.of(((firstDayOfWeek.getValue() + 5) % DayOfWeek.values().length) + 1);

					}catch(Exception exc) {
						int firstDayOfWeekN = cal.getFirstDayOfWeek();
						defaultZoneId = ZoneId.systemDefault();
						firstDayOfWeek = DayOfWeek.of(firstDayOfWeekN);
						lastDayOfWeek = DayOfWeek.of(((firstDayOfWeek.getValue() + 5) % DayOfWeek.values().length) + 1);

					}
					String sqlQueryInsertPeriod = "INSERT INTO TIME_SHEET_PERIOD (START_DATE, END_DATE, "
							+ "CREATE_DATE, MOD_DATE, MOD_BY) "
							+ "VALUES(?, ?, NOW(), NOW(), 1) ";

					Query InsertPeriod = session.createSQLQuery(sqlQueryInsertPeriod);
					InsertPeriod.setParameter(0, Date.from(java.time.LocalDate.now().with(TemporalAdjusters.previousOrSame(firstDayOfWeek)).atStartOfDay(defaultZoneId).toInstant()));
					InsertPeriod.setParameter(1, Date.from(java.time.LocalDate.now().with(TemporalAdjusters.nextOrSame(lastDayOfWeek)).atStartOfDay(defaultZoneId).toInstant()));
					
					int result = InsertPeriod.executeUpdate();
					
					
					Query querySelectPeriod = session.createSQLQuery("SELECT TIME_SHEET_PERIOD_ID, START_DATE, END_DATE "
							+ "FROM TIME_SHEET_PERIOD "
							+ "WHERE NOW() BETWEEN START_DATE AND END_DATE ");

					objects = querySelectPeriod.list();
					
					if(!objects.isEmpty()) {
						timeSheetPeriod.setId(getLongValue(objects.get(0)[0]));
						timeSheetPeriod.setStartDate((Date)  objects.get(0)[1]);
						timeSheetPeriod.setEndDate((Date)  objects.get(0)[2]);
					}

				}
				
				
				
				
				//
				boolean timeSheetEntryIsSearch;
				for(CourseVO courseHas: (List<CourseVO>) mapData.get("listCourseToDoVo")) {
					BigInteger idInsertTimeSheetEntry = null;
					//Search entry of the same course
//					Query queryEntry = session.createSQLQuery("SELECT TIME_SHEET_ENTRY_ID "
//							+ "FROM TIME_SHEET_ENTRY "
//							+ "WHERE YEAR(NOW()) = YEAR(CREATE_DATE) "
//							+ "AND MONTH(NOW()) = MONTH(CREATE_DATE) "
//							+ "AND DAY(NOW()) = DAY(CREATE_DATE) "
//							+ "AND COURSE_ID = ? AND TEACHER_ID = ? ");
//					queryEntry.setParameter(0, courseHas.getId());
//					queryEntry.setParameter(1, courseHas.getTeacherId()); 
					Query queryEntry = session.createSQLQuery("SELECT TIME_SHEET_ENTRY_ID "
							+ "FROM TIME_SHEET_ENTRY "
							+ "WHERE TIME_SHEET_PERIOD_ID = ? "
							+ "AND COURSE_ID = ? AND TEACHER_ID = ? "
							+ "LIMIT 1 ");
					queryEntry.setParameter(0, timeSheetPeriod.getId());
					queryEntry.setParameter(1, courseHas.getId());
					queryEntry.setParameter(2, courseHas.getTeacherId());
					timeSheetEntryIsSearch = false;
					try {
						idInsertTimeSheetEntry = (BigInteger) queryEntry.uniqueResult();
						if(idInsertTimeSheetEntry != null) {
							if(idInsertTimeSheetEntry.intValue() > 0) {
								timeSheetEntryIsSearch = true;
							}
						}
					}catch(Exception exc) {
						System.out.println("Not Course search");
						exc.printStackTrace();
					}
					
					if(!timeSheetEntryIsSearch){
						Transaction txn = session.beginTransaction();
						String sqlQueryInsertTimeSheetEntry = "INSERT INTO TIME_SHEET_ENTRY (TEACHER_ID, "
								+ "TIME_SHEET_PERIOD_ID, HOURS, TIME_SHEET_STATUS_ID, COURSE_ID, "
								+ "CREATE_DATE, MOD_DATE, MOD_BY) "
								+ "VALUES(?, ?, ?, ?, ?, NOW(), NOW(), 1) ";
						
						session.createSQLQuery(sqlQueryInsertTimeSheetEntry)
							.setParameter(0, courseHas.getTeacherId())
							.setParameter(1, timeSheetPeriod.getId())
							.setParameter(2, new Double(0))
							.setParameter(3, new Long(1))
							.setParameter(4, courseHas.getId())
							.executeUpdate();
						
						idInsertTimeSheetEntry = (BigInteger) session.createSQLQuery("SELECT LAST_INSERT_ID()").uniqueResult();
						txn.commit();
					}
					
					String sqlQueryInsertTimeSheetEntryDetail = "INSERT INTO TIME_SHEET_ENTRY_DETAIL "
							+ "(TIME_SHEET_ENTRY_ID, TIME_SHEET_ENTRY_TYPE_ID, TIME_SHEET_HOUR_TYPE_ID, "
							+ "TIME_SHEET_DATE, HOURS, START_TIME, "
							+ "CREATE_DATE, MOD_DATE, MOD_BY, CICO_ID, BEGIN_NORMAL_HOURS_COURS, BEGIN_NORMAL_MINUTES_COURS, "
							+ "END_NORMAL_HOURS_COURS, END_NORMAL_MINUTES_COURS) "
							+ "VALUES(?, 1, 1, ?, ?, ?, NOW(), NOW(), 1, ?, ?, ?, ?, ?) ";
					
					Query InsertInsertTimeSheetEntryDetail = session.createSQLQuery(sqlQueryInsertTimeSheetEntryDetail);
					InsertInsertTimeSheetEntryDetail.setParameter(0, new Long(idInsertTimeSheetEntry.intValue()));
					InsertInsertTimeSheetEntryDetail.setParameter(1, courseHas.getBeginDate());
					InsertInsertTimeSheetEntryDetail.setParameter(2, new Double(0));
					InsertInsertTimeSheetEntryDetail.setParameter(3, courseHas.getBeginDate());
					InsertInsertTimeSheetEntryDetail.setParameter(4, (Long) mapData.get("cicoId"));
					InsertInsertTimeSheetEntryDetail.setParameter(5, courseHas.getBeginHourTimePeriod());
					InsertInsertTimeSheetEntryDetail.setParameter(6, courseHas.getBeginMinuteTimePeriod());
					InsertInsertTimeSheetEntryDetail.setParameter(7, courseHas.getEndHourTimePeriod());
					InsertInsertTimeSheetEntryDetail.setParameter(8, courseHas.getEndMinuteTimePeriod());
					int result1 = InsertInsertTimeSheetEntryDetail.executeUpdate();
					
					
					//timeSheetEntryDetail = new TimeSheetEntryDetail();
				}
				
				message = this.getMessageArrive((List<CourseVO>) mapData.get("listCourseToDoVo"));

			}
			
			infos.replace("message", message);
			infos.replace("timeSheetEntryDetail", new TimeSheetEntryDetail());
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return infos;
		}
		
	}
	
	@Override
	public Map<String, Object> saveTimeSheetEntryDetailAutomaticManually(Map<String, Object> mapData,Date date) {
		TimeSheetPeriod timeSheetPeriod = new TimeSheetPeriod();
		java.time.LocalDate localDate = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
		String message = "";
		Map<String, Object> infos = new HashMap<String, Object>();
		infos.put("message", null);
		infos.put("timeSheetEntryDetail", null);
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			List<CourseVO> listCourseToDoVo = (List<CourseVO>) mapData.get("listCourseToDoVo");
			List<TimeSheetEntryDetail> listTimeSheetEntryDetail = (List<TimeSheetEntryDetail>) mapData.get("listTimeSheetEntryDetail");
			if(!listTimeSheetEntryDetail.isEmpty()) {//Depart du prof
				
				//listTimeSheetEntryDetail
				int countDeleteDetail = 0;
				for(int i = 0; i < listTimeSheetEntryDetail.size(); i++) {
					TimeSheetEntryDetail timeSheetEntryDetail = listTimeSheetEntryDetail.get(i);
					System.out.println(timeSheetEntryDetail.getStartTime()+"start");
					System.out.println(timeSheetEntryDetail.getEndTime()+"end");
					List<Integer> hourMinutesSecond = timeSheetEntryDetail.getHourMinutesSecond(timeSheetEntryDetail.getStartTime(), timeSheetEntryDetail.getEndTime());
							
						int mins = 0;
						if(hourMinutesSecond.get(0).intValue() >= 0 && hourMinutesSecond.get(1).intValue() >= 0) {
							mins = hourMinutesSecond.get(0).intValue()*60 + hourMinutesSecond.get(1).intValue();
							
							Query queryUpdateDetail = session.createSQLQuery("UPDATE TIME_SHEET_ENTRY_DETAIL "
									+ "SET END_TIME = ?, MOD_DATE = NOW(),"
									+ "HOURS = ? "
									+ "WHERE TIME_SHEET_ENTRY_DETAIL_ID = ? ");
							queryUpdateDetail.setParameter(0, timeSheetEntryDetail.getEndTime());
							
							
							queryUpdateDetail.setParameter(1, new Double((double)mins/(double)60));
							queryUpdateDetail.setParameter(2, timeSheetEntryDetail.getId());
							int result = queryUpdateDetail.executeUpdate();
							try {
								Query query = session.createSQLQuery("UPDATE TIME_SHEET_ENTRY "
										+ "SET HOURS = ? "
										+ "WHERE TIME_SHEET_ENTRY_ID = ?");

								query.setParameter(0, new Double((timeSheetEntryDetail.getTimeSheetEntry().getHours()).doubleValue() + (double)mins/(double)60));
								query.setParameter(1, timeSheetEntryDetail.getTimeSheetEntryId());
								
								result = query.executeUpdate();
								
							}catch(Exception e) {
								System.out.println("Probleme de la mise a jour de la totalite des heures!!!");
							}
						}else {
							Query queryUpdateDetail = session.createSQLQuery("DELETE FROM TIME_SHEET_ENTRY_DETAIL "
									+ "WHERE TIME_SHEET_ENTRY_DETAIL_ID = ? ");
							queryUpdateDetail.setParameter(0, timeSheetEntryDetail.getId());
							int result = queryUpdateDetail.executeUpdate();
							countDeleteDetail++;
						}
					
				}
				
				if(((String) mapData.get("statusLatente")).equals("noOk") && ((String) mapData.get("arriveOrGo")).equals("goLatenteTime")) {
					message = "son cours était fini depuis il y a plus de 30 minutes. Le cours n'est pas pris en compte...";
				}else {
					//message = "Depart du Professeur";
					if(listTimeSheetEntryDetail.size() == countDeleteDetail) {
						message = "Pas de cours fait !";
					}else {
						message = "Interventions prises en compte par le systéme !";
					}
					
				}

				
			}else if(listCourseToDoVo.isEmpty() || ((String) mapData.get("statusLatente")).equals("noOk")) {//Aucun cours en programme
				if(((String) mapData.get("arriveOrGo")).equals("arrive")) message = "Pas de cours prévu !";
				else if(((String) mapData.get("arriveOrGo")).equals("go")) message = "Pas de cours fait !";
				else if(((String) mapData.get("arriveOrGo")).equals("arriveLatenteTime")) message = "Il restait plus de 30 minutes avant que le cours prochain du prof ne commence...";
				else if(((String) mapData.get("arriveOrGo")).equals("goLatenteTime")) message = "Le cours du prof était fini depuis il y a plus de 30 minutes. Le cours n'éatit pas pris en compte.";
				else message = "Rien n'a été programmé pour le prof!";
			}
			else {//Arrivé du prof
				String queryString = "SELECT TIME_SHEET_PERIOD_ID, START_DATE, END_DATE " +
	                     "FROM TIME_SHEET_PERIOD " +
	                     "WHERE ? BETWEEN START_DATE AND END_DATE ";

				Query query = session.createSQLQuery(queryString);
				query.setParameter(0, date);
				

				List<Object[]> objects = query.list();
				
				if(!objects.isEmpty()) {
					timeSheetPeriod.setId(getLongValue(objects.get(0)[0]));
					timeSheetPeriod.setStartDate((Date)  objects.get(0)[1]);
					timeSheetPeriod.setEndDate((Date)  objects.get(0)[2]);
				}else {
					//Save Time sheet period
					Calendar cal = Calendar.getInstance();
					DayOfWeek firstDayOfWeek, lastDayOfWeek;
					ZoneId defaultZoneId;
					try {
						int firstDayOfWeekN = cal.getFirstDayOfWeek() - 1;
						defaultZoneId = ZoneId.systemDefault();
						firstDayOfWeek = DayOfWeek.of(firstDayOfWeekN);
						lastDayOfWeek = DayOfWeek.of(((firstDayOfWeek.getValue() + 5) % DayOfWeek.values().length) + 1);

					}catch(Exception exc) {
						int firstDayOfWeekN = cal.getFirstDayOfWeek();
						defaultZoneId = ZoneId.systemDefault();
						firstDayOfWeek = DayOfWeek.of(firstDayOfWeekN);
						lastDayOfWeek = DayOfWeek.of(((firstDayOfWeek.getValue() + 5) % DayOfWeek.values().length) + 1);

					}
					String sqlQueryInsertPeriod = "INSERT INTO TIME_SHEET_PERIOD (START_DATE, END_DATE, "
							+ "CREATE_DATE, MOD_DATE, MOD_BY) "
							+ "VALUES(?, ?, NOW(), NOW(), 1) ";

					Query InsertPeriod = session.createSQLQuery(sqlQueryInsertPeriod);
					InsertPeriod.setParameter(0, Date.from(localDate.with(TemporalAdjusters.previousOrSame(firstDayOfWeek)).atStartOfDay(defaultZoneId).toInstant()));
					InsertPeriod.setParameter(1, Date.from(localDate.with(TemporalAdjusters.nextOrSame(lastDayOfWeek)).atStartOfDay(defaultZoneId).toInstant()));
					
					int result = InsertPeriod.executeUpdate();
					
					
					String newQueryString = "SELECT TIME_SHEET_PERIOD_ID, START_DATE, END_DATE " +
		                     "FROM TIME_SHEET_PERIOD " +
		                     "WHERE ? BETWEEN START_DATE AND END_DATE ";

					Query newQuery = session.createSQLQuery(newQueryString);
					newQuery.setParameter(0, date);

					List<Object[]> newObjects = newQuery.list();
					
					if(!newObjects.isEmpty()) {
						timeSheetPeriod.setId(getLongValue(newObjects.get(0)[0]));
						timeSheetPeriod.setStartDate((Date) newObjects.get(0)[1]);
						timeSheetPeriod.setEndDate((Date)  newObjects.get(0)[2]);
					}

				}
				
				
				
				
				//
				boolean timeSheetEntryIsSearch;
				for(CourseVO courseHas: (List<CourseVO>) mapData.get("listCourseToDoVo")) {
					BigInteger idInsertTimeSheetEntry = null;
					//Search entry of the same course
//					Query queryEntry = session.createSQLQuery("SELECT TIME_SHEET_ENTRY_ID "
//							+ "FROM TIME_SHEET_ENTRY "
//							+ "WHERE YEAR(NOW()) = YEAR(CREATE_DATE) "
//							+ "AND MONTH(NOW()) = MONTH(CREATE_DATE) "
//							+ "AND DAY(NOW()) = DAY(CREATE_DATE) "
//							+ "AND COURSE_ID = ? AND TEACHER_ID = ? ");
//					queryEntry.setParameter(0, courseHas.getId());
//					queryEntry.setParameter(1, courseHas.getTeacherId()); 
					Query queryEntry = session.createSQLQuery("SELECT TIME_SHEET_ENTRY_ID "
							+ "FROM TIME_SHEET_ENTRY "
							+ "WHERE TIME_SHEET_PERIOD_ID = ? "
							+ "AND COURSE_ID = ? AND TEACHER_ID = ? "
							+ "LIMIT 1 ");
					queryEntry.setParameter(0, timeSheetPeriod.getId());
					queryEntry.setParameter(1, courseHas.getId());
					queryEntry.setParameter(2, courseHas.getTeacherId());
					timeSheetEntryIsSearch = false;
					try {
						idInsertTimeSheetEntry = (BigInteger) queryEntry.uniqueResult();
						if(idInsertTimeSheetEntry != null) {
							if(idInsertTimeSheetEntry.intValue() > 0) {
								timeSheetEntryIsSearch = true;
							}
						}
					}catch(Exception exc) {
						System.out.println("Not Course search");
						exc.printStackTrace();
					}
					
					if(!timeSheetEntryIsSearch){
						Transaction txn = session.beginTransaction();
						String sqlQueryInsertTimeSheetEntry = "INSERT INTO TIME_SHEET_ENTRY (TEACHER_ID, "
								+ "TIME_SHEET_PERIOD_ID, HOURS, TIME_SHEET_STATUS_ID, COURSE_ID, "
								+ "CREATE_DATE, MOD_DATE, MOD_BY) "
								+ "VALUES(?, ?, ?, ?, ?, NOW(), NOW(), 1) ";
						
						session.createSQLQuery(sqlQueryInsertTimeSheetEntry)
							.setParameter(0, courseHas.getTeacherId())
							.setParameter(1, timeSheetPeriod.getId())
							.setParameter(2, new Double(0))
							.setParameter(3, new Long(1))
							.setParameter(4, courseHas.getId())
							.executeUpdate();
						
						idInsertTimeSheetEntry = (BigInteger) session.createSQLQuery("SELECT LAST_INSERT_ID()").uniqueResult();
						txn.commit();
					}
					
					String sqlQueryInsertTimeSheetEntryDetail = "INSERT INTO TIME_SHEET_ENTRY_DETAIL "
							+ "(TIME_SHEET_ENTRY_ID, TIME_SHEET_ENTRY_TYPE_ID, TIME_SHEET_HOUR_TYPE_ID, "
							+ "TIME_SHEET_DATE, HOURS, START_TIME, "
							+ "CREATE_DATE, MOD_DATE, MOD_BY, CICO_ID, BEGIN_NORMAL_HOURS_COURS, BEGIN_NORMAL_MINUTES_COURS, "
							+ "END_NORMAL_HOURS_COURS, END_NORMAL_MINUTES_COURS) "
							+ "VALUES(?, 1, 1, ?, ?, ?, NOW(), NOW(), 1, ?, ?, ?, ?, ?) ";
					
					Query InsertInsertTimeSheetEntryDetail = session.createSQLQuery(sqlQueryInsertTimeSheetEntryDetail);
					InsertInsertTimeSheetEntryDetail.setParameter(0, new Long(idInsertTimeSheetEntry.intValue()));
					InsertInsertTimeSheetEntryDetail.setParameter(1, courseHas.getBeginDate());
					InsertInsertTimeSheetEntryDetail.setParameter(2, new Double(0));
					InsertInsertTimeSheetEntryDetail.setParameter(3, courseHas.getBeginDate());
					InsertInsertTimeSheetEntryDetail.setParameter(4, (Long) mapData.get("cicoId"));
					InsertInsertTimeSheetEntryDetail.setParameter(5, courseHas.getBeginHourTimePeriod());
					InsertInsertTimeSheetEntryDetail.setParameter(6, courseHas.getBeginMinuteTimePeriod());
					InsertInsertTimeSheetEntryDetail.setParameter(7, courseHas.getEndHourTimePeriod());
					InsertInsertTimeSheetEntryDetail.setParameter(8, courseHas.getEndMinuteTimePeriod());
					int result1 = InsertInsertTimeSheetEntryDetail.executeUpdate();
					
					
					//timeSheetEntryDetail = new TimeSheetEntryDetail();
				}
				
				message = this.getMessageArrive((List<CourseVO>) mapData.get("listCourseToDoVo"));

			}
			
			infos.replace("message", message);
			infos.replace("timeSheetEntryDetail", new TimeSheetEntryDetail());
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return infos;
		}
		
	}
	
	private boolean verifyIfSubjectCoursExists(List<CourseVO> l, Long subjectId, Integer hour, Integer minutes) {
		for(CourseVO c: l) {
			if(c.getSubjectId().intValue() == subjectId.intValue() && c.getBeginHourTimePeriod().intValue() == hour.intValue() && 
					c.getBeginMinuteTimePeriod().intValue() == minutes.intValue()) return true;
		}
		return false;
	}
	public String getMessageArrive(List<CourseVO> l) {
		List<CourseVO> list = new ArrayList<CourseVO>();
		String messageHeures = "";
		String message = "";
		int countCourse = 0;
		for(CourseVO courseHas: l) {
			if(!this.verifyIfSubjectCoursExists(list, courseHas.getSubjectId(), courseHas.getBeginHourTimePeriod(), courseHas.getBeginMinuteTimePeriod())) {
				list.add(courseHas);
				if(countCourse >= 1) {
					 messageHeures += " / ";
				} 

				messageHeures += courseHas.getBeginHourTimePeriod()+"h"+courseHas.getBeginMinuteTimePeriod()+"min - "
						+ courseHas.getEndHourTimePeriod()+"h"+courseHas.getEndMinuteTimePeriod()+"min";
				
				countCourse++;
			}
		}
		
		if(!l.isEmpty()) {
			message = "Bienvenue à iPnet ! vous avez "+list.size()+" cours en programme actuellement ("+messageHeures+")";
		}
		return message;
	}
	
	public List<CourseVO> getTodayCoursesFromTimeTable() {
		List<CourseVO> listCourseToDoVo = new ArrayList<CourseVO>();
		try {
			
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			
				String sqlQuery = " SELECT C.COURSE_ID, C.TEACHER_ID, C.BEGIN_DATE, C.END_DATE, "
						+" SCY.NAME AS SCY_NAME, W.NAME, TP.TIME_PERIOD_ID, TP.BEGIN_HOUR, TP.BEGIN_MINUTE," 
						+" TP.END_HOUR, TP.END_MINUTE, C.SUBJECT_ID, SU.NAME AS SUBJECT, SU.CODE"
						+" FROM COURSE C "
						+" INNER JOIN TEACHER T ON C.TEACHER_ID = T.TEACHER_ID "
						+" INNER JOIN USERS U ON T.USER_ID = U.USER_ID "
						+" INNER JOIN TIMETABLE TT ON C.COURSE_ID = TT.COURSE_ID "
						+" INNER JOIN WEEKDAY W ON TT.WEEKDAY_ID = W.WEEKDAY_ID "
						+" INNER JOIN TIME_PERIOD TP ON TT.TIME_PERIOD_ID = TP.TIME_PERIOD_ID "
						+" INNER JOIN SUBJECT SU ON C.SUBJECT_ID = SU.SUBJECT_ID "
						+" INNER JOIN SCHOOLYEAR SCY ON C.SCHOOLYEAR_ID = SCY.SCHOOLYEAR_ID "
						+" WHERE W.NAME = ? AND NOW() BETWEEN SCY.BEGIN_DATE AND SCY.END_DATE "
						+" AND NOW() BETWEEN C.BEGIN_DATE AND C.END_DATE ";
				Query query = session.createSQLQuery(sqlQuery);
				query.setParameter(0, new SimpleDateFormat("EEEE", new Locale("fr", "DK")).format(new Date()).toUpperCase());
				List<Object[]> objects = query.list();
				for (Object[] obj : objects) {
					CourseVO lc = new CourseVO();
					lc.setId(getLongValue(obj[0]));
					lc.setTeacherId(getLongValue(obj[1]));
					lc.setBeginDate((Date) obj[2]);
					lc.setEndDate((Date)  obj[3]);	
					lc.setSchoolYearName((String) obj[4]);
					lc.setWeekdayName((String) obj[5]);
					lc.setTimePeriodId(new Long(obj[6].toString()));
					lc.setBeginHourTimePeriod(new Integer(obj[7].toString()));
					lc.setBeginMinuteTimePeriod(new Integer(obj[8].toString()));
					lc.setEndHourTimePeriod(new Integer(obj[9].toString()));
					lc.setEndMinuteTimePeriod(new Integer(obj[10].toString()));
					lc.setSubjectId(new Long(obj[11].toString()));
					lc.setSubject((String) obj[12]);
					lc.setSubjectCode((String) obj[13]);
					listCourseToDoVo.add(lc);
				}
				
				Collections.sort(listCourseToDoVo, new Comparator<CourseVO>() {
				    @Override
				    public int compare(CourseVO o1, CourseVO o2) {  
				        return o1.getBeginHourTimePeriod().intValue() - o2.getBeginHourTimePeriod().intValue();  
				    }
				});
				
				
				session.close();
			
			return listCourseToDoVo;
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return listCourseToDoVo;
		}
	}
	
	public List<AttendanceDetails> getAttendanceDetails(Attendance att) {
		List<AttendanceDetails> attendanceDetails = new ArrayList<AttendanceDetails>();
		try {
			
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			
				String sqlQuery = " SELECT DISTINCT ST.STUDENT_ID, ST.LAST_NAME, ST.FIRST_NAME, U.SEX "
						+ " , CO.TEACHER_ID,TT.TIME_PERIOD_ID, CO.CLASS_ID,CO.COURSE_ID "
						+" FROM STUDENT ST INNER JOIN STUDENT_COURSE STC ON(ST.STUDENT_ID = STC.STUDENT_ID) "
						+" INNER JOIN USERS U ON (U.USER_ID = ST.USER_ID) "
						+" INNER JOIN TIMETABLE TT ON (TT.COURSE_ID = STC.COURSE_ID) "
						+" INNER JOIN COURSE CO ON (TT.COURSE_ID= CO.COURSE_ID) "
						+" WHERE NOW() BETWEEN CO.BEGIN_DATE AND CO.END_DATE AND CO.TEACHER_ID = ?  "
						+" AND CO.SUBJECT_ID = ? AND TT.TIME_PERIOD_ID = ? AND ST.STATUS = 1 "
						+" ORDER BY LAST_NAME ASC, FIRST_NAME ASC ";
				Query query = session.createSQLQuery(sqlQuery);
				query.setParameter(0, att.getTeacherId());
				query.setParameter(1, att.getSubjectId());
				query.setParameter(2, att.getTimePeriodeId());
				List<Object[]> objects = query.list();
				for (Object[] obj : objects) {
					AttendanceDetails atd = new AttendanceDetails();
					atd.setStudentId(getLongValue(obj[0]));
					atd.setTeacherId(getLongValue(obj[4]));
					atd.setTimePeriodeId(getLongValue(obj[5]));
					atd.setClassId(getLongValue(obj[6]));
					atd.setClassId(getLongValue(obj[6]));
					atd.setCourseId(getLongValue(obj[7]));
					attendanceDetails.add(atd);
				}
				session.close();
			
			return attendanceDetails;
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return attendanceDetails;
		}
	}
	
	public List<AttendanceDetails> loadAttendanceDetails(Attendance att) {
		List<AttendanceDetails> attendanceDetails = new ArrayList<AttendanceDetails>();
		try {
			System.out.println("détails Timepe"+ att.getTimePeriodeId()+ " sub"+ att.getSubjectId()+" teach"+att.getTeacherId());
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			
				String sqlQuery =" SELECT DISTINCT ST.STUDENT_ID, ST.LAST_NAME, ST.FIRST_NAME, U.SEX "
						+" , CO.TEACHER_ID,TT.TIME_PERIOD_ID, CO.CLASS_ID,CO.COURSE_ID, CL.NAME CLASS, "
						+" U.USER_ID, ST.FATHER_ID, ST.MOTHER_ID, CY.CYCLE_ID, ST.STATUS, ST.TUTOR_ID"
						+" FROM TIMETABLE TT INNER JOIN COURSE CO ON(TT.COURSE_ID = CO.COURSE_ID) "
						+" INNER JOIN CLASS CL ON (CL.CLASS_ID = CO.CLASS_ID) "
						+" INNER JOIN LEVELS LV ON (CL.LEVEL_ID = LV.LEVEL_ID) "
						+" INNER JOIN COLLEGE CLG ON (CLG.COLLEGE_ID = LV.COLLEGE_ID) "
						+" INNER JOIN CYCLE CY ON (CLG.CYCLE_ID = CY.CYCLE_ID) "
						+" INNER JOIN WEEKDAY WD ON (TT.WEEKDAY_ID = WD.WEEKDAY_ID) "
						+" INNER JOIN STUDENT_COURSE SC ON (SC.COURSE_ID = CO.COURSE_ID) "
						+" INNER JOIN STUDENT ST ON (ST.STUDENT_ID = SC.STUDENT_ID) "
						+" INNER JOIN USERS U ON (U.USER_ID = ST.USER_ID) "
						+" LEFT JOIN USERS FATH ON (FATH.USER_ID = ST.FATHER_ID) "
						+ " LEFT JOIN USERS MOTH ON (MOTH.USER_ID = ST.MOTHER_ID) "
						+" WHERE TIME_PERIOD_ID = ? AND NOW() BETWEEN CO.BEGIN_DATE AND CO.END_DATE "
						+" AND WD.NAME = ? AND CO.TEACHER_ID = ? AND ST.STATUS = 1"
						+" ORDER BY LAST_NAME ASC, FIRST_NAME ASC ";
				Query query = session.createSQLQuery(sqlQuery);
				query.setParameter(0, att.getTimePeriodeId());
				query.setParameter(1, new SimpleDateFormat("EEEE", new Locale("fr", "DK")).format(new Date()).toUpperCase());
				query.setParameter(2, att.getTeacherId());
				List<Object[]> objects = query.list();
				for (Object[] obj : objects) {
					AttendanceDetails atd = new AttendanceDetails();
					atd.setStudentId(getLongValue(obj[0]));
					atd.setLastName((String)obj[1]);
					atd.setFirstName((String)obj[2]);
					atd.setSex(Character.toString((char)obj[3]));
					atd.setTeacherId(getLongValue(obj[4]));
					atd.setTimePeriodeId(getLongValue(obj[5]));
					atd.setClassId(getLongValue(obj[6]));
					atd.setClassId(getLongValue(obj[6]));
					atd.setCourseId(getLongValue(obj[7]));
					atd.setSclass((String)obj[8]);
					atd.setUserId(getLongValue(obj[9]));
					atd.setFatherId(getLongValue(obj[10]));
					atd.setMotherId(getLongValue(obj[11]));
					atd.setCycleId(getLongValue(obj[12]));
					atd.setStatus(getIntegerValue(obj[13]));
					atd.setTutorId(getLongValue(obj[14]));
					
					attendanceDetails.add(atd);
				}
				session.close();
			
			return attendanceDetails;
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return attendanceDetails;
		}
	}
	
	public List<Attendance> getAllttendancesWithTeacherName() {
		List<Attendance> attendances = new ArrayList<Attendance>();
		try {
			
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			
				String sqlQuery = " SELECT ATTENDANCE_ID,COURSE_ID ,AT.TEACHER_ID,TIME_PERIOD_ID,SUBJECT_ID "
						+" ,ATTENDANCE_DONE,SUBJECT_NAME,SUBJECT_CODE, "
						+" BEGIN_HOUR,BEGIN_MINUTE ,END_HOUR , END_MINUTE,WEEKDAY_NAME ,AT.CREATE_DATE , CONCAT_WS(' ', T.LAST_NAME, T.FIRST_NAME) NAME, T.FIRST_NAME "
						+" FROM ATTENDANCE AT INNER JOIN TEACHER T ON (T.TEACHER_ID = AT.TEACHER_ID) ";
				Query query = session.createSQLQuery(sqlQuery);
				
				List<Object[]> objects = query.list();
				for (Object[] obj : objects) {
					Attendance a = new Attendance();
					
					a.setId(getLongValue(obj[0]));
					a.setCourseId(getLongValue(obj[1]));
					a.setTeacherId(getLongValue(obj[2]));
					a.setTimePeriodeId(getLongValue(obj[3]));
					a.setSubjectId(getLongValue(obj[4]));
					a.setAttendanceDone((Byte)obj[5]!=null?(byte)obj[5]:0);
					a.setSubjectName((String)obj[6]);
					a.setSubjectCode((String)obj[7]);
					a.setDescBeginHour(Integer.toString((int) obj[8]) + "H"+Integer.toString((int) obj[9]) );
					a.setDescEndHour(Integer.toString((int)obj[10])+"H"+ Integer.toString((int)obj[11]));
					a.setCreateDate(this.getDateValue(obj[13]));
					a.setLastName(this.getStringValue(obj[14]));
					a.setFirstName(getStringValue(obj[15]));
					a.setDescCreateDate(new SimpleDateFormat("dd-MM-YYYY").format(this.getDateValue(obj[13])));
					attendances.add(a);
				}
				session.close();
			Collections.sort(attendances, new Comparator<Attendance>(){

				@Override
				public int compare(Attendance o1, Attendance o2) {
					
					return o2.getCreateDate().compareTo(o1.getCreateDate());
				}
				
			});
			return attendances;
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return attendances;
		}
	}
	
	// recherche des absences/présence des étudiants
	
	public List<AttendanceDetails> getSearchAttendanceDetails(SearchAttendance searchAttendance){
		
		List<Object[]> objects = new ArrayList<>();
		List<AttendanceDetails> attendanceDetails = new ArrayList<AttendanceDetails>();
	
		String sqlQuery = "";
	
		try {
			
			if(searchAttendance.getSchoolyear() != null && searchAttendance.getTerm() != null && searchAttendance.getClasse() != null
					&& searchAttendance.getSubject() != null && searchAttendance.getBeginDate() != null  && searchAttendance.getEndDate() != null) {
				
				Session session = getHibernateTemplate().getSessionFactory().openSession();
				
				sqlQuery =  "SELECT ATTENDANCE_DETAILS_ID,ATD.TEACHER_ID,ATD.STUDENT_ID,ATD.TIME_PERIOD_ID,ATD.CLASS_ID,ATD.COURSE_ID, "
						+" EST_PRESENT ,ATD.ATTENDANCE_ID ,ATD.LAST_NAME ,ATD.FIRST_NAME ,ATD.CLASS_NAME,ATD.SEX, "
						+" ATD.CREATE_DATE,CONCAT_WS(' ', U.PHONE,U.CELL_PHONE) PHONE1, " 
						+" CONCAT_WS(' ', FATH.PHONE, FATH.CELL_PHONE) PHONE2, " 
						+" CONCAT_WS(' ', MOTH.PHONE, MOTH.CELL_PHONE) PHONE3, U.USER_ID " +
		                "FROM ATTENDANCE_DETAILS ATD " +
		                "INNER JOIN USERS U ON (U.USER_ID = ATD.USER_ID) " +
		                "INNER JOIN ATTENDANCE ATT ON (ATT.ATTENDANCE_ID = ATD.ATTENDANCE_ID) " +
		                "INNER JOIN COURSE CO ON (CO.COURSE_ID = ATT.COURSE_ID) " +
		                "INNER JOIN TERM TER ON (TER.TERM_ID = CO.TERM_ID) " +
		                "INNER JOIN SCHOOLYEAR SCY ON (SCY.SCHOOLYEAR_ID = CO.SCHOOLYEAR_ID) " +
		                "INNER JOIN SUBJECT SBJ ON (SBJ.SUBJECT_ID = ATT.SUBJECT_ID) " +
		                "LEFT JOIN USERS FATH ON (FATH.USER_ID = ATD.FATHER_ID) " +
		                "LEFT JOIN USERS MOTH ON (MOTH.USER_ID = ATD.MOTHER_ID) " +
		                "WHERE ATT.ATTENDANCE_DONE = 1 " +
		                "AND CO.CLASS_ID = ? " +
		                "AND TER.TERM_ID = ? " +
		                "AND SCY.SCHOOLYEAR_ID = ? " +
		                "AND SBJ.SUBJECT_ID = ? " +
		                "AND ATD.CREATE_DATE >= ? AND ATD.CREATE_DATE <= ? " +
		                "AND ATD.EST_PRESENT = ? " +
		                "ORDER BY LAST_NAME";
				
				Query query = session.createSQLQuery(sqlQuery);
				
				query.setParameter(0, searchAttendance.getClasse().getId());
				query.setParameter(1, searchAttendance.getTerm().getId());
				query.setParameter(2, searchAttendance.getSchoolyear().getId());
				query.setParameter(3, searchAttendance.getSubject().getId());
				query.setParameter(4, searchAttendance.getBeginDate());
				query.setParameter(5, searchAttendance.getEndDate());
				query.setParameter(6, searchAttendance.getStatus());
				
				objects = query.list();
				
			}
			if (searchAttendance.getSchoolyear() == null && searchAttendance.getTerm() != null && searchAttendance.getClasse() != null
					&& searchAttendance.getSubject() != null && searchAttendance.getBeginDate() != null  && searchAttendance.getEndDate() != null) {
				
				
				Session session = getHibernateTemplate().getSessionFactory().openSession();
				
				sqlQuery =  "SELECT ATTENDANCE_DETAILS_ID,ATD.TEACHER_ID,ATD.STUDENT_ID,ATD.TIME_PERIOD_ID,ATD.CLASS_ID,ATD.COURSE_ID, "
						+" EST_PRESENT ,ATD.ATTENDANCE_ID ,ATD.LAST_NAME ,ATD.FIRST_NAME ,ATD.CLASS_NAME,ATD.SEX, "
						+" ATD.CREATE_DATE,CONCAT_WS(' ', U.PHONE,U.CELL_PHONE) PHONE1, " 
						+" CONCAT_WS(' ', FATH.PHONE, FATH.CELL_PHONE) PHONE2, " 
						+" CONCAT_WS(' ', MOTH.PHONE, MOTH.CELL_PHONE) PHONE3, U.USER_ID " +
		                "FROM ATTENDANCE_DETAILS ATD " +
		                "INNER JOIN USERS U ON (U.USER_ID = ATD.USER_ID) " +
		                "INNER JOIN ATTENDANCE ATT ON (ATT.ATTENDANCE_ID = ATD.ATTENDANCE_ID) " +
		                "INNER JOIN COURSE CO ON (CO.COURSE_ID = ATT.COURSE_ID) " +
		                "INNER JOIN TERM TER ON (TER.TERM_ID = CO.TERM_ID) " +
		                "INNER JOIN SUBJECT SBJ ON (SBJ.SUBJECT_ID = ATT.SUBJECT_ID) " +
		                "LEFT JOIN USERS FATH ON (FATH.USER_ID = ATD.FATHER_ID) " +
		                "LEFT JOIN USERS MOTH ON (MOTH.USER_ID = ATD.MOTHER_ID) " +
		                "WHERE ATT.ATTENDANCE_DONE = 1 " +
		                "AND CO.CLASS_ID = ? " +
		                "AND TER.TERM_ID = ? " +
		                "AND SBJ.SUBJECT_ID = ? " +
		                "AND ATD.CREATE_DATE >= ? AND ATD.CREATE_DATE <= ? " +
		                "AND ATD.EST_PRESENT = ? " +
		                "ORDER BY LAST_NAME";
				
				Query query1 = session.createSQLQuery(sqlQuery);
				
				query1.setParameter(0, searchAttendance.getClasse().getId());
				query1.setParameter(1, searchAttendance.getTerm().getId());
				query1.setParameter(2, searchAttendance.getSubject().getId());
				query1.setParameter(3, searchAttendance.getBeginDate());
				query1.setParameter(4, searchAttendance.getEndDate());
				query1.setParameter(5, searchAttendance.getStatus());
				
				objects = query1.list();
				
			}
			
			if (searchAttendance.getSchoolyear() != null && searchAttendance.getTerm() == null && searchAttendance.getClasse() != null
					&& searchAttendance.getSubject() != null && searchAttendance.getBeginDate() != null  && searchAttendance.getEndDate() != null) {
				
				
				Session session = getHibernateTemplate().getSessionFactory().openSession();
				
				sqlQuery =  "SELECT ATTENDANCE_DETAILS_ID,ATD.TEACHER_ID,ATD.STUDENT_ID,ATD.TIME_PERIOD_ID,ATD.CLASS_ID,ATD.COURSE_ID, "
						+" EST_PRESENT ,ATD.ATTENDANCE_ID ,ATD.LAST_NAME ,ATD.FIRST_NAME ,ATD.CLASS_NAME,ATD.SEX, "
						+" ATD.CREATE_DATE,CONCAT_WS(' ', U.PHONE,U.CELL_PHONE) PHONE1, " 
						+" CONCAT_WS(' ', FATH.PHONE, FATH.CELL_PHONE) PHONE2, " 
						+" CONCAT_WS(' ', MOTH.PHONE, MOTH.CELL_PHONE) PHONE3, U.USER_ID " +
		                "FROM ATTENDANCE_DETAILS ATD " +
		                "INNER JOIN USERS U ON (U.USER_ID = ATD.USER_ID) " +
		                "INNER JOIN ATTENDANCE ATT ON (ATT.ATTENDANCE_ID = ATD.ATTENDANCE_ID) " +
		                "INNER JOIN COURSE CO ON (CO.COURSE_ID = ATT.COURSE_ID) " +
		                "INNER JOIN SCHOOLYEAR SCY ON (SCY.SCHOOLYEAR_ID = CO.SCHOOLYEAR_ID) " +
		                "INNER JOIN SUBJECT SBJ ON (SBJ.SUBJECT_ID = ATT.SUBJECT_ID) " +
		                "LEFT JOIN USERS FATH ON (FATH.USER_ID = ATD.FATHER_ID) " +
		                "LEFT JOIN USERS MOTH ON (MOTH.USER_ID = ATD.MOTHER_ID) " +
		                "WHERE ATT.ATTENDANCE_DONE = 1 " +
		                "AND CO.CLASS_ID = ? " +
		                "AND SCY.SCHOOLYEAR_ID = ? " +
		                "AND SBJ.SUBJECT_ID = ? " +
		                "AND ATD.CREATE_DATE >= ? AND ATD.CREATE_DATE <= ? " +
		                "AND ATD.EST_PRESENT = ? " +
		                "ORDER BY LAST_NAME";
				
				Query query2 = session.createSQLQuery(sqlQuery);
				
				query2.setParameter(0, searchAttendance.getClasse().getId());
				query2.setParameter(1, searchAttendance.getSchoolyear().getId());
				query2.setParameter(2, searchAttendance.getSubject().getId());
				query2.setParameter(3, searchAttendance.getBeginDate());
				query2.setParameter(4, searchAttendance.getEndDate());
				query2.setParameter(5, searchAttendance.getStatus());
				
				objects = query2.list();
				
			}
			
			if(searchAttendance.getSchoolyear() != null && searchAttendance.getTerm() != null && searchAttendance.getClasse() == null
					&& searchAttendance.getSubject() != null && searchAttendance.getBeginDate() != null  && searchAttendance.getEndDate() != null) {
				
				Session session = getHibernateTemplate().getSessionFactory().openSession();
				
				sqlQuery =  "SELECT ATTENDANCE_DETAILS_ID,ATD.TEACHER_ID,ATD.STUDENT_ID,ATD.TIME_PERIOD_ID,ATD.CLASS_ID,ATD.COURSE_ID, "
						+" EST_PRESENT ,ATD.ATTENDANCE_ID ,ATD.LAST_NAME ,ATD.FIRST_NAME ,ATD.CLASS_NAME,ATD.SEX, "
						+" ATD.CREATE_DATE,CONCAT_WS(' ', U.PHONE,U.CELL_PHONE) PHONE1, " 
						+" CONCAT_WS(' ', FATH.PHONE, FATH.CELL_PHONE) PHONE2, " 
						+" CONCAT_WS(' ', MOTH.PHONE, MOTH.CELL_PHONE) PHONE3, U.USER_ID " +
		                "FROM ATTENDANCE_DETAILS ATD " +
		                "INNER JOIN USERS U ON (U.USER_ID = ATD.USER_ID) " +
		                "INNER JOIN ATTENDANCE ATT ON (ATT.ATTENDANCE_ID = ATD.ATTENDANCE_ID) " +
		                "INNER JOIN COURSE CO ON (CO.COURSE_ID = ATT.COURSE_ID) " +
		                "INNER JOIN TERM TER ON (TER.TERM_ID = CO.TERM_ID) " +
		                "INNER JOIN SCHOOLYEAR SCY ON (SCY.SCHOOLYEAR_ID = CO.SCHOOLYEAR_ID) " +
		                "INNER JOIN SUBJECT SBJ ON (SBJ.SUBJECT_ID = ATT.SUBJECT_ID) " +
		                "LEFT JOIN USERS FATH ON (FATH.USER_ID = ATD.FATHER_ID) " +
		                "LEFT JOIN USERS MOTH ON (MOTH.USER_ID = ATD.MOTHER_ID) " +
		                "WHERE ATT.ATTENDANCE_DONE = 1 " +
		                "AND TER.TERM_ID = ? " +
		                "AND SCY.SCHOOLYEAR_ID = ? " +
		                "AND SBJ.SUBJECT_ID = ? " +
		                "AND ATD.CREATE_DATE >= ? AND ATD.CREATE_DATE <= ? " +
		                "AND ATD.EST_PRESENT = ? " +
		                "ORDER BY LAST_NAME";
				
				Query query3 = session.createSQLQuery(sqlQuery);
				
				query3.setParameter(0, searchAttendance.getTerm().getId());
				query3.setParameter(1, searchAttendance.getSchoolyear().getId());
				query3.setParameter(2, searchAttendance.getSubject().getId());
				query3.setParameter(3, searchAttendance.getBeginDate());
				query3.setParameter(4, searchAttendance.getEndDate());
				query3.setParameter(5, searchAttendance.getStatus());
				
				objects = query3.list();
				
			}
			
			if(searchAttendance.getSchoolyear() != null && searchAttendance.getTerm() != null && searchAttendance.getClasse() != null
					&& searchAttendance.getSubject() == null && searchAttendance.getBeginDate() != null  && searchAttendance.getEndDate() != null) {
				
				Session session = getHibernateTemplate().getSessionFactory().openSession();
				
				sqlQuery =  "SELECT ATTENDANCE_DETAILS_ID,ATD.TEACHER_ID,ATD.STUDENT_ID,ATD.TIME_PERIOD_ID,ATD.CLASS_ID,ATD.COURSE_ID, "
						+" EST_PRESENT ,ATD.ATTENDANCE_ID ,ATD.LAST_NAME ,ATD.FIRST_NAME ,ATD.CLASS_NAME,ATD.SEX, "
						+" ATD.CREATE_DATE,CONCAT_WS(' ', U.PHONE,U.CELL_PHONE) PHONE1, " 
						+" CONCAT_WS(' ', FATH.PHONE, FATH.CELL_PHONE) PHONE2, " 
						+" CONCAT_WS(' ', MOTH.PHONE, MOTH.CELL_PHONE) PHONE3, U.USER_ID " +
		                "FROM ATTENDANCE_DETAILS ATD " +
		                "INNER JOIN USERS U ON (U.USER_ID = ATD.USER_ID) " +
		                "INNER JOIN ATTENDANCE ATT ON (ATT.ATTENDANCE_ID = ATD.ATTENDANCE_ID) " +
		                "INNER JOIN COURSE CO ON (CO.COURSE_ID = ATT.COURSE_ID) " +
		                "INNER JOIN TERM TER ON (TER.TERM_ID = CO.TERM_ID) " +
		                "INNER JOIN SCHOOLYEAR SCY ON (SCY.SCHOOLYEAR_ID = CO.SCHOOLYEAR_ID) " +
		                "LEFT JOIN USERS FATH ON (FATH.USER_ID = ATD.FATHER_ID) " +
		                "LEFT JOIN USERS MOTH ON (MOTH.USER_ID = ATD.MOTHER_ID) " +
		                "WHERE ATT.ATTENDANCE_DONE = 1 " +
		                "AND CO.CLASS_ID = ? " +
		                "AND TER.TERM_ID = ? " +
		                "AND SCY.SCHOOLYEAR_ID = ? " +
		                "AND ATD.CREATE_DATE >= ? AND ATD.CREATE_DATE <= ? " +
		                "AND ATD.EST_PRESENT = ? " +
		                "ORDER BY LAST_NAME";
				
				Query query4 = session.createSQLQuery(sqlQuery);
				
				query4.setParameter(0, searchAttendance.getClasse().getId());
				query4.setParameter(1, searchAttendance.getTerm().getId());
				query4.setParameter(2, searchAttendance.getSchoolyear().getId());
				query4.setParameter(3, searchAttendance.getBeginDate());
				query4.setParameter(4, searchAttendance.getEndDate());
				query4.setParameter(5, searchAttendance.getStatus());
				
				objects = query4.list();
				
			}
			
			if(searchAttendance.getSchoolyear() != null && searchAttendance.getTerm() != null && searchAttendance.getClasse() != null
					&& searchAttendance.getSubject() != null && searchAttendance.getBeginDate() == null  && searchAttendance.getEndDate() != null) {
				
				Session session = getHibernateTemplate().getSessionFactory().openSession();
				
				sqlQuery =  "SELECT ATTENDANCE_DETAILS_ID,ATD.TEACHER_ID,ATD.STUDENT_ID,ATD.TIME_PERIOD_ID,ATD.CLASS_ID,ATD.COURSE_ID, "
						+" EST_PRESENT ,ATD.ATTENDANCE_ID ,ATD.LAST_NAME ,ATD.FIRST_NAME ,ATD.CLASS_NAME,ATD.SEX, "
						+" ATD.CREATE_DATE,CONCAT_WS(' ', U.PHONE,U.CELL_PHONE) PHONE1, " 
						+" CONCAT_WS(' ', FATH.PHONE, FATH.CELL_PHONE) PHONE2, " 
						+" CONCAT_WS(' ', MOTH.PHONE, MOTH.CELL_PHONE) PHONE3, U.USER_ID " +
		                "FROM ATTENDANCE_DETAILS ATD " +
		                "INNER JOIN USERS U ON (U.USER_ID = ATD.USER_ID) " +
		                "INNER JOIN ATTENDANCE ATT ON (ATT.ATTENDANCE_ID = ATD.ATTENDANCE_ID) " +
		                "INNER JOIN COURSE CO ON (CO.COURSE_ID = ATT.COURSE_ID) " +
		                "INNER JOIN TERM TER ON (TER.TERM_ID = CO.TERM_ID) " +
		                "INNER JOIN SCHOOLYEAR SCY ON (SCY.SCHOOLYEAR_ID = CO.SCHOOLYEAR_ID) " +
		                "INNER JOIN SUBJECT SBJ ON (SBJ.SUBJECT_ID = ATT.SUBJECT_ID) " +
		                "LEFT JOIN USERS FATH ON (FATH.USER_ID = ATD.FATHER_ID) " +
		                "LEFT JOIN USERS MOTH ON (MOTH.USER_ID = ATD.MOTHER_ID) " +
		                "WHERE ATT.ATTENDANCE_DONE = 1 " +
		                "AND CO.CLASS_ID = ? " +
		                "AND TER.TERM_ID = ? " +
		                "AND SCY.SCHOOLYEAR_ID = ? " +
		                "AND SBJ.SUBJECT_ID = ? " +
		                "AND ATD.CREATE_DATE <= ? " +
		                "AND ATD.EST_PRESENT = ? " +
		                "ORDER BY LAST_NAME";
				
				Query query5 = session.createSQLQuery(sqlQuery);
				
				query5.setParameter(0, searchAttendance.getClasse().getId());
				query5.setParameter(1, searchAttendance.getTerm().getId());
				query5.setParameter(2, searchAttendance.getSchoolyear().getId());
				query5.setParameter(3, searchAttendance.getSubject().getId());
				query5.setParameter(4, searchAttendance.getEndDate());
				query5.setParameter(5, searchAttendance.getStatus());
				
				objects = query5.list();
				
			}
			if(searchAttendance.getSchoolyear() != null && searchAttendance.getTerm() != null && searchAttendance.getClasse() != null
					&& searchAttendance.getSubject() != null && searchAttendance.getBeginDate() != null  && searchAttendance.getEndDate() == null) {
				
				Session session = getHibernateTemplate().getSessionFactory().openSession();
				
				sqlQuery =  "SELECT ATTENDANCE_DETAILS_ID,ATD.TEACHER_ID,ATD.STUDENT_ID,ATD.TIME_PERIOD_ID,ATD.CLASS_ID,ATD.COURSE_ID, "
						+" EST_PRESENT ,ATD.ATTENDANCE_ID ,ATD.LAST_NAME ,ATD.FIRST_NAME ,ATD.CLASS_NAME,ATD.SEX, "
						+" ATD.CREATE_DATE,CONCAT_WS(' ', U.PHONE,U.CELL_PHONE) PHONE1, " 
						+" CONCAT_WS(' ', FATH.PHONE, FATH.CELL_PHONE) PHONE2, " 
						+" CONCAT_WS(' ', MOTH.PHONE, MOTH.CELL_PHONE) PHONE3, U.USER_ID " +
		                "FROM ATTENDANCE_DETAILS ATD " +
		                "INNER JOIN USERS U ON (U.USER_ID = ATD.USER_ID) " +
		                "INNER JOIN ATTENDANCE ATT ON (ATT.ATTENDANCE_ID = ATD.ATTENDANCE_ID) " +
		                "INNER JOIN COURSE CO ON (CO.COURSE_ID = ATT.COURSE_ID) " +
		                "INNER JOIN TERM TER ON (TER.TERM_ID = CO.TERM_ID) " +
		                "INNER JOIN SCHOOLYEAR SCY ON (SCY.SCHOOLYEAR_ID = CO.SCHOOLYEAR_ID) " +
		                "INNER JOIN SUBJECT SBJ ON (SBJ.SUBJECT_ID = ATT.SUBJECT_ID) " +
		                "LEFT JOIN USERS FATH ON (FATH.USER_ID = ATD.FATHER_ID) " +
		                "LEFT JOIN USERS MOTH ON (MOTH.USER_ID = ATD.MOTHER_ID) " +
		                "WHERE ATT.ATTENDANCE_DONE = 1 " +
		                "AND CO.CLASS_ID = ? " +
		                "AND TER.TERM_ID = ? " +
		                "AND SCY.SCHOOLYEAR_ID = ? " +
		                "AND SBJ.SUBJECT_ID = ? " +
		                "AND ATD.CREATE_DATE >= ?" +
		                "AND ATD.EST_PRESENT = ? " +
		                "ORDER BY LAST_NAME";
				
				Query query6 = session.createSQLQuery(sqlQuery);
				
				query6.setParameter(0, searchAttendance.getClasse().getId());
				query6.setParameter(1, searchAttendance.getTerm().getId());
				query6.setParameter(2, searchAttendance.getSchoolyear().getId());
				query6.setParameter(3, searchAttendance.getSubject().getId());
				query6.setParameter(4, searchAttendance.getBeginDate());
				query6.setParameter(5, searchAttendance.getStatus());
				
				objects = query6.list();
				
			}
			
			if(searchAttendance.getSchoolyear() != null && searchAttendance.getTerm() != null && searchAttendance.getClasse() != null
					&& searchAttendance.getSubject() != null && searchAttendance.getBeginDate() == null  && searchAttendance.getEndDate() == null) {
				
				Session session = getHibernateTemplate().getSessionFactory().openSession();
				
				sqlQuery =  "SELECT ATTENDANCE_DETAILS_ID,ATD.TEACHER_ID,ATD.STUDENT_ID,ATD.TIME_PERIOD_ID,ATD.CLASS_ID,ATD.COURSE_ID, "
						+" EST_PRESENT ,ATD.ATTENDANCE_ID ,ATD.LAST_NAME ,ATD.FIRST_NAME ,ATD.CLASS_NAME,ATD.SEX, "
						+" ATD.CREATE_DATE,CONCAT_WS(' ', U.PHONE,U.CELL_PHONE) PHONE1, " 
						+" CONCAT_WS(' ', FATH.PHONE, FATH.CELL_PHONE) PHONE2, " 
						+" CONCAT_WS(' ', MOTH.PHONE, MOTH.CELL_PHONE) PHONE3, U.USER_ID " +
		                "FROM ATTENDANCE_DETAILS ATD " +
		                "INNER JOIN USERS U ON (U.USER_ID = ATD.USER_ID) " +
		                "INNER JOIN ATTENDANCE ATT ON (ATT.ATTENDANCE_ID = ATD.ATTENDANCE_ID) " +
		                "INNER JOIN COURSE CO ON (CO.COURSE_ID = ATT.COURSE_ID) " +
		                "INNER JOIN TERM TER ON (TER.TERM_ID = CO.TERM_ID) " +
		                "INNER JOIN SCHOOLYEAR SCY ON (SCY.SCHOOLYEAR_ID = CO.SCHOOLYEAR_ID) " +
		                "INNER JOIN SUBJECT SBJ ON (SBJ.SUBJECT_ID = ATT.SUBJECT_ID) " +
		                "LEFT JOIN USERS FATH ON (FATH.USER_ID = ATD.FATHER_ID) " +
		                "LEFT JOIN USERS MOTH ON (MOTH.USER_ID = ATD.MOTHER_ID) " +
		                "WHERE ATT.ATTENDANCE_DONE = 1 " +
		                "AND CO.CLASS_ID = ? " +
		                "AND TER.TERM_ID = ? " +
		                "AND SCY.SCHOOLYEAR_ID = ? " +
		                "AND SBJ.SUBJECT_ID = ? " +
		                "AND ATD.EST_PRESENT = ? " +
		                "ORDER BY LAST_NAME";
				
				Query query7 = session.createSQLQuery(sqlQuery);
				
				query7.setParameter(0, searchAttendance.getClasse().getId());
				query7.setParameter(1, searchAttendance.getTerm().getId());
				query7.setParameter(2, searchAttendance.getSchoolyear().getId());
				query7.setParameter(3, searchAttendance.getSubject().getId());
				query7.setParameter(4, searchAttendance.getStatus());
				
				objects = query7.list();
				
			}
			
			if(searchAttendance.getSchoolyear() == null && searchAttendance.getTerm() == null && searchAttendance.getClasse() == null
					&& searchAttendance.getSubject() == null && searchAttendance.getBeginDate() != null  && searchAttendance.getEndDate() != null) {
				
				Session session = getHibernateTemplate().getSessionFactory().openSession();
				
				sqlQuery =  "SELECT ATTENDANCE_DETAILS_ID,ATD.TEACHER_ID,ATD.STUDENT_ID,ATD.TIME_PERIOD_ID,ATD.CLASS_ID,ATD.COURSE_ID, "
						+" EST_PRESENT ,ATD.ATTENDANCE_ID ,ATD.LAST_NAME ,ATD.FIRST_NAME ,ATD.CLASS_NAME,ATD.SEX, "
						+" ATD.CREATE_DATE,CONCAT_WS(' ', U.PHONE,U.CELL_PHONE) PHONE1, " 
						+" CONCAT_WS(' ', FATH.PHONE, FATH.CELL_PHONE) PHONE2, " 
						+" CONCAT_WS(' ', MOTH.PHONE, MOTH.CELL_PHONE) PHONE3, U.USER_ID " +
		                "FROM ATTENDANCE_DETAILS ATD " +
		                "INNER JOIN USERS U ON (U.USER_ID = ATD.USER_ID) " +
		                "INNER JOIN ATTENDANCE ATT ON (ATT.ATTENDANCE_ID = ATD.ATTENDANCE_ID) " +
		                "LEFT JOIN USERS FATH ON (FATH.USER_ID = ATD.FATHER_ID) " +
		                "LEFT JOIN USERS MOTH ON (MOTH.USER_ID = ATD.MOTHER_ID) " +
		                "WHERE ATT.ATTENDANCE_DONE = 1 " +
		                "AND ATD.CREATE_DATE >= ? AND ATD.CREATE_DATE <= ? " +
		                "AND ATD.EST_PRESENT = ? " +
		                "ORDER BY LAST_NAME";
				
				Query query8 = session.createSQLQuery(sqlQuery);
				query8.setParameter(0, searchAttendance.getBeginDate());
				query8.setParameter(1, searchAttendance.getEndDate());
				query8.setParameter(2, searchAttendance.getStatus());
				
				objects = query8.list();
				
			}
			
			for (Object[] obj : objects) {
				AttendanceDetails atD = new AttendanceDetails();
				atD.setId(getLongValue(obj[0]));
				atD.setTeacherId(getLongValue(obj[1]));
				atD.setStudentId(getLongValue(obj[2]));
				atD.setTimePeriodeId(getLongValue(obj[3]));
				atD.setClassId(getLongValue(obj[4]));
				atD.setCourseId(getLongValue(obj[5]));
				atD.setEstPresent(getLongValue(obj[6]));
				atD.setAttendanceId(getLongValue(obj[7]));
				atD.setLastName(this.getStringValue(obj[8]));
				atD.setFirstName(this.getStringValue(obj[9]));
				atD.setSclass(this.getStringValue(obj[10]));
				atD.setSex(obj[11].toString());
				atD.setCreateDate(this.getDateValue(obj[12]));
				atD.setStContact(this.getStringValue(obj[13]));
				atD.setParContact(this.getStringValue(obj[14])+" "+ this.getStringValue(obj[15]));
				atD.setUserId(getLongValue(obj[16]));
				attendanceDetails.add(atD);
			}
		Collections.sort(attendanceDetails, new Comparator<AttendanceDetails>(){

			@Override
			public int compare(AttendanceDetails o1, AttendanceDetails o2) {
				
				return o2.getCreateDate().compareTo(o1.getCreateDate());
			}
			
		});
		return attendanceDetails;
			
		}catch (Exception e) {
			e.printStackTrace();
		} finally {
			return attendanceDetails;
		}

	}
	
	//recherche absence/présence d'un étudiant entre 2 dates données
	
	public List<AttendanceDetails> getSearchAttendanceDetailsByStudentId(SearchAttendance searchAttendance,BigInteger studentId ){
		
		List<Object[]> objects = new ArrayList<>();
		List<AttendanceDetails> attendanceDetails = new ArrayList<AttendanceDetails>();
	
		String sqlQuery = "";
	
		try {
			
			if(searchAttendance.getBeginDate() != null  && searchAttendance.getEndDate() != null && studentId != null) {
				
				Session session = getHibernateTemplate().getSessionFactory().openSession();
				
				sqlQuery =  "SELECT ATTENDANCE_DETAILS_ID,ATD.TEACHER_ID,ATD.STUDENT_ID,ATD.TIME_PERIOD_ID,ATD.CLASS_ID,ATD.COURSE_ID, "
						+" EST_PRESENT ,ATD.ATTENDANCE_ID ,ATD.LAST_NAME ,ATD.FIRST_NAME ,ATD.CLASS_NAME,ATD.SEX, "
						+" ATD.CREATE_DATE,CONCAT_WS(' ', U.PHONE,U.CELL_PHONE) PHONE1, " 
						+" CONCAT_WS(' ', FATH.PHONE, FATH.CELL_PHONE) PHONE2, " 
						+" CONCAT_WS(' ', MOTH.PHONE, MOTH.CELL_PHONE) PHONE3, U.USER_ID " +
		                "FROM ATTENDANCE_DETAILS ATD " +
		                "INNER JOIN USERS U ON (U.USER_ID = ATD.USER_ID) " +
		                "INNER JOIN ATTENDANCE ATT ON (ATT.ATTENDANCE_ID = ATD.ATTENDANCE_ID) " +
		                "INNER JOIN COURSE CO ON (CO.COURSE_ID = ATT.COURSE_ID) " +
		                "INNER JOIN TERM TER ON (TER.TERM_ID = CO.TERM_ID) " +
		                "INNER JOIN SCHOOLYEAR SCY ON (SCY.SCHOOLYEAR_ID = CO.SCHOOLYEAR_ID) " +
		                "INNER JOIN SUBJECT SBJ ON (SBJ.SUBJECT_ID = ATT.SUBJECT_ID) " +
		                "LEFT JOIN USERS FATH ON (FATH.USER_ID = ATD.FATHER_ID) " +
		                "LEFT JOIN USERS MOTH ON (MOTH.USER_ID = ATD.MOTHER_ID) " +
		                "WHERE ATT.ATTENDANCE_DONE = 1 " +
		                "AND ATD.STUDENT_ID = ? "+
		                "AND ATD.CREATE_DATE >= ? AND ATD.CREATE_DATE <= ? " +
		                "AND ATD.EST_PRESENT = ? ";
				
				Query query = session.createSQLQuery(sqlQuery);
				
				query.setParameter(0, studentId);
				query.setParameter(1, searchAttendance.getBeginDate());
				query.setParameter(2, searchAttendance.getEndDate());
				query.setParameter(3, searchAttendance.getStatus());
				
				objects = query.list();
				
			}
			
			for (Object[] obj : objects) {
				AttendanceDetails atD = new AttendanceDetails();
				atD.setId(getLongValue(obj[0]));
				atD.setTeacherId(getLongValue(obj[1]));
				atD.setStudentId(getLongValue(obj[2]));
				atD.setTimePeriodeId(getLongValue(obj[3]));
				atD.setClassId(getLongValue(obj[4]));
				atD.setCourseId(getLongValue(obj[5]));
				atD.setEstPresent(getLongValue(obj[6]));
				atD.setAttendanceId(getLongValue(obj[7]));
				atD.setLastName(this.getStringValue(obj[8]));
				atD.setFirstName(this.getStringValue(obj[9]));
				atD.setSclass(this.getStringValue(obj[10]));
				atD.setSex(obj[11].toString());
				atD.setCreateDate(this.getDateValue(obj[12]));
				atD.setStContact(this.getStringValue(obj[13]));
				atD.setParContact(this.getStringValue(obj[14])+" "+ this.getStringValue(obj[15]));
				atD.setUserId(getLongValue(obj[16]));
				attendanceDetails.add(atD);
			}
		Collections.sort(attendanceDetails, new Comparator<AttendanceDetails>(){

			@Override
			public int compare(AttendanceDetails o1, AttendanceDetails o2) {
				
				return o2.getCreateDate().compareTo(o1.getCreateDate());
			}
			
		});
		return attendanceDetails;
			
		}catch (Exception e) {
			e.printStackTrace();
		} finally {
			return attendanceDetails;
		}

	}
	
	public List<BigInteger> getAllTodayAbsentStudendIds(){
		
		List<BigInteger> absentStudentIds = new ArrayList<BigInteger>();
		
		try {
			
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			
			String sqlQuery = "SELECT DISTINCT ATD.STUDENT_ID "
					
					+"FROM ATTENDANCE_DETAILS ATD "
					+"INNER JOIN ATTENDANCE AT ON (ATD.ATTENDANCE_ID = AT.ATTENDANCE_ID) "
					+"INNER JOIN STUDENT S ON (S.STUDENT_ID = ATD.STUDENT_ID)"
			
					+"WHERE DATE(ATD.CREATE_DATE) = CURDATE() AND AT.ATTENDANCE_DONE = 1 AND ATD.EST_PRESENT = 0"
					+" AND ATD.CYCLE_ID = 1 AND ATD.STATUS = 1 AND S.SMS_STATUS = 0";
						
				Query query = session.createSQLQuery(sqlQuery);
				absentStudentIds = query.list();
				
				session.close();
				
				return absentStudentIds;		
		}catch (Exception e) {
			e.printStackTrace();
		} finally {
			return absentStudentIds;
		}	
		
	}
	
	
	public List<BigInteger> getAllTodayCoursDuSoirAbsentStudendIds(){
		
		List<BigInteger> absentStudentIds = new ArrayList<BigInteger>();
		
		try {
			
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			
			String sqlQuery = "SELECT DISTINCT ATD.STUDENT_ID "
					
					+"FROM ATTENDANCE_DETAILS ATD "
					+"INNER JOIN ATTENDANCE AT ON (ATD.ATTENDANCE_ID = AT.ATTENDANCE_ID) "
					+"INNER JOIN STUDENT S ON (S.STUDENT_ID = ATD.STUDENT_ID)"
			
					+"WHERE DATE(ATD.CREATE_DATE) = CURDATE() AND AT.ATTENDANCE_DONE = 1 AND ATD.EST_PRESENT = 0"
					+" AND ATD.CYCLE_ID != 1 AND ATD.STATUS = 1 AND S.SMS_STATUS = 0";
						
				Query query = session.createSQLQuery(sqlQuery);
				absentStudentIds = query.list();
				
				session.close();
				
				return absentStudentIds;		
		}catch (Exception e) {
			e.printStackTrace();
		} finally {
			return absentStudentIds;
		}	
		
	}
	
	
	public List<AttendanceDetails> getAllTodayAbsentAttendanceDetailsByStudentId(BigInteger studentId){
		
		List<AttendanceDetails> attendanceDetails = new ArrayList<AttendanceDetails>();
		
			try {
			
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			
				String sqlQuery = "  SELECT ATD.ATTENDANCE_DETAILS_ID,ATD.TEACHER_ID,ATD.STUDENT_ID,ATD.TIME_PERIOD_ID,ATD.CLASS_ID,ATD.COURSE_ID, "
						+" ATD.EST_PRESENT ,ATD.ATTENDANCE_ID ,ATD.LAST_NAME ,ATD.FIRST_NAME ,ATD.CLASS_NAME,ATD.SEX, "
						+" ATD.CREATE_DATE,CONCAT_WS(' ', U.PHONE,U.CELL_PHONE) PHONE1, " 
						+" CONCAT_WS(' ', FATH.PHONE, FATH.CELL_PHONE) PHONE2, " 
						+" CONCAT_WS(' ', MOTH.PHONE, MOTH.CELL_PHONE) PHONE3, U.USER_ID, FATH.USER_ID AS FATHER_ID, MOTH.USER_ID AS MOTHER_ID"
						+" FROM ATTENDANCE_DETAILS ATD INNER JOIN USERS U ON (U.USER_ID = ATD.USER_ID) "
						+" INNER JOIN ATTENDANCE AT ON (ATD.ATTENDANCE_ID = AT.ATTENDANCE_ID)"
						+" LEFT JOIN USERS FATH ON (FATH.USER_ID = ATD.FATHER_ID) "
						+" LEFT JOIN USERS MOTH ON (MOTH.USER_ID = ATD.MOTHER_ID) WHERE ATD.STUDENT_ID = ? AND DATE(ATD.CREATE_DATE) = CURDATE() AND AT.ATTENDANCE_DONE = 1 AND ATD.EST_PRESENT = 0";
				Query query = session.createSQLQuery(sqlQuery);
				query.setParameter(0, studentId);
				List<Object[]> objects = query.list();
				for (Object[] obj : objects) {
					AttendanceDetails atD = new AttendanceDetails();
					atD.setId(getLongValue(obj[0]));
					atD.setTeacherId(getLongValue(obj[1]));
					atD.setStudentId(getLongValue(obj[2]));
					atD.setTimePeriodeId(getLongValue(obj[3]));
					atD.setClassId(getLongValue(obj[4]));
					atD.setCourseId(getLongValue(obj[5]));
					atD.setEstPresent(getLongValue(obj[6]));
					atD.setAttendanceId(getLongValue(obj[7]));
					atD.setLastName(this.getStringValue(obj[8]));
					atD.setFirstName(this.getStringValue(obj[9]));
					atD.setSclass(this.getStringValue(obj[10]));
					atD.setSex(obj[11].toString());
					atD.setCreateDate(this.getDateValue(obj[12]));
					atD.setStContact(this.getStringValue(obj[13]));
					atD.setParContact(this.getStringValue(obj[14])+" "+ this.getStringValue(obj[15]));
					atD.setUserId(getLongValue(obj[16]));
					atD.setFatherId(getLongValue(obj[17]));
					atD.setMotherId(getLongValue(obj[18]));
					attendanceDetails.add(atD);
				}
				session.close();
			Collections.sort(attendanceDetails, new Comparator<AttendanceDetails>(){

				@Override
				public int compare(AttendanceDetails o1, AttendanceDetails o2) {
					
					return o2.getCreateDate().compareTo(o1.getCreateDate());
				}
				
			});
			return attendanceDetails;
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return attendanceDetails;
		}
	
		
	}
	
	public List<AttendanceDetails> getAllAttendanceDetailsByStudentId(BigInteger studentId){
		
		List<AttendanceDetails> attendanceDetails = new ArrayList<AttendanceDetails>();
		
			try {
			
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			
				String sqlQuery = "  SELECT ATD.ATTENDANCE_DETAILS_ID,ATD.TEACHER_ID,ATD.STUDENT_ID,ATD.TIME_PERIOD_ID,ATD.CLASS_ID,ATD.COURSE_ID, "
						+" ATD.EST_PRESENT ,ATD.ATTENDANCE_ID ,ATD.LAST_NAME ,ATD.FIRST_NAME ,ATD.CLASS_NAME,ATD.SEX, "
						+" ATD.CREATE_DATE,CONCAT_WS(' ', U.PHONE,U.CELL_PHONE) PHONE1, " 
						+" CONCAT_WS(' ', FATH.PHONE, FATH.CELL_PHONE) PHONE2, " 
						+" CONCAT_WS(' ', MOTH.PHONE, MOTH.CELL_PHONE) PHONE3, U.USER_ID "
						+" FROM ATTENDANCE_DETAILS ATD INNER JOIN USERS U ON (U.USER_ID = ATD.USER_ID) "
						+" INNER JOIN ATTENDANCE AT ON (ATD.ATTENDANCE_ID = AT.ATTENDANCE_ID)"
						+" LEFT JOIN USERS FATH ON (FATH.USER_ID = ATD.FATHER_ID) "
						+" LEFT JOIN USERS MOTH ON (MOTH.USER_ID = ATD.MOTHER_ID) WHERE ATD.STUDENT_ID = ? AND AT.ATTENDANCE_DONE = 1";
				Query query = session.createSQLQuery(sqlQuery);
				query.setParameter(0, studentId);
				List<Object[]> objects = query.list();
				for (Object[] obj : objects) {
					AttendanceDetails atD = new AttendanceDetails();
					atD.setId(getLongValue(obj[0]));
					atD.setTeacherId(getLongValue(obj[1]));
					atD.setStudentId(getLongValue(obj[2]));
					atD.setTimePeriodeId(getLongValue(obj[3]));
					atD.setClassId(getLongValue(obj[4]));
					atD.setCourseId(getLongValue(obj[5]));
					atD.setEstPresent(getLongValue(obj[6]));
					atD.setAttendanceId(getLongValue(obj[7]));
					atD.setLastName(this.getStringValue(obj[8]));
					atD.setFirstName(this.getStringValue(obj[9]));
					atD.setSclass(this.getStringValue(obj[10]));
					atD.setSex(obj[11].toString());
					atD.setCreateDate(this.getDateValue(obj[12]));
					atD.setStContact(this.getStringValue(obj[13]));
					atD.setParContact(this.getStringValue(obj[14])+" "+ this.getStringValue(obj[15]));
					atD.setUserId(getLongValue(obj[16]));
					attendanceDetails.add(atD);
				}
				session.close();
			Collections.sort(attendanceDetails, new Comparator<AttendanceDetails>(){

				@Override
				public int compare(AttendanceDetails o1, AttendanceDetails o2) {
					
					return o2.getCreateDate().compareTo(o1.getCreateDate());
				}
				
			});
			return attendanceDetails;
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return attendanceDetails;
		}
	
		
	}
	
	
	
	
	
	public List<AttendanceDetails> getAllTodayAbsentAttendanceDetails(){
		
		List<AttendanceDetails> attendanceDetails = new ArrayList<AttendanceDetails>();
		
			try {
			
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			
				String sqlQuery = "  SELECT ATD.ATTENDANCE_DETAILS_ID,ATD.TEACHER_ID,ATD.STUDENT_ID,ATD.TIME_PERIOD_ID,ATD.CLASS_ID,ATD.COURSE_ID, "
						+" ATD.EST_PRESENT ,ATD.ATTENDANCE_ID ,ATD.LAST_NAME ,ATD.FIRST_NAME ,ATD.CLASS_NAME,ATD.SEX, "
						+" ATD.CREATE_DATE,CONCAT_WS(' ', U.PHONE,U.CELL_PHONE) PHONE1, " 
						+" CONCAT_WS(' ', FATH.PHONE, FATH.CELL_PHONE) PHONE2, " 
						+" CONCAT_WS(' ', MOTH.PHONE, MOTH.CELL_PHONE) PHONE3, U.USER_ID "
						+" FROM ATTENDANCE_DETAILS ATD INNER JOIN USERS U ON (U.USER_ID = ATD.USER_ID) "
						+" INNER JOIN ATTENDANCE AT ON (ATD.ATTENDANCE_ID = AT.ATTENDANCE_ID)"
						+" LEFT JOIN USERS FATH ON (FATH.USER_ID = ATD.FATHER_ID) "
						+" LEFT JOIN USERS MOTH ON (MOTH.USER_ID = ATD.MOTHER_ID) WHERE DATE(ATD.CREATE_DATE) = CURDATE() AND AT.ATTENDANCE_DONE = 1 AND ATD.EST_PRESENT = 0 ORDER BY LAST_NAME";
				Query query = session.createSQLQuery(sqlQuery);
				List<Object[]> objects = query.list();
				for (Object[] obj : objects) {
					AttendanceDetails atD = new AttendanceDetails();
					atD.setId(getLongValue(obj[0]));
					atD.setTeacherId(getLongValue(obj[1]));
					atD.setStudentId(getLongValue(obj[2]));
					atD.setTimePeriodeId(getLongValue(obj[3]));
					atD.setClassId(getLongValue(obj[4]));
					atD.setCourseId(getLongValue(obj[5]));
					atD.setEstPresent(getLongValue(obj[6]));
					atD.setAttendanceId(getLongValue(obj[7]));
					atD.setLastName(this.getStringValue(obj[8]));
					atD.setFirstName(this.getStringValue(obj[9]));
					atD.setSclass(this.getStringValue(obj[10]));
					atD.setSex(obj[11].toString());
					atD.setCreateDate(this.getDateValue(obj[12]));
					atD.setStContact(this.getStringValue(obj[13]));
					atD.setParContact(this.getStringValue(obj[14])+" "+ this.getStringValue(obj[15]));
					atD.setUserId(getLongValue(obj[16]));
					attendanceDetails.add(atD);
				}
				session.close();
			Collections.sort(attendanceDetails, new Comparator<AttendanceDetails>(){

				@Override
				public int compare(AttendanceDetails o1, AttendanceDetails o2) {
					
					return o2.getCreateDate().compareTo(o1.getCreateDate());
				}
				
			});
			return attendanceDetails;
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return attendanceDetails;
		}
	
		
	}
	
	
	public List<AttendanceDetails> getAttendanceDetailsByAttendanceId(Long attendanceId) {
		List<AttendanceDetails> attendanceDetails = new ArrayList<AttendanceDetails>();
		try {
			
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			
				String sqlQuery = "  SELECT ATTENDANCE_DETAILS_ID,TEACHER_ID,STUDENT_ID,TIME_PERIOD_ID,CLASS_ID,COURSE_ID, "
						+" EST_PRESENT ,ATTENDANCE_ID ,ATD.LAST_NAME ,ATD.FIRST_NAME ,CLASS_NAME,ATD.SEX, "
						+" ATD.CREATE_DATE,CONCAT_WS(' ', U.PHONE,U.CELL_PHONE) PHONE1, " 
						+" CONCAT_WS(' ', FATH.PHONE, FATH.CELL_PHONE) PHONE2, " 
						+" CONCAT_WS(' ', MOTH.PHONE, MOTH.CELL_PHONE) PHONE3, U.USER_ID , ATD.FATHER_ID, CYCLE_ID, ATD.STATUS, TUTOR_ID  " 
						+" FROM ATTENDANCE_DETAILS ATD INNER JOIN USERS U ON (U.USER_ID = ATD.USER_ID) "
						+" LEFT JOIN USERS FATH ON (FATH.USER_ID = ATD.FATHER_ID) "
						+" LEFT JOIN USERS MOTH ON (MOTH.USER_ID = ATD.MOTHER_ID) WHERE ATTENDANCE_ID = ? ORDER BY LAST_NAME";
				Query query = session.createSQLQuery(sqlQuery);
				query.setParameter(0, attendanceId);
//				query.setParameter(1, timePeriodId);
				List<Object[]> objects = query.list();
				for (Object[] obj : objects) {
					AttendanceDetails atD = new AttendanceDetails();
					atD.setId(getLongValue(obj[0]));
					atD.setTeacherId(getLongValue(obj[1]));
					atD.setStudentId(getLongValue(obj[2]));
					atD.setTimePeriodeId(getLongValue(obj[3]));
					atD.setClassId(getLongValue(obj[4]));
					atD.setCourseId(getLongValue(obj[5]));
					atD.setEstPresent(getLongValue(obj[6]));
					atD.setAttendanceId(getLongValue(obj[7]));
					atD.setLastName(this.getStringValue(obj[8]));
					atD.setFirstName(this.getStringValue(obj[9]));
					atD.setSclass(this.getStringValue(obj[10]));
					atD.setSex(obj[11].toString());
					atD.setCreateDate(this.getDateValue(obj[12]));
					atD.setStContact(this.getStringValue(obj[13]));
					atD.setParContact(this.getStringValue(obj[14])+" "+ this.getStringValue(obj[15]));
					atD.setUserId(getLongValue(obj[16]));
					atD.setFatherId(getLongValue(obj[17]));
					atD.setCycleId(getLongValue(obj[18]));
					atD.setStatus(getIntegerValue(obj[19]));
					atD.setTutorId(getLongValue(obj[20]));
					
					attendanceDetails.add(atD);
				}
				session.close();
			Collections.sort(attendanceDetails, new Comparator<AttendanceDetails>(){

				@Override
				public int compare(AttendanceDetails o1, AttendanceDetails o2) {
					
					return o2.getCreateDate().compareTo(o1.getCreateDate());
				}
				
			});
			return attendanceDetails;
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return attendanceDetails;
		}
	}
	
	public List<CourseVO> getListCourseVOTeacherToDoNowByMatricule(String matricule) {
		List<CourseVO> listCourseToDoVo = new ArrayList<CourseVO>();
		Teacher teacher = (Teacher) this.findByColumn(Teacher.class, "matricule", matricule);
		try {
			
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			/*
				String sqlQuery = "SELECT * FROM (( SELECT C.COURSE_ID, C.TEACHER_ID, C.BEGIN_DATE, C.END_DATE, "
						+ "SCY.NAME AS SCY_NAME, W.NAME, TP.TIME_PERIOD_ID, TP.BEGIN_HOUR, TP.BEGIN_MINUTE, "
						+ "TP.END_HOUR, TP.END_MINUTE, C.SUBJECT_ID "
						+ "FROM COURSE C "
						+ "INNER JOIN TEACHER T ON C.TEACHER_ID = T.TEACHER_ID "
						+ "INNER JOIN USERS U ON T.USER_ID = U.USER_ID "
						+ "INNER JOIN TIMETABLE TT ON C.COURSE_ID = TT.COURSE_ID "
						+ "INNER JOIN WEEKDAY W ON TT.WEEKDAY_ID = W.WEEKDAY_ID "
						+ "INNER JOIN TIME_PERIOD TP ON TT.TIME_PERIOD_ID = TP.TIME_PERIOD_ID "
						+ "INNER JOIN SCHOOLYEAR SCY ON C.SCHOOLYEAR_ID = SCY.SCHOOLYEAR_ID "
						+ "WHERE U.USER_ID = ? AND W.NAME = ? AND NOW() BETWEEN SCY.BEGIN_DATE AND SCY.END_DATE "
						+ "AND NOW() BETWEEN C.BEGIN_DATE AND C.END_DATE "
						+ "AND TP.END_HOUR >= ? "
						+ " ) "
						+ "UNION DISTINCT "
						+ "( SELECT C.COURSE_ID, C.TEACHER_ID, C.BEGIN_DATE, C.END_DATE, "
						+ "SCY.NAME AS SCY_NAME, W.NAME, TP.TIME_PERIOD_ID, TP.BEGIN_HOUR, TP.BEGIN_MINUTE, "
						+ "TP.END_HOUR, TP.END_MINUTE, C.SUBJECT_ID "
						+ "FROM COURSE C "
						+ "INNER JOIN TEACHER T ON C.TEACHER_ID = T.TEACHER_ID "
						+ "INNER JOIN USERS U ON T.USER_ID = U.USER_ID "
						+ "INNER JOIN TIMETABLE TT ON C.COURSE_ID = TT.COURSE_ID "
						+ "INNER JOIN WEEKDAY W ON TT.WEEKDAY_ID = W.WEEKDAY_ID "
						+ "INNER JOIN TIME_PERIOD TP ON TT.TIME_PERIOD_ID = TP.TIME_PERIOD_ID "
						+ "INNER JOIN SCHOOLYEAR SCY ON C.SCHOOLYEAR_ID = SCY.SCHOOLYEAR_ID "
						+ "WHERE U.USER_ID = ? AND W.NAME = ? AND NOW() BETWEEN SCY.BEGIN_DATE and SCY.END_DATE "
						
						+ "AND TP.END_HOUR >= ? AND YEAR(NOW()) = YEAR(TT.DATE_CATCH_UP_COURSE) "
						+ "AND MONTH(NOW()) = MONTH(TT.DATE_CATCH_UP_COURSE) "
						+ "AND DAY(NOW()) = DAY(TT.DATE_CATCH_UP_COURSE) "
						+ " )) RSU "
						+ "ORDER BY RSU.BEGIN_HOUR, RSU.BEGIN_MINUTE";*/
				
				String sqlQuery = "SELECT C.COURSE_ID, C.TEACHER_ID, C.BEGIN_DATE, C.END_DATE, "
				        + "SCY.NAME AS SCY_NAME, W.NAME, TP.TIME_PERIOD_ID, "
				        + "TP.BEGIN_HOUR, TP.BEGIN_MINUTE, TP.END_HOUR, TP.END_MINUTE, "
				        + "C.SUBJECT_ID "
				        + "FROM COURSE C "
				        + "INNER JOIN TEACHER T ON C.TEACHER_ID = T.TEACHER_ID "
				        + "INNER JOIN USERS U ON T.USER_ID = U.USER_ID "
				        + "INNER JOIN TIMETABLE TT ON C.COURSE_ID = TT.COURSE_ID "
				        + "INNER JOIN WEEKDAY W ON TT.WEEKDAY_ID = W.WEEKDAY_ID "
				        + "INNER JOIN TIME_PERIOD TP ON TT.TIME_PERIOD_ID = TP.TIME_PERIOD_ID "
				        + "INNER JOIN SCHOOLYEAR SCY ON C.SCHOOLYEAR_ID = SCY.SCHOOLYEAR_ID "
				        + "WHERE "
				        + "U.USER_ID = ? "
				        + "AND W.NAME = ? "
				        + "AND NOW() BETWEEN SCY.BEGIN_DATE AND SCY.END_DATE "
				        + "AND NOW() BETWEEN C.BEGIN_DATE AND C.END_DATE "
				        + "AND TP.END_HOUR >= ? "
				        + "AND ( (CATCH_UP = 0 AND DATE_CATCH_UP_COURSE IS NULL) "
				        + "     OR (CATCH_UP = 1 "
				        + "     AND (YEAR(NOW()) = YEAR(TT.DATE_CATCH_UP_COURSE) "
				        + "     AND MONTH(NOW()) = MONTH(TT.DATE_CATCH_UP_COURSE) "
				        + "     AND DAY(NOW()) = DAY(TT.DATE_CATCH_UP_COURSE))) ) "
				        + "ORDER BY TP.BEGIN_HOUR, TP.BEGIN_MINUTE";

				/*
				Query query = session.createSQLQuery(sqlQuery);
				query.setParameter(0, teacher.getUser().getId());
				query.setParameter(1, new SimpleDateFormat("EEEE", new Locale("fr", "DK")).format(new Date()).toUpperCase());
				query.setParameter(2, new Long(java.time.LocalDateTime.now().getHour()));
				query.setParameter(3, teacher.getUser().getId());
				query.setParameter(4, new SimpleDateFormat("EEEE", new Locale("fr", "DK")).format(new Date()).toUpperCase());
				query.setParameter(5, new Long(java.time.LocalDateTime.now().getHour()));
				*/
				Query query = session.createSQLQuery(sqlQuery);
				query.setParameter(0, teacher.getUser().getId());
				query.setParameter(1, new SimpleDateFormat("EEEE", new Locale("fr", "DK")).format(new Date()).toUpperCase());
				query.setParameter(2, new Long(java.time.LocalDateTime.now().getHour()));
				
				List<Object[]> objects = query.list();

				for (Object[] obj : objects) {
					CourseVO lc = new CourseVO();
					lc.setId(getLongValue(obj[0]));
					lc.setTeacherId(getLongValue(obj[1]));
					lc.setBeginDate((Date) obj[2]);
					lc.setEndDate((Date)  obj[3]);	
					lc.setSchoolYearName((String) obj[4]);
					lc.setWeekdayName((String) obj[5]);
					lc.setTimePeriodId(new Long(obj[6].toString()));
					lc.setBeginHourTimePeriod(new Integer(obj[7].toString()));
					lc.setBeginMinuteTimePeriod(new Integer(obj[8].toString()));
					lc.setEndHourTimePeriod(new Integer(obj[9].toString()));
					lc.setEndMinuteTimePeriod(new Integer(obj[10].toString()));
					lc.setSubjectId(new Long(obj[11].toString()));
					listCourseToDoVo.add(lc);
				}
				
				Collections.sort(listCourseToDoVo, new Comparator<CourseVO>() {
				    @Override
				    public int compare(CourseVO o1, CourseVO o2) {  
				        return o1.getBeginHourTimePeriod().intValue() - o2.getBeginHourTimePeriod().intValue();  
				    }
				});
				
				/*if(listCourseToDoVo.size() > 0) {
					System.out.println("\n\n\n vous avez cours à cette date : "+new Date()+ " tous les :"+new SimpleDateFormat("EEEE", new Locale("fr", "DK")).format(new Date()).toUpperCase()+
							" nbre cours : "+listCourseToDoVo.size()+" le cours "+listCourseToDoVo.get(0).getId());
				}*/
				
				
				
				session.close();
			
			return listCourseToDoVo;
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return listCourseToDoVo;
		}
	}
	
	
	public List<CourseVO> getListCourseVOStudentToHaveNowByMatricule(String matricule) {
		List<CourseVO> listCourseToDoVo = new ArrayList<CourseVO>();
		Student student = (Student) this.findByColumn(Student.class, "matricule", matricule);
		try {
			
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			
			String sqlQuery = "SELECT "
					+ "C.COURSE_ID, C.TEACHER_ID, C.BEGIN_DATE, C.END_DATE, SCY.NAME AS SCY_NAME, W.NAME AS WEEKDAY_NAME, "
					+ "TP.TIME_PERIOD_ID, TP.BEGIN_HOUR, TP.BEGIN_MINUTE, TP.END_HOUR, TP.END_MINUTE, C.SUBJECT_ID "
					+ "FROM COURSE C "
					+ "INNER JOIN TIMETABLE TT ON C.COURSE_ID = TT.COURSE_ID "
					+ "INNER JOIN WEEKDAY W ON TT.WEEKDAY_ID = W.WEEKDAY_ID "
					+ "INNER JOIN CLASS CL ON CL.CLASS_ID = C.CLASS_ID "
					+ "INNER JOIN SENROLLMENT SE ON SE.SCHOOLYEAR_ID = C.SCHOOLYEAR_ID "
					+ "INNER JOIN STUDENT S ON S.STUDENT_ID = SE.STUDENT_ID "
					+ "INNER JOIN TIME_PERIOD TP ON TT.TIME_PERIOD_ID = TP.TIME_PERIOD_ID "
					+ "INNER JOIN USERS U ON S.USER_ID = U.USER_ID "
					+ "INNER JOIN SCHOOLYEAR SCY ON C.SCHOOLYEAR_ID = SCY.SCHOOLYEAR_ID "
					+ "WHERE "
					+ "U.USER_ID = ? "
					+ "AND W.NAME = ? "
					+ "AND NOW() BETWEEN SCY.BEGIN_DATE AND SCY.END_DATE "
					+ "AND NOW() BETWEEN C.BEGIN_DATE AND C.END_DATE "
					+ "AND SE.CLASS_ID = C.CLASS_ID "
					+ "AND TP.END_HOUR >= ?";

				Query query = session.createSQLQuery(sqlQuery);
				query.setParameter(0, student.getUser().getId());
				query.setParameter(1, new SimpleDateFormat("EEEE", new Locale("fr", "DK")).format(new Date()).toUpperCase());
				query.setParameter(2, new Long(java.time.LocalDateTime.now().getHour()));
				
				List<Object[]> objects = query.list();

				for (Object[] obj : objects) {
					CourseVO lc = new CourseVO();
					lc.setId(getLongValue(obj[0]));
					lc.setTeacherId(getLongValue(obj[1]));
					lc.setBeginDate((Date) obj[2]);
					lc.setEndDate((Date)  obj[3]);	
					lc.setSchoolYearName((String) obj[4]);
					lc.setWeekdayName((String) obj[5]);
					lc.setTimePeriodId(new Long(obj[6].toString()));
					lc.setBeginHourTimePeriod(new Integer(obj[7].toString()));
					lc.setBeginMinuteTimePeriod(new Integer(obj[8].toString()));
					lc.setEndHourTimePeriod(new Integer(obj[9].toString()));
					lc.setEndMinuteTimePeriod(new Integer(obj[10].toString()));
					lc.setSubjectId(new Long(obj[11].toString()));
					listCourseToDoVo.add(lc);
				}
								
				Collections.sort(listCourseToDoVo, new Comparator<CourseVO>() {
				    @Override
				    public int compare(CourseVO o1, CourseVO o2) {  
				        return o1.getBeginHourTimePeriod().intValue() - o2.getBeginHourTimePeriod().intValue();  
				    }
				});
				session.close();
			
			return listCourseToDoVo;
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return listCourseToDoVo;
		}
	}
	
	public List<CourseVO> getListCourseVOTeacherToDoNowByMatriculeManually(String matricule, Date date) {
		List<CourseVO> listCourseToDoVo = new ArrayList<CourseVO>();
		Teacher teacher = (Teacher) this.findByColumn(Teacher.class, "matricule", matricule);
		
		LocalDateTime dateTime = date.toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDateTime();
		int hour = dateTime.toLocalTime().getHour();
		
	
        ZonedDateTime zonedDateTime = date.toInstant().atZone(ZoneId.systemDefault());

        java.time.LocalDate localDate = zonedDateTime.toLocalDate();		
		try {
			
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			
			String sqlQuery = "SELECT C.COURSE_ID, C.TEACHER_ID, C.BEGIN_DATE, C.END_DATE, "
			        + "SCY.NAME AS SCY_NAME, W.NAME, TP.TIME_PERIOD_ID, "
			        + "TP.BEGIN_HOUR, TP.BEGIN_MINUTE, TP.END_HOUR, TP.END_MINUTE, "
			        + "C.SUBJECT_ID "
			        + "FROM COURSE C "
			        + "INNER JOIN TEACHER T ON C.TEACHER_ID = T.TEACHER_ID "
			        + "INNER JOIN USERS U ON T.USER_ID = U.USER_ID "
			        + "INNER JOIN TIMETABLE TT ON C.COURSE_ID = TT.COURSE_ID "
			        + "INNER JOIN WEEKDAY W ON TT.WEEKDAY_ID = W.WEEKDAY_ID "
			        + "INNER JOIN TIME_PERIOD TP ON TT.TIME_PERIOD_ID = TP.TIME_PERIOD_ID "
			        + "INNER JOIN SCHOOLYEAR SCY ON C.SCHOOLYEAR_ID = SCY.SCHOOLYEAR_ID "
			        + "WHERE "
			        + "U.USER_ID = ? "
			        + "AND W.NAME = ? "
			        + "AND ? BETWEEN SCY.BEGIN_DATE AND SCY.END_DATE "
			        + "AND ? BETWEEN C.BEGIN_DATE AND C.END_DATE "
			        + "AND TP.END_HOUR >= ? "
			        + "AND ( (CATCH_UP = 0 AND DATE_CATCH_UP_COURSE IS NULL) "
			        + "     OR (CATCH_UP = 1 "
			        + "     AND (? = YEAR(TT.DATE_CATCH_UP_COURSE) "
			        + "     AND ? = MONTH(TT.DATE_CATCH_UP_COURSE) "
			        + "     AND ? = DAY(TT.DATE_CATCH_UP_COURSE))) ) "
			        + "ORDER BY TP.BEGIN_HOUR, TP.BEGIN_MINUTE";

				Query query = session.createSQLQuery(sqlQuery);
				query.setParameter(0, teacher.getUser().getId());
				query.setParameter(1, new SimpleDateFormat("EEEE", new Locale("fr", "DK")).format(date).toUpperCase());
				query.setParameter(2, date);
				query.setParameter(3, date);
				query.setParameter(4, new Long(hour));
				/*
				query.setParameter(5, teacher.getUser().getId());
				query.setParameter(6, new SimpleDateFormat("EEEE", new Locale("fr", "DK")).format(date).toUpperCase());
				query.setParameter(7, date);
				query.setParameter(8, hour);*/
			
				query.setParameter(5, localDate.getYear());
				query.setParameter(6, localDate.getMonthValue());
				query.setParameter(7, localDate.getDayOfMonth());
				
				List<Object[]> objects = query.list();
				
				for (Object[] obj : objects) {
					CourseVO lc = new CourseVO();
					lc.setId(getLongValue(obj[0]));
					lc.setTeacherId(getLongValue(obj[1]));
					lc.setBeginDate((Date) obj[2]);
					lc.setEndDate((Date)  obj[3]);	
					lc.setSchoolYearName((String) obj[4]);
					lc.setWeekdayName((String) obj[5]);
					lc.setTimePeriodId(new Long(obj[6].toString()));
					lc.setBeginHourTimePeriod(new Integer(obj[7].toString()));
					lc.setBeginMinuteTimePeriod(new Integer(obj[8].toString()));
					lc.setEndHourTimePeriod(new Integer(obj[9].toString()));
					lc.setEndMinuteTimePeriod(new Integer(obj[10].toString()));
					lc.setSubjectId(new Long(obj[11].toString()));
					listCourseToDoVo.add(lc);
				}
				
				Collections.sort(listCourseToDoVo, new Comparator<CourseVO>() {
				    @Override
				    public int compare(CourseVO o1, CourseVO o2) {  
				        return o1.getBeginHourTimePeriod().intValue() - o2.getBeginHourTimePeriod().intValue();  
				    }
				});
				
				if(listCourseToDoVo.size() > 0) {
					System.out.println("\n\n\n vous avez cours à cette date : "+date+ " tous les :"+new SimpleDateFormat("EEEE", new Locale("fr", "DK")).format(date).toUpperCase()+
							" nbre cours : "+listCourseToDoVo.size()+" le cours "+listCourseToDoVo.get(0).getId());
				}
				
				
				session.close();
			
			return listCourseToDoVo;
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return listCourseToDoVo;
		}
	}
	
	public List<CourseVO> getStudentTodayCourse(Long studentId) {
		List<CourseVO> listCourseToDoVo = new ArrayList<CourseVO>();
		// Teacher teacher = (Teacher) this.findByColumn(Teacher.class, "matricule", matricule);
		try {
			
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			
				String sqlQuery = " SELECT C.COURSE_ID,S.STUDENT_ID, SCY.NAME AS SCY_NAME, W.NAME WNAME," 
						+" TP.TIME_PERIOD_ID, TP.BEGIN_HOUR, TP.BEGIN_MINUTE, TP.END_HOUR, TP.END_MINUTE, C.SUBJECT_ID, SU.NAME SUBJECT, S.USER_ID"
						+" FROM STUDENT S INNER JOIN SENROLLMENT SE ON S.STUDENT_ID = SE.STUDENT_ID"
						+" INNER JOIN CLASS CL ON SE.CLASS_ID = CL.CLASS_ID"
						+" INNER JOIN COURSE C ON CL.CLASS_ID = C.CLASS_ID"
						+" INNER JOIN SUBJECT SU ON C.SUBJECT_ID = SU.SUBJECT_ID"
						+" INNER JOIN TIMETABLE TT ON C.COURSE_ID = TT.COURSE_ID "
						+" INNER JOIN WEEKDAY W ON TT.WEEKDAY_ID = W.WEEKDAY_ID "
						+" INNER JOIN TIME_PERIOD TP ON TT.TIME_PERIOD_ID = TP.TIME_PERIOD_ID "
						+" INNER JOIN SCHOOLYEAR SCY ON C.SCHOOLYEAR_ID = SCY.SCHOOLYEAR_ID "
						+" WHERE S.STUDENT_ID = ? AND W.NAME = ? "
						+" AND NOW() BETWEEN SCY.BEGIN_DATE AND SCY.END_DATE "
						+" AND NOW() BETWEEN C.BEGIN_DATE AND C.END_DATE";

				Query query = session.createSQLQuery(sqlQuery);
				query.setParameter(0, studentId);
				query.setParameter(1, new SimpleDateFormat("EEEE", new Locale("fr", "DK")).format(new Date()).toUpperCase());
				
				List<Object[]> objects = query.list();

				for (Object[] obj : objects) {
					CourseVO lc = new CourseVO();
					lc.setId(getLongValue(obj[0]));
					lc.setSchoolYearName((String) obj[2]);
					lc.setWeekdayName((String) obj[3]);
					lc.setTimePeriodId(new Long(obj[4].toString()));
					lc.setBeginHourTimePeriod(new Integer(obj[5].toString()));
					lc.setBeginMinuteTimePeriod(new Integer(obj[6].toString()));
					lc.setEndHourTimePeriod(new Integer(obj[7].toString()));
					lc.setEndMinuteTimePeriod(new Integer(obj[8].toString()));
					lc.setSubjectId(new Long(obj[9].toString()));
					lc.setSubject(this.getStringValue(obj[10]));
					lc.setUserId(getLongValue(obj[11]));
					listCourseToDoVo.add(lc);
				}
				
				Collections.sort(listCourseToDoVo, new Comparator<CourseVO>() {
				    @Override
				    public int compare(CourseVO o1, CourseVO o2) {  
				        return o1.getBeginHourTimePeriod().intValue() - o2.getBeginHourTimePeriod().intValue();  
				    }
				});
				
				
				session.close();
			
			return listCourseToDoVo;
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return listCourseToDoVo;
		}
	}
	
	public List<CourseVO> getStudentADateCourse(Long studentId, Date date) {
		List<CourseVO> listCourseToDoVo = new ArrayList<CourseVO>();
		// Teacher teacher = (Teacher) this.findByColumn(Teacher.class, "matricule", matricule);
		try {
			System.out.println("Liste des cours");
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			
				String sqlQuery = " SELECT C.COURSE_ID,S.STUDENT_ID, SCY.NAME AS SCY_NAME, W.NAME WNAME," 
						+" TP.TIME_PERIOD_ID, TP.BEGIN_HOUR, TP.BEGIN_MINUTE, TP.END_HOUR, TP.END_MINUTE, C.SUBJECT_ID, SU.NAME SUBJECT, S.USER_ID"
						+" FROM STUDENT S INNER JOIN SENROLLMENT SE ON S.STUDENT_ID = SE.STUDENT_ID"
						+" INNER JOIN CLASS CL ON SE.CLASS_ID = CL.CLASS_ID"
						+" INNER JOIN COURSE C ON CL.CLASS_ID = C.CLASS_ID"
						+" INNER JOIN SUBJECT SU ON C.SUBJECT_ID = SU.SUBJECT_ID"
						+" INNER JOIN TIMETABLE TT ON C.COURSE_ID = TT.COURSE_ID "
						+" INNER JOIN WEEKDAY W ON TT.WEEKDAY_ID = W.WEEKDAY_ID "
						+" INNER JOIN TIME_PERIOD TP ON TT.TIME_PERIOD_ID = TP.TIME_PERIOD_ID "
						+" INNER JOIN SCHOOLYEAR SCY ON C.SCHOOLYEAR_ID = SCY.SCHOOLYEAR_ID "
						+" WHERE S.USER_ID = ? AND W.NAME = ? "
						//+" AND ? BETWEEN SCY.BEGIN_DATE AND SCY.END_DATE "
						+" AND ? BETWEEN C.BEGIN_DATE AND C.END_DATE";

				Query query = session.createSQLQuery(sqlQuery);
				query.setParameter(0, studentId);
				query.setParameter(1, new SimpleDateFormat("EEEE", new Locale("fr", "DK")).format(date).toUpperCase());
				//query.setParameter(2, date);
				query.setParameter(2, date);
				
				List<Object[]> objects = query.list();

				for (Object[] obj : objects) {
					CourseVO lc = new CourseVO();
					lc.setId(getLongValue(obj[0]));
					lc.setSchoolYearName((String) obj[2]);
					lc.setWeekdayName((String) obj[3]);
					lc.setTimePeriodId(new Long(obj[4].toString()));
					lc.setBeginHourTimePeriod(new Integer(obj[5].toString()));
					lc.setBeginMinuteTimePeriod(new Integer(obj[6].toString()));
					lc.setEndHourTimePeriod(new Integer(obj[7].toString()));
					lc.setEndMinuteTimePeriod(new Integer(obj[8].toString()));
					lc.setSubjectId(new Long(obj[9].toString()));
					lc.setSubject(this.getStringValue(obj[10]));
					lc.setUserId(getLongValue(obj[11]));
					lc.setBeginEndPeriod(new Integer(obj[5].toString())+"H"+new Integer(obj[6].toString())+"-"+new Integer(obj[7].toString())+"H"
					+new Integer(obj[8].toString()));
					listCourseToDoVo.add(lc);
				}
				
				Collections.sort(listCourseToDoVo, new Comparator<CourseVO>() {
				    @Override
				    public int compare(CourseVO o1, CourseVO o2) {  
				        return o1.getBeginHourTimePeriod().intValue() - o2.getBeginHourTimePeriod().intValue();  
				    }
				});
				
				
				session.close();
			
			return listCourseToDoVo;
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return listCourseToDoVo;
		}
	}
	
	public List<CourseVO> getAllStudentTodayCourse() {
		List<CourseVO> listCourseToDoVo = new ArrayList<CourseVO>();
		// Teacher teacher = (Teacher) this.findByColumn(Teacher.class, "matricule", matricule);
		try {
			
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			
				String sqlQuery = " SELECT C.COURSE_ID,S.STUDENT_ID, SCY.NAME AS SCY_NAME, W.NAME," 
						+" TP.TIME_PERIOD_ID, TP.BEGIN_HOUR, TP.BEGIN_MINUTE, TP.END_HOUR, TP.END_MINUTE, C.SUBJECT_ID"
						+" FROM STUDENT S INNER JOIN SENROLLMENT SE ON S.STUDENT_ID = SE.STUDENT_ID"
						+" INNER JOIN CLASS CL ON SE.CLASS_ID = CL.CLASS_ID"
						+" INNER JOIN COURSE C ON CL.CLASS_ID = C.CLASS_ID"
						+" INNER JOIN TIMETABLE TT ON C.COURSE_ID = TT.COURSE_ID "
						+" INNER JOIN WEEKDAY W ON TT.WEEKDAY_ID = W.WEEKDAY_ID "
						+" INNER JOIN TIME_PERIOD TP ON TT.TIME_PERIOD_ID = TP.TIME_PERIOD_ID "
						+" INNER JOIN SCHOOLYEAR SCY ON C.SCHOOLYEAR_ID = SCY.SCHOOLYEAR_ID AND SCY.SCHOOLYEAR_ID = SE.SCHOOLYEAR_ID"
						+" WHERE W.NAME = ? "
						+" AND NOW() BETWEEN SCY.BEGIN_DATE AND SCY.END_DATE "
						+" AND NOW() BETWEEN C.BEGIN_DATE AND C.END_DATE";

				Query query = session.createSQLQuery(sqlQuery);
				//query.setParameter(0, studentId);
				query.setParameter(0, new SimpleDateFormat("EEEE", new Locale("fr", "DK")).format(new Date()).toUpperCase());
				
				List<Object[]> objects = query.list();

				for (Object[] obj : objects) {
					CourseVO lc = new CourseVO();
					lc.setId(getLongValue(obj[0]));
					lc.setSchoolYearName((String) obj[2]);
					lc.setWeekdayName((String) obj[3]);
					lc.setTimePeriodId(new Long(obj[4].toString()));
					lc.setBeginHourTimePeriod(new Integer(obj[5].toString()));
					lc.setBeginMinuteTimePeriod(new Integer(obj[6].toString()));
					lc.setEndHourTimePeriod(new Integer(obj[7].toString()));
					lc.setEndMinuteTimePeriod(new Integer(obj[8].toString()));
					lc.setSubjectId(new Long(obj[9].toString()));
					lc.setStudentId(new Long(obj[1].toString()));
					listCourseToDoVo.add(lc);
				}
				
				Collections.sort(listCourseToDoVo, new Comparator<CourseVO>() {
				    @Override
				    public int compare(CourseVO o1, CourseVO o2) {  
				        return o1.getBeginHourTimePeriod().intValue() - o2.getBeginHourTimePeriod().intValue();  
				    }
				});
				
				
				session.close();
			
			return listCourseToDoVo;
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return listCourseToDoVo;
		}
	}
	
	public List<AnyVO> getAllStudentHaveCourseToday(AnyVO info) {
		List<AnyVO> sts = new ArrayList<AnyVO>();
		// Teacher teacher = (Teacher) this.findByColumn(Teacher.class, "matricule", matricule);
		try {
			//info = "0|2022-08-22|";
			String[] infoTab = {};
			Date optionDate = info.getDate1();;
			long option = -1, schoolYearId = 0, classId = 0,queryCTRL = 0, status = -1;
			
			System.out.println("Fonction");
			option =info.getId1();
			if(info !=null && info.getId2()!=null){
					
					schoolYearId = info.getId2();
					
					if(info.getId3() !=null){
						System.out.println("Classe non nulle");
						classId = info.getId3();
						queryCTRL = 1;
					}
				
				
				
			}
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			
				String sqlQuery = " SELECT S.LAST_NAME, S.FIRST_NAME, U.E_MAIL, U.SEX, U.PHONE, U.USER_ID,"
						+" S.STUDENT_ID,  SCY.NAME AS SCY_NAME, "
						+" TP.TIME_PERIOD_ID, TP.BEGIN_HOUR, TP.BEGIN_MINUTE, TP.END_HOUR, TP.END_MINUTE, C.SUBJECT_ID "
						+" FROM STUDENT S INNER JOIN SENROLLMENT SE ON S.STUDENT_ID = SE.STUDENT_ID AND S.STATUS = 1 "
						+" AND SE.SCHOOLYEAR_ID= ? INNER JOIN USERS U ON U.USER_ID = S.USER_ID "
						+" INNER JOIN CLASS CL ON SE.CLASS_ID = CL.CLASS_ID #### "
						+" INNER JOIN COURSE C ON CL.CLASS_ID = C.CLASS_ID "
						+" INNER JOIN TIMETABLE TT ON C.COURSE_ID = TT.COURSE_ID "
						+" INNER JOIN WEEKDAY W ON TT.WEEKDAY_ID = W.WEEKDAY_ID "
						+" INNER JOIN TIME_PERIOD TP ON TT.TIME_PERIOD_ID = TP.TIME_PERIOD_ID "
						+" INNER JOIN SCHOOLYEAR SCY ON C.SCHOOLYEAR_ID = SCY.SCHOOLYEAR_ID AND SCY.SCHOOLYEAR_ID = SE.SCHOOLYEAR_ID "
						+" WHERE  ? BETWEEN C.BEGIN_DATE AND C.END_DATE  ";
						
				if(queryCTRL==1l){
					System.out.println("class  1");
					sqlQuery= sqlQuery.replaceAll("####", " AND CL.CLASS_ID = ?  ");
				}else{
					sqlQuery= sqlQuery.replaceAll("####", " ");
				}
				if(option==0l )// présence 
				{ 
					System.out.println("présence");
						sqlQuery += " AND S.USER_ID  IN( SELECT USER_ID FROM CICO WHERE DATE(CREATE_DATE) = DATE(?)) AND W.NAME = ? ";
					
				}
				else if(option==1l)// absence
				{
					System.out.println("absence");
					sqlQuery += " AND S.USER_ID NOT IN( SELECT USER_ID FROM CICO WHERE DATE(CREATE_DATE) = DATE(?)) AND W.NAME = ? ";
				}
				else if(option==2l)// absence et présence
				{
					sqlQuery = " SELECT S.LAST_NAME, S.FIRST_NAME, U.E_MAIL, U.SEX, U.PHONE, U.USER_ID,"
							+" S.STUDENT_ID,  SCY.NAME AS SCY_NAME, "
							+" TP.TIME_PERIOD_ID, TP.BEGIN_HOUR, TP.BEGIN_MINUTE, TP.END_HOUR, TP.END_MINUTE, C.SUBJECT_ID "
							+" FROM STUDENT S INNER JOIN SENROLLMENT SE ON S.STUDENT_ID = SE.STUDENT_ID AND S.STATUS = 1 "
							+" INNER JOIN USERS U ON U.USER_ID = S.USER_ID "
							+" INNER JOIN CLASS CL ON SE.CLASS_ID = CL.CLASS_ID "
							+" INNER JOIN COURSE C ON CL.CLASS_ID = C.CLASS_ID "
							+" INNER JOIN TIMETABLE TT ON C.COURSE_ID = TT.COURSE_ID "
							+" INNER JOIN WEEKDAY W ON TT.WEEKDAY_ID = W.WEEKDAY_ID "
							+" INNER JOIN TIME_PERIOD TP ON TT.TIME_PERIOD_ID = TP.TIME_PERIOD_ID "
							+" INNER JOIN SCHOOLYEAR SCY ON C.SCHOOLYEAR_ID = SCY.SCHOOLYEAR_ID AND SCY.SCHOOLYEAR_ID = SE.SCHOOLYEAR_ID "
							+" WHERE ? BETWEEN C.BEGIN_DATE AND C.END_DATE   AND W.NAME = ? ";
					
				}
				Query query = session.createSQLQuery(sqlQuery);
				//query.setParameter(0, studentId);
				
				if(option==0l&&queryCTRL==1l )// présence 
				{ 
					System.out.println("class présence 1");
					query.setParameter(0, schoolYearId);
					query.setParameter(1, classId);
					query.setParameter(2, optionDate);
					query.setParameter(3, optionDate);
					//query.setParameter(4, optionDate);	
					query.setParameter(4, new SimpleDateFormat("EEEE", new Locale("fr", "DK")).format(optionDate).toUpperCase());
					System.out.println("class présence 2");
					System.out.println(sqlQuery);
				}
				else if(option==0l&&queryCTRL==0l )// présence 
				{ 
					System.out.println(sqlQuery);
					System.out.println("présence sans classe 1");
					query.setParameter(0, schoolYearId);
					//query.setParameter(1, classId);
					query.setParameter(1, optionDate);
					query.setParameter(2, optionDate);
					// query.setParameter(3, optionDate);	
					query.setParameter(3, new SimpleDateFormat("EEEE", new Locale("fr", "DK")).format(optionDate).toUpperCase());
					System.out.println("présence sans classe 2");
					
				}
				else if(option==1l&&queryCTRL==1l)// absence
				{
					query.setParameter(0, schoolYearId);
					query.setParameter(1, classId);
					query.setParameter(2, optionDate);
					query.setParameter(3, optionDate);
					//query.setParameter(4, optionDate);
					query.setParameter(4, new SimpleDateFormat("EEEE", new Locale("fr", "DK")).format(optionDate).toUpperCase());
				}else if(option==1l&&queryCTRL==0l)// absence
				{
					query.setParameter(0, schoolYearId);
					// query.setParameter(1, classId);
					query.setParameter(1, optionDate);
					query.setParameter(2, optionDate);
					//query.setParameter(3, optionDate);
					query.setParameter(3, new SimpleDateFormat("EEEE", new Locale("fr", "DK")).format(optionDate).toUpperCase());
				}
				else if(option==2l)//présence et absence
				{
					System.out.println(new SimpleDateFormat("EEEE", new Locale("fr", "DK")).format(optionDate).toUpperCase());
					query.setParameter(0, optionDate);
					//query.setParameter(1, optionDate);
					query.setParameter(1, new SimpleDateFormat("EEEE", new Locale("fr", "DK")).format(optionDate).toUpperCase());
				}
				List<Object[]> objects = query.list();
				
				for (Object[] obj : objects) {
					AnyVO lc = new AnyVO();
					lc.setString1(getStringValue(obj[0]));
					lc.setString2(getStringValue(obj[1]));	
					lc.setString3(getStringValue(obj[2]));
					lc.setString4(getStringValue(obj[3].toString()));	
					lc.setString5(getStringValue(obj[4]));	
					lc.setId1(this.getLongValue(obj[5]));
					
					sts.add(lc);
				}
				
				
				
				session.close();
			
			return sts;
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return sts;
		}
	}
	
	public List<CourseVO> gettodayClassName() {
		List<CourseVO> listCourseToDoVo = new ArrayList<CourseVO>();
		// Teacher teacher = (Teacher) this.findByColumn(Teacher.class, "matricule", matricule);
		try {
			
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			
				String sqlQuery = " SELECT DISTINCT C.TEACHER_ID, CL.NAME,CL.CLASS_ID"
						+" FROM COURSE C INNER JOIN TEACHER T ON C.TEACHER_ID = T.TEACHER_ID "
						+" INNER JOIN CLASS CL ON CL.CLASS_ID = C.CLASS_ID"
						+" INNER JOIN USERS U ON T.USER_ID = U.USER_ID" 
						+" INNER JOIN TIMETABLE TT ON C.COURSE_ID = TT.COURSE_ID "
						+" INNER JOIN WEEKDAY W ON TT.WEEKDAY_ID = W.WEEKDAY_ID" 
						+" INNER JOIN TIME_PERIOD TP ON TT.TIME_PERIOD_ID = TP.TIME_PERIOD_ID "
						+" INNER JOIN SCHOOLYEAR SCY ON C.SCHOOLYEAR_ID = SCY.SCHOOLYEAR_ID "
						+" WHERE  NOW() BETWEEN SCY.BEGIN_DATE AND SCY.END_DATE "
						+" AND NOW() BETWEEN C.BEGIN_DATE AND C.END_DATE";

				Query query = session.createSQLQuery(sqlQuery);
				//query.setParameter(0, studentId);
				//query.setParameter(0, new SimpleDateFormat("EEEE", new Locale("fr", "DK")).format(new Date()).toUpperCase());
				
				List<Object[]> objects = query.list();

				for (Object[] obj : objects) {
					CourseVO lc = new CourseVO();
					lc.setTeacherId(this.getLongValue(obj[0]));
					lc.setClassName(this.getStringValue(obj[1]));
					lc.setClassId(this.getLongValue(obj[2]));
					
					
					
					listCourseToDoVo.add(lc);
				}
				
//				Collections.sort(listCourseToDoVo, new Comparator<CourseVO>() {
//				    @Override
//				    public int compare(CourseVO o1, CourseVO o2) {  
//				        return o1.getBeginHourTimePeriod().intValue() - o2.getBeginHourTimePeriod().intValue();  
//				    }
//				});
				
				
				session.close();
			
			return listCourseToDoVo;
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return listCourseToDoVo;
		}
	}
	
	public List<CourseVO> getTodayTimeTableCourse() {
		List<CourseVO> listCourseToDoVo = new ArrayList<CourseVO>();
		// Teacher teacher = (Teacher) this.findByColumn(Teacher.class, "matricule", matricule);
		try {
			
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			
				String sqlQuery = "SELECT * FROM (( SELECT C.COURSE_ID, C.TEACHER_ID, C.BEGIN_DATE, C.END_DATE, "
						+ "SCY.NAME AS SCY_NAME, W.NAME, TP.TIME_PERIOD_ID, TP.BEGIN_HOUR, TP.BEGIN_MINUTE, "
						+ "TP.END_HOUR, TP.END_MINUTE, C.SUBJECT_ID, T.MATRICULE "
						+ "FROM COURSE C "
						+ "INNER JOIN TEACHER T ON C.TEACHER_ID = T.TEACHER_ID "
						+ "INNER JOIN USERS U ON T.USER_ID = U.USER_ID "
						+ "INNER JOIN TIMETABLE TT ON C.COURSE_ID = TT.COURSE_ID "
						+ "INNER JOIN WEEKDAY W ON TT.WEEKDAY_ID = W.WEEKDAY_ID "
						+ "INNER JOIN TIME_PERIOD TP ON TT.TIME_PERIOD_ID = TP.TIME_PERIOD_ID "
						+ "INNER JOIN SCHOOLYEAR SCY ON C.SCHOOLYEAR_ID = SCY.SCHOOLYEAR_ID "
						+ "WHERE W.NAME = ? AND NOW() BETWEEN SCY.BEGIN_DATE AND SCY.END_DATE "
						+ "AND NOW() BETWEEN C.BEGIN_DATE AND C.END_DATE "
						//+ "AND TP.END_HOUR <= ? "
						+ " ) "
						+ "UNION DISTINCT "
						+ "( SELECT C.COURSE_ID, C.TEACHER_ID, C.BEGIN_DATE, C.END_DATE, "
						+ "SCY.NAME AS SCY_NAME, W.NAME, TP.TIME_PERIOD_ID, TP.BEGIN_HOUR, TP.BEGIN_MINUTE, "
						+ "TP.END_HOUR, TP.END_MINUTE, C.SUBJECT_ID, T.MATRICULE "
						+ "FROM COURSE C "
						+ "INNER JOIN TEACHER T ON C.TEACHER_ID = T.TEACHER_ID "
						+ "INNER JOIN USERS U ON T.USER_ID = U.USER_ID "
						+ "INNER JOIN TIMETABLE TT ON C.COURSE_ID = TT.COURSE_ID "
						+ "INNER JOIN WEEKDAY W ON TT.WEEKDAY_ID = W.WEEKDAY_ID "
						+ "INNER JOIN TIME_PERIOD TP ON TT.TIME_PERIOD_ID = TP.TIME_PERIOD_ID "
						+ "INNER JOIN SCHOOLYEAR SCY ON C.SCHOOLYEAR_ID = SCY.SCHOOLYEAR_ID "
						+ "WHERE W.NAME = ? AND NOW() BETWEEN SCY.BEGIN_DATE and SCY.END_DATE "
						
						//+ "AND TP.END_HOUR >= ? "
						+ " AND YEAR(NOW()) = YEAR(TT.DATE_CATCH_UP_COURSE) "
						+ "AND MONTH(NOW()) = MONTH(TT.DATE_CATCH_UP_COURSE) "
						+ "AND DAY(NOW()) = DAY(TT.DATE_CATCH_UP_COURSE) "
						+ " )) RSU "
						+ "ORDER BY RSU.BEGIN_HOUR, RSU.BEGIN_MINUTE";

				Query query = session.createSQLQuery(sqlQuery);
				//query.setParameter(0, teacher.getUser().getId());
				query.setParameter(0, new SimpleDateFormat("EEEE", new Locale("fr", "DK")).format(new Date()).toUpperCase());
				//query.setParameter(1, new Long(java.time.LocalDateTime.now().getHour()));
				// query.setParameter(2, teacher.getUser().getId());
				query.setParameter(1, new SimpleDateFormat("EEEE", new Locale("fr", "DK")).format(new Date()).toUpperCase());
				// query.setParameter(2, new Long(java.time.LocalDateTime.now().getHour()));
				
				List<Object[]> objects = query.list();

				for (Object[] obj : objects) {
					CourseVO lc = new CourseVO();
					lc.setId(getLongValue(obj[0]));
					lc.setTeacherId(getLongValue(obj[1]));
					lc.setBeginDate((Date) obj[2]);
					lc.setEndDate((Date)  obj[3]);	
					lc.setSchoolYearName((String) obj[4]);
					lc.setWeekdayName((String) obj[5]);
					lc.setTimePeriodId(new Long(obj[6].toString()));
					lc.setBeginHourTimePeriod(new Integer(obj[7].toString()));
					lc.setBeginMinuteTimePeriod(new Integer(obj[8].toString()));
					lc.setEndHourTimePeriod(new Integer(obj[9].toString()));
					lc.setEndMinuteTimePeriod(new Integer(obj[10].toString()));
					lc.setSubjectId(new Long(obj[11].toString()));
					lc.setMatricule((String) obj[12]);
					listCourseToDoVo.add(lc);
				}
				
				Collections.sort(listCourseToDoVo, new Comparator<CourseVO>() {
				    @Override
				    public int compare(CourseVO o1, CourseVO o2) {  
				        return o1.getBeginHourTimePeriod().intValue() - o2.getBeginHourTimePeriod().intValue();  
				    }
				});
				
				
				session.close();
			
			return listCourseToDoVo;
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return listCourseToDoVo;
		}
	}
	
	public List<AnyVO> getADateTimeTableCourse(AnyVO any) {
		List<AnyVO> retList = new ArrayList<AnyVO>();
		// Teacher teacher = (Teacher) this.findByColumn(Teacher.class, "matricule", matricule);
		try {
			
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			
				String sqlQuery = "SELECT T.LAST_NAME,T.FIRST_NAME, U.E_MAIL, U.SEX, U.PHONE, U.USER_ID, C.END_DATE, "
						+ "SCY.NAME AS SCY_NAME, W.NAME, TP.TIME_PERIOD_ID, TP.BEGIN_HOUR, TP.BEGIN_MINUTE, "
						+ "TP.END_HOUR, TP.END_MINUTE, C.SUBJECT_ID, T.MATRICULE "
						+ "FROM COURSE C INNER JOIN TEACHER T ON C.TEACHER_ID = T.TEACHER_ID "
						+ "INNER JOIN USERS U ON T.USER_ID = U.USER_ID "
						+ "INNER JOIN TIMETABLE TT ON C.COURSE_ID = TT.COURSE_ID "
						+ "INNER JOIN WEEKDAY W ON TT.WEEKDAY_ID = W.WEEKDAY_ID "
						+ "INNER JOIN TIME_PERIOD TP ON TT.TIME_PERIOD_ID = TP.TIME_PERIOD_ID "
						+ "INNER JOIN SCHOOLYEAR SCY ON C.SCHOOLYEAR_ID = SCY.SCHOOLYEAR_ID "
						+ "WHERE W.NAME = ? AND ? BETWEEN SCY.BEGIN_DATE AND SCY.END_DATE "
						+ "AND ? BETWEEN C.BEGIN_DATE AND C.END_DATE "
						;
				if(any.getId1()==0){ // présence
					sqlQuery += " AND T.USER_ID  IN( SELECT USER_ID FROM CICO WHERE DATE(CREATE_DATE) = DATE(?))  ";
				}else if(any.getId1()==1){
					sqlQuery += " AND T.USER_ID NOT  IN( SELECT USER_ID FROM CICO WHERE DATE(CREATE_DATE) = DATE(?))  ";
				}else {
					
				}
				Query query = session.createSQLQuery(sqlQuery);
				//query.setParameter(0, teacher.getUser().getId());
				if(any.getId1()==0 || any.getId1()==1){
					query.setParameter(0, new SimpleDateFormat("EEEE", new Locale("fr", "DK")).format(any.getDate1()).toUpperCase());
					query.setParameter(1, any.getDate1());
					query.setParameter(2, any.getDate1());
					query.setParameter(3, any.getDate1());
				}else{
					query.setParameter(0, new SimpleDateFormat("EEEE", new Locale("fr", "DK")).format(any.getDate1()).toUpperCase());
					query.setParameter(1, any.getDate1());
					query.setParameter(2, any.getDate1());
				}
				
				List<Object[]> objects = query.list();

				for (Object[] obj : objects) {
					AnyVO lc = new AnyVO();
					lc.setString1(getStringValue(obj[0]));
					lc.setString2(getStringValue(obj[1]));	
					lc.setString3(getStringValue(obj[2]));
					lc.setString4(getStringValue(obj[3].toString()));	
					lc.setString5(getStringValue(obj[4]));	
					lc.setId1(this.getLongValue(obj[5]));
					retList.add(lc);
				}
				
				
				
				
				session.close();
			
			return retList;
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return retList;
		}
	}
	
	public List<CourseVO> getListCourseVOTeacherHadDoByMatricule(String matricule) {
		List<CourseVO> listCourseToDoVo = new ArrayList<CourseVO>();
		Teacher teacher = (Teacher) this.findByColumn(Teacher.class, "matricule", matricule);
		try {
			
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			
				String sqlQuery = "SELECT * FROM (( SELECT C.COURSE_ID, C.TEACHER_ID, C.BEGIN_DATE, C.END_DATE, "
						+ "SCY.NAME AS SCY_NAME, W.NAME, TP.TIME_PERIOD_ID, TP.BEGIN_HOUR, TP.BEGIN_MINUTE, "
						+ "TP.END_HOUR, TP.END_MINUTE, C.SUBJECT_ID "
						+ "FROM COURSE C "
						+ "INNER JOIN TEACHER T ON C.TEACHER_ID = T.TEACHER_ID "
						+ "INNER JOIN USERS U ON T.USER_ID = U.USER_ID "
						+ "INNER JOIN TIMETABLE TT ON C.COURSE_ID = TT.COURSE_ID "
						+ "INNER JOIN WEEKDAY W ON TT.WEEKDAY_ID = W.WEEKDAY_ID "
						+ "INNER JOIN TIME_PERIOD TP ON TT.TIME_PERIOD_ID = TP.TIME_PERIOD_ID "
						+ "INNER JOIN SCHOOLYEAR SCY ON C.SCHOOLYEAR_ID = SCY.SCHOOLYEAR_ID "
						+ "WHERE U.USER_ID = ? AND W.NAME = ? AND NOW() BETWEEN SCY.BEGIN_DATE AND SCY.END_DATE "
						+ "AND NOW() BETWEEN C.BEGIN_DATE AND C.END_DATE "
						+ "AND TP.END_HOUR < ? "
						+ " ) "
						+ "UNION DISTINCT "
						+ "( SELECT C.COURSE_ID, C.TEACHER_ID, C.BEGIN_DATE, C.END_DATE, "
						+ "SCY.NAME AS SCY_NAME, W.NAME, TP.TIME_PERIOD_ID, TP.BEGIN_HOUR, TP.BEGIN_MINUTE, "
						+ "TP.END_HOUR, TP.END_MINUTE, C.SUBJECT_ID "
						+ "FROM COURSE C "
						+ "INNER JOIN TEACHER T ON C.TEACHER_ID = T.TEACHER_ID "
						+ "INNER JOIN USERS U ON T.USER_ID = U.USER_ID "
						+ "INNER JOIN TIMETABLE TT ON C.COURSE_ID = TT.COURSE_ID "
						+ "INNER JOIN WEEKDAY W ON TT.WEEKDAY_ID = W.WEEKDAY_ID "
						+ "INNER JOIN TIME_PERIOD TP ON TT.TIME_PERIOD_ID = TP.TIME_PERIOD_ID "
						+ "INNER JOIN SCHOOLYEAR SCY ON C.SCHOOLYEAR_ID = SCY.SCHOOLYEAR_ID "
						+ "WHERE U.USER_ID = ? AND W.NAME = ? AND NOW() BETWEEN SCY.BEGIN_DATE and SCY.END_DATE "
						
						+ "AND TP.END_HOUR < ? AND YEAR(NOW()) = YEAR(TT.DATE_CATCH_UP_COURSE) "
						+ "AND MONTH(NOW()) = MONTH(TT.DATE_CATCH_UP_COURSE) "
						+ "AND DAY(NOW()) = DAY(TT.DATE_CATCH_UP_COURSE) "
						+ " )) RSU "
						+ "ORDER BY RSU.BEGIN_HOUR, RSU.BEGIN_MINUTE";

				Query query = session.createSQLQuery(sqlQuery);
				query.setParameter(0, teacher.getUser().getId());
				query.setParameter(1, new SimpleDateFormat("EEEE", new Locale("fr", "DK")).format(new Date()).toUpperCase());
				query.setParameter(2, new Long(java.time.LocalDateTime.now().getHour()));
				query.setParameter(3, teacher.getUser().getId());
				query.setParameter(4, new SimpleDateFormat("EEEE", new Locale("fr", "DK")).format(new Date()).toUpperCase());
				query.setParameter(5, new Long(java.time.LocalDateTime.now().getHour()));
				
				List<Object[]> objects = query.list();
				System.out.println(objects);
				for (Object[] obj : objects) {
					CourseVO lc = new CourseVO();
					lc.setId(getLongValue(obj[0]));
					lc.setTeacherId(getLongValue(obj[1]));
					lc.setBeginDate((Date) obj[2]);
					lc.setEndDate((Date)  obj[3]);	
					lc.setSchoolYearName((String) obj[4]);
					lc.setWeekdayName((String) obj[5]);
					lc.setTimePeriodId(new Long(obj[6].toString()));
					lc.setBeginHourTimePeriod(new Integer(obj[7].toString()));
					lc.setBeginMinuteTimePeriod(new Integer(obj[8].toString()));
					lc.setEndHourTimePeriod(new Integer(obj[9].toString()));
					lc.setEndMinuteTimePeriod(new Integer(obj[10].toString()));
					lc.setSubjectId(new Long(obj[11].toString()));
					listCourseToDoVo.add(lc);
				}
				
				Collections.sort(listCourseToDoVo, new Comparator<CourseVO>() {
				    @Override
				    public int compare(CourseVO o1, CourseVO o2) {  
				        return o1.getBeginHourTimePeriod().intValue() - o2.getBeginHourTimePeriod().intValue();  
				    }
				});
				
				
				session.close();
			
			return listCourseToDoVo;
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return listCourseToDoVo;
		}
	}
	
	
	public List<TimeSheetEntryDetail> getListTimeSheetEntryDetailNotCloseWhenTeacherGo(Cico cico, java.time.LocalDateTime lclDatetime, Date date) {
		
		
		List<TimeSheetEntryDetail> listTimeSheetEntryDetail = new ArrayList<TimeSheetEntryDetail>();

		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			
			if (cico.getCo() != null) {//Depart du prof
				String sqlQuery = "SELECT TSD.TIME_SHEET_ENTRY_DETAIL_ID, "
						+ "TP.END_HOUR, TP.END_MINUTE, C.COURSE_ID, C.TEACHER_ID, "
						+ "TSD.TIME_SHEET_DATE, TSD.START_TIME, TP.BEGIN_HOUR, TP.BEGIN_MINUTE, "
						+ "TSE.TIME_SHEET_ENTRY_ID, TSE.HOURS, TSD.CICO_ID "
						+ "FROM TIME_SHEET_ENTRY_DETAIL TSD "
						+ "INNER JOIN CICO CC ON TSD.CICO_ID = CC.CICO_ID "
						+ "INNER JOIN TIME_SHEET_ENTRY TSE ON TSD.TIME_SHEET_ENTRY_ID = TSE.TIME_SHEET_ENTRY_ID "
						+ "INNER JOIN COURSE C ON TSE.COURSE_ID = C.COURSE_ID "
						+ "INNER JOIN TIMETABLE TT ON C.COURSE_ID = TT.COURSE_ID "
						+ "INNER JOIN WEEKDAY W ON TT.WEEKDAY_ID = W.WEEKDAY_ID "
						+ "INNER JOIN TIME_PERIOD TP ON TT.TIME_PERIOD_ID = TP.TIME_PERIOD_ID "
						+ "AND TSD.BEGIN_NORMAL_HOURS_COURS = TP.BEGIN_HOUR AND TSD.BEGIN_NORMAL_MINUTES_COURS = TP.BEGIN_MINUTE "
						+ "WHERE TSD.CICO_ID = ? "
						+ "GROUP BY TSD.TIME_SHEET_ENTRY_DETAIL_ID,TP.END_HOUR, TP.END_MINUTE,C.COURSE_ID, C.TEACHER_ID,"
						+ "TSD.TIME_SHEET_DATE, TSD.START_TIME,TP.BEGIN_HOUR, TP.BEGIN_MINUTE,TSE.TIME_SHEET_ENTRY_ID,TSE.HOURS,TSD.CICO_ID";
				
				Query query = session.createSQLQuery(sqlQuery);
				query.setParameter(0, cico.getId());

				List<Object[]> objects = query.list();
				
				List<TimeSheetEntryDetail> timeSDetails = new ArrayList<TimeSheetEntryDetail>();
				int index = -1;
				Date normalDateFinish = null;
				Date dateScanContinueOrEndCourse = null;
				for(Object[] obj : objects) {
					
						TimeSheetEntryDetail timeSD = new TimeSheetEntryDetail();
						timeSD.setId(getLongValue(obj[0]));
						timeSD.setStartTime((Date) obj[6]);
						timeSD.setTimeSheetEntryId(getLongValue(obj[9]));
						timeSD.setId(getLongValue(obj[0]));
						timeSD.setStartTime((Date) obj[6]);
						TimeSheetEntry tse = new TimeSheetEntry();
						tse.setHours(new Double(obj[10].toString()));
						timeSD.setTimeSheetEntry(tse);
						
						try {
							normalDateFinish = Date.from(
								lclDatetime
									.withHour(new Integer(obj[1].toString()).intValue())
									.withMinute(new Integer(obj[2].toString()).intValue())
									.withSecond(timeSD.getStartTime() == null ? 0 : timeSD.getStartTime().getSeconds())
									.atZone(ZoneId.systemDefault()).toInstant()
							);
						}catch (Exception e) {
							normalDateFinish = Date.from(
								lclDatetime
									.withHour(new Integer(obj[1].toString()).intValue())
									.withMinute(new Integer(obj[2].toString()).intValue())
									.withSecond(0)
									.atZone(ZoneId.systemDefault()).toInstant()
							);
						}
						
						dateScanContinueOrEndCourse = null;
						if(this.getTimeLocal(normalDateFinish).compareTo(this.getTimeLocal(date)) <= 0) {//Verifier si le cours est deja fini
							dateScanContinueOrEndCourse = normalDateFinish;
		
						}else {

							dateScanContinueOrEndCourse = date;
						}
						timeSD.setEndTime(dateScanContinueOrEndCourse);
						
						
						listTimeSheetEntryDetail.add(timeSD);
				}
				
				session.close();
			}
			
			
			return listTimeSheetEntryDetail;
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return listTimeSheetEntryDetail;
		}
	}
	
	
	

	public List<Level> getActiveLevels(){

		List<Level> lvs = new ArrayList<Level>();
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			
			String sqlQuery ="SELECT LEVEL_ID , NAME, DESCRIPTION FROM LEVELS WHERE STATUS = 1";
		
				Query query = session.createSQLQuery(sqlQuery);
				List<Object[]> objects = query.list();

				for (Object[] obj : objects) {
					Level lv = new Level();
					lv.setId(getLongValue(obj[0]));
					lv.setName(getStringValue(obj[1]));
					lvs.add(lv);
				}
				session.close();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return lvs;
		}
	}
	
	
	// sortir la liste des montants à payer pour une année scolaire
	public List<AnyVO> getStudentTuitionByYear(Long schoolYearId){
		List<AnyVO> pts = new ArrayList<AnyVO>();
		try {
			Session session = getHibernateTemplate().getSessionFactory().openSession();

			String sqlQuery =
					" SELECT  STT.STUDENT_TUITION_ID, SY.NAME , TU.AMOUNT  FROM"
							+" SENROLLMENT SE LEFT JOIN SCHOOLYEAR SY USING(SCHOOLYEAR_ID) "
							+" LEFT JOIN STUDENT_TUITION STT USING(STUDENT_ID) "
							+" LEFT JOIN TUITION TU USING(TUITION_ID) "
							+" WHERE SY.SCHOOLYEAR_ID = ?";

			Query query = session.createSQLQuery(sqlQuery);
			query.setParameter(0, schoolYearId);
			
			List<Object[]> objects = query.list();

			for (Object[] obj : objects) {
				AnyVO lc = new AnyVO();
				lc.setId1(getLongValue(obj[0]));
				lc.setString1(getStringValue(obj[1]));
				lc.setVal1(getDoubleValue(obj[2]));
				pts.add(lc);
			}
			session.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return pts;
		}
	}
	
	

	  //Recuperation des infortions sur contracts des enseignants
	  	public List<ContractDetailVO> getEmployeeOrTeacherContractsDetailByIdUser(Long userId){
	  		List<ContractDetailVO> listeContractInfosDetail = new ArrayList<ContractDetailVO>();
	  		try {		
	  			Session session = getHibernateTemplate().getSessionFactory().openSession();
	  			
	  			String sqlQuery ="( SELECT BK.GRH_BANK_ID, BK.NAME AS BK_NAME, BK.CODE AS BK_CODE, BK.EMAIL AS BK_EMAIL, "
	  					+ "BK.PHONE_NUMBER AS BK_PHONE_NUMBER, BK.ADDRESS AS BK_ADDRESS, TCH.TEACHER_ID AS ENSEIGNANT_ID, TCH.MATRICULE, "
	  					+ "COALESCE(TCH.LAST_NAME, USR.LAST_NAME) AS TCH_LAST_NAME, "
	  					+ "COALESCE(TCH.FIRST_NAME, USR.FIRST_NAME) AS TCH_FIRST_NAME, "
	  					+ "COALESCE(TCH.MIDDLE_NAME, USR.MIDDLE_NAME) AS TCH_MIDDLE_NAME, TCH.RESUME AS TCH_RESUME, "
	  					+ "TCH.STATUS AS TCH_STATUS, TCH.HIRED_DATE AS TCH_HIRED_DATE, TCH.ALLERGY AS TCH_ALLERGY, "
	  					+ "USR.PHONE AS USER_PHONE, USR.SEX AS USER_SEX, "
	  					+ "DPT.NAME AS DEPARTEMENT_NAME, CTT.CONTRACT_ID, CTT.NUMBER AS CONTRACT_NUMBER, "
	  					+ "CTT.START_DATE, CTT.END_DATE, CTT.CNSS_NUMBER, CTTTYPE.CODE AS CONTRACT_TYPE_CODE, "
	  					+ "CTTTYPE.WORDING AS CONTRACT_TYPE_WORDING, CTTBK.CONTRACT_BANK_ID, CTTBK.EMPLOYEE_ACCOUNT_NUMBER, "
	  					+ "CTTBK.STATE AS CONTRACT_BANK_STATUS "
	  					+ "FROM CONTRACT CTT "
	  					+ "INNER JOIN TEACHER TCH ON CTT.TEACHER_ID = TCH.TEACHER_ID "
	  					+ "INNER JOIN USERS USR ON TCH.USER_ID = USR.USER_ID "
	  					+ "INNER JOIN CONTRAT_TYPE CTTTYPE ON CTT.CONTRACT_TYPE_ID = CTTTYPE.CONTRACT_TYPE_ID "
	  					+ "INNER JOIN DEPARTMENT DPT ON TCH.DEPARTMENT_ID = DPT.DEPARTMENT_ID "
	  					+ "INNER JOIN CONTRACT_BANK CTTBK ON CTT.CONTRACT_ID = CTTBK.CONTRACT_ID "
	  					+ "INNER JOIN GRH_BANK BK ON CTTBK.BANK_ID = BK.GRH_BANK_ID "
	  					+ "WHERE USR.USER_ID = ? ) "
	  					+ "UNION DISTINCT "
	  					+ "( SELECT BK.GRH_BANK_ID, BK.NAME AS BK_NAME, BK.CODE AS BK_CODE, BK.EMAIL AS BK_EMAIL, "
	  					+ "BK.PHONE_NUMBER AS BK_PHONE_NUMBER, BK.ADDRESS AS BK_ADDRESS, TCH.EMPLOYEE_ID AS ENSEIGNANT_ID, TCH.MATRICULE, "
	  					+ "COALESCE(TCH.LAST_NAME, USR.LAST_NAME) AS TCH_LAST_NAME, "
	  					+ "COALESCE(TCH.FIRST_NAME, USR.FIRST_NAME) AS TCH_FIRST_NAME, "
	  					+ "COALESCE(TCH.MIDDLE_NAME, USR.MIDDLE_NAME) AS TCH_MIDDLE_NAME, TCH.RESUME AS TCH_RESUME, "
	  					+ "TCH.STATUS AS TCH_STATUS, TCH.HIRED_DATE AS TCH_HIRED_DATE, TCH.ALLERGY AS TCH_ALLERGY, "
	  					+ "USR.PHONE AS USER_PHONE, USR.SEX AS USER_SEX, "
	  					+ "DPT.NAME AS DEPARTEMENT_NAME, CTT.CONTRACT_ID, CTT.NUMBER AS CONTRACT_NUMBER, "
	  					+ "CTT.START_DATE, CTT.END_DATE, CTT.CNSS_NUMBER, CTTTYPE.CODE AS CONTRACT_TYPE_CODE, "
	  					+ "CTTTYPE.WORDING AS CONTRACT_TYPE_WORDING, CTTBK.CONTRACT_BANK_ID, CTTBK.EMPLOYEE_ACCOUNT_NUMBER, "
	  					+ "CTTBK.STATE AS CONTRACT_BANK_STATUS "
	  					+ "FROM CONTRACT CTT "
	  					+ "INNER JOIN EMPLOYEE TCH ON CTT.EMPLOYEE_ID = TCH.EMPLOYEE_ID "
	  					+ "INNER JOIN USERS USR ON TCH.USER_ID = USR.USER_ID "
	  					+ "INNER JOIN CONTRAT_TYPE CTTTYPE ON CTT.CONTRACT_TYPE_ID = CTTTYPE.CONTRACT_TYPE_ID "
	  					+ "INNER JOIN DEPARTMENT DPT ON TCH.DEPARTMENT_ID = DPT.DEPARTMENT_ID "
	  					+ "INNER JOIN CONTRACT_BANK CTTBK ON CTT.CONTRACT_ID = CTTBK.CONTRACT_ID "
	  					+ "INNER JOIN GRH_BANK BK ON CTTBK.BANK_ID = BK.GRH_BANK_ID "
	  					+ "WHERE USR.USER_ID = ? ) "
	  					;
	  			
	  			Query query = session.createSQLQuery(sqlQuery);
	  			query.setParameter(0, userId);
	  			query.setParameter(1, userId);
	  			List<Object[]> objects = query.list();
	  			ContractDetailVO c;
	  			for (Object[] obj : objects) {
	  				listeContractInfosDetail.add(new ContractDetailVO(getLongValue(obj[0]), (String) obj[1], (String) obj[2], 
	  						(String) obj[3], (String) obj[4], (String) obj[5], getLongValue(obj[6]), (String) obj[7], 
	  						(String) obj[8], (String) obj[9], (String) obj[10], (String) obj[11], getShortValue(obj[12]), 
	  						(Date) obj[13], (String) obj[14], (String) obj[15], new String(obj[16].toString()), (String) obj[17],
	  						getLongValue(obj[18]), (String) obj[19], (Date) obj[20], (Date) obj[21], (String) obj[22], 
	  						(String) obj[23], (String) obj[24], getLongValue(obj[25]), (String) obj[26], getShortValue(obj[27])
	  				));
	  			}
	  			
	  			
	  			session.close();

	  		} catch (Exception e) {
	  			e.printStackTrace();
	  		} finally {
	  			return listeContractInfosDetail;
	  		}
	  	}
	  	
	  //Calcul du nomrbre d'heures d'enseignement par prof chaque mois pour une année donnée 	
	  public List<MonthlyHours> getMonthlyHoursByTeacherAndYear(CalculHoursParams hoursParams){
		  
		  List<MonthlyHours> mHours = new ArrayList<MonthlyHours>();
			try {
				Session session = getHibernateTemplate().getSessionFactory().openSession();

				String sqlQuery = 
					    "SELECT DATE_FORMAT(TIME_SHEET_DATE, '%Y') as YEAR, " +
					    "MONTH(TIME_SHEET_DATE) AS MONTH, " +
					    "M.NAME AS MONTH_NAME, " +
					    "SUM(TSED.HOURS) AS HOURS " +
					    "FROM TIME_SHEET_ENTRY_DETAIL TSED " +
					    "INNER JOIN TIME_SHEET_ENTRY TSE ON TSE.TIME_SHEET_ENTRY_ID = TSED.TIME_SHEET_ENTRY_ID " +
					    "INNER JOIN COURSE C ON TSE.COURSE_ID = C.COURSE_ID " +
					    "INNER JOIN MONTH M ON M.MONTH_ID = MONTH(TIME_SHEET_DATE) " +
					    "WHERE TSE.TEACHER_ID = ? AND C.SCHOOLYEAR_ID = ? " +
					    "GROUP BY YEAR, MONTH, M.NAME " +
					    "ORDER BY YEAR DESC, MONTH DESC;";

				Query query = session.createSQLQuery(sqlQuery);
				query.setParameter(0,  hoursParams.getTeacherId());
				query.setParameter(1, hoursParams.getSchoolYearId());
				
				List<Object[]> objects = query.list();

				for (Object[] obj : objects) {
					MonthlyHours mh = new MonthlyHours();
					mh.setYear(getIntegerValue(obj[0]));
					mh.setMonth(getIntegerValue(obj[1]));
					mh.setMonthName(getStringValue(obj[2]));
					mh.setHours(getDoubleValue(obj[3]));
					mHours.add(mh);
				}
				session.close();

			} catch (Exception e) {
				e.printStackTrace();
			} finally {
				return mHours;
			}
		  
		  
	  }
	  
	  //Calcul du nomrbre d'heures d'enseignement par prof chaque jours pour un mois donné 	
	  public List<DailyHours> getDailyHoursByTeacherAndMonth(CalculHoursParams hoursParams){
		  
		  List<DailyHours> dHours = new ArrayList<DailyHours>();
			try {
				Session session = getHibernateTemplate().getSessionFactory().openSession();

				String sqlQuery = 
					    "SELECT TIME_SHEET_DATE AS DATE, " +
					    "DAY(TIME_SHEET_DATE) AS DAY, " +
					    "SUM(TSED.HOURS) AS HOURS " +
					    "FROM TIME_SHEET_ENTRY_DETAIL TSED " +
					    "INNER JOIN TIME_SHEET_ENTRY TSE ON TSE.TIME_SHEET_ENTRY_ID = TSED.TIME_SHEET_ENTRY_ID " +
					    "INNER JOIN COURSE C ON TSE.COURSE_ID = C.COURSE_ID " +
					    "WHERE TSE.TEACHER_ID = ? AND C.SCHOOLYEAR_ID = ? AND MONTH(TIME_SHEET_DATE) = ? " +
					    "GROUP BY TIME_SHEET_DATE " +
					    "ORDER BY TIME_SHEET_DATE DESC;";

				Query query = session.createSQLQuery(sqlQuery);
				query.setParameter(0, hoursParams.getTeacherId());
				query.setParameter(1, hoursParams.getSchoolYearId());
				query.setParameter(2, hoursParams.getMonth());
				
				List<Object[]> objects = query.list();

				for (Object[] obj : objects) {
					DailyHours dh = new DailyHours();
					dh.setDate(getDateValue(obj[0]));
					dh.setDay(getIntegerValue(obj[1]));
					dh.setHours(getDoubleValue(obj[2]));
					dHours.add(dh);
				}
				session.close();

			} catch (Exception e) {
				e.printStackTrace();
			} finally {
				return dHours;
			}		    
	  }
	  
	  //Calcul du nomrbre d'heures d'enseignement par prof chaque cours pour une journée donnée 
	  public List<HoursCourse> getCourseHoursByTeacherAndDay(CalculHoursParams hoursParams){
		  
		  List<HoursCourse> cHours = new ArrayList<HoursCourse>();
			try {
				Session session = getHibernateTemplate().getSessionFactory().openSession();

				String sqlQuery = 
					    "SELECT S.CODE AS CODE," +
					    "CL.NAME AS CLASSE," +
					    "S.NAME AS COURSE, " +
					    "SUM(TSED.HOURS) AS HOURS " +
					    "FROM TIME_SHEET_ENTRY_DETAIL TSED " +
					    "INNER JOIN TIME_SHEET_ENTRY TSE ON TSE.TIME_SHEET_ENTRY_ID = TSED.TIME_SHEET_ENTRY_ID " +
					    "INNER JOIN COURSE C ON TSE.COURSE_ID = C.COURSE_ID " +
					    "INNER JOIN SUBJECT S ON S.SUBJECT_ID = C.SUBJECT_ID " +
					    "INNER JOIN CLASS CL ON CL.CLASS_ID = C.CLASS_ID " +
					    "WHERE TSE.TEACHER_ID = ? AND C.SCHOOLYEAR_ID = ? " +
					    "AND MONTH(TIME_SHEET_DATE) = ? " +
					    "AND DAY(TIME_SHEET_DATE) = ? " +
					    "GROUP BY TIME_SHEET_DATE, CL.NAME, S.CODE " +
					    "ORDER BY TIME_SHEET_DATE DESC;";


				Query query = session.createSQLQuery(sqlQuery);
				query.setParameter(0, hoursParams.getTeacherId());
				query.setParameter(1, hoursParams.getSchoolYearId());
				query.setParameter(2, hoursParams.getMonth());
				query.setParameter(3, hoursParams.getDay());
				
				List<Object[]> objects = query.list();

				for (Object[] obj : objects) {
					HoursCourse dh = new HoursCourse();
					dh.setCode(getStringValue(obj[0]));
					dh.setClasse(getStringValue(obj[1]));
					dh.setCourse(getStringValue(obj[2]));
					dh.setHours(getDoubleValue(obj[3]));
					cHours.add(dh);
				}
				session.close();

			} catch (Exception e) {
				e.printStackTrace();
			} finally {
				return cHours;
			}		    
	  }
	  
	  public List<College> getAllProjectColleges(){
			List<College> colleges = new ArrayList<>();
			try {
				Session session = getHibernateTemplate().getSessionFactory().openSession();
				
				/*
				String sqlQuery ="SELECT COLLEGE_ID, NAME, NAME_SHORT, COLLEGE_TYPE FROM COLLEGE "
						+ "WHERE ORDREAFFICHAGEPROJETSETUDIANT IS NOT NULL AND STATUS = 1 "
						+" ORDER BY ORDREAFFICHAGEPROJETSETUDIANT ASC";	*/	
				/* */
				String sqlQuery = "SELECT DISTINCT C.COLLEGE_ID, C.NAME, C.NAME_SHORT, C.COLLEGE_TYPE, C.ORDREAFFICHAGEPROJETSETUDIANT "
		                + "FROM COLLEGE C "
		                + "INNER JOIN STUDENTS_PROJECTS_CATEGORIES SPCG ON SPCG.COLLEGE_ID = C.COLLEGE_ID "
		                + "INNER JOIN STUDENTS_PROJECTS SP ON SP.STUDENTS_PROJECTS_CATEGORIES_ID = SPCG.STUDENTS_PROJECTS_CATEGORIES_ID "
		                + "INNER JOIN STUDENTS_PROJECTS_COLLEGE SPC ON SPC.STUDENT_PROJECT_ID = SP.STUDENTS_PROJECTS_ID "
		                + "WHERE C.ORDREAFFICHAGEPROJETSETUDIANT IS NOT NULL "
		                + "AND C.STATUS = 1 "
		                + "ORDER BY C.ORDREAFFICHAGEPROJETSETUDIANT ASC";
				
					Query query = session.createSQLQuery(sqlQuery);
					List<Object[]> objects = query.list();

					for (Object[] obj : objects) {
						College clg = new College();
						clg.setId(getLongValue(obj[0]));
						clg.setName(getStringValue(obj[1]));
						clg.setNameShort(getStringValue(obj[2]));
						clg.setCollegeType(new Short(obj[3].toString()));
						//clg.setDescription(getStringValue(obj[3]));
						clg.setStatus(true);
						colleges.add(clg);
					}
					session.close();
					
						
			} catch (Exception e) {
				e.printStackTrace();
			} finally {
				return colleges;
			}
		}
	  
	  
	  public List<College> getAllNewProjectColleges(){
			List<College> colleges = new ArrayList<>();
			try {
				Session session = getHibernateTemplate().getSessionFactory().openSession();
				
				String sqlQuery = "SELECT DISTINCT C.COLLEGE_ID, C.NAME, C.NAME_SHORT, C.COLLEGE_TYPE, C.ORDREAFFICHAGEPROJETSETUDIANT "
		                + "FROM COLLEGE C "
		                + "INNER JOIN STUDENTS_PROJECTS_CATEGORIES SPCG ON SPCG.COLLEGE_ID = C.COLLEGE_ID "
		                + "INNER JOIN STUDENTS_PROJECTS SP ON SP.STUDENTS_PROJECTS_CATEGORIES_ID = SPCG.STUDENTS_PROJECTS_CATEGORIES_ID "
		                + "LEFT JOIN STUDENTS_PROJECTS_COLLEGE SPC ON SPC.STUDENT_PROJECT_ID = SP.STUDENTS_PROJECTS_ID "
		                + "WHERE ORDREAFFICHAGEPROJETSETUDIANT IS NOT NULL "
		                + "AND SPC.STUDENT_PROJECT_ID IS NULL "
		                + "AND C.STATUS = 1 "
		                + "ORDER BY C.ORDREAFFICHAGEPROJETSETUDIANT ASC";
			
					Query query = session.createSQLQuery(sqlQuery);
					List<Object[]> objects = query.list();

					for (Object[] obj : objects) {
						College clg = new College();
						clg.setId(getLongValue(obj[0]));
						clg.setName(getStringValue(obj[1]));
						clg.setNameShort(getStringValue(obj[2]));
						clg.setCollegeType(new Short(obj[3].toString()));
						//clg.setDescription(getStringValue(obj[3]));
						clg.setStatus(true);
						colleges.add(clg);
					}
					session.close();
					
						
			} catch (Exception e) {
				e.printStackTrace();
			} finally {
				return colleges;
			}
		}
	  	  
		public List<StudentProjectCategoryVO> getStudentProjectTopicsByThemeId(StudentProjectCategory theme) {
			// TODO Auto-generated method stub
			List<StudentProjectCategoryVO> mvs = new ArrayList<StudentProjectCategoryVO>();
			try {
				Session session = getHibernateTemplate().getSessionFactory().openSession();

				String sqlQuery = "SELECT DISTINCT SPC.STUDENTS_PROJECTS_CATEGORIES_ID AS CATEGORY_ID, SPC.NAME AS CATEGORY_NAME, SPC.CATEGORY_ORDER AS CATEGORY_ORDER, "
						+ "SP.STUDENTS_PROJECTS_ID AS PROJECT_ID, SP.NAME AS PROJECT_NAME, SP.DESCRIPTION AS PROJECT_DESCRIPTION, SP.DESCRIPTION_DOCUMENT AS PROJECT_DOCUMENT, "
						+ "SP.CREATE_DATE FROM STUDENTS_PROJECTS_CATEGORIES SPC "
						+ "LEFT JOIN STUDENTS_PROJECTS SP ON (SPC.STUDENTS_PROJECTS_CATEGORIES_ID = SP.STUDENTS_PROJECTS_CATEGORIES_ID) "
						+ "INNER JOIN STUDENTS_PROJECTS_COLLEGE SPCL ON (SP.STUDENTS_PROJECTS_ID = SPCL.STUDENT_PROJECT_ID) "
						+ "WHERE SPC.STUDENTS_PROJECTS_CATEGORIES_ID = ? ORDER BY SP.CREATE_DATE ASC";

				Query query = session.createSQLQuery(sqlQuery);
				query.setParameter(0, theme.getId());

				List<Object[]> objects = query.list();

				for (Object[] obj : objects) {
					StudentProjectCategoryVO mv = new StudentProjectCategoryVO();
					mv.setProjectCategoryId(obj[0] == null ? null : new Long(obj[0].toString()));
					mv.setProjectCategoryName((String) obj[1]);
					mv.setProjectCategoryOrder((int) obj[2]);
					mv.setProjectId(obj[3] == null ? null : new Long(obj[3].toString()));
					mv.setProjectName((String) obj[4]);
					mv.setProjectDescription((String) obj[5]);
					mv.setProjectDescriptionDocument((String) obj[6]);
					mvs.add(mv);
				}
				session.close();

			} catch (Exception e) {
				e.printStackTrace();
			} finally {
				return mvs;
			}

		}
			
		public List<StudentProjectCategoryVO> getStudentProjectByThemeId(StudentProjectCategory theme) {
			// TODO Auto-generated method stub
			List<StudentProjectCategoryVO> mvs = new ArrayList<StudentProjectCategoryVO>();
			try {
				Session session = getHibernateTemplate().getSessionFactory().openSession();

				String sqlQuery = "SELECT DISTINCT "
		                + "SPC.STUDENTS_PROJECTS_CATEGORIES_ID AS CATEGORY_ID, "
		                + "SPC.NAME AS CATEGORY_NAME, "
		                + "SPC.CATEGORY_ORDER AS CATEGORY_ORDER, "
		                + "SP.STUDENTS_PROJECTS_ID AS PROJECT_ID, "
		                + "SP.NAME AS PROJECT_NAME, "
		                + "SP.DESCRIPTION AS PROJECT_DESCRIPTION, "
		                + "SP.DESCRIPTION_DOCUMENT AS PROJECT_DOCUMENT, SPCL.CREATE_DATE "
		                + "FROM STUDENTS_PROJECTS SP "
		                + "LEFT JOIN STUDENTS_PROJECTS_COLLEGE SPCL ON SP.STUDENTS_PROJECTS_ID = SPCL.STUDENT_PROJECT_ID "
		                + "INNER JOIN STUDENTS_PROJECTS_CATEGORIES SPC ON SP.STUDENTS_PROJECTS_CATEGORIES_ID = SPC.STUDENTS_PROJECTS_CATEGORIES_ID "
		                + "WHERE SPCL.STUDENT_PROJECT_ID IS NULL AND SPC.STUDENTS_PROJECTS_CATEGORIES_ID = ? "
		                + "ORDER BY SPCL.CREATE_DATE ASC";

				Query query = session.createSQLQuery(sqlQuery);
				query.setParameter(0, theme.getId());

				List<Object[]> objects = query.list();

				for (Object[] obj : objects) {
					StudentProjectCategoryVO mv = new StudentProjectCategoryVO();
					mv.setProjectCategoryId(obj[0] == null ? null : new Long(obj[0].toString()));
					mv.setProjectCategoryName((String) obj[1]);
					mv.setProjectCategoryOrder((int) obj[2]);
					mv.setProjectId(obj[3] == null ? null : new Long(obj[3].toString()));
					mv.setProjectName((String) obj[4]);
					mv.setProjectDescription((String) obj[5]);
					mv.setProjectDescriptionDocument((String) obj[6]);
					mvs.add(mv);
				}
				session.close();

			} catch (Exception e) {
				e.printStackTrace();
			} finally {
				return mvs;
			}

		}
	  
	  public List<StudentProjectCategory> getStudentProjectThemesByCollegeId(College college) {
			// TODO Auto-generated method stub
			List<StudentProjectCategory> mvs = new ArrayList<StudentProjectCategory>();
			try {
				Session session = getHibernateTemplate().getSessionFactory().openSession();

				String sqlQuery = "SELECT DISTINCT SPC.STUDENTS_PROJECTS_CATEGORIES_ID AS CATEGORY_ID, SPC.NAME AS CATEGORY_NAME, SPC.CATEGORY_ORDER "						
						+ "FROM STUDENTS_PROJECTS_CATEGORIES SPC "
						+ "LEFT JOIN STUDENTS_PROJECTS SP ON (SPC.STUDENTS_PROJECTS_CATEGORIES_ID = SP.STUDENTS_PROJECTS_CATEGORIES_ID) "
						+ "INNER JOIN STUDENTS_PROJECTS_COLLEGE SPCL ON (SP.STUDENTS_PROJECTS_ID = SPCL.STUDENT_PROJECT_ID) "
						+ "INNER JOIN COLLEGE CL ON (CL.COLLEGE_ID = SPCL.COLLEGE_ID) "
						+ "WHERE SPCL.COLLEGE_ID = ? ORDER BY SPC.CATEGORY_ORDER ASC";

				Query query = session.createSQLQuery(sqlQuery);
				query.setParameter(0, college.getId());

				List<Object[]> objects = query.list();

				for (Object[] obj : objects) {
					StudentProjectCategory mv = new StudentProjectCategory();
					mv.setId(obj[0] == null ? null : new Long(obj[0].toString()));
					mv.setName((String) obj[1]);
					mvs.add(mv);				
				}
				session.close();

			} catch (Exception e) {
				e.printStackTrace();
			} finally {
				return mvs;
			}

		}
	  
	  public List<StudentProjectCategory> getStudentNewProjectThemesByCollegeId(College college) {
			// TODO Auto-generated method stub
			List<StudentProjectCategory> mvs = new ArrayList<StudentProjectCategory>();
			try {
				Session session = getHibernateTemplate().getSessionFactory().openSession();

				String sqlQuery = "SELECT DISTINCT SPC.STUDENTS_PROJECTS_CATEGORIES_ID, SPC.NAME, SPC.CATEGORY_ORDER "
		                + "FROM STUDENTS_PROJECTS SP "
		                + "LEFT JOIN STUDENTS_PROJECTS_COLLEGE SPCL ON SP.STUDENTS_PROJECTS_ID = SPCL.STUDENT_PROJECT_ID "
		                + "INNER JOIN STUDENTS_PROJECTS_CATEGORIES SPC ON SPC.STUDENTS_PROJECTS_CATEGORIES_ID = SP.STUDENTS_PROJECTS_CATEGORIES_ID "
		                + "WHERE SPCL.STUDENT_PROJECT_ID IS NULL AND SPC.COLLEGE_ID = ? ORDER BY SPC.CATEGORY_ORDER ASC";

				Query query = session.createSQLQuery(sqlQuery);
				query.setParameter(0, college.getId());

				List<Object[]> objects = query.list();

				for (Object[] obj : objects) {
					StudentProjectCategory mv = new StudentProjectCategory();
					mv.setId(obj[0] == null ? null : new Long(obj[0].toString()));
					mv.setName((String) obj[1]);
					mvs.add(mv);				
				}
				session.close();

			} catch (Exception e) {
				e.printStackTrace();
			} finally {
				return mvs;
			}

		}
	  
	  public List<StudentProjectCategory> getStudentInterFiliereProjectThemes() {
			// TODO Auto-generated method stub
			List<StudentProjectCategory> mvs = new ArrayList<StudentProjectCategory>();
			try {
				Session session = getHibernateTemplate().getSessionFactory().openSession();

				String sqlQuery = "SELECT DISTINCT SPC.STUDENTS_PROJECTS_CATEGORIES_ID, SPC.NAME, SPC.CATEGORY_ORDER "
		                + "FROM STUDENTS_PROJECTS SP "
		                + "LEFT JOIN STUDENTS_PROJECTS_COLLEGE SPCL ON SP.STUDENTS_PROJECTS_ID = SPCL.STUDENT_PROJECT_ID "
		                + "INNER JOIN STUDENTS_PROJECTS_CATEGORIES SPC ON SPC.STUDENTS_PROJECTS_CATEGORIES_ID = SP.STUDENTS_PROJECTS_CATEGORIES_ID "
		                + "WHERE SPCL.STUDENT_PROJECT_ID IS NULL AND SPC.COLLEGE_ID = 116 ORDER BY SPC.CATEGORY_ORDER ASC";

				Query query = session.createSQLQuery(sqlQuery);

				List<Object[]> objects = query.list();

				for (Object[] obj : objects) {
					StudentProjectCategory mv = new StudentProjectCategory();
					mv.setId(obj[0] == null ? null : new Long(obj[0].toString()));
					mv.setName((String) obj[1]);
					mvs.add(mv);				
				}
				session.close();

			} catch (Exception e) {
				e.printStackTrace();
			} finally {
				return mvs;
			}

		}
	  
	  public List<StudentProjectCategory> getMarketingDigitalProjectThemes() {
			// TODO Auto-generated method stub
			List<StudentProjectCategory> mvs = new ArrayList<StudentProjectCategory>();
			try {
				Session session = getHibernateTemplate().getSessionFactory().openSession();

				String sqlQuery = "SELECT DISTINCT SPC.STUDENTS_PROJECTS_CATEGORIES_ID, SPC.NAME, SPC.CATEGORY_ORDER "
		                + "FROM STUDENTS_PROJECTS SP "
		                + "LEFT JOIN STUDENTS_PROJECTS_COLLEGE SPCL ON SP.STUDENTS_PROJECTS_ID = SPCL.STUDENT_PROJECT_ID "
		                + "INNER JOIN STUDENTS_PROJECTS_CATEGORIES SPC ON SPC.STUDENTS_PROJECTS_CATEGORIES_ID = SP.STUDENTS_PROJECTS_CATEGORIES_ID "
		                + "WHERE SPCL.STUDENT_PROJECT_ID IS NULL AND SPC.COLLEGE_ID = 82 ORDER BY SPC.CATEGORY_ORDER ASC";

				Query query = session.createSQLQuery(sqlQuery);

				List<Object[]> objects = query.list();

				for (Object[] obj : objects) {
					StudentProjectCategory mv = new StudentProjectCategory();
					mv.setId(obj[0] == null ? null : new Long(obj[0].toString()));
					mv.setName((String) obj[1]);
					mvs.add(mv);				
				}
				session.close();

			} catch (Exception e) {
				e.printStackTrace();
			} finally {
				return mvs;
			}

		}
	  
	  public List<StudentProjectCategory> getSupporITProjectThemes() {
			// TODO Auto-generated method stub
			List<StudentProjectCategory> mvs = new ArrayList<StudentProjectCategory>();
			try {
				Session session = getHibernateTemplate().getSessionFactory().openSession();

				String sqlQuery = "SELECT DISTINCT SPC.STUDENTS_PROJECTS_CATEGORIES_ID, SPC.NAME, SPC.CATEGORY_ORDER "
		                + "FROM STUDENTS_PROJECTS SP "
		                + "LEFT JOIN STUDENTS_PROJECTS_COLLEGE SPCL ON SP.STUDENTS_PROJECTS_ID = SPCL.STUDENT_PROJECT_ID "
		                + "INNER JOIN STUDENTS_PROJECTS_CATEGORIES SPC ON SPC.STUDENTS_PROJECTS_CATEGORIES_ID = SP.STUDENTS_PROJECTS_CATEGORIES_ID "
		                + "WHERE SPCL.STUDENT_PROJECT_ID IS NULL AND SPC.COLLEGE_ID = 117 ORDER BY SPC.CATEGORY_ORDER ASC";

				Query query = session.createSQLQuery(sqlQuery);

				List<Object[]> objects = query.list();

				for (Object[] obj : objects) {
					StudentProjectCategory mv = new StudentProjectCategory();
					mv.setId(obj[0] == null ? null : new Long(obj[0].toString()));
					mv.setName((String) obj[1]);
					mvs.add(mv);				
				}
				session.close();

			} catch (Exception e) {
				e.printStackTrace();
			} finally {
				return mvs;
			}

		}

	  public List<College> getAllColleges() {
			List<College> colleges = new ArrayList<College>();

			Session session = getHibernateTemplate().getSessionFactory().openSession();
			String sqlQuery = "SELECT C.COLLEGE_ID, C.NAME, C.DESCRIPTION, "
	                + "C.OFFICIAL_NAME, C.NAME_SHORT, "
	                + "CY.CYCLE_ID, CY.CYCLE_TYPE "
	                + "FROM COLLEGE C INNER JOIN CYCLE CY ON C.CYCLE_ID = CY.CYCLE_ID "
	                + "WHERE CY.CYCLE_TYPE IN (1,2) AND C.COLLEGE_ID NOT IN (118,119)";

			Query query = session.createSQLQuery(sqlQuery);

			List<Object[]> objects = query.list();

			for (Object[] obj : objects) {
				College cl = new College();
				cl.setId(((Number) obj[0]).longValue());
				cl.setName((String) obj[1]);
				cl.setDescription((String) obj[2]);
				cl.setOfficialName((String) obj[3]);
				cl.setNameShort((String) obj[4]);
				
				colleges.add(cl);
			}
			session.close();
			return colleges;
		}
	  
	  public List<UserConcours> searchUserConcours(UserConcours userConcours) {
			List<UserConcours> ucs = new ArrayList<UserConcours>();
			String sqlQuery = "";
			
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			
			if(userConcours.getCollege() == null) {
				if(userConcours.getEtat() == 0) {
					sqlQuery = "SELECT USER_CONCOURS_ID, CONCOURS_ID, USER_ID, COLLEGE_ID, ETAT "
			                + "FROM USER_CONCOURS "
			                + "WHERE CONCOURS_ID = ?";
				}else {
					sqlQuery = "SELECT USER_CONCOURS_ID, CONCOURS_ID, USER_ID, COLLEGE_ID, ETAT "
			                + "FROM USER_CONCOURS "
			                + "WHERE CONCOURS_ID = ? AND ETAT = ? ";
				}
				      
			}else {
				if(userConcours.getEtat() == 0) {
					sqlQuery = "SELECT USER_CONCOURS_ID, CONCOURS_ID, USER_ID, COLLEGE_ID, ETAT "
			                + "FROM USER_CONCOURS "
			                + "WHERE CONCOURS_ID = ?  AND COLLEGE_ID = ?";   
				}else {
					sqlQuery = "SELECT USER_CONCOURS_ID, CONCOURS_ID, USER_ID, COLLEGE_ID, ETAT "
			                + "FROM USER_CONCOURS "
			                + "WHERE CONCOURS_ID = ?  AND COLLEGE_ID = ? AND ETAT = ?";   
				}
				
			}

			Query query = session.createSQLQuery(sqlQuery);
			
			query.setParameter(0, userConcours.getConcours().getId());
			if(userConcours.getCollege() == null) {
				if(userConcours.getEtat() != 0) {
					query.setParameter(1, userConcours.getEtat());
				}
				
			}else {
				query.setParameter(1, userConcours.getCollege().getId());
				if(userConcours.getEtat() != 0) {
					query.setParameter(2, userConcours.getEtat());
				}
				
			}

			List<Object[]> objects = query.list();

			for (Object[] obj : objects) {
				
				UserConcours uc = new UserConcours();
				uc.setId(((Number) obj[0]).longValue());
				 if (obj[3] != null) {
					uc.setCollege((College) this.findByColumn(College.class, "id",((Number) obj[3]).longValue()));
				 }
				uc.setConcours(userConcours.getConcours());
				uc.setEtat(((Number) obj[4]).shortValue());
				uc.setUser((User) this.findByColumn(User.class, "id",((Number) obj[2]).longValue()));

				ucs.add(uc);
			}
			session.close();
			return ucs;
		}
	  
	  
	 
	  public List<UserRegistrationRequest> searchUserRegistrationRequest(UserRegistrationRequest userRegistrationRequest) {
			List<UserRegistrationRequest> urrs = new ArrayList<UserRegistrationRequest>();
			String sqlQuery = "";
			
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			
			if(userRegistrationRequest.getCollege() == null) {
				if(userRegistrationRequest.getEtat() == 0) {
					sqlQuery = "SELECT USER_REGISTRATION_REQUEST_ID, REGISTRATION_REQUEST_ID, USER_ID, COLLEGE_ID, ETAT, MONTANT "
			                + "FROM USER_REGISTRATION_REQUEST "
			                + "WHERE REGISTRATION_REQUEST_ID = ?";
				}else {
					sqlQuery = "SELECT USER_REGISTRATION_REQUEST_ID, REGISTRATION_REQUEST_ID, USER_ID, COLLEGE_ID, ETAT, MONTANT "
			                + "FROM USER_REGISTRATION_REQUEST "
			                + "WHERE REGISTRATION_REQUEST_ID = ? AND ETAT = ?";
				}
				      
			}else {
				if(userRegistrationRequest.getEtat() == 0) {
					sqlQuery = "SELECT USER_REGISTRATION_REQUEST_ID, REGISTRATION_REQUEST_ID, USER_ID, COLLEGE_ID, ETAT, MONTANT "
			                + "FROM USER_REGISTRATION_REQUEST "
			                + "WHERE REGISTRATION_REQUEST_ID = ? AND COLLEGE_ID = ?";
				}else {
					sqlQuery = "SELECT USER_REGISTRATION_REQUEST_ID, REGISTRATION_REQUEST_ID, USER_ID, COLLEGE_ID, ETAT, MONTANT "
			                + "FROM USER_REGISTRATION_REQUEST "
			                + "WHERE REGISTRATION_REQUEST_ID = ? AND COLLEGE_ID = ? AND ETAT = ?";   
				}
				
			}

			Query query = session.createSQLQuery(sqlQuery);
			
			query.setParameter(0, userRegistrationRequest.getRegistrationRequest().getId());
			if(userRegistrationRequest.getCollege() == null) {
				if(userRegistrationRequest.getEtat() != 0) {
					query.setParameter(1, userRegistrationRequest.getEtat());
				}
				
			}else {
				query.setParameter(1, userRegistrationRequest.getCollege().getId());
				if(userRegistrationRequest.getEtat() != 0) {
					query.setParameter(2, userRegistrationRequest.getEtat());
				}
				
			}

			List<Object[]> objects = query.list();

			for (Object[] obj : objects) {
				
				UserRegistrationRequest ur = new UserRegistrationRequest();
				ur.setId(((Number) obj[0]).longValue());
				 if (obj[3] != null) {
					 ur.setCollege((College) this.findByColumn(College.class, "id",((Number) obj[3]).longValue()));
				 }
				 ur.setRegistrationRequest(userRegistrationRequest.getRegistrationRequest());
				 ur.setEtat(((Number) obj[4]).shortValue());
				 ur.setUser((User) this.findByColumn(User.class, "id",((Number) obj[2]).longValue()));

				urrs.add(ur);
			}
			session.close();
			return urrs;
		}
	  
	  /*
	  public boolean isStudentValidated(Student student, Subject subject){
		  
		  boolean validated = false;
			
			
			try {
				Session session = getHibernateTemplate().getSessionFactory().openSession();

				String sql = "SELECT SC.COURSE_ID, SC.STUDENT_COURSE_ID, SC.STUDENT_ID, SC.STATUS, C.SUBJECT_ID, C.SESSION_TYPE " +
			             "FROM STUDENT_COURSE SC " +
			             "INNER JOIN COURSE C ON C.COURSE_ID = SC.COURSE_ID " +
			             "INNER JOIN SUBJECT SUB ON SUB.SUBJECT_ID = C.SUBJECT_ID " +
			             "WHERE STUDENT_ID = ? AND SUB.SUBJECT_ID = ? AND SC.STATUS = 3";

				Query query = session.createSQLQuery(sql);
				
				query.setParameter(0, student.getId());
				query.setParameter(1, subject.getId());

				List<Object[]> objects = query.list();
				
				if(objects.size() > 0) {
					validated = true;
				}else {
					validated = false;
				}

				
				

			} catch (Exception e) {
				e.printStackTrace();
			} finally {
				return validated;
			}

		}
	  */
	  
	  public boolean isStudentValidated(Student student, Subject subject) {
		    if (student == null || subject == null) {
		        return false;
		    }

		    Session session = null;
		    try {
		        session = getHibernateTemplate().getSessionFactory().openSession();
		        
		        String sql = "SELECT 1 " + 
		                   "FROM STUDENT_COURSE SC " +
		                   "INNER JOIN COURSE C ON C.COURSE_ID = SC.COURSE_ID " +
		                   "INNER JOIN SUBJECT SUB ON SUB.SUBJECT_ID = C.SUBJECT_ID " +
		                   "WHERE SC.STUDENT_ID = :studentId " +  
		                   "AND SUB.SUBJECT_ID = :subjectId " +
		                   "AND SC.STATUS = 3 " +
		                   "LIMIT 1"; 

		        Query query = session.createSQLQuery(sql);
		        query.setParameter("studentId", student.getId());
		        query.setParameter("subjectId", subject.getId());

		        return !query.list().isEmpty();  

		    } catch (Exception e) {
		        logger.error("Error checking student validation status", e); 
		        return false;
		    } finally {
		        if (session != null && session.isOpen()) {
		            session.close(); 
		        }
		    }
		}
	  
	  public List<StudentCourseGlobalResult> getStudentCourseGlobalResult(StudentGlobalResultRequest request) {
		  
		  List<StudentCourseGlobalResult> stGlResults = new ArrayList<StudentCourseGlobalResult>();
		  
		  Session session = getHibernateTemplate().getSessionFactory().openSession();
			
			try {
				String sql = "SELECT ST.STUDENT_ID, ST.USER_ID, MATRICULE, U.LAST_NAME, CONCAT_WS(' ', U.FIRST_NAME, U.MIDDLE_NAME) FIRST_NAME, " +
			             "CONCAT_WS('/ ', U.PHONE, U.CELL_PHONE) PHONE, U.E_MAIL MAIL " +
			             "FROM STUDENT ST " +
			             "INNER JOIN SENROLLMENT SE ON (ST.STUDENT_ID=SE.STUDENT_ID AND ST.STATUS NOT IN (0,3)) " +
			             "INNER JOIN CLASS CL ON (SE.CLASS_ID=CL.CLASS_ID AND CL.CLASS_ID = ?) " +
			             "INNER JOIN LEVELS LV ON (CL.LEVEL_ID = LV.LEVEL_ID) " +
			             "INNER JOIN USERS U ON (ST.USER_ID = U.USER_ID) " +
			             "INNER JOIN SCHOOLYEAR SY ON (SE.SCHOOLYEAR_ID = SY.SCHOOLYEAR_ID AND SY.SCHOOLYEAR_ID = ?)";
				
				Query query = session.createSQLQuery(sql);
				
				query.setParameter(0, request.getClasse().getId());
				query.setParameter(1, request.getSchoolYear().getId());
		
				List<Object[]> objects = query.list();
		
				for (Object[] obj : objects) {
					StudentCourseGlobalResult stGlResult = new StudentCourseGlobalResult();
					List<CourseView> courseViews = new ArrayList<CourseView>();
					
					courseViews = this.getStudentCoursesNv(((Number) obj[0]).longValue());
					
					stGlResult.setStudentId(((Number) obj[0]).longValue());
					stGlResult.setUserId(((Number) obj[1]).longValue());
					stGlResult.setMatricule((String) obj[2]);
					stGlResult.setLastName((String) obj[3]);
					stGlResult.setFirstName((String) obj[4]);
					stGlResult.setNbreCoursNv(courseViews.size());
					stGlResult.setListCoursNv(courseViews);
					
					if(courseViews.size() > 0) {
						stGlResult.setEtat(courseViews.size()+" cours non validé");
						stGlResult.setStatus(false);
					}else {
						stGlResult.setEtat("Tout est validé");
						stGlResult.setStatus(true);
					}
					
					stGlResults.add(stGlResult);
	

				}
				
		        stGlResults.sort((sr1, sr2) -> Integer.compare(sr2.getNbreCoursNv(), sr1.getNbreCoursNv()));
				
				session.close();

			} catch (Exception e) {
				e.printStackTrace();
			} finally {
				return stGlResults;
			}
  
	  }
	  
	  public FiliereStats getFilieresStat(Long schoolYearId) {
		    FiliereStats filiereStat = new FiliereStats();
		    List<FiliereInfos> allFiliereInfos = new ArrayList<>();

		    Session session = null;

		    try {
		        session = getHibernateTemplate().getSessionFactory().openSession();

		        String sql =
		        	    "SELECT " +
		        	    "  CL.CLASS_ID, " +
		        	    "  CL.NAME AS CLASS_NAME, " +
		        	    "  COUNT(*) AS TOTAL_ETUDIANTS, " +
		        	    "  SUM(CASE WHEN U.SEX = 'F' THEN 1 ELSE 0 END) AS TOTAL_FILLES, " +
		        	    "  SUM(CASE WHEN U.SEX = 'M' THEN 1 ELSE 0 END) AS TOTAL_GARCONS, " +
		        	    "  ROUND(SUM(CASE WHEN U.SEX = 'F' THEN 1 ELSE 0 END) * 100.0 / COUNT(*), 2) AS POURCENTAGE_FILLES, " +
		        	    "  ROUND(SUM(CASE WHEN U.SEX = 'M' THEN 1 ELSE 0 END) * 100.0 / COUNT(*), 2) AS POURCENTAGE_GARCONS, " +
		        	    "  ROUND(SUM(CASE WHEN U.SEX = 'F' THEN 1 ELSE 0 END) / NULLIF(SUM(CASE WHEN U.SEX = 'M' THEN 1 ELSE 0 END), 0), 2) AS RATIO_F_G " +
		        	    "FROM STUDENT ST " +
		        	    "INNER JOIN SENROLLMENT SE ON ST.STUDENT_ID = SE.STUDENT_ID AND ST.STATUS != 0 " +
		        	    "INNER JOIN CLASS CL ON SE.CLASS_ID = CL.CLASS_ID " +
		        	    "INNER JOIN USERS U ON ST.USER_ID = U.USER_ID " +
		        	    "INNER JOIN SCHOOLYEAR SY ON SE.SCHOOLYEAR_ID = SY.SCHOOLYEAR_ID " +
		        	    "WHERE SY.SCHOOLYEAR_ID = ? " +
		        	    "GROUP BY CL.CLASS_ID, CL.NAME " +
		        	    "ORDER BY CL.CLASS_ID";

		        Query query = session.createSQLQuery(sql);
		        query.setParameter(0, schoolYearId);

		        List<Object[]> results = query.list();

		        int totalEtudiants = 0;
		        int totalFilles = 0;
		        int totalGarcons = 0;

		        for (Object[] row : results) {
		            Long classId = ((Number) row[0]).longValue();

		            FiliereInfos info = new FiliereInfos();
		            info.setClasse((String) row[1]);
		            info.setTotalEtudiants(row[2] != null ? ((Number) row[2]).intValue() : 0);
		            info.setNbreFilles(row[3] != null ? ((Number) row[3]).intValue() : 0);
		            info.setNbreGarcons(row[4] != null ? ((Number) row[4]).intValue() : 0);
		            info.setPourcentageFilles(row[5] != null ? ((Number) row[5]).doubleValue() : 0.0);
		            info.setPourcentageGarcons(row[6] != null ? ((Number) row[6]).doubleValue() : 0.0);
		            info.setRatioFillesGarcons(row[7] != null ? ((Number) row[7]).doubleValue() : 0.0);

		            totalEtudiants += info.getTotalEtudiants();
		            totalFilles += info.getNbreFilles();
		            totalGarcons += info.getNbreGarcons();

		          
		            CountryStats countryStats = getCountriesStat(classId, schoolYearId);
		            info.setCountryStats(countryStats);

		            allFiliereInfos.add(info);
		        }

		        
		        TotauxInfos totaux = new TotauxInfos();

		        double pourcentageFilles = totalEtudiants > 0
		                ? Math.round((totalFilles * 100.0 / totalEtudiants) * 100.0) / 100.0
		                : 0.0;

		        double pourcentageGarcons = totalEtudiants > 0
		                ? Math.round((totalGarcons * 100.0 / totalEtudiants) * 100.0) / 100.0
		                : 0.0;

		        double ratio = totalGarcons > 0
		                ? Math.round(((double) totalFilles / totalGarcons) * 100.0) / 100.0
		                : 0.0;

		        totaux.setTotalEtudiants(totalEtudiants);
		        totaux.setTotalFilles(totalFilles);
		        totaux.setTotalGarcons(totalGarcons);
		        totaux.setTotalPourcentageFilles(pourcentageFilles);
		        totaux.setTotalPourcentageGarcons(pourcentageGarcons);
		        totaux.setTotalRatioFillesGarcons(ratio);

		        filiereStat.setListFiliereInfos(allFiliereInfos);
		        filiereStat.setTotauxInfos(totaux);

		    } finally {
		        if (session != null && session.isOpen()) {
		            session.close();
		        }
		    }

		    return filiereStat;
		}
	  
	  
	  public FiliereStats getGlobalFilieresStat() {
		    FiliereStats filiereStat = new FiliereStats();
		    List<FiliereInfos> allFiliereInfos = new ArrayList<>();

		    Session session = null;

		    try {
		        session = getHibernateTemplate().getSessionFactory().openSession();

		        String sql = 
		            "SELECT " +
		            "CL.CLASS_ID, " +
		            "CL.NAME AS CLASS_NAME, " +
		            "COUNT(*) AS TOTAL_ETUDIANTS, " +
		            "SUM(CASE WHEN U.SEX = 'F' THEN 1 ELSE 0 END) AS TOTAL_FILLES, " +
		            "SUM(CASE WHEN U.SEX = 'M' THEN 1 ELSE 0 END) AS TOTAL_GARCONS, " +
		            "ROUND(SUM(CASE WHEN U.SEX = 'F' THEN 1 ELSE 0 END) * 100.0 / COUNT(*), 2) AS POURCENTAGE_FILLES, " +
		            "ROUND(SUM(CASE WHEN U.SEX = 'M' THEN 1 ELSE 0 END) * 100.0 / COUNT(*), 2) AS POURCENTAGE_GARCONS, " +
		            "ROUND(SUM(CASE WHEN U.SEX = 'F' THEN 1 ELSE 0 END) / NULLIF(SUM(CASE WHEN U.SEX = 'M' THEN 1 ELSE 0 END), 0), 2) AS RATIO_F_G " +
		            "FROM STUDENT ST " +
		            "INNER JOIN SENROLLMENT SE ON ST.STUDENT_ID = SE.STUDENT_ID AND ST.STATUS != 0 " +
		            "INNER JOIN CLASS CL ON SE.CLASS_ID = CL.CLASS_ID " +
		            "INNER JOIN USERS U ON ST.USER_ID = U.USER_ID " +
		            "INNER JOIN SCHOOLYEAR SY ON SE.SCHOOLYEAR_ID = SY.SCHOOLYEAR_ID " +
		            "GROUP BY CL.CLASS_ID, CL.NAME " +
		            "ORDER BY CL.CLASS_ID";

		        Query query = session.createSQLQuery(sql);
		       

		        List<Object[]> results = query.list();

		        int totalEtudiants = 0;
		        int totalFilles = 0;
		        int totalGarcons = 0;

		        for (Object[] row : results) {
		            Long classId = ((Number) row[0]).longValue();

		            FiliereInfos info = new FiliereInfos();
		            info.setClasse((String) row[1]);
		            info.setTotalEtudiants(row[2] != null ? ((Number) row[2]).intValue() : 0);
		            info.setNbreFilles(row[3] != null ? ((Number) row[3]).intValue() : 0);
		            info.setNbreGarcons(row[4] != null ? ((Number) row[4]).intValue() : 0);
		            info.setPourcentageFilles(row[5] != null ? ((Number) row[5]).doubleValue() : 0.0);
		            info.setPourcentageGarcons(row[6] != null ? ((Number) row[6]).doubleValue() : 0.0);
		            info.setRatioFillesGarcons(row[7] != null ? ((Number) row[7]).doubleValue() : 0.0);

		            totalEtudiants += info.getTotalEtudiants();
		            totalFilles += info.getNbreFilles();
		            totalGarcons += info.getNbreGarcons();

		          
		            CountryStats countryStats = getGlobalCountriesStat(classId);
		            info.setCountryStats(countryStats);

		            allFiliereInfos.add(info);
		        }

		        
		        TotauxInfos totaux = new TotauxInfos();

		        double pourcentageFilles = totalEtudiants > 0
		                ? Math.round((totalFilles * 100.0 / totalEtudiants) * 100.0) / 100.0
		                : 0.0;

		        double pourcentageGarcons = totalEtudiants > 0
		                ? Math.round((totalGarcons * 100.0 / totalEtudiants) * 100.0) / 100.0
		                : 0.0;

		        double ratio = totalGarcons > 0
		                ? Math.round(((double) totalFilles / totalGarcons) * 100.0) / 100.0
		                : 0.0;

		        totaux.setTotalEtudiants(totalEtudiants);
		        totaux.setTotalFilles(totalFilles);
		        totaux.setTotalGarcons(totalGarcons);
		        totaux.setTotalPourcentageFilles(pourcentageFilles);
		        totaux.setTotalPourcentageGarcons(pourcentageGarcons);
		        totaux.setTotalRatioFillesGarcons(ratio);

		        filiereStat.setListFiliereInfos(allFiliereInfos);
		        filiereStat.setTotauxInfos(totaux);

		    } finally {
		        if (session != null && session.isOpen()) {
		            session.close();
		        }
		    }

		    return filiereStat;
		}

	  
	  public CountryStats getCountriesStat(Long schoolYearId) {
		    CountryStats countryStats = new CountryStats();
		    List<CountryInfos> allCountryInfos = new ArrayList<>();

		    Session session = null;

		    try {
		        session = getHibernateTemplate().getSessionFactory().openSession();

		        String sql =
		        	    "SELECT " +
		        	    "  COALESCE(CT1.NAME, CT2.NAME, 'Non Renseigné') AS PAYS, " +
		        	    "  COUNT(*) AS TOTAL_ETUDIANTS, " +
		        	    "  SUM(CASE WHEN U.SEX = 'F' THEN 1 ELSE 0 END) AS TOTAL_FILLES, " +
		        	    "  SUM(CASE WHEN U.SEX = 'M' THEN 1 ELSE 0 END) AS TOTAL_GARCONS " +
		        	    "FROM STUDENT ST " +
		        	    "INNER JOIN SENROLLMENT SE ON ST.STUDENT_ID = SE.STUDENT_ID AND ST.STATUS != 0 " +
		        	    "INNER JOIN USERS U ON ST.USER_ID = U.USER_ID " +
		        	    "LEFT JOIN COUNTRY CT1 ON CT1.COUNTRY_ID = U.COUNTRY_ORIGIN " +
		        	    "LEFT JOIN COUNTRY CT2 ON CT2.COUNTRY_ID = U.NATIONALITY " +
		        	    "INNER JOIN SCHOOLYEAR SY ON SE.SCHOOLYEAR_ID = SY.SCHOOLYEAR_ID " +
		        	    "WHERE SY.SCHOOLYEAR_ID = ? " +
		        	    "GROUP BY PAYS " + 
		        	    "ORDER BY " +
		        	    "  CASE WHEN PAYS = 'Non Renseigné' THEN 1 ELSE 0 END, " + 
		        	    "  TOTAL_ETUDIANTS DESC";

		        Query query = session.createSQLQuery(sql);
		        query.setParameter(0, schoolYearId);

		        List<Object[]> results = query.list();

		       
		        int totalEtudiants = 0;
		        int totalFilles = 0;
		        int totalGarcons = 0;

		        for (Object[] row : results) {
		            totalEtudiants += row[1] != null ? ((Number) row[1]).intValue() : 0;
		            totalFilles += row[2] != null ? ((Number) row[2]).intValue() : 0;
		            totalGarcons += row[3] != null ? ((Number) row[3]).intValue() : 0;
		        }

		     
		        for (Object[] row : results) {
		            CountryInfos info = new CountryInfos();

		            String pays = (String) row[0];
		            int etudiantsPays = row[1] != null ? ((Number) row[1]).intValue() : 0;
		            int fillesPays = row[2] != null ? ((Number) row[2]).intValue() : 0;
		            int garconsPays = row[3] != null ? ((Number) row[3]).intValue() : 0;

		           
		            double pourcentageTotal = totalEtudiants > 0
		                    ? Math.round((etudiantsPays * 10000.0 / totalEtudiants)) / 100.0
		                    : 0.0;

		            
		            double pourcentageFilles = totalFilles > 0
		                    ? Math.round((fillesPays * 10000.0 / totalEtudiants)) / 100.0
		                    : 0.0;

		           
		            double pourcentageGarcons = totalGarcons > 0
		                    ? Math.round((garconsPays * 10000.0 / totalEtudiants)) / 100.0
		                    : 0.0;

		          
		            info.setPays(pays);
		            info.setTotalEtudiants(etudiantsPays);
		            info.setNbreFilles(fillesPays);
		            info.setNbreGarcons(garconsPays);
		            info.setPourcentageFilles(pourcentageFilles);
		            info.setPourcentageGarcons(pourcentageGarcons);
		            info.setPourcentageTotal(pourcentageTotal);

		            allCountryInfos.add(info);
		        }

		        
		        TotauxInfos totaux = new TotauxInfos();

		        double pourcentageFillesGlobal = totalEtudiants > 0
		                ? Math.round((totalFilles * 10000.0 / totalEtudiants)) / 100.0
		                : 0.0;

		        double pourcentageGarconsGlobal = totalEtudiants > 0
		                ? Math.round((totalGarcons * 10000.0 / totalEtudiants)) / 100.0
		                : 0.0;

		        totaux.setTotalEtudiants(totalEtudiants);
		        totaux.setTotalFilles(totalFilles);
		        totaux.setTotalGarcons(totalGarcons);
		        totaux.setTotalPourcentageFilles(pourcentageFillesGlobal);
		        totaux.setTotalPourcentageGarcons(pourcentageGarconsGlobal);
		        totaux.setTotalPourcentageEtudiants(100.0); 

		        
		        countryStats.setListCountryInfos(allCountryInfos);
		        countryStats.setTotauxInfos(totaux);

		    } finally {
		        if (session != null && session.isOpen()) {
		            session.close();
		        }
		    }

		    return countryStats;
		}
	  
	  public CountryStats getCountriesStat(Long classId, Long schoolYearId) {
		    CountryStats countryStats = new CountryStats();
		    List<CountryInfos> allCountryInfos = new ArrayList<>();

		    Session session = null;

		    try {
		        session = getHibernateTemplate().getSessionFactory().openSession();
		        
		        String sql =
		        	    "SELECT " +
		        	    "  COALESCE(CT1.NAME, CT2.NAME, 'Non Renseigné') AS PAYS, " +
		        	    "  COUNT(*) AS TOTAL_ETUDIANTS, " +
		        	    "  SUM(CASE WHEN U.SEX = 'F' THEN 1 ELSE 0 END) AS TOTAL_FILLES, " +
		        	    "  SUM(CASE WHEN U.SEX = 'M' THEN 1 ELSE 0 END) AS TOTAL_GARCONS " +
		        	    "FROM STUDENT ST " +
		        	    "INNER JOIN SENROLLMENT SE ON ST.STUDENT_ID = SE.STUDENT_ID AND ST.STATUS != 0 " +
		        	    "INNER JOIN CLASS CL ON SE.CLASS_ID = CL.CLASS_ID " +
		        	    "INNER JOIN USERS U ON ST.USER_ID = U.USER_ID " +
		        	    "LEFT JOIN COUNTRY CT1 ON CT1.COUNTRY_ID = U.COUNTRY_ORIGIN " +
		        	    "LEFT JOIN COUNTRY CT2 ON CT2.COUNTRY_ID = U.NATIONALITY " +
		        	    "INNER JOIN SCHOOLYEAR SY ON SE.SCHOOLYEAR_ID = SY.SCHOOLYEAR_ID " +
		        	    "WHERE SY.SCHOOLYEAR_ID = ? AND CL.CLASS_ID = ? " +
		        	    "GROUP BY PAYS " +
		        	    "ORDER BY " +
		        	    "  CASE WHEN PAYS = 'Non Renseigné' THEN 1 ELSE 0 END, " + 
		        	    "  TOTAL_ETUDIANTS DESC";


		        Query query = session.createSQLQuery(sql);
		        query.setParameter(0, schoolYearId);
		        query.setParameter(1, classId);

		        List<Object[]> results = query.list();

		     
		        int totalEtudiants = 0;
		        int totalFilles = 0;
		        int totalGarcons = 0;

		        for (Object[] row : results) {
		            totalEtudiants += row[1] != null ? ((Number) row[1]).intValue() : 0;
		            totalFilles += row[2] != null ? ((Number) row[2]).intValue() : 0;
		            totalGarcons += row[3] != null ? ((Number) row[3]).intValue() : 0;
		        }

		       
		        for (Object[] row : results) {
		            CountryInfos info = new CountryInfos();

		            String pays = (String) row[0];
		            int etudiantsPays = row[1] != null ? ((Number) row[1]).intValue() : 0;
		            int fillesPays = row[2] != null ? ((Number) row[2]).intValue() : 0;
		            int garconsPays = row[3] != null ? ((Number) row[3]).intValue() : 0;

		          
		            double pourcentageTotal = totalEtudiants > 0
		                    ? Math.round((etudiantsPays * 10000.0 / totalEtudiants)) / 100.0
		                    : 0.0;

		          
		            double pourcentageFilles = totalFilles > 0
		                    ? Math.round((fillesPays * 10000.0 / totalEtudiants)) / 100.0
		                    : 0.0;

		            
		            double pourcentageGarcons = totalGarcons > 0
		                    ? Math.round((garconsPays * 10000.0 / totalEtudiants)) / 100.0
		                    : 0.0;

		            info.setPays(pays);
		            info.setTotalEtudiants(etudiantsPays);
		            info.setNbreFilles(fillesPays);
		            info.setNbreGarcons(garconsPays);
		            info.setPourcentageFilles(pourcentageFilles);
		            info.setPourcentageGarcons(pourcentageGarcons);
		            info.setPourcentageTotal(pourcentageTotal);

		            allCountryInfos.add(info);
		        }

		        
		        TotauxInfos totaux = new TotauxInfos();

		        double pourcentageFillesGlobal = totalEtudiants > 0
		                ? Math.round((totalFilles * 10000.0 / totalEtudiants)) / 100.0
		                : 0.0;

		        double pourcentageGarconsGlobal = totalEtudiants > 0
		                ? Math.round((totalGarcons * 10000.0 / totalEtudiants)) / 100.0
		                : 0.0;

		        totaux.setTotalEtudiants(totalEtudiants);
		        totaux.setTotalFilles(totalFilles);
		        totaux.setTotalGarcons(totalGarcons);
		        totaux.setTotalPourcentageFilles(pourcentageFillesGlobal);
		        totaux.setTotalPourcentageGarcons(pourcentageGarconsGlobal);
		        totaux.setTotalPourcentageEtudiants(100.0); 

		       
		        countryStats.setListCountryInfos(allCountryInfos);
		        countryStats.setTotauxInfos(totaux);

		    } finally {
		        if (session != null && session.isOpen()) {
		            session.close();
		        }
		    }

		    return countryStats;
		}
	  
	  
	  public CountryStats getGlobalCountriesStat(Long classId) {
		    CountryStats countryStats = new CountryStats();
		    List<CountryInfos> allCountryInfos = new ArrayList<>();

		    Session session = null;

		    try {
		        session = getHibernateTemplate().getSessionFactory().openSession();

		     	     String sql =
		        	    "SELECT " +
		        	    "  COALESCE(CT1.NAME, CT2.NAME, 'Non Renseigné') AS PAYS, " +
		        	    "  COUNT(*) AS TOTAL_ETUDIANTS, " +
		        	    "  SUM(CASE WHEN U.SEX = 'F' THEN 1 ELSE 0 END) AS TOTAL_FILLES, " +
		        	    "  SUM(CASE WHEN U.SEX = 'M' THEN 1 ELSE 0 END) AS TOTAL_GARCONS " +
		        	    "FROM STUDENT ST " +
		        	    "INNER JOIN SENROLLMENT SE ON ST.STUDENT_ID = SE.STUDENT_ID AND ST.STATUS != 0 " +
		        	    "INNER JOIN CLASS CL ON SE.CLASS_ID = CL.CLASS_ID " +
		        	    "INNER JOIN USERS U ON ST.USER_ID = U.USER_ID " +
		        	    "LEFT JOIN COUNTRY CT1 ON CT1.COUNTRY_ID = U.COUNTRY_ORIGIN " +
		        	    "LEFT JOIN COUNTRY CT2 ON CT2.COUNTRY_ID = U.NATIONALITY " +
		        	    "INNER JOIN SCHOOLYEAR SY ON SE.SCHOOLYEAR_ID = SY.SCHOOLYEAR_ID " +
		        	    "WHERE CL.CLASS_ID = ? " +
		        	    "GROUP BY PAYS " + 
		        	    "ORDER BY " +
		        	    "  CASE WHEN PAYS = 'Non Renseigné' THEN 1 ELSE 0 END, " + 
		        	    "  TOTAL_ETUDIANTS DESC";

		        
		        Query query = session.createSQLQuery(sql);
		        
		        query.setParameter(0, classId);

		        List<Object[]> results = query.list();

		     
		        int totalEtudiants = 0;
		        int totalFilles = 0;
		        int totalGarcons = 0;

		        for (Object[] row : results) {
		            totalEtudiants += row[1] != null ? ((Number) row[1]).intValue() : 0;
		            totalFilles += row[2] != null ? ((Number) row[2]).intValue() : 0;
		            totalGarcons += row[3] != null ? ((Number) row[3]).intValue() : 0;
		        }

		       
		        for (Object[] row : results) {
		            CountryInfos info = new CountryInfos();

		            String pays = (String) row[0];
		            int etudiantsPays = row[1] != null ? ((Number) row[1]).intValue() : 0;
		            int fillesPays = row[2] != null ? ((Number) row[2]).intValue() : 0;
		            int garconsPays = row[3] != null ? ((Number) row[3]).intValue() : 0;

		          
		            double pourcentageTotal = totalEtudiants > 0
		                    ? Math.round((etudiantsPays * 10000.0 / totalEtudiants)) / 100.0
		                    : 0.0;

		          
		            double pourcentageFilles = totalFilles > 0
		                    ? Math.round((fillesPays * 10000.0 / totalEtudiants)) / 100.0
		                    : 0.0;

		            
		            double pourcentageGarcons = totalGarcons > 0
		                    ? Math.round((garconsPays * 10000.0 / totalEtudiants)) / 100.0
		                    : 0.0;

		            info.setPays(pays);
		            info.setTotalEtudiants(etudiantsPays);
		            info.setNbreFilles(fillesPays);
		            info.setNbreGarcons(garconsPays);
		            info.setPourcentageFilles(pourcentageFilles);
		            info.setPourcentageGarcons(pourcentageGarcons);
		            info.setPourcentageTotal(pourcentageTotal);

		            allCountryInfos.add(info);
		        }

		        
		        TotauxInfos totaux = new TotauxInfos();

		        double pourcentageFillesGlobal = totalEtudiants > 0
		                ? Math.round((totalFilles * 10000.0 / totalEtudiants)) / 100.0
		                : 0.0;

		        double pourcentageGarconsGlobal = totalEtudiants > 0
		                ? Math.round((totalGarcons * 10000.0 / totalEtudiants)) / 100.0
		                : 0.0;

		        totaux.setTotalEtudiants(totalEtudiants);
		        totaux.setTotalFilles(totalFilles);
		        totaux.setTotalGarcons(totalGarcons);
		        totaux.setTotalPourcentageFilles(pourcentageFillesGlobal);
		        totaux.setTotalPourcentageGarcons(pourcentageGarconsGlobal);
		        totaux.setTotalPourcentageEtudiants(100.0); 

		       
		        countryStats.setListCountryInfos(allCountryInfos);
		        countryStats.setTotauxInfos(totaux);

		    } finally {
		        if (session != null && session.isOpen()) {
		            session.close();
		        }
		    }

		    return countryStats;
		}
	  

	  public List<StudentAttendanceResponse> getStudentAttendanceWithCourses(AnyVO any) {
	      List<StudentAttendanceResponse> responseList = new ArrayList<>();
	      if (any == null || any.getString1() == null || any.getString2() == null || any.getDate1() == null) {
	          System.out.println("Paramètres insuffisants pour getStudentAttendanceWithCourses");
	          return responseList;
	      }

	      String className = any.getString2();
	      String schoolYearName = any.getString1();
	      Date targetDate = any.getDate1();
	      Long statusFilter = any.getStatus1(); // 0=tous, 1=présent/en retard, 2=absent/pas de cours

	      String[] days = {"DIMANCHE","LUNDI","MARDI","MERCREDI","JEUDI","VENDREDI","SAMEDI"};
	      Calendar cal = Calendar.getInstance();
	      cal.setTime(targetDate);
	      String dayName = days[cal.get(Calendar.DAY_OF_WEEK) - 1];

	      Session session = null;
	      try {
	          session = getHibernateTemplate().getSessionFactory().openSession();

	          String sql = 
	              "SELECT ST.MATRICULE, CONCAT_WS(' ', U.LAST_NAME, U.FIRST_NAME, U.MIDDLE_NAME) AS NOM, " +
	              "U.SEX, U.PHONE, CL.CLASS_ID, SY.SCHOOLYEAR_ID, C.COURSE_ID, SU.NAME AS SUBJECT, " +
	              "W.NAME AS WEEKDAY, TP.BEGIN_HOUR, TP.BEGIN_MINUTE, TP.END_HOUR, TP.END_MINUTE, " +
	              "ci_choice.CI, ci_choice.CO, U.USER_ID, CL.NAME AS CLASS_NAME, SY.NAME AS SCHOOL_YEAR " +
	              "FROM STUDENT ST " +
	              "JOIN SENROLLMENT SE ON ST.STUDENT_ID = SE.STUDENT_ID " +
	              "JOIN CLASS CL ON SE.CLASS_ID = CL.CLASS_ID " +
	              "JOIN USERS U ON ST.USER_ID = U.USER_ID " +
	              "JOIN SCHOOLYEAR SY ON SE.SCHOOLYEAR_ID = SY.SCHOOLYEAR_ID " +
	              "JOIN COURSE C ON C.CLASS_ID = CL.CLASS_ID AND C.SCHOOLYEAR_ID = SY.SCHOOLYEAR_ID " +
	              "JOIN TIMETABLE TT ON C.COURSE_ID = TT.COURSE_ID " +
	              "JOIN WEEKDAY W ON TT.WEEKDAY_ID = W.WEEKDAY_ID " +
	              "JOIN TIME_PERIOD TP ON TT.TIME_PERIOD_ID = TP.TIME_PERIOD_ID " +
	              "JOIN SUBJECT SU ON C.SUBJECT_ID = SU.SUBJECT_ID " +
	              "LEFT JOIN LATERAL ( " +
	              "  SELECT c.CI, c.CO FROM CICO c " +
	              "  WHERE c.USER_ID = U.USER_ID AND DATE(c.CI) = :targetDate AND c.CI IS NOT NULL " +
	              "  ORDER BY ABS(TIME_TO_SEC(TIMEDIFF(TIME(c.CI), MAKETIME(TP.BEGIN_HOUR, TP.BEGIN_MINUTE,0)))) ASC, TIME(c.CI) ASC " +
	              "  LIMIT 1 " +
	              ") ci_choice ON TRUE " +
	              "WHERE CL.NAME = :className AND SY.NAME = :schoolYearName " +
	              "AND :targetDate BETWEEN C.BEGIN_DATE AND C.END_DATE " +
	              "AND LOWER(W.NAME) = LOWER(:dayName) " +
	              "AND ST.STATUS != 0 AND U.STATUS = 1 " +
	              "ORDER BY U.LAST_NAME, SU.NAME";

	          Query query = session.createSQLQuery(sql);
	          query.setParameter("targetDate", targetDate);
	          query.setParameter("className", className);
	          query.setParameter("schoolYearName", schoolYearName);
	          query.setParameter("dayName", dayName);

	          List<Object[]> rows = query.list();
	          Map<Long, StudentAttendanceResponse> studentMap = new LinkedHashMap<>();

	          for (Object[] row : rows) {
	              Long userId = ((Number) row[15]).longValue();
	              StudentAttendanceResponse sar = studentMap.get(userId);
	              if (sar == null) {
	                  sar = new StudentAttendanceResponse();
	                  AnyVO studentVo = new AnyVO();
	                  studentVo.setId1(userId);
	                  studentVo.setString1(String.valueOf(row[0])); // Matricule
	                  studentVo.setString2(String.valueOf(row[1])); // Nom complet
	                  studentVo.setString4(String.valueOf(row[2])); // Sexe
	                  studentVo.setString6(String.valueOf(row[3])); // Phone
	                  studentVo.setString5(String.valueOf(row[16])); // Classe
	                  studentVo.setString7(String.valueOf(row[17])); // Année scolaire
	                  sar.setStudent(studentVo);
	                  sar.setCourses(new ArrayList<>());
	                  studentMap.put(userId, sar);
	              }

	              AnyVO courseVo = new AnyVO();
	              courseVo.setId1(((Number) row[6]).longValue()); // COURSE_ID
	              courseVo.setString1(String.valueOf(row[7])); // SUBJECT
	              courseVo.setString3(String.valueOf(row[8])); // JOUR
	              courseVo.setString4(row[9] + "h" + row[10] + " - " + row[11] + "h" + row[12]); // Horaire

	              Timestamp ci = (Timestamp) row[13];
	              Timestamp co = (Timestamp) row[14];
	              LocalTime beginTime = LocalTime.of(((Number) row[9]).intValue(), ((Number) row[10]).intValue());
	              LocalTime endTime = LocalTime.of(((Number) row[11]).intValue(), ((Number) row[12]).intValue());

	              String statut;
	              if (ci == null || co == null || ci.toLocalDateTime().toLocalTime().isAfter(endTime)) {
	                  statut = "Absent";
	              } else if (!ci.toLocalDateTime().toLocalTime().isAfter(beginTime)) {
	                  statut = "À l’heure";
	              } else {
	                  statut = "En retard";
	              }

	              courseVo.setString5(statut);
	              sar.getCourses().add(courseVo);
	          }

	          // Calcul statut global de l’étudiant et filtrage
	          for (StudentAttendanceResponse sar : studentMap.values()) {
	              String studentStatus = "Pas de cours";
	              List<AnyVO> courses = sar.getCourses();
	              if (!courses.isEmpty()) {
	                  boolean hasPresentOrLate = courses.stream().anyMatch(c -> "À l’heure".equals(c.getString5()) || "En retard".equals(c.getString5()));
	                  boolean allAbsent = courses.stream().allMatch(c -> "Absent".equals(c.getString5()));
	                  if (hasPresentOrLate) studentStatus = "Présent";
	                  else if (allAbsent) studentStatus = "Absent";
	              }
	              sar.getStudent().setString8(studentStatus);

	              if (statusFilter != null && statusFilter != 0) {
	                  boolean keep = false;
	                  if (statusFilter == 1 && ("Présent".equals(studentStatus) || "En retard".equals(studentStatus))) keep = true;
	                  if (statusFilter == 2 && ("Absent".equals(studentStatus) || "Pas de cours".equals(studentStatus))) keep = true;
	                  if (!keep) continue;
	              }
	              responseList.add(sar);
	          }

	      } catch (Exception e) {
	          e.printStackTrace();
	      } finally {
	          if (session != null && session.isOpen()) session.close();
	      }

	      return responseList;
	  }





}
