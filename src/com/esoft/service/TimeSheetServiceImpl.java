package com.esoft.service;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.esoft.dao.BaseDao;
import com.esoft.dao.TimeSheetDao;
import com.esoft.model.BaseEntity;
import com.esoft.model.Cico;
import com.esoft.model.Classe;
import com.esoft.model.Course;
import com.esoft.model.Level;
import com.esoft.model.Student;
import com.esoft.model.StudentEnrollment;
import com.esoft.model.Subject;
import com.esoft.model.Teacher;
import com.esoft.model.TimePeriod;
import com.esoft.model.TimeSheetEntry;
import com.esoft.model.TimeSheetEntryDetail;
import com.esoft.model.TimeSheetEntryType;
import com.esoft.model.TimeSheetHourType;
import com.esoft.model.TimeSheetPeriod;
import com.esoft.model.TimeSheetStatus;
import com.esoft.model.User;
import com.esoft.util.DateUtil;
import com.esoft.vo.CourseVO;
import com.esoft.vo.TimeSheetEntryDto;
import com.esoft.vo.TimeSheetEntryGroupDto;

@Service("timeSheetService")
public class TimeSheetServiceImpl extends BaseServiceImpl implements TimeSheetService {

	@Autowired
	@Qualifier("timeSheetDao")
	private TimeSheetDao timeSheetDao;

	@Autowired
	UserService userService;
	
	@Autowired
	@Qualifier("baseDao")
	private BaseDao baseDao;


	
	@Override
	public List<TimeSheetEntryGroupDto> getTimeSheetEntryGroupDtos(Long teacherId) {
		return this.getTimeSheetEntryGroupDtos(teacherId, null);
	}
	
	@Override
	public List<TimeSheetEntryGroupDto> getCourseTimeSheetEntryGroupDtos(Long courseId) {
		return this.getCourseTimeSheetEntryGroupDtos(courseId, null);
//		return this.getCourseTimeSheetEntryGroupDtosByCourseId(courseId);
	}

	public List<TimeSheetEntryGroupDto> getTimeSheetEntryGroupDtos(Long teacherId, Long timeSheetEntryId) {
		List<TimeSheetEntry> timeSheetEntries = this.timeSheetDao.getTimeSheetEntries(teacherId, timeSheetEntryId);

		List<TimeSheetEntryGroupDto> dtos = new ArrayList<TimeSheetEntryGroupDto>();

		for (TimeSheetEntry timeSheetEntry : timeSheetEntries) {
			dtos.add(new TimeSheetEntryGroupDto(
					timeSheetEntry.getId() == 0 ? null : timeSheetEntry.getId(),
					timeSheetEntry.getTeacher() != null ? timeSheetEntry.getTeacher().getId() : null,
					timeSheetEntry.getApprover() != null ? timeSheetEntry.getApprover():null, 
					timeSheetEntry.getTimeSheetPeriod(),
					timeSheetEntry.getTimeSheetStatus(), 
					timeSheetEntry.getHours(), 
					timeSheetEntry.getComments(),
					null,
					timeSheetEntry.getCourse() !=null ? timeSheetEntry.getCourse().getId() : null
					));
		}

		return dtos;
	}
	
	public List<TimeSheetEntryGroupDto> getCourseTimeSheetEntryGroupDtos(Long courseId, Long timeSheetEntryId) {
		List<TimeSheetEntry> timeSheetEntries = this.timeSheetDao.getCourseTimeSheetEntries(courseId, timeSheetEntryId);

		List<TimeSheetEntryGroupDto> dtos = new ArrayList<TimeSheetEntryGroupDto>();

		for (TimeSheetEntry timeSheetEntry : timeSheetEntries) {
			dtos.add(new TimeSheetEntryGroupDto(timeSheetEntry.getId() == 0 ? null : timeSheetEntry.getId(),
					timeSheetEntry.getTeacher() != null ? timeSheetEntry.getTeacher().getId() : null,
					timeSheetEntry.getApprover(), timeSheetEntry.getApproverDCMC(),timeSheetEntry.getApproverSG(),
					timeSheetEntry.getTimeSheetPeriod(),
					timeSheetEntry.getTimeSheetStatus(), timeSheetEntry.getTimeSheetStatusDCMC(), timeSheetEntry.getTimeSheetStatusSG(), 
					timeSheetEntry.getHours(), timeSheetEntry.getComments(),null,
					timeSheetEntry.getCourse().getId() !=null ? timeSheetEntry.getCourse().getId() : null
					));
		}

		return dtos;
	}
	
	
//	public List<TimeSheetEntryGroupDto> getCourseTimeSheetEntryGroupDtosByCourseId(Long courseId) {
//		List<TimeSheetEntry> timeSheetEntries = this.timeSheetDao.getCourseTimeSheetEntries(courseId, null);
//		System.out.println("je passe par ici");
//		List<TimeSheetEntryGroupDto> dtos = new ArrayList<TimeSheetEntryGroupDto>();
//		List<Long> timeSheetEntryIds = new ArrayList<Long>();
//
//		for (TimeSheetEntry timeSheetEntry : timeSheetEntries) {
//			Long id = timeSheetEntry.getTimeSheetPeriod().getId() == 0 ? null : timeSheetEntry.getTimeSheetPeriod().getId();
//			
//			dtos.add(new TimeSheetEntryGroupDto(id,
//					timeSheetEntry.getTeacher() != null ? timeSheetEntry.getTeacher().getId() : null,
//					timeSheetEntry.getApprover(), timeSheetEntry.getApproverDCMC(),timeSheetEntry.getApproverSG(),
//					timeSheetEntry.getTimeSheetPeriod(),
//					timeSheetEntry.getTimeSheetStatus(), timeSheetEntry.getTimeSheetStatusDCMC(), timeSheetEntry.getTimeSheetStatusSG(), 
//					this.getAllHours(this.getTimeSheetEntryByPeriodId(timeSheetEntries, id)), 
//					timeSheetEntry.getComments(),null,
//					timeSheetEntry.getCourse().getId() !=null ? timeSheetEntry.getCourse().getId() : null
//					));
//		}
//
//		return dtos;
//	}
//	
//	public List<TimeSheetEntry> getTimeSheetEntryByPeriodId(List<TimeSheetEntry> timeSheetEntries, Long periodId){
//		List<TimeSheetEntry> s = new ArrayList<TimeSheetEntry>();
//		for (TimeSheetEntry timeSheetEntry : timeSheetEntries) {
//			if(timeSheetEntry.getTimeSheetPeriod() != null && timeSheetEntry.getTimeSheetPeriod().getId() == periodId) {
//				s.add(timeSheetEntry);
//			}
//		}
//		return s;
//	}
//	public Double getAllHours(List<TimeSheetEntry> timeSheetEntries) {
//		double s = 0;
//		for (TimeSheetEntry timeSheetEntry : timeSheetEntries) {
//			s += timeSheetEntry.getHours().doubleValue();
//		}
//		return s;
//	}
//	

	@Override
	public List<TimeSheetEntryDto> getTimeSheetEntryDtos(Long timeSheetEntryId, Long teacherId,
			TimeSheetPeriod timeSheetPeriod) {

		TimeSheetEntry timeSheetEntry = null;
		if (timeSheetEntryId == null) {
			TimeSheetEntry tse = timeSheetDao.getTimeSheetEntry(teacherId, timeSheetPeriod.getId());
			timeSheetEntryId = tse != null ? tse.getId() : null;
		}
		List<TimeSheetEntryDetail> timeSheetEntryDetails = null;
		if (timeSheetEntryId != null) {
			timeSheetEntry = (TimeSheetEntry) getById(TimeSheetEntry.class, timeSheetEntryId);
			timeSheetEntryDetails = this.timeSheetDao.getTimeSheetEntryDetails(timeSheetEntryId);
		}

		List<TimeSheetEntryType> tsets = (List) loadAll(TimeSheetEntryType.class);
		List<TimeSheetHourType> tshts = (List) loadAll(TimeSheetHourType.class);

		List<TimeSheetEntryDto> dtos = new ArrayList<TimeSheetEntryDto>();

		boolean needToShow = false;
		for (TimeSheetEntryType tset : tsets) {
			for (TimeSheetHourType tsht : tshts) {
				needToShow = timeSheetEntry == null || timeSheetEntry.getTimeSheetStatus().getId() == 1L
						|| timeSheetEntry.getTimeSheetStatus().getId() == 3L;
				TimeSheetEntryDto dto = new TimeSheetEntryDto();
				dto.setTimeSheetHourType(tsht);
				dto.setTimeSheetEntryType(tset);

				for (int i = 1; i <= 7; i++) {
					TimeSheetEntryDetail detail = null;
					if (timeSheetEntry != null) {
						detail = getExistingDetail(timeSheetEntryDetails, tset, tsht,
								DateUtil.addDays(timeSheetPeriod.getStartDate(), i - 1));
					}

					if (detail == null) {
						detail = new TimeSheetEntryDetail(null, timeSheetEntry, tset, tsht,
								DateUtil.addDays(timeSheetPeriod.getStartDate(), i - 1), new Double(0));
					} else {
						detail.setTimeSheetDate(DateUtil.addDays(timeSheetPeriod.getStartDate(), i - 1));
						needToShow = true;
					}

					Method method;
					try {
						method = dto.getClass().getMethod("setDetail" + i, TimeSheetEntryDetail.class);
						method.invoke(dto, detail);

					} catch (NoSuchMethodException | SecurityException | IllegalAccessException
							| IllegalArgumentException | InvocationTargetException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}

				}

				if (needToShow)
					dtos.add(dto);
			}
		}

		return dtos;
	}
	
	
	public Double getTotalHours(List<TimeSheetEntryDetail> timeSheetEntryDetails, Date d) {
		double totalHours = 0;
		for (Iterator iterator = timeSheetEntryDetails.iterator(); iterator.hasNext();) {
			TimeSheetEntryDetail timeSheetEntryDetail = (TimeSheetEntryDetail) iterator.next();
			
			if(timeSheetEntryDetail != null && timeSheetEntryDetail.getTimeSheetDate() != null && timeSheetEntryDetail.getTimeSheetDate().equals(d)) {
				totalHours += timeSheetEntryDetail.getHours().doubleValue();
			}
		}
		return totalHours;
	}
	public List<TimeSheetEntryDto> getCourseTimeSheetEntryDtos(Long timeSheetEntryId, Long courseId,
			TimeSheetPeriod timeSheetPeriod) {
		double totalHours = 0; 
		TimeSheetEntry timeSheetEntry = null;
		if (timeSheetEntryId == null) {
			TimeSheetEntry tse = timeSheetDao.getCourseTimeSheetEntry(courseId, timeSheetPeriod.getId());
			System.out.println("TimeSheetEntry : "+tse);
			timeSheetEntryId = tse != null ? tse.getId() : null;
		}
		List<TimeSheetEntryDetail> timeSheetEntryDetails = null;
		if (timeSheetEntryId != null) {
			System.out.println("TimeSheetEntryId : "+timeSheetEntryId);
			timeSheetEntry = timeSheetDao.getCourseTimeSheetEntry(courseId, timeSheetPeriod.getId());
			System.out.println("TimeSheetEntry : "+timeSheetEntry);
			timeSheetEntryDetails = this.timeSheetDao.getTimeSheetEntryDetails(timeSheetEntryId);
			for (Iterator iterator = timeSheetEntryDetails.iterator(); iterator.hasNext();) {
				TimeSheetEntryDetail timeSheetEntryDetail = (TimeSheetEntryDetail) iterator.next();
				totalHours += timeSheetEntryDetail.getHours().doubleValue();
				System.out.println("timeSheet Detail : "+timeSheetEntryDetail);
			}
		}

		List<TimeSheetEntryType> tsets = (List) loadAll(TimeSheetEntryType.class);
		List<TimeSheetHourType> tshts = (List) loadAll(TimeSheetHourType.class);

		List<TimeSheetEntryDto> dtos = new ArrayList<TimeSheetEntryDto>();

		boolean needToShow = false;
		for (TimeSheetEntryType tset : tsets) {
			for (TimeSheetHourType tsht : tshts) {
				needToShow = timeSheetEntry == null || timeSheetEntry.getTimeSheetStatus().getId() == 1L
						|| timeSheetEntry.getTimeSheetStatus().getId() == 3L;
				TimeSheetEntryDto dto = new TimeSheetEntryDto();
				dto.setTimeSheetHourType(tsht);
				dto.setTimeSheetEntryType(tset);

				for (int i = 1; i <= 7; i++) {
					TimeSheetEntryDetail detail = null;
					if (timeSheetEntry != null) {
						detail = getExistingDetail(timeSheetEntryDetails, tset, tsht,
								DateUtil.addDays(timeSheetPeriod.getStartDate(), i - 1));
					}

					if (detail == null) {
						detail = new TimeSheetEntryDetail(null, timeSheetEntry, tset, tsht,
								DateUtil.addDays(timeSheetPeriod.getStartDate(), i - 1), new Double(0));
					} else {
						detail.setTimeSheetDate(DateUtil.addDays(timeSheetPeriod.getStartDate(), i - 1));
						needToShow = true;
//						detail.setHours(new Double(totalHours)); comment by adabounou k.v 13/07/2022
						detail.setHours(this.getTotalHours(timeSheetEntryDetails, detail.getTimeSheetDate()));
					}
					

					Method method;
					try {
						method = dto.getClass().getMethod("setDetail" + i, TimeSheetEntryDetail.class);
						method.invoke(dto, detail);

					} catch (NoSuchMethodException | SecurityException | IllegalAccessException
							| IllegalArgumentException | InvocationTargetException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}

				}

				if (needToShow) {
					//System.out.println(totalHours+"..................");
					//dto.setTotalHours(new Double(totalHours));
					//dto.setTotalHoursDetailsLists(new Double(totalHours));
					dtos.add(dto);
				}
					
			}
		}

		return dtos;
	}

	private TimeSheetEntryDetail getExistingDetail(List<TimeSheetEntryDetail> existingDetails, TimeSheetEntryType tset,
			TimeSheetHourType tsht, Date detailDate) {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
		if (existingDetails == null) {
			return null;
		}

		for (TimeSheetEntryDetail detail : existingDetails) {
			if (tset.getId() == detail.getTimeSheetEntryType().getId()
					&& tsht.getId() == detail.getTimeSheetHourType().getId()
					&& sdf.format(detailDate).compareTo(sdf.format(detail.getTimeSheetDate())) == 0) {
				return detail;
			}
		}

		return null;
	}

	@Override
	public TimeSheetEntryGroupDto saveTimeSheetEntryWithDetails(TimeSheetEntryGroupDto timeSheetEntryGroup) {

		TimeSheetEntry timeSheetEntry = null;

		if (timeSheetEntryGroup.getId() == null) {
			timeSheetEntry = new TimeSheetEntry(
					null, 
					new Teacher(timeSheetEntryGroup.getTeacherId()),
					//new User(timeSheetEntryGroup.getApprover().getId()),
					null,
					timeSheetEntryGroup.getTimeSheetPeriod(), 
					timeSheetEntryGroup.getComments(),
					timeSheetEntryGroup.getHours(), 
					new TimeSheetStatus(1L, null),
					new TimeSheetStatus(1L, null),
					new TimeSheetStatus(1L, null),
					new Course(timeSheetEntryGroup.getCourseId()));
			System.out.println("Debut save : "+timeSheetEntry.toString());
			baseDao.save(timeSheetEntry);
			System.out.println("Fin save : "+timeSheetEntry.toString());
		} else {

			System.out.println(" TimeSheetEntryId "+timeSheetEntryGroup.getId());
			timeSheetEntry = (TimeSheetEntry) getById(TimeSheetEntry.class, timeSheetEntryGroup.getId());
			
			System.out.println(" Total heure : "+timeSheetEntryGroup.getHours());
			timeSheetEntry.setHours(timeSheetEntryGroup.getHours());
			timeSheetEntry.setTimeSheetStatus(new TimeSheetStatus(1L, null));
			timeSheetEntry.setComments(timeSheetEntryGroup.getComments());
			// Delete all existings
			Map<String, Long> ids = new HashMap<String, Long>();
			ids.put("timeSheetEntry", timeSheetEntry.getId());
			
			System.out.println("Debut delete : "+timeSheetEntry.toString());
			this.baseDao.deleteByParentIds("TimeSheetEntryDetail", ids);
			this.baseDao.flush();
		}

		for (TimeSheetEntryDto timeEntryLine : timeSheetEntryGroup.getTimeSheetEntries()) {
			for (int i = 1; i <= 7; i++) {
				Method method;
				try {
					method = timeEntryLine.getClass().getMethod("getDetail" + i, null);
					TimeSheetEntryDetail detail = (TimeSheetEntryDetail) method.invoke(timeEntryLine, null);
					detail.setId(null);
					
					if (detail.getHours()!=null && detail.getHours() > 0) {
						detail.setTimeSheetEntry(timeSheetEntry);
						System.out.println("Debut detail save : "+detail);
						baseDao.save(detail);
					}

				} catch (NoSuchMethodException | SecurityException | IllegalAccessException | IllegalArgumentException
						| InvocationTargetException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}

			}
		}

//		return this.getTimeSheetEntryGroupDtos(timeSheetEntryGroup.getTeacherId(), timeSheetEntryGroup.getId()).get(0);
		return this.getCourseTimeSheetEntryGroupDtos(timeSheetEntryGroup.getCourseId(), timeSheetEntryGroup.getId()).get(0);

	}

	public void deleteTimeSheetEntry(Long timeSheetEntryId) {
		// Delete all existings
		Map<String, Long> ids = new HashMap<String, Long>();
		ids.put("timeSheetEntry", timeSheetEntryId);

		this.baseDao.deleteByParentIds("TimeSheetEntryDetail", ids);

		this.baseDao.deleteById("TimeSheetEntry", timeSheetEntryId);
		this.baseDao.flush();
	}
	
	
	
	
	
	//get all cours of teacher by cours and time sheet entry detail
	public List<CourseVO> getAllCoursesOfTeacherByCourseAndTimeSheetEntryDetail(Course course, TimeSheetEntryDetail detail) {
		return this.timeSheetDao.getAllCoursesOfTeacherByCourseAndTimeSheetEntryDetail(course, detail);
	}
	
	//save all time sheet entry detail
	public TimeSheetEntryDetail saveAllTimeSheetDetailByCourse(Long userId, String teacherMatricule, List<CourseVO> listeCoursesToDo) {
		return this.timeSheetDao.saveAllTimeSheetDetailByCourse(userId, teacherMatricule, listeCoursesToDo);
	}
	
	//get all time sheet entry detail cours class of teacher by cours and time sheet entry detail
	public List<TimeSheetEntryDetail> getAllTimeSheetEntryDetailsCourseClassOfTeacherByTimeSheetEntryDetail(TimeSheetEntryDetail detail) {
		return this.timeSheetDao.getAllTimeSheetEntryDetailsCourseClassOfTeacherByTimeSheetEntryDetail(detail);
	}
	
	
	//recuperer time sheet entry detail d'une matiere dans une journee d'une intervention
	public List<TimeSheetEntryDetail> getAllTimeSheetEntryDetailsSubjectOfTeacherByTimeSheetEntryDetail(TimeSheetEntryDetail detail){
		return this.timeSheetDao.getAllTimeSheetEntryDetailsSubjectOfTeacherByTimeSheetEntryDetail(detail);
	}
		
	//edit all time sheet entry detail
	public List<TimeSheetEntryDetail> editAllTimeSheetDetail(List<TimeSheetEntryDetail> listeTimeSheetEntryDetail){
		return this.timeSheetDao.editAllTimeSheetDetail(listeTimeSheetEntryDetail);
	}
	
	//edit all time sheet entry detail
	public String deleteAllTimeSheetDetail(List<TimeSheetEntryDetail> listeTimeSheetEntryDetail) {
		return this.timeSheetDao.deleteAllTimeSheetDetail(listeTimeSheetEntryDetail);
	}
	
	//update all time sheet entry detail haven't the endtime date
	public void updateAllTimeSheetDetailAutomatic(Long courseId) {
		Course c = (Course) this.baseDao.getById(Course.class, courseId);
		Long yearId = c.getSchoolYear().getId();
		System.out.println(yearId);
		for(int i = c.getBeginDate().getMonth()+1; i <= c.getEndDate().getMonth()+1; i++) {
			System.out.println(i);
			this.baseDao.getTimeSheetEntryDetailsByYearIdAndMonthIdWithCourseId(yearId, new Long(i), courseId);
		}
		
	}
	
	//Service to check if the teacher has done course
	public boolean checkIfTeacherHasDoneCourse(String matricule) {
		List<CourseVO> listCourseToDoVo = this.baseDao.getListCourseVOTeacherHadDoByMatricule(matricule);
		System.out.println("nombre de cours: "+listCourseToDoVo.size());
		Date date = new Date();
		java.time.LocalDateTime lDT = null;
		List<CourseVO> listCourseToHaveHadDo = new ArrayList<CourseVO>();
		for(int i = 0; i < listCourseToDoVo.size(); i++)  {
			if(listCourseToDoVo.get(i).getBeginDate() != null && listCourseToDoVo.get(i).getEndDate() != null) {
				lDT = java.time.LocalDateTime.now().withHour(listCourseToDoVo.get(i).getEndHourTimePeriod().intValue()).withMinute(listCourseToDoVo.get(i).getEndMinuteTimePeriod().intValue());
				if(!lDT.isAfter(date.toInstant()
						.atZone(ZoneId.systemDefault())
						.toLocalDateTime())) {
					listCourseToHaveHadDo.add(listCourseToDoVo.get(i));

				}
			}
		}
		
		if(!listCourseToHaveHadDo.isEmpty()) { 
			for(CourseVO c: listCourseToHaveHadDo) {
				List<TimeSheetEntry> d = this.timeSheetDao.loadTimeSheetEntryToHaveDoVoPreview(c.getId());
				if(d.isEmpty()) {
					//System.out.println("Pas fait cours");
					return true;
				}
			}
		}
//		System.out.println("Fait cours");
//		System.out.println(listCourseToDoVo);
		return false;
	}
	
	public List<CourseVO> listeDayCourseNoteDone() {
		List<CourseVO> listCourseToDoVo = this.baseDao.getTodayTimeTableCourse();
		// System.out.println("nombre de cours: "+listCourseToDoVo.size());
		Date date = new Date();
		java.time.LocalDateTime lDT = null;
		List<CourseVO> courseNotDone = new ArrayList<CourseVO>();
		
		if(!listCourseToDoVo.isEmpty()) { 
			for(CourseVO c: listCourseToDoVo) {
				List<TimeSheetEntry> d = this.timeSheetDao.loadTimeSheetEntryToHaveDoVoPreview(c.getId());
				if(d.isEmpty()) {
					courseNotDone.add(c);
					 
					for(CourseVO cv: courseNotDone){
//						Course cours = (Course)this.baseDao.getById(Course.class, cv.getId());
						Teacher t = (Teacher)this.baseDao.getById(Teacher.class, cv.getTeacherId());
						System.out.print(cv.getBeginHourTimePeriod()+" à "+ cv.getEndHourTimePeriod()+" ");
						//						System.out.print(cours.getSubject().getName()+" ");
												System.out.print(t.getName()+" "+t.getId());
						//					System.out.println(cours.getClasse().getLevel().getName());
					}
				}
			}
		}
		// System.out.println("Fait cours");
		
		return courseNotDone;
	}
	public Map<StringBuilder, List<Level>> listeSubjectByMatriculeByPeriod(String matricule){
		List<CourseVO> listeCourseVO = this.listeDayCourseNoteDone();
		List<CourseVO> teacherCourseVo = new ArrayList<>();
		List<Level> teacherCoursLevels = new ArrayList<>();
		
		List<Long> uniqueTimePeriodIds = new  ArrayList<>();
		Map<StringBuilder, List<Level>> teacherCoursLevel = new HashMap<>();
		StringBuilder courseIds = new StringBuilder();
		CourseVO active = null;
		
		for(CourseVO cref : listeCourseVO){
			if(cref.getMatricule().equalsIgnoreCase(matricule)){
				
				Course course = (Course)this.baseDao.getById(Course.class, cref.getId());
				Date date = new Date();
				java.time.LocalDateTime lDTBegin = java.time.LocalDateTime.now().withHour(cref.getBeginHourTimePeriod().intValue())
						.withMinute(cref.getBeginMinuteTimePeriod().intValue());
				
				java.time.LocalDateTime lDTEnd = java.time.LocalDateTime.now()
						.withHour(cref.getEndHourTimePeriod().intValue()).withMinute(cref.getEndMinuteTimePeriod().intValue());
				java.time.LocalDateTime lDTENow = date.toInstant().atZone(ZoneId.systemDefault())
						.toLocalDateTime();
			
				Short sh = course.getTeacherDelayCheck();
				System.out.println("Tester si le cours est déja vérifié au cour de la day  ");
				System.out.println(course.getTeacher().getId()+" ++TOUI++ "+course.getTeacherDelayCheck());
				if(course.getTeacherDelayCheck()==null && lDTENow.isBefore(lDTEnd) || lDTENow.isAfter(lDTBegin)){
					// Pas encore vérifié aujourd'hui et que l'heure de fin n'est pas encore arrivée
					System.out.println("Pas encore testé aujourd'hui ");
					teacherCourseVo.add(cref);
					courseIds.append(course.getId()+"|");
					
				}
				else if(course.getTeacherDelayCheck()==0 && lDTBegin.isBefore(lDTENow) && lDTEnd.isAfter(lDTENow)){
					// Pas encore vérifié aujourd'hui et que l'heure de fin n'est pas encore arrivée
					System.out.println("Pas encore testé aujourd'hui ");
					teacherCourseVo.add(cref);
					courseIds.append(course.getId()+"|");
				}
				
				else if(course.getTeacherDelayCheck()==0 && lDTBegin.isBefore(lDTENow) && lDTEnd.isBefore(lDTENow)){
					// L'enseignant est absent
					System.out.println("++++++++++++++++++++++++++++++++++++++++++222 ");
					teacherCourseVo.add(cref);
					courseIds.append(course.getId()+"|");
					
				}else if(course.getTeacherDelayCheck()==1 && lDTBegin.isBefore(lDTENow) && lDTEnd.isBefore(lDTENow)){
					// L'enseignant est absent
					System.out.println("++++++++++++++++++++++++++++++++++++++ ");
					teacherCourseVo.add(cref);
					courseIds.append(course.getId()+"|");
					
				}
				System.out.println("FIN TESTING... ");
				System.out.println("CONTINU "+course.getTeacher().getId());
			}
			
		}
		
		System.out.println("TAILLLE+++++ "+teacherCourseVo.size());
		// Si l'enseignant n'a pas encore badgé
		if(teacherCourseVo.size()>0){
			System.out.println("ETUDIANT NA PAS BADGET ");
			List<CourseVO> clear =  new ArrayList<>();
			List<CourseVO> samePerdiodCourseVo = null;
			
			for(CourseVO c:  teacherCourseVo){
				TimePeriod tp = (TimePeriod)this.baseDao.getById(TimePeriod.class, c.getTimePeriodId().longValue());
				if(!uniqueTimePeriodIds.contains(tp.getId().longValue())){
					uniqueTimePeriodIds.add(tp.getId().longValue());
				}
				
				
			}
			
			
			for(Long l: uniqueTimePeriodIds){
				
				TimePeriod tp = (TimePeriod)this.baseDao.getById(TimePeriod.class, l.longValue());
				
				samePerdiodCourseVo =this.getTeacherCoursByPeriod(tp.getBeginHour().intValue(), tp.getEndHour().intValue(), teacherCourseVo);
				if(!samePerdiodCourseVo.isEmpty()){
					String[] subject = new String[1];
					
					for(CourseVO cv: samePerdiodCourseVo){
						Course course = (Course)this.baseDao.getById(Course.class, cv.getId());
						
							
							Level level = course.getClasse().getLevel();
							subject[0] = course.getSubject().getName();
							teacherCoursLevels.add(level);
						
						
					}
					Teacher teacher = (Teacher)this.baseDao.getById(Teacher.class, samePerdiodCourseVo.get(0).getTeacherId());
					String beginHour = samePerdiodCourseVo.get(0).getBeginHourTimePeriod().toString();
					String beginMinute = samePerdiodCourseVo.get(0).getBeginMinuteTimePeriod().toString();
					String endHour = samePerdiodCourseVo.get(0).getEndHourTimePeriod().toString();
					String endMinute = samePerdiodCourseVo.get(0).getEndMinuteTimePeriod().toString();
					StringBuilder info = new StringBuilder();
					info.append(teacher.getLastName()+" "+teacher.getFirstName()+":"+beginHour+":"+beginMinute+":"+endHour+":"+endMinute);
					info.append(":"+beginHour+"H"+beginMinute+" à "+ endHour+"H"+endMinute);
					info.append(":"+subject[0]+":");
					info.append(":"+teacher.getUser().getPhone()!=null ? teacher.getUser().getPhone():""+"/"+teacher.getUser().getCellPhone()!=null?
							teacher.getUser().getCellPhone(): "");
					info.append(":"+courseIds);
					teacherCoursLevel.put(info, teacherCoursLevels);
				}
				samePerdiodCourseVo.clear();
				teacherCoursLevels=new ArrayList<>();
			}
			
		}
		for(StringBuilder sb: teacherCoursLevel.keySet()){
			System.out.println(sb+ " "+ teacherCoursLevel.get(sb));
		}
		return teacherCoursLevel;
	}
	
	
	public Map<Long, List<CourseVO>> getStudentHaveCourseToDay(){
		// List<Student> retList = new ArrayList<Student>();
		// List<Student> studentNotBadge = new ArrayList<Student>();
		List<CourseVO> todayCourse = this.baseDao.getAllStudentTodayCourse();
		
		List<CourseVO> studentTodayCourse = new ArrayList<>();
		List<Cico> cicos = new ArrayList<>();
		
		List<Long> stIds = new ArrayList<>();
		Map<Long, List<CourseVO>> map = new HashMap<>();
		if(!todayCourse.isEmpty()){
			
			for(CourseVO c: todayCourse){
				if(!stIds.contains(c.getStudentId().longValue()))
					stIds.add(c.getStudentId().longValue());
			}
		}
		
		if(!stIds.isEmpty()){
			System.out.println("----debut------------------------------------------------------------"+stIds.size());
			for(Long id: stIds){
			
				for(CourseVO c: todayCourse){
					if(c.getStudentId().longValue()==id){
						Student st = (Student)this.baseDao.getById(Student.class, id);
						cicos = userService.getTodayUserCICO(st.getUser(), new Date());
						if(cicos.isEmpty()){
							studentTodayCourse.add(c);
						}
					}
				}
				
				System.out.println("----liste comment-------------- "+studentTodayCourse.size()+
						"---------------------------------------------- "+studentTodayCourse.isEmpty());
				
				if(!studentTodayCourse.isEmpty()){
					map.put(id, studentTodayCourse);
					System.out.println("---------!studentTodayCourse.isEmpty()-------------------"+studentTodayCourse.isEmpty());
					
				}
				System.out.println("----studentTodayCourse-------------- "+studentTodayCourse.size()+"---------------------------------------------- "+studentTodayCourse.isEmpty());
				
				studentTodayCourse = new ArrayList<>();
				
			}
			
			
//			if(!map.isEmpty()){
//				System.out.println("----Fin------------------------------------------------------------ "+map.size());
//				
//				for(Long l: map.keySet()){
//					Student st = (Student)this.baseDao.getById(Student.class, l);
//					System.out.println(">>olaaaa>>> "+st.getLastName()+" "+st.getFirstName()+" : "+ map.get(l).get(0).getBeginHourTimePeriod());
//					
//					System.out.println("----Id--------- "+l);
//						
//					
//				}
//				
//				
//			}
		}
	
		return map;
	}
	

	
	public List<CourseVO> getTeacherCoursByPeriod(int beginHour, int endHour, List<CourseVO> list){
		List<CourseVO> periodCourse = new ArrayList<>();
		for(CourseVO c: list){
			if(c.getBeginHourTimePeriod().intValue()== beginHour && c.getEndHourTimePeriod().intValue()== endHour){
				periodCourse.add(c);
			}
		}
		return periodCourse;
	}
	public Double getSecondsDelayOfTeacherWhitchMustDoingNowByTeacherMatricule( String matricule, short type) {
		Date date = new Date();
		List<CourseVO> listeCourseVO = this.listeDayCourseNoteDone();
		List<CourseVO> list = new ArrayList<CourseVO>();
		List<CourseVO> teacherTodayCours = new ArrayList<CourseVO>();
		
		double secondes = 0;
		// type = 0 : les retards
		
		if(type == 0){
			System.out.println("Vérification ");
			System.out.println("Nombre de cours "+ listeCourseVO.size());
			// vériftions si l'enseignant a cours
			for(CourseVO c: listeCourseVO)  {
				System.out.println(c.getMatricule()+" "+ matricule);
				if(c.getMatricule().equalsIgnoreCase(matricule)){
					System.out.println("Trouvé ");
					teacherTodayCours.add(c);
				}
			}
			//si l'enseignant a cours
			if(!teacherTodayCours.isEmpty()){
				System.out.println("Enseignant en retard ");
				for(CourseVO c : listeCourseVO){
					System.out.println(c.getMatricule()+ " "+ matricule);
				}
				for(CourseVO c: listeCourseVO)  {
					// if(c.getMatricule() != null && c.getMatricule().equalsIgnoreCase(matricule)) {
						
						java.time.LocalDateTime lDTBegin = java.time.LocalDateTime.now().withHour(c.getBeginHourTimePeriod().intValue()).withMinute(c.getBeginMinuteTimePeriod().intValue());
						java.time.LocalDateTime lDTEnd = java.time.LocalDateTime.now().withHour(c.getEndHourTimePeriod().intValue()).withMinute(c.getEndMinuteTimePeriod().intValue());
						java.time.LocalDateTime lDTENow = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
						if(lDTBegin.isBefore(lDTENow) && lDTEnd.isAfter(lDTENow)) {
							
							list.add(c);
							java.time.Duration duration = java.time.Duration.between(lDTBegin, lDTENow);
							secondes = duration.getSeconds();
						}
					
				}
			}
		}
		// type = 1: les absences
		else if(type == 1){
			// vériftions si l'enseignant a cours
						for(CourseVO c: listeCourseVO)  {
							if(c.getMatricule().equalsIgnoreCase(matricule)){
								teacherTodayCours.add(c);
							}
						}
						//si l'enseignant a cours
						if(!teacherTodayCours.isEmpty()){
							System.out.println("Enseignant absent ");
							for(CourseVO c : listeCourseVO){
								System.out.println(c.getMatricule()+ " "+ matricule+" "+ c.getWeekdayName());
							}
							for(CourseVO c: listeCourseVO)  {
								// if(c.getMatricule() != null && c.getMatricule().equalsIgnoreCase(matricule)) {
									
									java.time.LocalDateTime lDTBegin = java.time.LocalDateTime.now().withHour(c.getBeginHourTimePeriod().intValue()).withMinute(c.getBeginMinuteTimePeriod().intValue());
									java.time.LocalDateTime lDTEnd = java.time.LocalDateTime.now().withHour(c.getEndHourTimePeriod().intValue()).withMinute(c.getEndMinuteTimePeriod().intValue());
									java.time.LocalDateTime lDTENow = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
									if(lDTBegin.isBefore(lDTENow) && lDTEnd.isBefore(lDTENow)) {
										
										list.add(c);
										java.time.Duration duration = java.time.Duration.between(lDTBegin, lDTENow);
										secondes = duration.getSeconds();
									}
								
							}
						}
		}
		

		return secondes;
	}
	
	
		
		
	//Add methods to manage the calculation salary billing

	@Override
	public List<TimeSheetPeriod> getTimeSheetPeridByYearAndMonth(int year, int month){
		return this.timeSheetDao.getTimeSheetPeridByYearAndMonth(year, month);
	}
	
	@Override
	public Map<TimeSheetPeriod, List<TimeSheetEntryDto>> getTimeSheetPeridWithEntryByTSPAndIdTeacher(
			List<TimeSheetPeriod> timeSheetPeriods, int teachedId) {
		return this.timeSheetDao.getTimeSheetPeridWithEntryByTSPAndIdTeacher(timeSheetPeriods, teachedId);
	}
	
	@Override
	public Map<TimeSheetPeriod, List<TimeSheetEntryDto>> getTimeSheetPeridWithEntryAndDetails(
			Map<TimeSheetPeriod, List<TimeSheetEntryDto>> tPandEntriesList) {
		return this.timeSheetDao.getTimeSheetPeridWithEntryAndDetails(tPandEntriesList);
	}
}
