package com.esoft.dao;

import static org.hamcrest.CoreMatchers.not;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang.time.DateUtils;
import org.hibernate.Hibernate;
import org.hibernate.HibernateException;
import org.hibernate.Query;
import org.hibernate.SQLQuery;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Criterion;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.hibernate.sql.JoinType;
import org.hibernate.type.StandardBasicTypes;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.orm.hibernate5.HibernateCallback;
import org.springframework.stereotype.Repository;

import com.esoft.model.AiRegister;
import com.esoft.model.BaseEntity;
import com.esoft.model.Cico;
import com.esoft.model.Configuration;
import com.esoft.model.CourseView;
import com.esoft.model.Mark;
import com.esoft.model.SchoolYear;
import com.esoft.model.Student;
import com.esoft.model.StudentCourse;
import com.esoft.model.StudentTuition;
import com.esoft.model.Teacher;
import com.esoft.model.Transaction;
import com.esoft.model.User;
import com.esoft.model.statistiques.FiliereInfos;
import com.esoft.model.statistiques.FiliereStats;
import com.esoft.model.statistiques.TotauxInfos;
import com.esoft.util.Utils;
import com.esoft.vo.SchoolingVO;
import com.esoft.vo.StudentCourseGlobalResult;
import com.esoft.vo.StudentVO;
import com.esoft.vo.TeacherOnlineRegistrationVo;
import com.esoft.vo.TeamMemberVO;

@Repository("userDao")
@Scope("singleton")
public class UserDaoImpl extends BaseDaoImpl {
	
	@Autowired
	public UserDaoImpl(SessionFactory sessionFactory) {
		setSessionFactory(sessionFactory);
	}

	public User getUser(String email, String userName, String password) {

		User user = null;
		if (userName == null) {
			userName = "";
		}
		if (email == null) {
			email = "";
		}
		List list = getHibernateTemplate()
				// .find("from User where email = '" + email + "' and password= '" + password +
				// "'");
				.find("from User where (email = '" + email + "' or userName='" + userName + "') and password= '"
						+ password + "'");
		if (list.size() > 0) {

			user = (User) list.get(0);
		}

		return user;
	}
	
	public User getUserByMail(String email) {

		User user = null;
		
		if (email == null) {
			email = "";
		}
		List list = getHibernateTemplate()
				// .find("from User where email = '" + email + "' and password= '" + password +
				// "'");
				.find("from User where email = '" + email +"'");
		if (list.size() > 0) {

			user = (User) list.get(0);
		}

		return user;
	}

	public List<User> loadAllMembers() {

		DetachedCriteria crit = DetachedCriteria.forClass(User.class);
		crit.add(Restrictions.eq("status", (short) 1));
		List l = getHibernateTemplate().findByCriteria(crit);

		return l;
	}

	public List<User> loadAllUsersWithOnlineStatus() {
		final String sql = "SELECT DISTINCT  U.USER_ID, U.USER_NAME, U.PASSWORD, U.FIRST_NAME, U.LAST_NAME FROM USERS U INNER JOIN SESSION_HISTORY SH ON "
				+ "SH.USER_ID = U.USER_ID WHERE SH.END_DATE IS NULL AND SH.BEGIN_DATE > "
				+ "DATE_SUB(CURDATE(), INTERVAL 1 DAY) ORDER BY U.FIRST_NAME, U.LAST_NAME ";

		Session session = getHibernateTemplate().getSessionFactory().openSession();
		Query query = session.createSQLQuery(sql);

		List<Object[]> objects = query.list();

		List<User> users = new ArrayList<User>();

		if (objects != null) {
			for (Object[] row : objects) {
				User user = new User();
				user.setId(((BigInteger) row[0]).longValue());
				user.setPassword((String) row[2]);
				user.setFirstName((String) row[3]);
				try {
					user.setLastName(((String) row[4]).substring(0, 1));
				} catch (Exception e) {
					user.setLastName("");
				}
				user.setOnline(true);

				users.add(user);
			}
		}

		return users;
	}

	public List<User> loadAllMembersPending() {
		DetachedCriteria crit = DetachedCriteria.forClass(User.class);
		crit.add(Restrictions.eq("status", (short) 0));
		List l = getHibernateTemplate().findByCriteria(crit);
		return l;
	}

	public List<User> findMembers(String searchText) {
			System.out.println(searchText);
		if (searchText == null) {
			return null;
		} else {
			String tmp[] = searchText.split("\\|");
			short role = 0;
			if (tmp.length > 1) {
				try {
					role = Short.parseShort(tmp[0]);
				} catch (Exception e) {
					// ignor this.
				}
				searchText = tmp[1];
			}
			DetachedCriteria crit = DetachedCriteria.forClass(User.class);
			String ab[] = searchText.split(" ");
			if (ab.length == 1) {
				Criterion c1 = Restrictions.like("firstName", "%" + searchText.toLowerCase() + "%").ignoreCase();
				Criterion c2 = Restrictions.like("lastName", "%" + searchText.toLowerCase() + "%").ignoreCase();

				crit.add(Restrictions.or(c1, c2));
				if (role > 0) {
					Criterion c3 = Restrictions.eq("role", (short) role);
					crit.add(Restrictions.and(c3));
				}
				return (List<User>) getHibernateTemplate().findByCriteria(crit);
			} else {// take first 2
				Criterion c1 = Restrictions.like("firstName", "%" + ab[0].toLowerCase() + "%").ignoreCase();
				Criterion c2 = Restrictions.like("lastName", "%" + ab[1].toLowerCase() + "%").ignoreCase();
				Criterion c3 = Restrictions.like("firstName", "%" + ab[1].toLowerCase() + "%").ignoreCase();
				Criterion c4 = Restrictions.like("lastName", "%" + ab[0].toLowerCase() + "%").ignoreCase();
				// Criterion c5 = Restrictions.eq("status", (short) 1);
				crit.add(Restrictions.or(c1, c2, c3, c4));
				// crit.add(Restrictions.and(c5));
				if (role > 0) {
					Criterion c5 = Restrictions.eq("role", (short) role);
					crit.add(Restrictions.and(c5));
				}
				return (List<User>) getHibernateTemplate().findByCriteria(crit);
			}

		}
	}

	public List<User> findMembers(String firstName, String lastName, String email) {

		DetachedCriteria crit = DetachedCriteria.forClass(User.class);

		Criterion c1 = Restrictions.eq("firstName", firstName == null ? "#" : firstName).ignoreCase();
		Criterion c2 = Restrictions.eq("lastName", lastName == null ? "#" : lastName).ignoreCase();
		Criterion c4 = Restrictions.eq("email", email == null ? "#" : email).ignoreCase();
		// Criterion c3 = Restrictions.eq("status", (short) 1);
		crit.add(Restrictions.and(c1, c2));
		crit.add(Restrictions.or(c4));
		return (List<User>) getHibernateTemplate().findByCriteria(crit);

	}

	public List<User> getLeaders() {
		DetachedCriteria crit = DetachedCriteria.forClass(User.class);
		crit.createCriteria("position").add(Restrictions.gt("id", 1L));
		crit.addOrder(Order.asc("position.id"));
		List l = getHibernateTemplate().findByCriteria(crit);
		return l;
	}

	public List<Transaction> getAllExpenses() {
		DetachedCriteria crit = DetachedCriteria.forClass(Transaction.class);
		crit.add(Restrictions.eq("io", (short) 0));
		crit.addOrder(Order.desc("createDate"));
		List l = getHibernateTemplate().findByCriteria(crit);
		return l;
	}

	public List<SchoolingVO> getSchoolings(Long userId) {
		return getSchoolings(userId, null);
	}

	public List<SchoolingVO> getSchoolings(Long userId, Long yearId) {
		List<SchoolingVO> schoolings = new ArrayList<SchoolingVO>();

		Session session = getHibernateTemplate().getSessionFactory().openSession();

		String sqlQuery = "SELECT S.SCHOOLING_ID, U.LAST_NAME, U.FIRST_NAME NAME, ET.NAME EVENT_TYPE_NAME, "
				+ "SY.NAME SCHOOL_YEAR_NAME, T.NAME TERM_NAME, S.DESCRIPTION, S.EVENT_DATE " + "FROM SCHOOLING S "
				+ "JOIN STUDENT ST ON S.STUDENT_ID = ST.STUDENT_ID " + "JOIN USERS U ON ST.USER_ID = U.USER_ID "
				+ "JOIN EVENT_TYPE ET ON S.EVENT_TYPE_ID = ET.EVENT_TYPE_ID "
				+ "LEFT OUTER JOIN SCHOOLYEAR SY ON S.SCHOOLYEAR_ID = SY.SCHOOLYEAR_ID "
				+ "LEFT OUTER JOIN TERM T ON S.TERM_ID = T.TERM_ID " + "WHERE U.USER_ID = ? @@YEAR_ID@@ "
				+ "ORDER BY S.EVENT_DATE DESC ";

		if (yearId != null) {
			sqlQuery = sqlQuery.replace("@@YEAR_ID@@", "AND SY.SCHOOLYEAR_ID = ? ");
		} else {
			sqlQuery = sqlQuery.replace("@@YEAR_ID@@", "");
		}

		Query query = session.createSQLQuery(sqlQuery);
		query.setParameter(0, userId);

		if (yearId != null) {
			query.setParameter(1, yearId);
		}

		List<Object[]> objects = query.list();

		for (Object[] obj : objects) {
			SchoolingVO schooling = new SchoolingVO();
			schooling.setId(((BigInteger) obj[0]).longValue());
			schooling.setUserName((String) obj[1] + " " + obj[2]);
			schooling.setEventType((String) obj[3]);
			schooling.setYear((String) obj[4]);
			schooling.setTerm((String) obj[5]);
			schooling.setDescription((String) obj[6]);
			schooling.setEventDate((Date) obj[7]);

			schoolings.add(schooling);
		}
		session.close();

		return schoolings;
	}

	public List<BaseEntity> findUserByParent(Long parentId) {
		Session session = getHibernateTemplate().getSessionFactory().openSession();
		Query query = session.createQuery("SELECT s.user FROM Student s WHERE s.father.id = :parentId "
				+ "OR s.mother.id = :parentId " + "OR s.tutor.id = :parentId");
		query.setParameter("parentId", parentId);
		List list = query.list();

		return list;

	}

	public List<User> findUsersByProject(Long studentProjectCollegeId) {
		Session session = getHibernateTemplate().getSessionFactory().openSession();
		Query query = session
				.createQuery("SELECT u FROM User u WHERE u.studentProjectCollege.id = :studentProjectCollegeId ");
		query.setParameter("studentProjectCollegeId", studentProjectCollegeId);
		List list = query.list();

		return list;

	}
	
	public List<User> loadAllBourseSifaUsers(){
		
		Session session = getHibernateTemplate().getSessionFactory().openSession();
		Query query = session.createQuery("SELECT u FROM User u WHERE u.bourseSifaW3 != 0 ");
		List list = query.list();
		
		return list;
		
	}
	
	
	
	public List<User> loadAllBourse1SifaUsers(){
			
			Session session = getHibernateTemplate().getSessionFactory().openSession();
			Query query = session.createQuery("SELECT u FROM User u WHERE u.bourseSifaW3 = 1 ");
			List list = query.list();
			
			return list;
			
		}
	
	public List<User> loadAllBourse2SifaUsers(){
		
		Session session = getHibernateTemplate().getSessionFactory().openSession();
		Query query = session.createQuery("SELECT u FROM User u WHERE u.bourseSifaW3 = 2 ");
		List list = query.list();
		
		return list;
		
	}

	public List<String> findUsersNames() {
		Session session = getHibernateTemplate().getSessionFactory().openSession();
		Query query = session.createQuery("SELECT DISTINCT CONCAT_WS(' ',LAST_NAME,FIRST_NAME) AS NAME FROM User");
		List list = query.list();
		session.close();
		return list;

	}
	
	
	public List<TeacherOnlineRegistrationVo> findTeacherOnlineRegistrationBySchoolYear(Long schoolYearId) {
		List<TeacherOnlineRegistrationVo> teachers = new ArrayList<TeacherOnlineRegistrationVo>();

		Session session = getHibernateTemplate().getSessionFactory().openSession();

		String sqlQuery = "SELECT U.LAST_NAME, U.FIRST_NAME, U.E_MAIL, U.SEX, U.PHONE, U.USER_ID, "
				+ "ONR.CURRENT_DIPLOMA, ONR.VISITE_DATE, ONR.EVENT, ONR.COMMENTS "
				+ "FROM USERS U INNER JOIN ONLINE_REGISTRATION ONR ON (ONR.USER_ID = U.USER_ID) "
				+ "WHERE ONR.SCHOOLYEAR_ID = ? AND U.ROLE = 2 AND ONR.EVENT = 'INSCRIPTION_ENSEIGNANT' ";
				
		Query query = session.createSQLQuery(sqlQuery);
		query.setParameter(0, schoolYearId);
		
		List<Object[]> objects = query.list();

		for (Object[] obj : objects) {
			TeacherOnlineRegistrationVo teacher = new TeacherOnlineRegistrationVo();
			
			teacher.setLastName((String) obj[0]);
			teacher.setFirstName((String) obj[1]);
			teacher.setEmail((String) obj[2]);
			teacher.setSex((char) obj[3]);
			teacher.setPhone((String) obj[4]);
			teacher.setUserId(((BigInteger) obj[5]).longValue());
			teacher.setCurrentDiploma((String) obj[6]);
			teacher.setVisiteDate((Date) obj[7]);
			teacher.setEvent((String) obj[8]);
			teacher.setComments((String) obj[9]);

			teachers.add(teacher);
		}
		session.close();

		return teachers;
	}


	public List<StudentVO> findStudentByParent(Long parentUserId) {
		List<StudentVO> students = new ArrayList<StudentVO>();

		Session session = getHibernateTemplate().getSessionFactory().openSession();

		String sqlQuery = "SELECT ST.STUDENT_ID, U.USER_ID, U.FIRST_NAME, U.LAST_NAME, U.MIDDLE_NAME, U.SEX, "
				+ "U.E_MAIL, U.PHONE, " + "CASE WHEN ST.FATHER_ID > 0 THEN 'FATHER' "
				+ "WHEN ST.MOTHER_ID > 0 THEN 'MOTHER' " + "ELSE 'TUTOR' END AS PARENT_TYPE " + "FROM USERS U "
				+ "JOIN STUDENT ST ON U.USER_ID = ST.USER_ID "
				+ "LEFT OUTER JOIN USERS FAT ON ST.FATHER_ID = FAT.USER_ID "
				+ "LEFT OUTER JOIN USERS MOT ON ST.MOTHER_ID = MOT.USER_ID "
				+ "LEFT OUTER JOIN USERS TUT ON ST.TUTOR_ID = TUT.USER_ID "
				+ "WHERE ST.FATHER_ID = ? OR ST.MOTHER_ID = ? OR ST.TUTOR_ID = ? ";

		Query query = session.createSQLQuery(sqlQuery);
		query.setParameter(0, parentUserId);
		query.setParameter(1, parentUserId);
		query.setParameter(2, parentUserId);

		List<Object[]> objects = query.list();

		for (Object[] obj : objects) {
			StudentVO student = new StudentVO();
			student.setId(((BigInteger) obj[0]).longValue());
			student.setUserId(((BigInteger) obj[1]).longValue());
			student.setFirstName((String) obj[2]);
			student.setLastName((String) obj[3]);
			student.setMiddleName((String) obj[4]);
			student.setSex("" + (char) obj[5]);
			student.setEmail((String) obj[6]);
			student.setPhone((String) obj[7]);
			student.setParentType((String) obj[8]);

			students.add(student);
		}
		session.close();

		return students;
	}

	public List<Cico> getTodayUserCICO(User user, Date date1) {
		// TODO Auto-generated method stub
		Date truncatedDate = DateUtils.truncate(date1, Calendar.DATE);
		//System.out.println("Truncated date: " + truncatedDate);
		DetachedCriteria crit = DetachedCriteria.forClass(Cico.class);
		crit.add(Restrictions.eq("user.id", user.getId())); 
		crit.add(Restrictions.le("status", (short) 90)); // -le- status inférieur ou égale à 90
		crit.add(Restrictions.gt("ci", truncatedDate)); // -gt- après le début de la journée spécifiée(truncatedDate)
		crit.add(Restrictions.le("ci", date1));
		return (List<Cico>) getHibernateTemplate().findByCriteria(crit);
	}
	
	public List<Cico> getADateCico(User user, Date date1) {
		Session session = getHibernateTemplate().getSessionFactory().openSession();
		Query query = session.createQuery("SELECT c FROM Cico c WHERE c.user.id = :userId "
				+ "AND DATE(c.createDate) = :date " );
		query.setParameter("userId", user.getId());
		query.setParameter("date", date1);
		
		List<Cico> list = (List<Cico>)query.list();
		
		return list;

	}
	
	public Cico getLastTeacherCico(User user) {
	    Session session = getHibernateTemplate().getSessionFactory().openSession();
	    
	    String sql = "SELECT * FROM cico WHERE user_id = :userId " 
	               + "AND DATE(ci) = CURDATE() ORDER BY create_date DESC LIMIT 1";
 
	    Query query = session.createSQLQuery(sql)
	                         .addEntity(Cico.class)
	                         .setParameter("userId", user.getId());

	    Cico cico = (Cico) query.uniqueResult();

	    session.close();
	    return cico;
	}
	
	public Cico getLastTeacherCicoByDate(User user, Date date) {
	    Session session = null;
	    Cico cico = null;

	    try {
	        session = getHibernateTemplate().getSessionFactory().openSession();
	        String hql = "FROM Cico C WHERE C.user.id = :userId AND DATE(C.ci) = DATE(:date) ORDER BY C.createDate DESC";
	        Query query = session.createQuery(hql)
	                             .setParameter("userId", user.getId())
	                             .setParameter("date", date)
	                             .setMaxResults(1); 
	        
	        cico = (Cico) query.uniqueResult();
	    } catch (Exception e) {
	        e.printStackTrace(); 
	      
	    } finally {
	        if (session != null && session.isOpen()) {
	            session.close();
	        }
	    }

	    return cico;
	}
	
	public Cico getSecondTeacherCicoByDate(User user, Date date) {
	    Session session = null;
	    Cico cico = null;

	    try {
	        session = getHibernateTemplate().getSessionFactory().openSession();
	        String hql = "FROM Cico C WHERE C.user.id = :userId AND DATE(C.ci) = DATE(:date) ORDER BY C.createDate DESC";
	        Query query = session.createQuery(hql)
	                             .setParameter("userId", user.getId())
	                             .setParameter("date", date)
	                             .setFirstResult(1) // Sauter le premier résultat
	                             .setMaxResults(1);  // Récupérer un seul résultat (le second)
	        
	        cico = (Cico) query.uniqueResult();
	    } catch (Exception e) {
	        e.printStackTrace();
	    } finally {
	        if (session != null && session.isOpen()) {
	            session.close();
	        }
	    }

	    return cico;
	}


	public List<User> getNewUserAdd(String text) {
		DetachedCriteria crit = DetachedCriteria.forClass(User.class);
		Criterion c1 = Restrictions.like("firstName", "%" + text.toLowerCase() + "%").ignoreCase();
		Criterion c2 = Restrictions.like("lastName", "%" + text.toLowerCase() + "%").ignoreCase();
		crit.add(Restrictions.or(c1,c2));
		return (List<User>) getHibernateTemplate().findByCriteria(crit);
	}

	public boolean oweMoney(Student st) {
		// TODO 17/05/2023 david BILANTE integration d'une condition pour ctroller si etudiant doit ou pas ds la boucle for 
		boolean retVal=false;
		Long daysBetweenPayAlerts = Utils.getConfig("DAYS_BETWEEN_PAY_ALERT") != null
				? Long.valueOf(Utils.getConfig("DAYS_BETWEEN_PAY_ALERT"))
				: 0l;
				System.out.println("\n\n Alert ----------------------"+daysBetweenPayAlerts);
		Session session = getHibernateTemplate().getSessionFactory().openSession();
		// TODO 02 06 2023 MOdification de la requette pour recuperer les montants payer sur l'engement
		String sqlQuery = "SELECT STT.STUDENT_TUITION_ID, PC.PAYMENT_COMMITMENT_ID, STT.KIOSK_REMIND_DATE, IFNULL(PC.DUE_DATE, "
			    + " TT.DUE_DATE) DUE_DATE, " 
			    + " MAX(IFNULL(PC.AMOUNT,TT.AMOUNT)) AMOUNT_DUE, SUM(IFNULL(PAY.AMOUNT_PAID,0) + IFNULL(PAY.REBATE,0)) AMOUNT_PAID, "
			    + " (SELECT SUM(IFNULL(AMOUNT, 0) + IFNULL(REBATE, 0)) FROM PAYMENT WHERE PAYMENT_COMMITMENT_ID = PC.PAYMENT_COMMITMENT_ID) MONTANT_PAYER, "
			    + " (SELECT NAME FROM TUITION_TYPE WHERE TUITION_TYPE.TUITION_TYPE_ID=TT.TUITION_TYPE_ID) AS NAMES "				
			    + " FROM STUDENT_TUITION STT INNER JOIN TUITION TT ON (STT.TUITION_ID = TT.TUITION_ID) LEFT OUTER JOIN "   
			    + " (SELECT PAYMENT_COMMITMENT_ID, STUDENT_TUITION_ID, SUM(AMOUNT) AMOUNT_PAID, SUM(REBATE) REBATE FROM "
			    + " PAYMENT GROUP BY PAYMENT_COMMITMENT_ID, STUDENT_TUITION_ID) PAY ON (STT.STUDENT_TUITION_ID = PAY.STUDENT_TUITION_ID) LEFT OUTER JOIN " 
			    + " PAYMENT_COMMITMENT PC ON (STT.STUDENT_TUITION_ID = PC.STUDENT_TUITION_ID)"  
			    + " WHERE (STT.KIOSK_REMIND_DATE IS NULL OR DATE_ADD(STT.KIOSK_REMIND_DATE, INTERVAL " + daysBetweenPayAlerts + " DAY) <= CURDATE()) "
			    + " AND IFNULL(PC.DUE_DATE, IFNULL(TT.DUE_DATE, CURDATE())) <= CURDATE() AND STT.STUDENT_ID = ? "  
			    + " AND STT.ENABLE = 1  AND IF(ISNULL(PC.ENABLE) = 1, 1, PC.ENABLE = 1)"  
			    + " GROUP BY STT.KIOSK_REMIND_DATE, STT.STUDENT_TUITION_ID, PC.PAYMENT_COMMITMENT_ID, PC.DUE_DATE, TT.DUE_DATE " 
			    + " HAVING SUM(IFNULL(PC.AMOUNT, TT.AMOUNT)) > SUM(IFNULL(PAY.AMOUNT_PAID, 0) + IFNULL(PAY.REBATE, 0))";
		
		Query query = session.createSQLQuery(sqlQuery);
		query.setParameter(0, st.getId());

		List<Object[]> objects = query.list();
		
	    System.out.println("TEST == "+daysBetweenPayAlerts+"  "+objects.size());
		for (Object[] obj : objects) {
					
			
			String stringPayer = String.valueOf(obj[6]);
			Long convertedLongPayer;
			System.out.println("debut ::::::::::"+stringPayer);
			// TODO condition pour sauter le montant payer qui retour un null
			if (stringPayer=="null") {
				 convertedLongPayer = (long) 0;
			}else {
				 convertedLongPayer = Long.parseLong(stringPayer);
			}
			
			String stringApayer = String.valueOf(obj[4]);
			Long convertedLongApayer = Long.parseLong(stringApayer);
			
			String stringMontantTranche =  String.valueOf(( obj[5]));
			Long convertedMontantTranche= Long.parseLong(stringMontantTranche);
			/*
				System.out.println("info1 "+((BigInteger) obj[0]).longValue());
				System.out.println("info2 "+( obj[1]));
			    System.out.println("info3 "+( obj[2]));
			    System.out.println("info4 "+( obj[3]));
			    System.out.println(" montantDU "+( obj[4]));
			    System.out.println(" montantPayer "+( obj[5]));
			    System.out.println(" montantPayerEngagement ( obj[6]) "+convertedLongPayer);
			    System.out.println("info_8 tuitionType "+( obj[7]));
			    
			    System.out.println("--------------------------------");
			    
			    */
			 // TODO le montant payer sur engagement est zero
			if (convertedLongPayer == 0) {
				System.out.println(" _____________________________Premiere condition convertedLongPayer ==  "+convertedMontantTranche+" et "+convertedLongApayer);
				if ( (convertedLongPayer < convertedLongApayer) && !obj[7].toString().contains("REICID") && convertedMontantTranche > convertedLongApayer   ) {
					retVal=true;
					System.out.println(" le montant payer est superieur au montant Du a l'echeance ");
					StudentTuition stt = (StudentTuition) this.getById(StudentTuition.class, ((BigInteger) obj[0]).longValue()); 
					stt.setRemindMethod("KIOSK");
					//stt.setRemondCount(stt.getRemondCount()+1);
					stt.setRemondCount(stt.getRemondCount() == null ? 1 : stt.getRemondCount()+1);
					stt.setKioskRemindDate(new Date());
					this.save(stt);
					System.out.println("TEST 1 == "+retVal);
					break; 
					
				}
				
				else if ( (convertedMontantTranche < convertedLongApayer) && !obj[7].toString().contains("REICID")  ) {
					retVal=true;
					System.out.println(" le montant payer est inferieur au montant Du a l'echeance # "+((BigInteger) obj[0]).longValue());
					StudentTuition stt = (StudentTuition) this.getById(StudentTuition.class,((BigInteger) obj[0]).longValue()); 
					System.out.println(stt+"------------------");

					if(stt != null) {
						stt.setRemindMethod("KIOSK");
						//stt.setRemondCount(stt.getRemondCount()+1);
						stt.setRemondCount(stt.getRemondCount() == null ? 1 : stt.getRemondCount()+1);
						stt.setKioskRemindDate(new Date());
						this.save(stt);
						System.out.println("TEST 1 deuxieme condition == "+retVal);
					}else {
						System.out.println(" stt est null");
					}
					
					break; 
					
				}
				
				else if ( (convertedMontantTranche < convertedLongApayer) && obj[7].toString().contains("REICID")  ) {
					retVal=false;
					System.out.println(" le montant payer concernant recide on fait rien ");
					StudentTuition stt = (StudentTuition) this.getById(StudentTuition.class, ((BigInteger) obj[0]).longValue()); 
					stt.setRemindMethod("KIOSK");
					//stt.setRemondCount(stt.getRemondCount()+1);
					stt.setRemondCount(stt.getRemondCount() == null ? 1 : stt.getRemondCount()+1);
					stt.setKioskRemindDate(new Date());
					this.save(stt);
					System.out.println("TEST recide ne rien retourne "+retVal);
					
					
				}
				
				else {
					retVal = false;
					  
						StudentTuition stt = (StudentTuition) this.getById(StudentTuition.class, ((BigInteger) obj[0]).longValue()); 
						stt.setRemindMethod("KIOSK");
						//stt.setRemondCount(stt.getRemondCount()+1);
						stt.setRemondCount(stt.getRemondCount() == null ? 1 : stt.getRemondCount()+1);
						stt.setKioskRemindDate(new Date());
						this.save(stt);
						System.out.println("TESTobj 1 == "+retVal);
						//si l'etudiant nous doit de l'argent on break la boucle
						
				}
			}    
			
			else 
			{
				System.out.println(" _____________________________deuxieme condition convertedLongPayer  "+convertedLongPayer+" "+convertedLongApayer);
				if ( (convertedLongPayer < convertedLongApayer) && !obj[7].toString().contains("REICID")  ) {
					retVal=true;
					System.out.println(" le montant payer est inferieur au montant Du a l'echeance ");
					StudentTuition stt = (StudentTuition) this.getById(StudentTuition.class, ((BigInteger) obj[0]).longValue()); 
					stt.setRemindMethod("KIOSK");
					//stt.setRemondCount(stt.getRemondCount()+1);
					stt.setRemondCount(stt.getRemondCount() == null ? 1 : stt.getRemondCount()+1);
					stt.setKioskRemindDate(new Date());
					this.save(stt);
					System.out.println("DANS LE BRIK 2 == "+convertedLongPayer+"*** "+retVal+" *** "+convertedLongApayer);
					break;
					
				}
				
				else if ( (convertedLongPayer < convertedLongApayer) && obj[7].toString().contains("REICID")  ) {
					retVal=false;
					System.out.println(" le montant concernant recide ");
					StudentTuition stt = (StudentTuition) this.getById(StudentTuition.class, ((BigInteger) obj[0]).longValue()); 
					stt.setRemindMethod("KIOSK");
					//stt.setRemondCount(stt.getRemondCount()+1);
					stt.setRemondCount(stt.getRemondCount() == null ? 1 : stt.getRemondCount()+1);
					stt.setKioskRemindDate(new Date());
					this.save(stt);
					System.out.println("TESTobj 2 == "+retVal);
									
				}
				
				else {
					retVal = false;
					  
						StudentTuition stt = (StudentTuition) this.getById(StudentTuition.class, ((BigInteger) obj[0]).longValue()); 
						stt.setRemindMethod("KIOSK");
						//stt.setRemondCount(stt.getRemondCount()+1);
						stt.setRemondCount(stt.getRemondCount() == null ? 1 : stt.getRemondCount()+1);
						stt.setKioskRemindDate(new Date());
						this.save(stt);
						System.out.println("TESTobj  2 == "+retVal);
						//si l'etudiant nous doit de l'argent on break la boucle
						 
				}
				
			}  

		}
		session.close();
		System.out.println("ES CE QUE L'ETUDIANT DOIT ? "+retVal);
		return retVal;
	}
	
	// 04-07-2024 vérifier si l'étudiant bénéficie d'une bourse
	public boolean checkIfStudentHasScholarship(Student st) {
		
		 boolean hasScholarship = false;

	
		    try (Session session = getHibernateTemplate().getSessionFactory().openSession()) {
		        
		    
		        Query query = session.createSQLQuery("SELECT HAS_SCHOLARSHIP FROM SENROLLMENT SE "
		                + "INNER JOIN STUDENT S ON SE.STUDENT_ID = S.STUDENT_ID "
		                + "INNER JOIN SCHOOLYEAR SY ON SE.SCHOOLYEAR_ID = SY.SCHOOLYEAR_ID "
		                + "WHERE SE.STUDENT_ID = ? AND "
		                + "NOW() BETWEEN SY.BEGIN_DATE AND SY.END_DATE")
		                .setParameter(0, st.getId());
		                
		        Boolean retQueryVal = (Boolean) query.uniqueResult();
		        
		        if (retQueryVal != null) {
		            hasScholarship = retQueryVal;
		        }else {
		        	hasScholarship = false;
		        }
		        
		    } catch (Exception exc) {
		        exc.printStackTrace();
		    }
		    
		    return hasScholarship;
	}
		    
	public boolean oweMoneyOld(Student st) {
		// TODO Auto-generated method stub 
		boolean retVal=false;
		Long daysBetweenPayAlerts = Utils.getConfig("DAYS_BETWEEN_PAY_ALERT") != null
				? Long.valueOf(Utils.getConfig("DAYS_BETWEEN_PAY_ALERT"))
				: 0l;
				System.out.println("Alert "+daysBetweenPayAlerts);
		Session session = getHibernateTemplate().getSessionFactory().openSession();

		String sqlQuery = "SELECT STT.STUDENT_TUITION_ID, PC.PAYMENT_COMMITMENT_ID, STT.KIOSK_REMIND_DATE, IFNULL(PC.DUE_DATE, "
				+" TT.DUE_DATE) DUE_DATE  ," 
				+" MAX(IFNULL(PC.AMOUNT,TT.AMOUNT)) AMOUNT_DUE, SUM(IFNULL(PAY.AMOUNT_PAID,0) + IFNULL(PAY.REBATE,0)) "  +" AMOUNT_PAID  "
				+" FROM STUDENT_TUITION STT INNER JOIN TUITION TT ON ( STT.TUITION_ID = TT.TUITION_ID )  LEFT OUTER JOIN "   
				+" (SELECT PAYMENT_COMMITMENT_ID, STUDENT_TUITION_ID, SUM(AMOUNT) AMOUNT_PAID, SUM(REBATE) REBATE FROM "
				+" PAYMENT GROUP BY PAYMENT_COMMITMENT_ID,STUDENT_TUITION_ID)  PAY   ON (STT.STUDENT_TUITION_ID = "  +" PAY.STUDENT_TUITION_ID)  LEFT OUTER JOIN " 
				+" PAYMENT_COMMITMENT PC ON (STT.STUDENT_TUITION_ID = PC.STUDENT_TUITION_ID) "  
				+" WHERE (STT.KIOSK_REMIND_DATE IS NULL OR DATE_ADD(STT.KIOSK_REMIND_DATE, INTERVAL " + daysBetweenPayAlerts  +" DAY) <= CURDATE()) "
				+ " AND IFNULL(PC.DUE_DATE, IFNULL(TT.DUE_DATE,CURDATE()))<=CURDATE() AND STT.STUDENT_ID=? "  
				+" AND STT.ENABLE = 1  AND IF(ISNULL(PC.ENABLE)=1, 1, PC.ENABLE=1) "  
				+" GROUP BY STT.KIOSK_REMIND_DATE, STT.STUDENT_TUITION_ID, PC.PAYMENT_COMMITMENT_ID, PC.DUE_DATE, TT.DUE_DATE " 
				+" HAVING SUM(IFNULL(PC.AMOUNT,TT.AMOUNT))> SUM(IFNULL(PAY.AMOUNT_PAID,0) + IFNULL(PAY.REBATE,0)) ";

		Query query = session.createSQLQuery(sqlQuery);
		query.setParameter(0, st.getId());

		List<Object[]> objects = query.list();
		
	    System.out.println("TEST == "+daysBetweenPayAlerts+"  "+objects.size());
		for (Object[] obj : objects) {
			retVal=true;
		   
		    System.out.println("--------------------------------");
			StudentTuition stt = (StudentTuition) this.getById(StudentTuition.class, ((BigInteger) obj[0]).longValue()); 
			stt.setRemindMethod("KIOSK");
			//stt.setRemondCount(stt.getRemondCount()+1);
			stt.setRemondCount(stt.getRemondCount() == null ? 1 : stt.getRemondCount()+1);
			stt.setKioskRemindDate(new Date());
			this.save(stt);
			System.out.println("TESTobj == "+obj);

		}
		session.close();

		return retVal;
	}
	
	
	public List<Mark> loadAllMarksForCourses() {
	    Session session = getHibernateTemplate().getSessionFactory().openSession();

	    Query query = session.createSQLQuery(
	        "SELECT M.* FROM MARK M " +
	        "INNER JOIN EXAM E ON E.EXAM_ID = M.EXAM_ID " +
	        "WHERE E.COURSE_ID IN (5178, 5177, 5179)"
	    ).addEntity(Mark.class); 

	    
	    List<Mark> results = query.list();
	    
	    session.close(); 
	    return results;
	}
	
	public StudentCourse loadStudentCourseByStudentIdAndCourseId(Long studentId, Long courseId) {
	    Session session = getHibernateTemplate().getSessionFactory().openSession();

	    Query query = session.createSQLQuery(
	        "SELECT * FROM STUDENT_COURSE WHERE STUDENT_ID = :studentId AND COURSE_ID = :courseId"
	    ).addEntity(StudentCourse.class)
	     .setParameter("studentId", studentId)
	     .setParameter("courseId", courseId);

	    StudentCourse result = (StudentCourse) query.uniqueResult();
	    
	    session.close(); 
	    return result;
	}
	
	//Vérifier si l'étudiant est inscrit dans un cycle d'études
	public boolean isStudentEnrolledInCycle(Student student, Long cycleId) {
	    
	    boolean isEnrolled = false;

	    try (Session session = getHibernateTemplate().getSessionFactory().openSession()) {

	        Query query = session.createSQLQuery(
	            "SELECT SE.ENROLLMENT_ID " +
	            "FROM SENROLLMENT SE " +
	            "INNER JOIN CLASS CL ON CL.CLASS_ID = SE.CLASS_ID " +
	            "INNER JOIN LEVELS LV ON LV.LEVEL_ID = CL.LEVEL_ID " +
	            "INNER JOIN COLLEGE CLG ON CLG.COLLEGE_ID = LV.COLLEGE_ID " +
	            "INNER JOIN CYCLE C ON C.CYCLE_ID = CLG.CYCLE_ID " +
	            "WHERE C.CYCLE_ID = ? AND SE.STUDENT_ID = ?"
	        )
	        .setParameter(0, cycleId)
	        .setParameter(1, student.getId());

	        List<?> results = query.list();
	        
	        isEnrolled = (results != null && !results.isEmpty());

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return isEnrolled;
	}
	

}
