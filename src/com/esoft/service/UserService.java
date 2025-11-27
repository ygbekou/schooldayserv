package com.esoft.service;

import java.util.Date;
import java.util.List;

import com.esoft.model.BaseEntity;
import com.esoft.model.Cico;
import com.esoft.model.Mark;
import com.esoft.model.SchoolYear;
import com.esoft.model.Student;
import com.esoft.model.StudentCourse;
import com.esoft.model.StudentTuitionVO;
import com.esoft.model.Teacher;
import com.esoft.model.Transaction;
import com.esoft.model.User;
import com.esoft.model.statistiques.FiliereStats;
import com.esoft.vo.SchoolingVO;
import com.esoft.vo.StudentVO;
import com.esoft.vo.TeacherOnlineRegistrationVo;

public interface UserService extends BaseService {
	public List<Long> getGroupeIdsByUser(Long utilisateurId);

	public User getUser(String email, String userName, String password);

	public void add(User user);

	public List<User> loadAllMembers();

	public List<User> loadAllMembersPending();

	public List<User> findMembers(String searchText);

	public List<User> getLeaders();

	public List<Transaction> getAllExpenses();
	
	public List<User> loadAllMembersWithOnlineStatus();
	
	public List<User> findMembers(String firstName, String lastName, String email);
	
	public List<SchoolingVO> getSchoolings(Long userId);
	
	public List<SchoolingVO> getSchoolings(Long userId, Long yearId);
	
	public List<BaseEntity> findUserByParent(Long parentId);
	
	public List<StudentVO> findStudentByParent(Long parentId);
	
	public List<User> findUsersByProject(Long studentProjectCollegeId);
	
	public List<User> loadAllBourseSifaUsers();
	
	public List<User> loadAllBourse1SifaUsers();
	
	public List<User> loadAllBourse2SifaUsers();
	
	public List<String> findUsersNames();

	public boolean oweMoney(Student st);
	
	public boolean checkIfStudentHasScholarship(Student st);

	public List<Cico> getTodayUserCICO(User user, Date date1);
	
	public Cico getLastTeacherCicoByDate(User user, Date date);
	
	public Cico getSecondTeacherCicoByDate(User user, Date date);
	
	public Cico getLastTeacherCico(User user);
	
	public List<StudentTuitionVO> getPaymentDue();
	
	public List<StudentTuitionVO> getLatePaymentsBySchoolYear(SchoolYear schoolYear);
	
	public List<User> getNewUserAdd(String text);
	
	public List<Cico> getADateCico(User user, Date date1);

	public List<TeacherOnlineRegistrationVo> findTeacherOnlineRegistrationBySchoolYear(Long schoolYearId);
	
	public List<Mark> loadAllMarksForCourses();
	
	public StudentCourse loadStudentCourseByStudentIdAndCourseId(Long studentId, Long courseId);
	
	public boolean isStudentEnrolledInCycle(Student student, Long cycleId);
	

	
	

}
