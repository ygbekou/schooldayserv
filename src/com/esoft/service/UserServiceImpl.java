package com.esoft.service;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.esoft.dao.UserDaoImpl;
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

@Service("userService")
// @Scope("session")
public class UserServiceImpl extends BaseServiceImpl implements UserService {

	@Autowired
	@Qualifier("userDao")
	private UserDaoImpl userDao;

	@Transactional(readOnly = false)
	public User getUser(String nom, String userName, String password) {
		return userDao.getUser(nom, userName, password);
	}

	public List<Long> getGroupeIdsByUser(Long utilisateurId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Transactional(readOnly = false)
	public void add(User user) {
		if (user.getSex() != null && user.getSex().equals("M")) {
			if (user.getPic() == null || user.getPic().equals("user.jpg") || user.getPic().equals("female.png")) {
				user.setPic("male.png");
			}
		} else {
			if (user.getPic() == null || user.getPic().equals("user.jpg") || user.getPic().equals("male.png")) {
				user.setPic("female.png");
			}
		}
		userDao.save(user);
	}

	public List<Long> getRolesIdsForUser(Long idParameter, Class<User> class1) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<User> loadAllMembers() {
		// TODO Auto-generated method stub
		return userDao.loadAllMembers();
	}

	@Override
	public List<User> loadAllMembersPending() {
		// TODO Auto-generated method stub
		return userDao.loadAllMembersPending();
	}

	@Override
	public List<User> findMembers(String searchText) {
		// TODO Auto-generated method stub
		return userDao.findMembers(searchText);
	}

	@Override
	public List<User> getLeaders() {
		// TODO Auto-generated method stub
		return userDao.getLeaders();
	}

	@Override
	public List<Transaction> getAllExpenses() {
		// TODO Auto-generated method stub
		return userDao.getAllExpenses();
	}

	@Override
	public List<User> loadAllMembersWithOnlineStatus() {
		return userDao.loadAllUsersWithOnlineStatus();
	}

	@Override
	public List<User> findMembers(String firstName, String lastName, String email) {
		// TODO Auto-generated method stub
		return userDao.findMembers(firstName, lastName, email);
	}

	public List<SchoolingVO> getSchoolings(Long userId) {
		return this.userDao.getSchoolings(userId);
	}

	public List<SchoolingVO> getSchoolings(Long userId, Long yearId) {
		return this.userDao.getSchoolings(userId, yearId);
	}

	public List<BaseEntity> findUserByParent(Long parentId) {
		return this.userDao.findUserByParent(parentId);
	}

	public List<User> findUsersByProject(Long studentProjectCollegeId) {
		return this.userDao.findUsersByProject(studentProjectCollegeId);
	}
	
	public List<User> loadAllBourseSifaUsers() {
		return this.userDao.loadAllBourseSifaUsers();
	}
	
	public List<User> loadAllBourse1SifaUsers() {
		return this.userDao.loadAllBourse1SifaUsers();
	}
	
	public List<User> loadAllBourse2SifaUsers() {
		return this.userDao.loadAllBourse2SifaUsers();
	}

	public List<StudentVO> findStudentByParent(Long parentId) {
		return this.userDao.findStudentByParent(parentId);
	}

	public List<String> findUsersNames() {
		return this.userDao.findUsersNames();
	}

	@Override
	@Transactional(readOnly = false)
	public boolean oweMoney(Student st) {
		// TODO Auto-generated method stub
		return this.userDao.oweMoney(st);
	}
	
	public boolean checkIfStudentHasScholarship(Student st) {
		// TODO Auto-generated method stub
		return this.userDao.checkIfStudentHasScholarship(st);
	}

	@Override
	public List<Cico> getTodayUserCICO(User user, Date date1) {
		// TODO Auto-generated method stub
		return this.userDao.getTodayUserCICO(user, date1);
	}
	
	public Cico getLastTeacherCicoByDate(User user, Date date) {
		
		return this.userDao.getLastTeacherCicoByDate(user, date);
	}
	
	public Cico getSecondTeacherCicoByDate(User user, Date date) {
		
		return this.userDao.getSecondTeacherCicoByDate(user, date);
		
	}
	
	public Cico getLastTeacherCico(User user) {
		// TODO Auto-generated method stub
		return this.userDao.getLastTeacherCico(user);
	}

	public List<StudentTuitionVO> getPaymentDue() {
		return userDao.getPaymentDue();
	}
	

	
	public List<StudentTuitionVO> getLatePaymentsBySchoolYear(SchoolYear schoolYear) {
		return userDao.getLatePaymentsBySchoolYear(schoolYear);
	}
	
	public List<User> getNewUserAdd(String text){
		return userDao.getNewUserAdd(text);
	}
	
	public List<Cico> getADateCico(User user, Date date1){
		return userDao.getADateCico(user, date1);
	}
	
	public List<TeacherOnlineRegistrationVo> findTeacherOnlineRegistrationBySchoolYear(Long schoolYearId){
		return userDao.findTeacherOnlineRegistrationBySchoolYear(schoolYearId);
	}
	
	public List<Mark> loadAllMarksForCourses() {
		return userDao.loadAllMarksForCourses();
	}
	
	public StudentCourse loadStudentCourseByStudentIdAndCourseId(Long studentId, Long courseId) {
		return userDao.loadStudentCourseByStudentIdAndCourseId(studentId,courseId);
	}
	
	public boolean isStudentEnrolledInCycle(Student student, Long cycleId) {
		return userDao.isStudentEnrolledInCycle(student, cycleId);
	}

	
}
