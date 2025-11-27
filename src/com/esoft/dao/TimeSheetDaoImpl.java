package com.esoft.dao;

import java.math.BigInteger;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.time.DayOfWeek;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.orm.hibernate5.support.HibernateDaoSupport;
import org.springframework.stereotype.Repository;

import com.esoft.model.BaseEntity;
import com.esoft.model.Cico;
import com.esoft.model.Course;
import com.esoft.model.Student;
import com.esoft.model.StudentCourse;
import com.esoft.model.Teacher;
import com.esoft.model.TimeSheetEntry;
import com.esoft.model.TimeSheetEntryDetail;
import com.esoft.model.TimeSheetEntryType;
import com.esoft.model.TimeSheetHourType;
import com.esoft.model.TimeSheetPeriod;
import com.esoft.model.TimeSheetStatus;
import com.esoft.model.User;
import com.esoft.vo.CourseVO;
import com.esoft.vo.TimeSheetEntryDto;

@Repository("timeSheetDao")
@Scope("singleton")
public class TimeSheetDaoImpl extends HibernateDaoSupport implements TimeSheetDao {

	@Autowired
	private NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	@Autowired
	public TimeSheetDaoImpl(SessionFactory sessionFactory) {
		setSessionFactory(sessionFactory);
	}

	public TimeSheetDaoImpl() {

	}

	public List<TimeSheetEntry> getTimeSheetEntries(Long teacherId, Long timeSheetEntryId) {

		SqlParameterSource namedParameters = null;

		String sql = "SELECT TSE.TIME_SHEET_ENTRY_ID, TSE.COMMENTS, TSE.HOURS, TSE.TIME_SHEET_STATUS_ID, TSS.NAME STATUS, "
				+ "TSP.TIME_SHEET_PERIOD_ID, TSP.START_DATE, TSP.END_DATE, :teacherId AS TEACHER_ID, TSE.APPROVER_ID, "
				+ "U.FIRST_NAME AS APP_FIRST_NAME, U.LAST_NAME AS APP_LAST_NAME, U.MIDDLE_NAME AS APP_MIDDLE_NAME "
				+ "FROM TIME_SHEET_PERIOD TSP "
				+ "LEFT OUTER JOIN TIME_SHEET_ENTRY TSE ON TSP.TIME_SHEET_PERIOD_ID = TSE.TIME_SHEET_PERIOD_ID AND TSE.TEACHER_ID = :teacherId "
				+ "LEFT OUTER JOIN TIME_SHEET_STATUS TSS ON TSE.TIME_SHEET_STATUS_ID = TSS.TIME_SHEET_STATUS_ID "
				+ "LEFT OUTER JOIN USERS U ON TSE.APPROVER_ID = U.USER_ID ";
		if (timeSheetEntryId == null) {
			sql += "WHERE START_DATE >= DATE_ADD(SYSDATE(), INTERVAL -6 MONTH) " + "ORDER BY TSP.START_DATE DESC";
			namedParameters = new MapSqlParameterSource("teacherId", teacherId);
		} else {
			sql += "WHERE TSE.TIME_SHEET_ENTRY_ID = :timeSheetEntryId";
			namedParameters = new MapSqlParameterSource("teacherId", teacherId).addValue("timeSheetEntryId",
					timeSheetEntryId);
		}

		List<TimeSheetEntry> timeSheetEntries = this.namedParameterJdbcTemplate.query(sql, namedParameters,
				new TimeSheetEntryRowMapper());

		return timeSheetEntries;
	}

	@Override
	public List<TimeSheetEntry> getCourseTimeSheetEntries(Long courseId, Long timeSheetEntryId) {
		SqlParameterSource namedParameters = null;
        
		String sql = "SELECT TSE.TIME_SHEET_ENTRY_ID, TSE.COMMENTS, TSE.HOURS, TSE.TIME_SHEET_STATUS_ID, TSS.NAME STATUS, "
				+ "TSE.TIME_SHEET_STATUS_DCMC_ID, TSE.TIME_SHEET_STATUS_SG_ID, "
				+ "TSS_DCMC.NAME STATUS_DCMC,TSS_SG.NAME STATUS_SG,"
				+ "TSP.TIME_SHEET_PERIOD_ID, TSP.START_DATE, TSP.END_DATE, :courseId AS COURSE_ID, TSE.APPROVER_ID, "
				+ "U.FIRST_NAME AS APP_FIRST_NAME, U.LAST_NAME AS APP_LAST_NAME, U.MIDDLE_NAME AS APP_MIDDLE_NAME "
				+ ", TSE.TIME_SHEET_STATUS_DCMC_ID, TSE.TIME_SHEET_STATUS_SG_ID,"
				+ "TSE.APPROVER_DCMC_ID, TSE.APPROVER_SG_ID, "
				+ "U_DCMC.FIRST_NAME AS APP_FIRST_NAME_DCMC, U_DCMC.LAST_NAME AS APP_LAST_NAME_DCMC, U_DCMC.MIDDLE_NAME AS APP_MIDDLE_NAME_DCMC ,"
				+ "U_SG.FIRST_NAME AS APP_FIRST_NAME_SG, U_SG.LAST_NAME AS APP_LAST_NAME_SG, U_SG.MIDDLE_NAME AS APP_MIDDLE_NAME_SG "
				+ "FROM TIME_SHEET_PERIOD TSP "
				+ "LEFT OUTER JOIN TIME_SHEET_ENTRY TSE ON TSP.TIME_SHEET_PERIOD_ID = TSE.TIME_SHEET_PERIOD_ID AND TSE.COURSE_ID = :courseId "
				+ "LEFT OUTER JOIN TIME_SHEET_STATUS TSS ON TSE.TIME_SHEET_STATUS_ID = TSS.TIME_SHEET_STATUS_ID "
				+ "LEFT OUTER JOIN TIME_SHEET_STATUS TSS_DCMC ON TSE.TIME_SHEET_STATUS_DCMC_ID = TSS_DCMC.TIME_SHEET_STATUS_ID "
				+ "LEFT OUTER JOIN TIME_SHEET_STATUS TSS_SG ON TSE.TIME_SHEET_STATUS_SG_ID = TSS_SG.TIME_SHEET_STATUS_ID "
				+ "LEFT OUTER JOIN USERS U ON TSE.APPROVER_ID = U.USER_ID "
				+ "LEFT OUTER JOIN USERS U_DCMC ON TSE.APPROVER_DCMC_ID = U_DCMC.USER_ID "
				+ "LEFT OUTER JOIN USERS U_SG ON TSE.APPROVER_SG_ID = U_SG.USER_ID ";
		if (timeSheetEntryId == null) {
			//sql += "WHERE START_DATE >= DATE_ADD(SYSDATE(), INTERVAL -6 MONTH) " + "ORDER BY TSP.START_DATE DESC";
			sql += "ORDER BY TSP.START_DATE DESC";
			namedParameters = new MapSqlParameterSource("courseId", courseId);
		} else {
			sql += "WHERE TSE.TIME_SHEET_ENTRY_ID = :timeSheetEntryId";
			namedParameters = new MapSqlParameterSource("courseId", courseId).addValue("timeSheetEntryId",
					timeSheetEntryId);
		}

		List<TimeSheetEntry> timeSheetEntries = this.namedParameterJdbcTemplate.query(sql, namedParameters,
				new TimeSheetEntryCourseRowMapper());

		return timeSheetEntries;
	}

	public TimeSheetEntry getTimeSheetEntry(Long teacherId, Long timeSheetPeriodId) {

		DetachedCriteria crit = DetachedCriteria.forClass(TimeSheetEntry.class);
		crit.add(Restrictions.eq("teacher.id", teacherId));
		crit.add(Restrictions.eq("timeSheetPeriod.id", timeSheetPeriodId));

		List l = getHibernateTemplate().findByCriteria(crit);

		if (l.size() > 0)
			return (TimeSheetEntry) l.get(0);

		return null;
	}

	public TimeSheetEntry getCourseTimeSheetEntry(Long courseId, Long timeSheetPeriodId) {

		DetachedCriteria crit = DetachedCriteria.forClass(TimeSheetEntry.class);
		crit.add(Restrictions.eq("course.id", courseId));
		crit.add(Restrictions.eq("timeSheetPeriod.id", timeSheetPeriodId));

		List l = getHibernateTemplate().findByCriteria(crit);

		if (l.size() > 0)
			return (TimeSheetEntry) l.get(0);

		return null;
	}
	
	public TimeSheetEntry getOne(Long timeSheetEntryId) {
		try {
			List<TimeSheetEntry> l = (List)getHibernateTemplate().find("select tse from TimeSheetEntry tse where tse.id=?", new Object[] {timeSheetEntryId});
			if(l!=null && !l.isEmpty())
				return l.get(0);
		} catch (Exception e) {
			System.out.println(" TimeSheetEntry getOne erreur "+e.getMessage());
		}
		return null;
	}
	
	public TimeSheetEntryDetail getOneDetail(Long timeSheetEntryDetailId) {
		try {
			List<TimeSheetEntryDetail> l = (List)getHibernateTemplate().find("select tsed from TimeSheetEntryDetail tsed where tsed.id=?", new Object[] {timeSheetEntryDetailId});
			if(l!=null && !l.isEmpty())
				return l.get(0);
		} catch (Exception e) {
			System.out.println(" TimeSheetEntryDetail getOne erreur "+e.getMessage());
		}
		return null;
	}

	public List<TimeSheetEntryDetail> getTimeSheetEntryDetails(Long timeSheetEntryId) {
		String sql = "SELECT TSED.TIME_SHEET_ENTRY_DETAIL_ID, TSED.TIME_SHEET_ENTRY_ID, TSED.TIME_SHEET_ENTRY_TYPE_ID, "
				+ "TSED.TIME_SHEET_HOUR_TYPE_ID, TSED.TIME_SHEET_DATE, TSED.START_TIME, TSED.END_TIME, TSED.HOURS "
				+ "FROM TIME_SHEET_ENTRY_DETAIL TSED " + "WHERE TSED.TIME_SHEET_ENTRY_ID = :timeSheetEntryId ";

		SqlParameterSource namedParameters = new MapSqlParameterSource("timeSheetEntryId", timeSheetEntryId);
		List<TimeSheetEntryDetail> timeSheetEntryDetails = this.namedParameterJdbcTemplate.query(sql, namedParameters,
				new TimeSheetEntryDetailRowMapper());

		return timeSheetEntryDetails;
	}

	public BaseEntity findByDates(Class<? extends BaseEntity> c, Date startDate, Date endDate) {
		BaseEntity entity = null;
		DetachedCriteria crit = DetachedCriteria.forClass(c);
		crit.add(Restrictions.eq("startDate", startDate));
		crit.add(Restrictions.eq("endDate", endDate));

		List l = getHibernateTemplate().findByCriteria(crit);

		if (l.size() > 0)
			return (BaseEntity) l.get(0);

		return null;
	}

	private class TimeSheetEntryDetailRowMapper implements RowMapper<TimeSheetEntryDetail> {

		public TimeSheetEntryDetail mapRow(ResultSet resultSet, int rowNumber) throws SQLException {

			TimeSheetEntryDetail timeSheetEntryDetail = new TimeSheetEntryDetail(
					resultSet.getLong("TIME_SHEET_ENTRY_DETAIL_ID"),
					new TimeSheetEntry(resultSet.getLong("TIME_SHEET_ENTRY_ID")),
					new TimeSheetEntryType(resultSet.getLong("TIME_SHEET_ENTRY_TYPE_ID")),
					new TimeSheetHourType(resultSet.getLong("TIME_SHEET_HOUR_TYPE_ID")),
					resultSet.getDate("TIME_SHEET_DATE"), resultSet.getDouble("HOURS"));

			return timeSheetEntryDetail;
		}
	}

	private class TimeSheetEntryRowMapper implements RowMapper<TimeSheetEntry> {

		public TimeSheetEntry mapRow(ResultSet resultSet, int rowNumber) throws SQLException {

			TimeSheetEntry timeSheetEntry = new TimeSheetEntry(
					resultSet.getLong("TIME_SHEET_ENTRY_ID"),
					new Teacher(resultSet.getLong("TEACHER_ID")),
					new User(resultSet.getLong("APPROVER_ID"), resultSet.getString("APP_FIRST_NAME"),
							resultSet.getString("APP_LAST_NAME"), resultSet.getString("APP_MIDDLE_NAME")),
					new TimeSheetPeriod(resultSet.getLong("TIME_SHEET_PERIOD_ID"), resultSet.getDate("START_DATE"),
							resultSet.getDate("END_DATE")),
					resultSet.getString("COMMENTS"), resultSet.getDouble("HOURS"),
					new TimeSheetStatus(resultSet.getLong("TIME_SHEET_STATUS_ID"), resultSet.getString("STATUS"))
//					new Course(resultSet.getLong("COURSE_ID"))
					);

			return timeSheetEntry;
		}
	}
	
	private class TimeSheetEntryCourseRowMapper implements RowMapper<TimeSheetEntry> {

		public TimeSheetEntry mapRow(ResultSet resultSet, int rowNumber) throws SQLException {

			TimeSheetEntry timeSheetEntry = new TimeSheetEntry(resultSet.getLong("TIME_SHEET_ENTRY_ID"),
					null,
					new User(resultSet.getLong("APPROVER_ID"), resultSet.getString("APP_FIRST_NAME"),
							resultSet.getString("APP_LAST_NAME"), resultSet.getString("APP_MIDDLE_NAME")),
					new User(resultSet.getLong("APPROVER_DCMC_ID"), resultSet.getString("APP_FIRST_NAME_DCMC"),
							resultSet.getString("APP_LAST_NAME_DCMC"), resultSet.getString("APP_MIDDLE_NAME_DCMC")),
					new User(resultSet.getLong("APPROVER_SG_ID"), resultSet.getString("APP_FIRST_NAME_SG"),
							resultSet.getString("APP_LAST_NAME_SG"), resultSet.getString("APP_MIDDLE_NAME_SG")),
					new TimeSheetPeriod(resultSet.getLong("TIME_SHEET_PERIOD_ID"), resultSet.getDate("START_DATE"),
							resultSet.getDate("END_DATE")),
					resultSet.getString("COMMENTS"), resultSet.getDouble("HOURS"),
					new TimeSheetStatus(resultSet.getLong("TIME_SHEET_STATUS_ID"), resultSet.getString("STATUS")),
					new TimeSheetStatus(resultSet.getLong("TIME_SHEET_STATUS_DCMC_ID"), resultSet.getString("STATUS_DCMC")),
					new TimeSheetStatus(resultSet.getLong("TIME_SHEET_STATUS_SG_ID"), resultSet.getString("STATUS_SG")),
					new Course(resultSet.getLong("COURSE_ID")));

			return timeSheetEntry;
		}
	}

	private Long getLongValue(Object in) {
		return in == null ? null : new Long(in.toString());
	}
	
	private Double getDoubleValue(Double in) {
		return in == null ? new Double(0) : in;
	}
	
	public List<TimeSheetEntry> loadTimeSheetEntryToHaveDoVoPreview(Long courseId) {
		Session session = getHibernateTemplate().getSessionFactory().openSession();
		List<TimeSheetEntry> liste = new ArrayList<TimeSheetEntry>();
		String sql = "SELECT TIME_SHEET_ENTRY_ID, HOURS "
				+ "FROM TIME_SHEET_ENTRY TSE "
				+ "WHERE COURSE_ID = ? "
				+ "AND YEAR(NOW()) = YEAR(CREATE_DATE) AND MONTH(NOW()) = MONTH(CREATE_DATE) AND DAY(NOW()) = DAY(CREATE_DATE) ";
		
		Query query = session.createSQLQuery(sql);
		query.setParameter(0, courseId);
		List<Object[]> objects = query.list();
		//System.out.println(getLongValue(objects.get(0)));
		//System.out.println("Avant");
		if(objects.size()==0){
			System.out.println("Aucun enseignant n'a badgé Yoo");
		}
		
		for (Object[] obj : objects) {
//			System.out.println(getLongValue(obj[0]));
//			System.out.println("Apres");
			TimeSheetEntry t = new TimeSheetEntry();
			t.setId(getLongValue(obj[0]));
			liste.add(t);
		}
		session.close();
		return liste;
	}
		
	//get all cours of teacher by cours and time sheet entry detail
	public List<CourseVO> getAllCoursesOfTeacherByCourseAndTimeSheetEntryDetail(Course course, TimeSheetEntryDetail detail) {
		Session session = getHibernateTemplate().getSessionFactory().openSession();
		
		//Search the course
		List<CourseVO> listCourseToDoVo = new ArrayList<>();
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
				+ "WHERE U.USER_ID = ? AND W.NAME = ? AND ? BETWEEN SCY.BEGIN_DATE AND SCY.END_DATE "
				+ "AND ? BETWEEN C.BEGIN_DATE AND C.END_DATE "
				+ "AND ? >= TP.BEGIN_HOUR AND ? <= TP.END_HOUR AND C.SUBJECT_ID = ? "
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
				+ "WHERE U.USER_ID = ? AND W.NAME = ? AND ? BETWEEN SCY.BEGIN_DATE AND SCY.END_DATE "
				+ "AND ? >= TP.BEGIN_HOUR AND ? <= TP.END_HOUR AND YEAR(?) = YEAR(TT.DATE_CATCH_UP_COURSE) "
				+ "AND MONTH(?) = MONTH(TT.DATE_CATCH_UP_COURSE) "
				+ "AND DAY(?) = DAY(TT.DATE_CATCH_UP_COURSE) AND C.SUBJECT_ID = ? "
				+ " )) RSU "
				+ "WHERE RSU.TIME_PERIOD_ID IN ( "
				+ "SELECT TT.TIME_PERIOD_ID "
				+ "   FROM COURSE C "
				+ "    INNER JOIN TEACHER T ON C.TEACHER_ID = T.TEACHER_ID "
				+ "    INNER JOIN USERS U ON T.USER_ID = U.USER_ID "
				+ "   INNER JOIN TIMETABLE TT ON C.COURSE_ID = TT.COURSE_ID "
				+ "    INNER JOIN WEEKDAY W ON TT.WEEKDAY_ID = W.WEEKDAY_ID "
				+ "   INNER JOIN TIME_PERIOD TP ON TT.TIME_PERIOD_ID = TP.TIME_PERIOD_ID "
				+ "    WHERE C.COURSE_ID = ? "
				+ ") "
				+ "ORDER BY RSU.BEGIN_HOUR, RSU.BEGIN_MINUTE ";

		Query queryListCourses = session.createSQLQuery(sqlQuery);
		queryListCourses.setParameter(0, course.getTeacher().getUser().getId());//1
		queryListCourses.setParameter(1, new SimpleDateFormat("EEEE", new Locale("fr", "DK")).format(detail.getTimeSheetDate()).toUpperCase());//2
		queryListCourses.setParameter(2, detail.getTimeSheetDate());//3
		queryListCourses.setParameter(3, detail.getTimeSheetDate());//4
		queryListCourses.setParameter(4, new Integer(new SimpleDateFormat("H", new Locale("fr", "DK")).format(detail.getStartTime())));//5
		queryListCourses.setParameter(5, new Integer(new SimpleDateFormat("H", new Locale("fr", "DK")).format(detail.getEndTime())));//6
		queryListCourses.setParameter(6, course.getSubject().getId());//7
		queryListCourses.setParameter(7, course.getTeacher().getUser().getId());//8
		queryListCourses.setParameter(8, new SimpleDateFormat("EEEE", new Locale("fr", "DK")).format(detail.getTimeSheetDate()).toUpperCase());//9
		queryListCourses.setParameter(9, detail.getTimeSheetDate());//10
		queryListCourses.setParameter(10, new Integer(new SimpleDateFormat("H", new Locale("fr", "DK")).format(detail.getStartTime())));//11
		queryListCourses.setParameter(11, new Integer(new SimpleDateFormat("H", new Locale("fr", "DK")).format(detail.getEndTime())));//12
		queryListCourses.setParameter(12, detail.getTimeSheetDate());//13
		queryListCourses.setParameter(13, detail.getTimeSheetDate());//14
		queryListCourses.setParameter(14, detail.getTimeSheetDate());//15
		queryListCourses.setParameter(15, course.getSubject().getId());//16
		queryListCourses.setParameter(16, course.getId());//17
		
		List<Object[]> objectsListCourses = queryListCourses.list();
		
		for (Object[] obj : objectsListCourses) {
			CourseVO lc = new CourseVO();
			lc.setId(getLongValue(obj[0]));
			lc.setTeacherId(getLongValue(obj[1]));
			lc.setBeginDate(detail.getStartTime());
			lc.setEndDate(detail.getEndTime());	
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
		
		session.close();
		return listCourseToDoVo;
	}
	
	
	
	//save all time sheet entry detail
	public TimeSheetEntryDetail saveAllTimeSheetDetailByCourse(Long userId, String teacherMatricule, List<CourseVO> listeCoursesToDo) {
		Session session = getHibernateTemplate().getSessionFactory().openSession();
		TimeSheetEntryDetail detail = new TimeSheetEntryDetail();
		
		if(!listeCoursesToDo.isEmpty()) {
			CourseVO oneCourse = listeCoursesToDo.get(0);
			
			TimeSheetPeriod timeSheetPeriod = new TimeSheetPeriod();
			
			Query query = session.createSQLQuery("SELECT TIME_SHEET_PERIOD_ID, START_DATE, END_DATE "
					+ "FROM TIME_SHEET_PERIOD "
					+ "WHERE ? BETWEEN START_DATE AND END_DATE ");
			query.setParameter(0, oneCourse.getBeginDate());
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
				
				java.time.LocalDate ldate = java.time.LocalDate.of(
						oneCourse.getBeginDate().getYear()+1900, 
						oneCourse.getBeginDate().getMonth()+1, 
						oneCourse.getBeginDate().getDate()
				);
				InsertPeriod.setParameter(0, Date.from(java.time.LocalDate.now().with(TemporalAdjusters.previousOrSame(firstDayOfWeek)).atStartOfDay(defaultZoneId).toInstant()));
				InsertPeriod.setParameter(1, Date.from(java.time.LocalDate.now().with(TemporalAdjusters.nextOrSame(lastDayOfWeek)).atStartOfDay(defaultZoneId).toInstant()));
				
				int result = InsertPeriod.executeUpdate();
				
				Query querySelectPeriod = session.createSQLQuery("SELECT TIME_SHEET_PERIOD_ID, START_DATE, END_DATE "
						+ "FROM TIME_SHEET_PERIOD "
						+ "WHERE ? BETWEEN START_DATE AND END_DATE ");
				querySelectPeriod.setParameter(0, oneCourse.getBeginDate());
				objects = querySelectPeriod.list();
				if(!objects.isEmpty()) {
					timeSheetPeriod.setId(getLongValue(objects.get(0)[0]));
					timeSheetPeriod.setStartDate((Date)  objects.get(0)[1]);
					timeSheetPeriod.setEndDate((Date)  objects.get(0)[2]);
				}
			}
			
			
			
			if(timeSheetPeriod.getId() != null) {
				
				List<Integer> hourMinutesSecond;
				try {
					detail.setStartTime(oneCourse.getBeginDate());
					detail.setEndTime(oneCourse.getEndDate());
					hourMinutesSecond = detail.getHourMinutesSecond(oneCourse.getBeginDate(), oneCourse.getEndDate());
					System.out.println(oneCourse.getBeginDate());
					System.out.println(oneCourse.getEndDate());
					System.out.println(hourMinutesSecond);
					double scond = 0;
					if(hourMinutesSecond.get(0).doubleValue() >= 0 && hourMinutesSecond.get(1).doubleValue() >= 0 && hourMinutesSecond.get(2).doubleValue() >= 0) {
						scond = hourMinutesSecond.get(0).doubleValue()*3600 + hourMinutesSecond.get(1).doubleValue()*60 + hourMinutesSecond.get(2).doubleValue();
						detail.setHours(new Double((double)scond/(double)3600));
					
					Transaction txnCico = session.beginTransaction();
					String sqlQueryInsertCico = "INSERT INTO CICO (USER_ID, MATRICULE, "
							+ "CI, CO, DURATION, STATUS, "
							+ "CREATE_DATE, MOD_DATE, MOD_BY) "
							+ "VALUES(?, ?, ?, ?, ?, 1, NOW(), NOW(), 1) ";
					
					session.createSQLQuery(sqlQueryInsertCico)
						.setParameter(0, userId)
						.setParameter(1, teacherMatricule)
						.setParameter(2, oneCourse.getBeginDate())
						.setParameter(3, oneCourse.getEndDate())
						.setParameter(4, new Double(scond))
						.executeUpdate();
					BigInteger idInsertCico = (BigInteger) session.createSQLQuery("SELECT LAST_INSERT_ID()").uniqueResult();
					txnCico.commit();
					
					
					boolean timeSheetEntryIsSearch;
					BigInteger idInsertTimeSheetEntry;
//						Long idInsertTimeSheetEntry;
					Double hours;
					for(CourseVO courseHas: listeCoursesToDo) {
						idInsertTimeSheetEntry = null;
						hours = 0.0;
						
						//Search entry of the same course
//							Query queryEntry = session.createSQLQuery("SELECT TIME_SHEET_ENTRY_ID "
//									+ "FROM TIME_SHEET_ENTRY "
//									+ "WHERE YEAR(NOW()) = YEAR(CREATE_DATE) "
//									+ "AND MONTH(NOW()) = MONTH(CREATE_DATE) "
//									+ "AND DAY(NOW()) = DAY(CREATE_DATE) "
//									+ "AND COURSE_ID = ? AND TEACHER_ID = ? ");
//							queryEntry.setParameter(0, courseHas.getId());
//							queryEntry.setParameter(1, courseHas.getTeacherId());
						Query queryEntry = session.createSQLQuery("SELECT TIME_SHEET_ENTRY_ID, HOURS "
								+ "FROM TIME_SHEET_ENTRY "
								+ "WHERE TIME_SHEET_PERIOD_ID = ? "
								+ "AND COURSE_ID = ? AND TEACHER_ID = ? "
								+ "LIMIT 1 ");
						queryEntry.setParameter(0, timeSheetPeriod.getId());
						queryEntry.setParameter(1, courseHas.getId());
						queryEntry.setParameter(2, courseHas.getTeacherId());
						timeSheetEntryIsSearch = false;
						try {
//								idInsertTimeSheetEntry = (BigInteger) queryEntry.uniqueResult();
							List<Object[]> rs = queryEntry.list();
							for(Object[] b: rs) {
								idInsertTimeSheetEntry =  (BigInteger) b[0];
								System.out.println(idInsertTimeSheetEntry+" je passe ========");
								hours = new Double(b[1].toString());
							}
							if(idInsertTimeSheetEntry != null) {
								if(idInsertTimeSheetEntry.intValue() > 0) {
									timeSheetEntryIsSearch = true;
									
									queryEntry = session.createSQLQuery("UPDATE TIME_SHEET_ENTRY "
											+ "SET HOURS = ? "
											+ "WHERE TIME_SHEET_ENTRY_ID = ? ");
									queryEntry.setParameter(0, hours + new Double((double)scond/(double)3600));
									queryEntry.setParameter(1, new Long(idInsertTimeSheetEntry.intValue()));
									
									queryEntry.executeUpdate();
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
								+ "END_NORMAL_HOURS_COURS, END_NORMAL_MINUTES_COURS, END_TIME) "
								+ "VALUES(?, 1, 1, ?, ?, ?, NOW(), NOW(), 1, ?, ?, ?, ?, ?, ?) ";
						
						Query InsertInsertTimeSheetEntryDetail = session.createSQLQuery(sqlQueryInsertTimeSheetEntryDetail);
						InsertInsertTimeSheetEntryDetail.setParameter(0, new Long(idInsertTimeSheetEntry.intValue()));
						InsertInsertTimeSheetEntryDetail.setParameter(1, courseHas.getBeginDate());
						InsertInsertTimeSheetEntryDetail.setParameter(2, new Double((double)scond/(double)3600));
						InsertInsertTimeSheetEntryDetail.setParameter(3, courseHas.getBeginDate());
						InsertInsertTimeSheetEntryDetail.setParameter(4,  new Long(idInsertCico.intValue()));
						InsertInsertTimeSheetEntryDetail.setParameter(5, courseHas.getBeginHourTimePeriod());
						InsertInsertTimeSheetEntryDetail.setParameter(6, courseHas.getBeginMinuteTimePeriod());
						InsertInsertTimeSheetEntryDetail.setParameter(7, courseHas.getEndHourTimePeriod());
						InsertInsertTimeSheetEntryDetail.setParameter(8, courseHas.getEndMinuteTimePeriod());
						InsertInsertTimeSheetEntryDetail.setParameter(9, courseHas.getEndDate());
						int result1 = InsertInsertTimeSheetEntryDetail.executeUpdate();


					}
					}
				}catch(Exception exc) {
					exc.printStackTrace();
				}
				
				
			}
			
			
		}
		session.close();
		return detail;
	}

	
	//get all time sheet entry detail of one course class
	public List<TimeSheetEntryDetail> getAllTimeSheetEntryDetailsCourseClassOfTeacherByTimeSheetEntryDetail(TimeSheetEntryDetail detail) {
		Session session = getHibernateTemplate().getSessionFactory().openSession();
		List<TimeSheetEntryDetail> timeSheetEntryDetails = new ArrayList<>();
		
		String sqlQuery = "SELECT TSED.TIME_SHEET_ENTRY_DETAIL_ID, TSED.TIME_SHEET_ENTRY_ID, TSED.TIME_SHEET_DATE, "
				+ "TSED.START_TIME, TSED.END_TIME, TSED.HOURS, TSED.BEGIN_NORMAL_HOURS_COURS, TSED.BEGIN_NORMAL_MINUTES_COURS, "
				+ "TSED.END_NORMAL_HOURS_COURS, TSED.END_NORMAL_MINUTES_COURS, TSED.CICO_ID "
				+ "FROM TIME_SHEET_ENTRY_DETAIL TSED "
				+ "LEFT OUTER JOIN TIME_SHEET_ENTRY TSE ON TSED.TIME_SHEET_ENTRY_ID = TSE.TIME_SHEET_ENTRY_ID "
				+ "WHERE TSED.TIME_SHEET_ENTRY_ID = ? AND TIME_SHEET_DATE = ? AND TSE.COURSE_ID = ? ";
		Query query = session.createSQLQuery(sqlQuery);
		query.setParameter(0, detail.getTimeSheetEntry().getId());
		query.setParameter(1, detail.getTimeSheetDate());
		query.setParameter(2, detail.getTimeSheetEntry().getCourse().getId());
		
		List<Object[]> objects = query.list();
		
		for (Object[] obj : objects) {
			TimeSheetEntryDetail t = new TimeSheetEntryDetail();
			t.setId(new Long(obj[0].toString()));
			t.setTimeSheetEntryId(new Long(obj[1].toString()));
			
			TimeSheetEntry te = new TimeSheetEntry();
			te.setId(new Long(obj[1].toString()));
			
			t.setTimeSheetEntry(te);
			t.setTimeSheetDate((Date) obj[2]);
			t.setStartTime((Date) obj[3]);
			t.setEndTime((Date) obj[4]);
			t.setHours(new Double(obj[5].toString()));
			t.setBeginNormalHoursCours(new Integer(obj[6].toString()));
			t.setBeginNormalMinutesCours(new Integer(obj[7].toString()));
			t.setEndNormalHoursCours(new Integer(obj[8].toString()));
			t.setEndNormalMinutesCours(new Integer(obj[9].toString()));
			
			Cico c = new Cico();
			c.setId(new Long(obj[10].toString()));
			t.setCico(c);
			
			timeSheetEntryDetails.add(t);
		}
		session.close();
		return timeSheetEntryDetails;
	}
	
	
	//recuperer time sheet entry detail d'une matiere dans une journee d'une intervention
	public List<TimeSheetEntryDetail> getAllTimeSheetEntryDetailsSubjectOfTeacherByTimeSheetEntryDetail(TimeSheetEntryDetail detail) {
		Session session = getHibernateTemplate().getSessionFactory().openSession();
		List<TimeSheetEntryDetail> timeSheetEntryDetails = new ArrayList<>();
		
		String sqlQuery = "SELECT TSED.TIME_SHEET_ENTRY_DETAIL_ID, TSED.TIME_SHEET_ENTRY_ID, TSED.TIME_SHEET_DATE, "
				+ "TSED.START_TIME, TSED.END_TIME, TSED.HOURS, TSED.BEGIN_NORMAL_HOURS_COURS, TSED.BEGIN_NORMAL_MINUTES_COURS, "
				+ "TSED.END_NORMAL_HOURS_COURS, TSED.END_NORMAL_MINUTES_COURS, TSED.CICO_ID "
				+ "FROM TIME_SHEET_ENTRY_DETAIL TSED "
				+ "LEFT OUTER JOIN TIME_SHEET_ENTRY TSE ON TSED.TIME_SHEET_ENTRY_ID = TSE.TIME_SHEET_ENTRY_ID "
				+ "LEFT OUTER JOIN COURSE C ON TSE.COURSE_ID = C.COURSE_ID "
				+ "LEFT OUTER JOIN SUBJECT S ON (C.SUBJECT_ID = S.SUBJECT_ID AND S.SUBJECT_ID = ?) "
				+ "INNER JOIN TIMETABLE TT ON C.COURSE_ID = TT.COURSE_ID "
				+ "INNER JOIN WEEKDAY W ON TT.WEEKDAY_ID = W.WEEKDAY_ID "
				+ "INNER JOIN TIME_PERIOD TP ON TT.TIME_PERIOD_ID = TP.TIME_PERIOD_ID "
				+ "INNER JOIN SCHOOLYEAR SCY ON C.SCHOOLYEAR_ID = SCY.SCHOOLYEAR_ID "
				+ "WHERE TIME_SHEET_DATE = ? AND TSED.CICO_ID = ? "
				+ "AND ? >= TP.BEGIN_HOUR AND ? <= TP.END_HOUR ";
		/*
		 *
			+ ""
			+ "WHERE SCY.BEGIN_DATE AND SCY.END_DATE "
			+ "AND ? BETWEEN C.BEGIN_DATE AND C.END_DATE "
			+ " AND C.SUBJECT_ID = ? "
		 */
		TimeSheetEntryDetail oldDetail = this.getOneDetail(detail.getId());
		Query query = session.createSQLQuery(sqlQuery);
		query.setParameter(0, detail.getTimeSheetEntry().getCourse().getSubject().getId());
		query.setParameter(1, detail.getTimeSheetDate());
		query.setParameter(2, detail.getCico().getId());
		query.setParameter(3, new Integer(new SimpleDateFormat("H", new Locale("fr", "DK")).format(oldDetail.getStartTime())));//5
		query.setParameter(4, new Integer(new SimpleDateFormat("H", new Locale("fr", "DK")).format(oldDetail.getEndTime())));//6
		
		List<Object[]> objects = query.list();

		for (Object[] obj : objects) {
			TimeSheetEntryDetail t = new TimeSheetEntryDetail();
			t.setId(new Long(obj[0].toString()));
			t.setTimeSheetEntryId(new Long(obj[1].toString()));
			
			TimeSheetEntry te = new TimeSheetEntry();
			te.setId(new Long(obj[1].toString()));
			
			t.setTimeSheetEntry(te);
			t.setTimeSheetDate((Date) obj[2]);
			t.setStartTime(detail.getStartTime());
			t.setEndTime(detail.getEndTime());
			t.setHours(new Double(obj[5].toString()));
			t.setBeginNormalHoursCours(new Integer(obj[6].toString()));
			t.setBeginNormalMinutesCours(new Integer(obj[7].toString()));
			t.setEndNormalHoursCours(new Integer(obj[8].toString()));
			t.setEndNormalMinutesCours(new Integer(obj[9].toString()));
			
			Cico c = new Cico();
			c.setId(new Long(obj[10].toString()));
			t.setCico(c);
			
			timeSheetEntryDetails.add(t);
		}
		session.close();
		return timeSheetEntryDetails;
	}

	
	
	//edit all time sheet entry detail
	public List<TimeSheetEntryDetail> editAllTimeSheetDetail(List<TimeSheetEntryDetail> listeTimeSheetEntryDetail) {
		Session session = getHibernateTemplate().getSessionFactory().openSession();
		System.out.println(listeTimeSheetEntryDetail);
		if(!listeTimeSheetEntryDetail.isEmpty()) {
			TimeSheetEntryDetail detail0 = listeTimeSheetEntryDetail.get(0);
				List<Integer> hourMinutesSecond;
				try {
					hourMinutesSecond = detail0.getHourMinutesSecond(detail0.getStartTime(), detail0.getEndTime());
					double scond = 0;
					if(hourMinutesSecond.get(0).doubleValue() >= 0 && hourMinutesSecond.get(1).doubleValue() >= 0) {
						scond = hourMinutesSecond.get(0).doubleValue()*3600 + hourMinutesSecond.get(1).doubleValue()*60;
						detail0.setHours(new Double((double)scond/(double)3600));
					
					BigInteger idInsertTimeSheetEntry;
					Double hours;
					for(TimeSheetEntryDetail detailVar: listeTimeSheetEntryDetail) {
						idInsertTimeSheetEntry = null;
						hours = 0.0;
						
						Query queryEntry = session.createSQLQuery("SELECT TIME_SHEET_ENTRY_ID, HOURS "
								+ "FROM TIME_SHEET_ENTRY "
								+ "WHERE TIME_SHEET_ENTRY_ID = ? ");
						queryEntry.setParameter(0, detailVar.getTimeSheetEntry().getId());
						try {
//									idInsertTimeSheetEntry = (BigInteger) queryEntry.uniqueResult();
							List<Object[]> rs = queryEntry.list();
							for(Object[] b: rs) {
								idInsertTimeSheetEntry =  (BigInteger) b[0];
								hours = new Double(b[1].toString());
							}
							if(idInsertTimeSheetEntry != null) {
								if(idInsertTimeSheetEntry.intValue() > 0) {
									queryEntry = session.createSQLQuery("UPDATE TIME_SHEET_ENTRY "
											+ "SET HOURS = ? "
											+ "WHERE TIME_SHEET_ENTRY_ID = ? ");
									TimeSheetEntryDetail oldDetail = this.getOneDetail(detailVar.getId());
									Double h = (hours - oldDetail.getHours()) + new Double((double)scond/(double)3600);
									queryEntry.setParameter(0, h >= 0.0 ? h : 0.0);
									queryEntry.setParameter(1, new Long(idInsertTimeSheetEntry.intValue()));
									
									queryEntry.executeUpdate();
								}
							}
						}catch(Exception exc) {
							System.out.println("Not Course search");
							exc.printStackTrace();
						}
						
						String sqlQueryInsertTimeSheetEntryDetail = "UPDATE TIME_SHEET_ENTRY_DETAIL "
								+ "SET HOURS = ?, START_TIME = ?, END_TIME = ?, MOD_DATE = NOW(), "
								+ "BEGIN_NORMAL_HOURS_COURS = ?, BEGIN_NORMAL_MINUTES_COURS = ?, "
								+ "END_NORMAL_HOURS_COURS = ?, END_NORMAL_MINUTES_COURS = ? "
								+ "WHERE TIME_SHEET_ENTRY_DETAIL_ID = ? ";
						
						Query InsertInsertTimeSheetEntryDetail = session.createSQLQuery(sqlQueryInsertTimeSheetEntryDetail);
						InsertInsertTimeSheetEntryDetail.setParameter(0, new Double((double)scond/(double)3600));
						InsertInsertTimeSheetEntryDetail.setParameter(1, detailVar.getStartTime());
						InsertInsertTimeSheetEntryDetail.setParameter(2, detailVar.getEndTime());
						InsertInsertTimeSheetEntryDetail.setParameter(3, detailVar.getBeginNormalHoursCours());
						InsertInsertTimeSheetEntryDetail.setParameter(4, detailVar.getBeginNormalMinutesCours());
						InsertInsertTimeSheetEntryDetail.setParameter(5, detailVar.getEndNormalHoursCours());
						InsertInsertTimeSheetEntryDetail.setParameter(6, detailVar.getEndNormalMinutesCours());
						InsertInsertTimeSheetEntryDetail.setParameter(7, detailVar.getId());
						
						int result1 = InsertInsertTimeSheetEntryDetail.executeUpdate();

					}
					}
				}catch(Exception exc) {
					exc.printStackTrace();
				}

		}
		session.close();
		return listeTimeSheetEntryDetail;
	}

		
	//edit all time sheet entry detail
	public String deleteAllTimeSheetDetail(List<TimeSheetEntryDetail> listeTimeSheetEntryDetail) {
		Session session = getHibernateTemplate().getSessionFactory().openSession();
		System.out.println(listeTimeSheetEntryDetail);
		if(!listeTimeSheetEntryDetail.isEmpty()) {
			TimeSheetEntryDetail detail0 = listeTimeSheetEntryDetail.get(0);
				List<Integer> hourMinutesSecond;
				try {
					hourMinutesSecond = detail0.getHourMinutesSecond(detail0.getStartTime(), detail0.getEndTime());
					double scond = 0;
					if(hourMinutesSecond.get(0).doubleValue() >= 0 && hourMinutesSecond.get(1).doubleValue() >= 0) {
						scond = hourMinutesSecond.get(0).doubleValue()*3600 + hourMinutesSecond.get(1).doubleValue()*60;
						detail0.setHours(new Double((double)scond/(double)3600));
					
					BigInteger idInsertTimeSheetEntry;
					Double hours;
					for(TimeSheetEntryDetail detailVar: listeTimeSheetEntryDetail) {
						idInsertTimeSheetEntry = null;
						hours = 0.0;
						
						Query queryEntry = session.createSQLQuery("SELECT TIME_SHEET_ENTRY_ID, HOURS "
								+ "FROM TIME_SHEET_ENTRY "
								+ "WHERE TIME_SHEET_ENTRY_ID = ? ");
						queryEntry.setParameter(0, detailVar.getTimeSheetEntry().getId());
						try {
							List<Object[]> rs = queryEntry.list();
							for(Object[] b: rs) {
								idInsertTimeSheetEntry =  (BigInteger) b[0];
								hours = new Double(b[1].toString());
							}
							if(idInsertTimeSheetEntry != null) {
								if(idInsertTimeSheetEntry.intValue() > 0) {
									queryEntry = session.createSQLQuery("UPDATE TIME_SHEET_ENTRY "
											+ "SET HOURS = ? "
											+ "WHERE TIME_SHEET_ENTRY_ID = ? ");
									Double h = hours - new Double((double)scond/(double)3600);
									queryEntry.setParameter(0, h.doubleValue() >= 0.0 ? h : 0.0);
									queryEntry.setParameter(1, new Long(idInsertTimeSheetEntry.intValue()));
									queryEntry.executeUpdate();
								}
							}
						}catch(Exception exc) {
							System.out.println("Not Course search");
							exc.printStackTrace();
						}
						
						String sqlQueryInsertTimeSheetEntryDetail = "DELETE FROM TIME_SHEET_ENTRY_DETAIL "
								+ "WHERE TIME_SHEET_ENTRY_DETAIL_ID = ? ";
						
						Query deleteTimeSheetEntryDetail = session.createSQLQuery(sqlQueryInsertTimeSheetEntryDetail);
						deleteTimeSheetEntryDetail.setParameter(0, detailVar.getId());
						
						int result1 = deleteTimeSheetEntryDetail.executeUpdate();

					}
					}
				}catch(Exception exc) {
					exc.printStackTrace();
					return "failled";
				}

		}
		session.close();
		return "success";
	}
		
	//Recuperer tous les courses en cours actuellement
	public List<CourseVO> getListCourseVOTeachersMustDoingNow() {
		List<CourseVO> listCourseToDoVo = new ArrayList<CourseVO>();
		try {
			
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			
				String sqlQuery = "SELECT * FROM (( SELECT C.TEACHER_ID, "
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
						+ "AND ? BETWEEN TP.BEGIN_HOUR AND TP.END_HOUR "
						+ " ) "
						+ "UNION DISTINCT "
						+ "( SELECT C.TEACHER_ID, "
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
						
						+ "AND ? BETWEEN TP.BEGIN_HOUR AND TP.END_HOUR AND YEAR(NOW()) = YEAR(TT.DATE_CATCH_UP_COURSE) "
						+ "AND MONTH(NOW()) = MONTH(TT.DATE_CATCH_UP_COURSE) "
						+ "AND DAY(NOW()) = DAY(TT.DATE_CATCH_UP_COURSE) "
						+ " )) RSU "
						+ "ORDER BY RSU.BEGIN_HOUR, RSU.BEGIN_MINUTE";

				Query query = session.createSQLQuery(sqlQuery);
				query.setParameter(0, new SimpleDateFormat("EEEE", new Locale("fr", "DK")).format(new Date()).toUpperCase());
				query.setParameter(1, new Long(java.time.LocalDateTime.now().getHour()));
				query.setParameter(2, new SimpleDateFormat("EEEE", new Locale("fr", "DK")).format(new Date()).toUpperCase());
				query.setParameter(3, new Long(java.time.LocalDateTime.now().getHour()));
				
				List<Object[]> objects = query.list();

				for (Object[] obj : objects) {
					CourseVO lc = new CourseVO();
//					lc.setId(getLongValue(obj[0]));
					lc.setTeacherId(getLongValue(obj[0]));
//					lc.setBeginDate((Date) obj[1]);
//					lc.setEndDate((Date)  obj[2]);	
					lc.setSchoolYearName((String) obj[1]);
					lc.setWeekdayName((String) obj[2]);
					lc.setTimePeriodId(new Long(obj[3].toString()));
					lc.setBeginHourTimePeriod(new Integer(obj[4].toString()));
					lc.setBeginMinuteTimePeriod(new Integer(obj[5].toString()));
					lc.setEndHourTimePeriod(new Integer(obj[6].toString()));
					lc.setEndMinuteTimePeriod(new Integer(obj[7].toString()));
					lc.setSubjectId(new Long(obj[8].toString()));
					lc.setMatricule((String) obj[9]);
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
		
	
	
	//Add methods to manage the calculation salary billing
	public List<TimeSheetPeriod> getTimeSheetPeridByYearAndMonth(int year, int month){
		Session session = getHibernateTemplate().getSessionFactory().openSession();
		Query query = session.createSQLQuery(
				"SELECT tse.TIME_SHEET_PERIOD_ID, tp.START_DATE, tp.END_DATE "
				+ "FROM TIME_SHEET_ENTRY tse "
				+ "INNER JOIN time_sheet_entry_detail tsd ON tse.TIME_SHEET_ENTRY_ID = tsd.TIME_SHEET_ENTRY_ID "
				+ "INNER JOIN time_sheet_period tp ON tse.TIME_SHEET_PERIOD_ID = tp.TIME_SHEET_PERIOD_ID "
				+ "WHERE YEAR(tsd.START_TIME) = ? AND MONTH(tsd.START_TIME) = ? "
				+ "GROUP BY tse.TIME_SHEET_PERIOD_ID"
		);
		query
			.setParameter(0, new Long(year))
			.setParameter(1, new Long(month))
		;
		List<Object[]> objects = query.list();
		
		List<TimeSheetPeriod> listTimeSheetPeriod = new ArrayList<TimeSheetPeriod>();
		
		for (Object[] obj : objects) {
			TimeSheetPeriod lc = new TimeSheetPeriod(
					getLongValue(obj[0]), (Date)  obj[1], (Date)  obj[2]
			);
			listTimeSheetPeriod.add(lc);
		}
		session.close();
		
		return listTimeSheetPeriod;
	}
	
	public Map<TimeSheetPeriod, List<TimeSheetEntryDto>> getTimeSheetPeridWithEntryByTSPAndIdTeacher(List<TimeSheetPeriod> timeSheetPeriods, int teachedId){
		Map<TimeSheetPeriod, List<TimeSheetEntryDto>> mapTPeriodTEntries = new HashMap<TimeSheetPeriod, List<TimeSheetEntryDto>>();
		
		Session session = getHibernateTemplate().getSessionFactory().openSession();
		Query query;
		List<Object[]> objects;
		for(TimeSheetPeriod tsp : timeSheetPeriods) {
			query = session.createSQLQuery(
				"SELECT tse.TIME_SHEET_PERIOD_ID, tse.TIME_SHEET_ENTRY_ID, tse.HOURS "
				+ "FROM TIME_SHEET_ENTRY tse "
				+ "INNER JOIN time_sheet_period tp ON tse.TIME_SHEET_PERIOD_ID = tp.TIME_SHEET_PERIOD_ID "
				+ "WHERE tp.TIME_SHEET_PERIOD_ID = ?"
			);
			
			query
				.setParameter(0, tsp.getId())
			;
			objects = query.list();
			
			List<TimeSheetEntryDto> listTimeSheetEntries = new ArrayList<TimeSheetEntryDto>();
			
			for (Object[] obj : objects) {
				TimeSheetEntryDto lc = new TimeSheetEntryDto();
				lc.setId(getLongValue(obj[1]));
				lc.setTotalHoursDetailsLists(new Double(obj[2].toString()));
				listTimeSheetEntries.add(lc);
			}
			
			mapTPeriodTEntries.put(tsp, listTimeSheetEntries);
			
		}
		
		session.close();
		
		return mapTPeriodTEntries;
	}
	
	public Map<TimeSheetPeriod, List<TimeSheetEntryDto>> getTimeSheetPeridWithEntryAndDetails(Map<TimeSheetPeriod, List<TimeSheetEntryDto>> tPandEntriesList){	
		Map<TimeSheetPeriod, List<TimeSheetEntryDto>> mapTPeriodTEntries = new HashMap<TimeSheetPeriod, List<TimeSheetEntryDto>>();
		
		Session session = getHibernateTemplate().getSessionFactory().openSession();
		Query query;
		List<Object[]> objects;
		String dayWeek;
		boolean weekIsOk;
		for(Map.Entry<TimeSheetPeriod, List<TimeSheetEntryDto>> tsp : tPandEntriesList.entrySet()) {
			for(int i = 0; i < tsp.getValue().size(); i++) {
				query = session.createSQLQuery(
					"SELECT TIME_SHEET_ENTRY_DETAIL_ID, START_TIME, END_TIME, HOURS, TIME_SHEET_DATE "
					+ "FROM TIME_SHEET_ENTRY_DETAIL "
					+ "WHERE TIME_SHEET_ENTRY_ID = ? AND START_TIME != '0000-00-00 00:00:00' "
					+ "AND END_TIME != '0000-00-00 00:00:00'"
				);
				query
					.setParameter(0, tsp.getValue().get(i).getId())
				;
				objects = query.list();
				List<TimeSheetEntryDetail> timeSheetEntryDetails = new ArrayList<TimeSheetEntryDetail>();
				for (Object[] obj : objects) {
					TimeSheetEntryDetail lc = new TimeSheetEntryDetail();
					lc.setId(getLongValue(obj[0]));
					lc.setStartTime((Date)  obj[1]);
					lc.setEndTime((Date)  obj[2]);
					lc.setHours(new Double(obj[3].toString()));
					lc.setTimeSheetDate((Date)  obj[4]);
					
					dayWeek = new SimpleDateFormat("EEEE", new Locale("fr", "DK")).format((Date)  obj[1]).toUpperCase();
					weekIsOk = false;
					if(dayWeek.equalsIgnoreCase("LUNDI")) {
						tsp.getValue().get(i).setDetail1(lc);
						weekIsOk = true;
					}else if(dayWeek.equalsIgnoreCase("MARDI")) {
						tsp.getValue().get(i).setDetail2(lc);
						weekIsOk = true;
					}else if(dayWeek.equalsIgnoreCase("MERCREDI")) {
						tsp.getValue().get(i).setDetail3(lc);
						weekIsOk = true;
					}else if(dayWeek.equalsIgnoreCase("JEUDI")) {
						tsp.getValue().get(i).setDetail4(lc);
						weekIsOk = true;
					}else if(dayWeek.equalsIgnoreCase("VENDREDI")) {
						tsp.getValue().get(i).setDetail5(lc);
						weekIsOk = true;
					}else if(dayWeek.equalsIgnoreCase("SAMEDI")) {
						tsp.getValue().get(i).setDetail6(lc);
						weekIsOk = true;
					}else if(dayWeek.equalsIgnoreCase("DIMANCHE")) {
						tsp.getValue().get(i).setDetail7(lc);
						weekIsOk = true;
					}
					if(weekIsOk) {
						tsp.getValue().get(i).setTotalHours(
								new Double(getDoubleValue(tsp.getValue().get(i).getTotalHours()).intValue() + getDoubleValue(lc.getHours()).intValue())
						);
						tsp.getValue().get(i).setWeekDay(dayWeek);
					}
					timeSheetEntryDetails.add(lc);
				}
				
				tsp.getValue().get(i).setDetails(timeSheetEntryDetails);
			}
			
			mapTPeriodTEntries.put(tsp.getKey(), tsp.getValue());
			
		}
		
		session.close();
		
		return mapTPeriodTEntries;
	}
	
}
