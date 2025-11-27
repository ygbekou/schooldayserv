package com.esoft.restservice;


import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.*;

import javax.servlet.ServletContext;

import org.apache.commons.beanutils.BeanComparator;
import org.apache.commons.collections.comparators.ComparatorChain;
import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.esoft.dao.BaseDao;
import com.esoft.model.Averages;
import com.esoft.model.BaseEntity;
import com.esoft.model.Classe;
import com.esoft.model.Exam;
import com.esoft.model.Grade;
import com.esoft.model.Mark;
import com.esoft.model.MarkView;
import com.esoft.model.SDMessage;
import com.esoft.model.SchoolYear;
import com.esoft.model.Student;
import com.esoft.model.StudentCourse;
import com.esoft.model.StudentEnrollment;
import com.esoft.model.Term;
import com.esoft.model.TermGroup;
import com.esoft.model.User;
import com.esoft.service.BaseService;
import com.esoft.util.Constants;
import com.esoft.util.SimpleMail;
import com.esoft.vo.AverageVO;
import com.esoft.vo.ResultSummaryVO;
import com.esoft.vo.TermResultVO;

@RestController
@RequestMapping("/service/exam")
public class ExamRestService {

	private static final Logger LOGGER = Logger.getLogger(ExamRestService.class);

	@Autowired
	BaseService baseService;
	
	@Autowired
	BaseDao baseDao;
	
	@Autowired
	ServletContext context;

	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Exam save(@RequestBody Exam exam) {
		LOGGER.info("Saving exam:" + exam);
		try {
			// get course
			/*Long courseId = baseService.getCourseId(exam.getCourse().getSubject().getId(),
					exam.getCourse().getClasse().getId());
			*/
			
			Long courseId = baseService.getCourseId(exam);
		
			if (courseId == null) {
				
				/*
				exam.setError("La matiere " + exam.getCourse().getSubject().getName()
						+ " n'est pas enseignee dans la classe " + exam.getCourse().getClasse().getName());
						
				*/
				
				exam.setError("Aucun cours n'est créé avec cette combinaison d'informations"
						+ " (année,classe,matiére,trimestre,type de session) "); 
				
			} else {
				
				Long getRatioSumRet = baseService.getRatioSum(courseId);
				//System.out.println("getRatioSumRet "+getRatioSumRet);
				//System.out.println("exam.getRatio() "+exam.getRatio());
				
				Long ratioSum=0l;

				if(exam.getId() == null) {

					ratioSum = getRatioSumRet + exam.getRatio();
					
				}else {
					
					Exam ex = (Exam) baseService.getById(Exam.class, exam.getId());				
					ratioSum = (getRatioSumRet - ex.getRatio())+ exam.getRatio();	
				}	
				//System.out.println("ratioSum "+ratioSum);
				
				if(ratioSum > 100) {
					
					exam.setError("La somme des pourcentages ("+ratioSum +" %) de tous les types d'examens pour ce cours dépasse 100 %."
							+ " Veuillez vérifier et ajuster les pourcentages si nécessaire"); 					
				}else {
										
					Long nbrExams = baseService.getExamsByCourseAndExamtype(courseId, exam.getExamType().getId());
					
					Long nbrExamsMax = baseService.getNumberOfExamsByYearAndExamtype(exam.getSchoolYear().getId(), exam.getExamType().getId());
					
					if(nbrExamsMax == null) {
						exam.setError("Pas de configuration effectuée pour le nombre maximum de ce type d'examen pour l'année sélectionnée"
								+ " Veuillez demander à un administrateur(ou au DEP) de le faire avant de continuer."); 
					}else {
						

						if(nbrExamsMax < nbrExams+1 && exam.getId() == null) {
							
							exam.setError("Le nombre maximum d'examens de type : "+ exam.getExamType().getName()+" possible pour l'année universitaire "
									+ exam.getSchoolYear().getYear() +" est de "+nbrExamsMax 
									+ " . Il est déjà atteint"); 	
						}else {
							
							exam.getCourse().setId(courseId);
							exam.setSessionType(exam.getCourse().getSessionType());
							baseService.save(exam);
							System.out.println("Enrégistré ");
							LOGGER.info("Exam saved:" + exam);
							if(exam.getPublishMarks()){//publish Mark
								List<MarkView> mvs=baseService.getMarks(exam.getId(), exam.getCourse().getClasse().getId());
								//Save Message 
								DateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
								User sender = (User) baseService.getById(User.class, exam.getModifiedBy());
								for(MarkView mv:mvs){
									if(mv.getMark()==null)
										continue;
									SDMessage sdm = new SDMessage(); 
									StringBuffer sdMess = new StringBuffer();
									sdMess.append(
											  "<font  color=\"#0078ae\">  <h6>Matiere:     " +mv.getSubject()+ "</h6>"
											+ "  <h6>Note:      " + mv.getMark()+ "/"+mv.getMaxMark().intValue()+" - "+ mv.getGrade() +"</h6>" 
											+ "	 <h6>Date:       " +dateFormat.format(mv.getExamDate()) + "</h6>"
											+ "	 <h6>Type d'evalution:         " + mv.getExamType()+ "</h6>"
											+ "	 <h6>Compte pour:         " + mv.getRatio().intValue()+ "%</h6>" 
											+ "	 </font> " );
									
									sdm.setBody(sdMess.toString());
									sdm.setMsgType((short)1);
									sdm.setStatus((short)0);
									sdm.setSubject("Note d'evaluation");
									sdm.setSender(sender);
									User recipient = (User) baseService.getById(User.class, mv.getUserId());
									sdm.setRecipient(recipient);
									baseService.save(sdm); 
									
									Student st = (Student)baseService.findByColumn(Student.class, "user.id", mv.getUserId().intValue());
									//father
									if(st!=null &&st.getFather()!=null){
										SDMessage sdm1 = new SDMessage(); 
										sdm1.setBody(sdMess.toString());
										sdm1.setMsgType((short)1);
										sdm1.setStatus((short)0);
										sdm1.setSubject("Note d'evaluation");
										sdm1.setSender(sender); 
										sdm1.setRecipient(st.getFather());
										baseService.save(sdm1);
									}
									
									//Mother
									if(st!=null &&st.getMother()!=null){
										SDMessage sdm1 = new SDMessage(); 
										sdm1.setBody(sdMess.toString());
										sdm1.setMsgType((short)1);
										sdm1.setStatus((short)0);
										sdm1.setSubject("Note d'evaluation");
										sdm1.setSender(sender); 
										sdm1.setRecipient(st.getMother());
										baseService.save(sdm1);
									}					

									//Tutor
									if(st!=null &&st.getTutor()!=null){
										SDMessage sdm1 = new SDMessage(); 
										sdm1.setBody(sdMess.toString());
										sdm1.setMsgType((short)1);
										sdm1.setStatus((short)0);
										sdm1.setSubject("Note d'evaluation");
										sdm1.setSender(sender); 
										sdm1.setRecipient(st.getTutor());
										baseService.save(sdm1);
									}
						
								}
					
							}
				
						}
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			exam.setError(e.getMessage());
		} finally {
			return exam;
		}
	}

	@RequestMapping(value = "/saveMark", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody MarkView save(@RequestBody MarkView markView) {
		LOGGER.info("Saving Mark:" + markView);
		try {
			if(!markView.isPrintDegree()) {
				
				if (markView.getId() != null && markView.getId() > 0) {
					Mark mark = (Mark) baseService.getById(Mark.class, markView.getId());
					mark.setMark(markView.getMark());
					Grade grade = baseService.findGrade(markView.getMark(), markView.getMaxMark());
					mark.setGrade(grade);
					baseService.save(mark);
					markView.setGrade(grade == null ? null : grade.getName());
				} else {
					Mark mark = new Mark();
					mark.setApprovedBy(markView.getApprovedBy());
					mark.setMark(markView.getMark());
					mark.setMaxMark(markView.getMaxMark());
					if (markView.getStudentCourseId() != null) {
						mark.setStudentCourse((StudentCourse)baseService.getById(StudentCourse.class, markView.getStudentCourseId()));
					}
					mark.setExam((Exam) baseService.getById(Exam.class, markView.getExamId()));
					mark.setStudentEnrollment(
							(StudentEnrollment) baseService.getById(StudentEnrollment.class, markView.getEnrollmentId()));
					Grade grade = baseService.findGrade(markView.getMark(), markView.getMaxMark());
					mark.setGrade(grade);
					baseService.save(mark);

					markView.setGrade(grade == null ? null : grade.getName());
					markView.setId(mark.getId());
				}
			}else {
				return markView;
			}
			

		} catch (Exception e) {
			e.printStackTrace();
			markView.setError(e.getMessage());
		} finally {
			return markView;
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody Exam exam) {
		LOGGER.info("Deleting exam:" + exam);
		String ret = "Success";
		try {

			Averages averageToDelete = (Averages)baseService.findByColumn(Averages.class, "courseId", exam.getCourse().getId()); //Rechercher l'Averages de l'exam 12/04/2022
			
			List<MarkView> listMarks = baseService.getMarks(exam.getId(), exam.getCourse().getClasse().getId());
			if(!listMarks.isEmpty()){
				for(MarkView m : listMarks){
					
					try {//Gerer la suppression des Mark (exception) si l'etudiant n'est pas trouvé 12/04/2022
						Mark mObject = (Mark)baseService.getById(Mark.class, m.getId());
						baseService.delete(mObject);
					}catch (Exception e) {
						System.out.println("Mark non trouvé : id = "+m.getId());
						e.printStackTrace();
					}
				}
				try {
					baseService.delete(exam);
				}catch (Exception e) {
					System.out.println("Impossible de supprimer l'exam");
					e.printStackTrace();
					ret = "Failure";
				}
				
			}else{
				try {
					baseService.delete(exam);
				}catch (Exception e) {
					System.out.println("Impossible de supprimer l'exam");
					e.printStackTrace();
					ret = "Failure";
				}
			}
			
			// 12/04/2022
			try {
				if(ret.equals("Success")) baseService.delete(averageToDelete); //Supprimer l'averages si seulement l'exam est supprimé
			}catch (Exception e) {
				System.out.println("Impossible de supprimer l'averages");
				e.printStackTrace();
				ret = "Failure";
			}
			//End 12/04/2022
			
			LOGGER.info("Exam deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}

	@RequestMapping(value = "/getMarks", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<MarkView> getMarks(@RequestBody Exam exam) {
		LOGGER.info("getMarks :" + exam);
		try {
			return baseService.getMarks(exam.getId(), exam.getCourse().getClasse().getId());

		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	@RequestMapping(value = "/findExams", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<Exam> findExams(@RequestBody String searchText) {
		LOGGER.info("Exam list Requested - find Exam" + searchText);
		return baseService.findExam(searchText);
	}
	
	@RequestMapping(value = "/findExamsByTeacher/{teacherId}", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<Exam> findExamsByTeacherId(@RequestBody String searchText, @PathVariable long teacherId) {
		LOGGER.info("Exam list Requested - find Exam" + searchText + "Teacher Id " + teacherId );
		return baseService.findExamByTeacherId(searchText, teacherId);
	}

	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Exam> getAll() {
		LOGGER.info("Exam list Requested");
		List<Exam> ees = (List) baseService.loadAll(Exam.class);
		return ees;
	}

	@RequestMapping(value = "/calculateYear", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String calculateYear(@RequestBody String param) {

		LOGGER.info("calculateYear:" + param);
		String retVal = "Success";
		try {
			String[] params = param.split(",");
			Classe lclass = (Classe) baseService.getById(Classe.class, Long.parseLong(params[0]));
			SchoolYear schoolYear = (SchoolYear) baseService.getById(SchoolYear.class, Long.parseLong(params[1]));
			User user = (User) baseService.getById(User.class, Long.parseLong(params[2]));

			baseService.calculateYear(schoolYear, lclass, user);
		} catch (Exception e) {
			retVal = "Exception: " + e.getMessage();
			e.printStackTrace();
		} finally {
			return retVal;
		}
	}

	@RequestMapping(value = "/calculateSemester", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String calculateSemester(@RequestBody String param) {

		LOGGER.info("calculateSemester:" + param);
		String retVal = "Success";
		try {
			String[] params = param.split(",");
			Classe lclass = (Classe) baseService.getById(Classe.class, Long.parseLong(params[0]));
			SchoolYear schoolYear = (SchoolYear) baseService.getById(SchoolYear.class, Long.parseLong(params[1]));
			TermGroup term = (TermGroup) baseService.getById(TermGroup.class, Long.parseLong(params[2]));
			User user = (User) baseService.getById(User.class, Long.parseLong(params[3]));

			baseService.calculateSemester(schoolYear, lclass, term, user);
		} catch (Exception e) {
			retVal = "Exception: " + e.getMessage();
			e.printStackTrace();
		} finally {
			return retVal;
		}
	}

	@RequestMapping(value = "/calculateMonth", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String calculateMonth(@RequestBody String param) {

		LOGGER.info("calculateMonth:" + param);
		String retVal = "Success";
		try {
			String[] params = param.split(",");
			Classe lclass = (Classe) baseService.getById(Classe.class, Long.parseLong(params[0]));
			SchoolYear schoolYear = (SchoolYear) baseService.getById(SchoolYear.class, Long.parseLong(params[1]));
			Term term = (Term) baseService.getById(Term.class, Long.parseLong(params[2]));
			User user = (User) baseService.getById(User.class, Long.parseLong(params[3]));

			baseService.calculateMonth(schoolYear, lclass, term, user);
		} catch (Exception e) {
			retVal = "Exception: " + e.getMessage();
			e.printStackTrace();
		} finally {
			return retVal;
		}
	}

	@RequestMapping(value = "/getTermResults", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody TermResultVO getTermResults(@RequestBody String param) {
		LOGGER.info("getTermResults:" + param);
		List<ResultSummaryVO> bulletins = null;
		TermResultVO termResult = new TermResultVO();
		String[] params = param.split(",");
		Classe lclass = (Classe) baseService.getById(Classe.class, Long.parseLong(params[0]));
		SchoolYear schoolYear = (SchoolYear) baseService.getById(SchoolYear.class, Long.parseLong(params[1]));
		Term term = (Term) baseService.getById(Term.class, Long.parseLong(params[2]));
		// User user = (User) baseService.getById(User.class,
		// Long.parseLong(params[3]));

		termResult = new TermResultVO();
		termResult.setClassName(lclass.getName());
		termResult.setYearName(schoolYear.getYear());
		termResult.setTermName("");
		termResult.setTermId(0);
		termResult.setNbrOfStudent(0);
		termResult.setMoyenne(0.0d);

		try {
			bulletins = baseService.getAllBulletins(schoolYear, term, lclass.getName(), null, null);

			if (bulletins != null && bulletins.size() > 0) {
				ComparatorChain chainComparator = new ComparatorChain();
				BeanComparator rankComparator = new BeanComparator("rankNbr");
				BeanComparator lastNameComparator = new BeanComparator("studentLastName");
				BeanComparator firstNameComparator = new BeanComparator("studentFirstName");

				chainComparator.addComparator(rankComparator);
				chainComparator.addComparator(lastNameComparator);
				chainComparator.addComparator(firstNameComparator);
				Collections.sort(bulletins, chainComparator);
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

		setAllAverages(bulletins, termResult);
		termResult.setResultSummaries(bulletins);

		return termResult;
	}

	@RequestMapping(value = "/getTermGroupResults", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody TermResultVO getTermGroupResults(@RequestBody String param) {
		LOGGER.info("getTermGroupResults:" + param);
		List<ResultSummaryVO> termGrpSmries = null;
		TermResultVO termResult = new TermResultVO();
		String[] params = param.split(",");
		Classe lclass = (Classe) baseService.getById(Classe.class, Long.parseLong(params[0]));
		SchoolYear schoolYear = (SchoolYear) baseService.getById(SchoolYear.class, Long.parseLong(params[1]));
		TermGroup termGroup = (TermGroup) baseService.getById(TermGroup.class, Long.parseLong(params[2]));
		// User user = (User) baseService.getById(User.class,
		// Long.parseLong(params[3]));

		termResult = new TermResultVO();
		termResult.setClassName(lclass.getName());
		termResult.setYearName(schoolYear.getYear());
		termResult.setTermName("");
		termResult.setTermId(0);
		termResult.setNbrOfStudent(0);
		termResult.setMoyenne(0.0d);

		try {
			termGrpSmries = baseService.getAllTermGroupSummarys(schoolYear, termGroup, lclass.getName());

			if (termGrpSmries != null && termGrpSmries.size() > 0) {
				ComparatorChain chainComparator = new ComparatorChain();
				BeanComparator rankComparator = new BeanComparator("rankNbr");
				BeanComparator lastNameComparator = new BeanComparator("studentLastName");
				BeanComparator firstNameComparator = new BeanComparator("studentFirstName");

				chainComparator.addComparator(rankComparator);
				chainComparator.addComparator(lastNameComparator);
				chainComparator.addComparator(firstNameComparator);
				Collections.sort(termGrpSmries, chainComparator);
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

		setAllAverages(termGrpSmries, termResult);
		termResult.setResultSummaries(termGrpSmries);

		return termResult;
	}

	@RequestMapping(value = "/getYearResults", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody TermResultVO getYearResults(@RequestBody String param) {
		LOGGER.info("getYearResults:" + param);
		List<ResultSummaryVO> yearSmries = null;
		TermResultVO termResult = new TermResultVO();
		String[] params = param.split(",");
		Classe lclass = (Classe) baseService.getById(Classe.class, Long.parseLong(params[0]));
		SchoolYear schoolYear = (SchoolYear) baseService.getById(SchoolYear.class, Long.parseLong(params[1]));
		// User user = (User) baseService.getById(User.class,
		// Long.parseLong(params[3]));

		termResult = new TermResultVO();
		termResult.setClassName(lclass.getName());
		termResult.setYearName(schoolYear.getYear());
		termResult.setTermName("");
		termResult.setTermId(0);
		termResult.setNbrOfStudent(0);
		termResult.setMoyenne(0.0d);

		try {
			yearSmries = baseService.getAllYearSummarys(schoolYear, lclass.getName());

			if (yearSmries != null && yearSmries.size() > 0) {
				ComparatorChain chainComparator = new ComparatorChain();
				BeanComparator rankComparator = new BeanComparator("rankNbr");
				BeanComparator lastNameComparator = new BeanComparator("studentLastName");
				BeanComparator firstNameComparator = new BeanComparator("studentFirstName");

				chainComparator.addComparator(rankComparator);
				chainComparator.addComparator(lastNameComparator);
				chainComparator.addComparator(firstNameComparator);
				Collections.sort(yearSmries, chainComparator);
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

		setAllAverages(yearSmries, termResult);
		termResult.setResultSummaries(yearSmries);

		return termResult;
	}

	@RequestMapping(value = "/getAverages", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody ResultSummaryVO getAverages(@RequestBody ResultSummaryVO bulletin) {
		LOGGER.info("getAverages:" + bulletin);

		List<AverageVO> averages = null;
		try {
			averages = baseService.getAveragesVOs(bulletin.getSchoolYearId(), bulletin.getClassName(),
					bulletin.getSummaryId(), bulletin.getStudentId());

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

		bulletin.setAverages(averages);

		return bulletin;
	}

	@RequestMapping(value = "/termGroup/getBulletins", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody ResultSummaryVO getTermGroupBulletins(@RequestBody ResultSummaryVO termGroupSummary) {
		LOGGER.info("getBulletins:" + termGroupSummary);

		List<ResultSummaryVO> bulletins = null;
		try {
			Classe lclass = (Classe) baseService.getById(Classe.class, termGroupSummary.getClassId());
			SchoolYear schoolYear = (SchoolYear) baseService.getById(SchoolYear.class,
					termGroupSummary.getSchoolYearId());
			TermGroup termGroup = (TermGroup) baseService.getById(TermGroup.class, termGroupSummary.getSummaryId());
			bulletins = baseService.getAllBulletins(schoolYear, null, lclass.getName(), termGroup,
					termGroupSummary.getStudentId());

			if (bulletins != null && bulletins.size() > 0) {
				ComparatorChain chainComparator = new ComparatorChain();
				BeanComparator rankComparator = new BeanComparator("rankNbr");
				BeanComparator lastNameComparator = new BeanComparator("studentLastName");
				BeanComparator firstNameComparator = new BeanComparator("studentFirstName");

				chainComparator.addComparator(rankComparator);
				chainComparator.addComparator(lastNameComparator);
				chainComparator.addComparator(firstNameComparator);
				Collections.sort(bulletins, chainComparator);
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

		termGroupSummary.setChildSummaries(bulletins);

		return termGroupSummary;
	}

	@RequestMapping(value = "/year/getBulletins", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody ResultSummaryVO getYearBulletins(@RequestBody ResultSummaryVO yearSummary) {
		LOGGER.info("getBulletins:" + yearSummary);

		List<ResultSummaryVO> bulletins = null;
		try {
			Classe lclass = (Classe) baseService.getById(Classe.class, yearSummary.getClassId());
			SchoolYear schoolYear = (SchoolYear) baseService.getById(SchoolYear.class, yearSummary.getSchoolYearId());
			bulletins = baseService.getAllBulletins(schoolYear, null, lclass.getName(), null,
					yearSummary.getStudentId());

			if (bulletins != null && bulletins.size() > 0) {
				ComparatorChain chainComparator = new ComparatorChain();
				BeanComparator rankComparator = new BeanComparator("rankNbr");
				BeanComparator lastNameComparator = new BeanComparator("studentLastName");
				BeanComparator firstNameComparator = new BeanComparator("studentFirstName");

				chainComparator.addComparator(rankComparator);
				chainComparator.addComparator(lastNameComparator);
				chainComparator.addComparator(firstNameComparator);
				Collections.sort(bulletins, chainComparator);
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

		yearSummary.setChildSummaries(bulletins);

		return yearSummary;
	}

	private void setAllAverages(List<ResultSummaryVO> bulletins, TermResultVO termResult) {
		int b = 0;
		Double averageMark = 0d;
		Double maxMark = 0d;
		Double minMark = 0d;

		if (bulletins != null) {
			for (ResultSummaryVO smry : bulletins) {
				if (b == 0) {
					maxMark = smry.getMark();
					minMark = smry.getMark();
				}

				if (smry.getMark() > maxMark)
					maxMark = smry.getMark();
				if (smry.getMark() < minMark)
					minMark = smry.getMark();
				++b;
				averageMark += smry.getMark();
			}
			if (b > 0)
				averageMark /= b;
		}
		termResult.setMoyenne(new Double(averageMark));
		termResult.setMaxMoyenne(new Double(maxMark));
		termResult.setMinMoyenne(new Double(minMark));

	}

	@RequestMapping(value = "/emailTermResults", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String emailTermResults(@RequestBody String param) {
		LOGGER.info("emailTermResults:" + param);
		List<ResultSummaryVO> bulletins = null;
		TermResultVO termResult = new TermResultVO();
		String[] params = param.split(",");
		Classe lclass = (Classe) baseService.getById(Classe.class, Long.parseLong(params[0]));
		SchoolYear schoolYear = (SchoolYear) baseService.getById(SchoolYear.class, Long.parseLong(params[1]));
		Term term = (Term) baseService.getById(Term.class, Long.parseLong(params[2]));
		termResult = new TermResultVO();
		termResult.setClassName(lclass.getName());
		termResult.setYearName(schoolYear.getYear());
		termResult.setTermName("");
		termResult.setTermId(0);
		termResult.setNbrOfStudent(0);
		termResult.setMoyenne(0.0d);

		try {
			bulletins = baseService.getAllBulletins(schoolYear, term, lclass.getName(), null, null);

			if (bulletins != null && bulletins.size() > 0) {
				ComparatorChain chainComparator = new ComparatorChain();
				BeanComparator rankComparator = new BeanComparator("rankNbr");
				BeanComparator lastNameComparator = new BeanComparator("studentLastName");
				BeanComparator firstNameComparator = new BeanComparator("studentFirstName");
				chainComparator.addComparator(rankComparator);
				chainComparator.addComparator(lastNameComparator);
				chainComparator.addComparator(firstNameComparator);
				Collections.sort(bulletins, chainComparator);
			}

		} catch (Exception e) {
			e.printStackTrace();
			return "Une erreur inattendue s'est produite: " + e.getMessage();
		}

		setAllAverages(bulletins, termResult);
		termResult.setResultSummaries(bulletins);
		StringBuffer success = new StringBuffer();
		StringBuffer failure = new StringBuffer();
		boolean f1 = true;
		boolean f2 = true;
		for (ResultSummaryVO rsv : termResult.getResultSummaries()) {
			if (sendEmail(rsv, 1) == null) {
				if (!f1) {
					failure.append(", ");
				}
				failure.append(rsv.getStudentLastName());
				f1 = false;
			} else {
				if (!f2) {
					success.append(", ");
				}
				success.append(rsv.getStudentLastName());
				f2 = false;
			}
		}
		return " *** Envoi avec succes:  " + success.toString() + "\n\n *** Echec d'Envoi:  " + failure.toString();
	}

	private String sendEmail(ResultSummaryVO rsv, int type) {

		try {

			Student st = (Student) baseService.getById(Student.class, rsv.getStudentId());
			if (st == null) {
				return null;
			} else {
				User stu = st.getUser();
				User father = st.getFather();
				User mother = st.getMother();
				User tutor = st.getTutor();

				String emails = "";

				if (stu != null && stu.getEmail() != null) {
					emails = stu.getEmail();
				}

				if (father != null && father.getEmail() != null) {
					emails += (StringUtils.isEmpty(emails) ? "" : ",") + father.getEmail();
				}

				if (mother != null && mother.getEmail() != null) {
					emails += (StringUtils.isEmpty(emails) ? "" : ",") + mother.getEmail();
				}

				if (tutor != null && tutor.getEmail() != null) {
					emails += (StringUtils.isEmpty(emails) ? "" : ",") + tutor.getEmail();
				}

				if (StringUtils.isEmpty(emails)) {
					return null;
				}
				StringBuffer content = new StringBuffer();
				content.append(" <tr><td   class=\"data-heading\">Rang:</td><td class=\"data-value\"> "
						+ rsv.getRankNbr() + "   </td> </tr>");
				content.append(" <tr><td   class=\"data-heading\">Moyenne:</td><td class=\"data-value\"> "
						+ (Math.round(rsv.getMark() * 100d) / 100d) + " - " + rsv.getGradeName() + "  </td> </tr>");
				content.append(" <tr><td   class=\"data-heading\">Decision:</td><td class=\"data-value\"> "
						+ rsv.getDecision() + "   </td> </tr>");

				if (type == 1) {// resultats trimestriels
					List<AverageVO> averages = null;
					try {
						averages = baseService.getAveragesVOs(rsv.getSchoolYearId(), rsv.getClassName(),
								rsv.getSummaryId(), rsv.getStudentId());

					} catch (Exception e) {
						e.printStackTrace();
					}
					if (averages != null) {
						content.append(
								" <tr><td colspan=\"2\"> <table  cellspacing=\"0\"  border=\"1\"  border-color=\"green\"> "
										+ "<tr> <td style=\"background-color:green;color:white;\">Matiere</td> <td style=\"background-color:green;color:white;\">Coef.</td> "
										+ "<td style=\"background-color:green;color:white;\">Moy. classe</td><td style=\"background-color:green;color:white;\">%</td>"
										+ "<td style=\"background-color:green;color:white;\">Moy. Exam</td><td style=\"background-color:green;color:white;\">%</td> "
										+ "<td style=\"background-color:green;color:white;\">Moyenne</td><td style=\"background-color:green;color:white;\">Enseignant</td></tr>");

						for (AverageVO avg : averages) {
							content.append("<tr> <td>" + avg.getSubjectName() + "</td> <td>" + avg.getMaxMark() / 20.0
									+ "</td>" + "<td>" + (Math.round(avg.getClassMark() * 100d) / 100d) + "</td><td>"
									+ avg.getClassRatio() + "</td>" + "<td>"
									+ (Math.round(avg.getExamMark() * 100d) / 100d) + "</td><td>" + avg.getExamRatio()
									+ "</td> " + "<td>" + (Math.round(avg.getAverageMark() * 100d) / 100d) + "</td><td>"
									+ avg.getTeacherFirstName() + " " + avg.getTeacherLastName() + "</td></tr>");
						}
						content.append("</table>  </td> </tr>");
					}
				} else if (type == 2) {// results semestriel

					List<ResultSummaryVO> bulletins = null;
					try {
						Classe lclass = (Classe) baseService.getById(Classe.class, rsv.getClassId());
						SchoolYear schoolYear = (SchoolYear) baseService.getById(SchoolYear.class,
								rsv.getSchoolYearId());
						TermGroup termGroup = (TermGroup) baseService.getById(TermGroup.class, rsv.getSummaryId());
						bulletins = baseService.getAllBulletins(schoolYear, null, lclass.getName(), termGroup,
								rsv.getStudentId());

						if (bulletins != null && bulletins.size() > 0) {

							content.append("<tr>");

							for (ResultSummaryVO rv2 : bulletins) {
								content.append(
										"<td colspan=\"2\"> <table  cellspacing=\"0\"  border=\"1\"  border-color=\"green\"> ");
								content.append(
										"<tr><td colspan=\"2\" style=\"background-color:green; text-align:center; padding:10px; color:white; \">"
												+ rv2.getTerm() + "</td></tr>");
								content.append(" <tr><td   class=\"data-heading\">Rang:</td><td class=\"data-value\"> "
										+ rv2.getRankNbr() + "   </td> </tr>");
								content.append(
										" <tr><td   class=\"data-heading\">Moyenne:</td><td class=\"data-value\"> "
												+ (Math.round(rv2.getMark() * 100d) / 100d) + " - " + rv2.getGradeName()
												+ "  </td> </tr>");
								content.append(
										" <tr><td   class=\"data-heading\">Decision:</td><td class=\"data-value\"> "
												+ rv2.getDecision() + "   </td> </tr>");
								content.append("</table>  </td> ");
							}

							content.append("</tr>");
						}

					} catch (Exception e) {
						e.printStackTrace();
					} finally {

					}
				} else if (type == 3) {// resultat annuel

					List<ResultSummaryVO> bulletins = null;
					try {
						Classe lclass = (Classe) baseService.getById(Classe.class, rsv.getClassId());
						SchoolYear schoolYear = (SchoolYear) baseService.getById(SchoolYear.class,
								rsv.getSchoolYearId());
						bulletins = baseService.getAllBulletins(schoolYear, null, lclass.getName(), null,
								rsv.getStudentId());

					} catch (Exception e) {
						e.printStackTrace();
					}

					if (bulletins != null && bulletins.size() > 0) {

						int i = 0;
						for (ResultSummaryVO rv2 : bulletins) {
							if (i % 3 == 0) {
								content.append("<tr>");
							}
							content.append(
									"<td colspan=\"2\"> <table  cellspacing=\"0\"  border=\"1\"  border-color=\"green\"> ");
							content.append(
									"<tr><td colspan=\"2\" style=\"background-color:green; text-align:center; padding:10px; color:white; \">"
											+ rv2.getTerm() + "</td></tr>");
							content.append(" <tr><td   class=\"data-heading\">Rang:</td><td class=\"data-value\"> "
									+ rv2.getRankNbr() + "   </td> </tr>");
							content.append(" <tr><td   class=\"data-heading\">Moyenne:</td><td class=\"data-value\"> "
									+ (Math.round(rv2.getMark() * 100d) / 100d) + " - " + rv2.getGradeName()
									+ "  </td> </tr>");
							content.append(" <tr><td   class=\"data-heading\">Decision:</td><td class=\"data-value\"> "
									+ rv2.getDecision() + "   </td> </tr>");
							content.append("</table>  </td> ");
							if ((i + 1) % 3 == 0) {
								content.append("</tr>");
							}
							i++;
						}

					}

				}
				String mail = Constants.EMAIL_TEMPLATE_1;
				String typeR = "Trimestriels";

				if (type == 2) {
					typeR = "Semestriels";
				} else if (type == 3) {
					typeR = "Annuels";
				}

				mail = mail.replace("EMAILHEADER", "Bonjour " + rsv.getStudentFirstName() + " <br/>Voici vos resultats "
						+ typeR + ".<br/> Ils sont aussi disponible sur notre site web: "
						+ baseService.getConfig("ORG_WEBSITE").getValue()
						+ " <br/> Veuillez contacter vos profs respectifs si vous avez des reclammations à faire.");
				mail = mail.replace("CONTENTHEADER",
						"Resultats " + typeR + " : " + rsv.getSchoolYear() + (type == 3 ? "" : " - " + rsv.getTerm()));
				mail = mail.replace("CONTENTBODY", content);
				mail = mail.replace("ORG_WEBSITE", baseService.getConfig("ORG_WEBSITE").getValue());
				mail = mail.replaceAll("ORG_NAME", baseService.getConfig("ORG_NAME").getValue());
				mail = mail.replaceAll("ORG_ADDRESS", baseService.getConfig("ORG_ADDRESS").getValue());
				SimpleMail.sendMail(
						"Resultats " + typeR + " : " + rsv.getSchoolYear() + (type == 3 ? "" : " - " + rsv.getTerm()),
						mail, baseService.getConfig("ORG_EMAIL").getValue(), emails,
						baseService.getConfig("ORG_SMTP").getValue(), baseService.getConfig("ORG_EMAIL").getValue(),
						baseService.getConfig("ORG_EMAIL_PASSWORD").getValue(),false);
				return "success";
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return null;
		}

	}

	@RequestMapping(value = "/emailTermGroupResults", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String emailTermGroupResults(@RequestBody String param) {
		LOGGER.info("getTermGroupResults:" + param);
		List<ResultSummaryVO> termGrpSmries = null;
		TermResultVO termResult = new TermResultVO();
		String[] params = param.split(",");
		Classe lclass = (Classe) baseService.getById(Classe.class, Long.parseLong(params[0]));
		SchoolYear schoolYear = (SchoolYear) baseService.getById(SchoolYear.class, Long.parseLong(params[1]));
		TermGroup termGroup = (TermGroup) baseService.getById(TermGroup.class, Long.parseLong(params[2]));
		// User user = (User) baseService.getById(User.class,
		// Long.parseLong(params[3]));

		termResult = new TermResultVO();
		termResult.setClassName(lclass.getName());
		termResult.setYearName(schoolYear.getYear());
		termResult.setTermName("");
		termResult.setTermId(0);
		termResult.setNbrOfStudent(0);
		termResult.setMoyenne(0.0d);

		try {
			termGrpSmries = baseService.getAllTermGroupSummarys(schoolYear, termGroup, lclass.getName());

			if (termGrpSmries != null && termGrpSmries.size() > 0) {
				ComparatorChain chainComparator = new ComparatorChain();
				BeanComparator rankComparator = new BeanComparator("rankNbr");
				BeanComparator lastNameComparator = new BeanComparator("studentLastName");
				BeanComparator firstNameComparator = new BeanComparator("studentFirstName");

				chainComparator.addComparator(rankComparator);
				chainComparator.addComparator(lastNameComparator);
				chainComparator.addComparator(firstNameComparator);
				Collections.sort(termGrpSmries, chainComparator);
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

		setAllAverages(termGrpSmries, termResult);
		termResult.setResultSummaries(termGrpSmries);

		StringBuffer success = new StringBuffer();
		StringBuffer failure = new StringBuffer();
		boolean f1 = true;
		boolean f2 = true;
		for (ResultSummaryVO rsv : termResult.getResultSummaries()) {
			if (sendEmail(rsv, 2) == null) {
				if (!f1) {
					failure.append(", ");
				}
				failure.append(rsv.getStudentLastName());
				f1 = false;
			} else {
				if (!f2) {
					success.append(", ");
				}
				success.append(rsv.getStudentLastName());
				f2 = false;
			}
		}
		return " *** Envoi avec succes:  " + success.toString() + "\n\n *** Echec d'Envoi:  " + failure.toString();

	}

	@RequestMapping(value = "/emailYearResults", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String emailYearResults(@RequestBody String param) {
		LOGGER.info("getYearResults:" + param);
		List<ResultSummaryVO> yearSmries = null;
		TermResultVO termResult = new TermResultVO();
		String[] params = param.split(",");
		Classe lclass = (Classe) baseService.getById(Classe.class, Long.parseLong(params[0]));
		SchoolYear schoolYear = (SchoolYear) baseService.getById(SchoolYear.class, Long.parseLong(params[1]));
		// User user = (User) baseService.getById(User.class,
		// Long.parseLong(params[3]));

		termResult = new TermResultVO();
		termResult.setClassName(lclass.getName());
		termResult.setYearName(schoolYear.getYear());
		termResult.setTermName("");
		termResult.setTermId(0);
		termResult.setNbrOfStudent(0);
		termResult.setMoyenne(0.0d);

		try {
			yearSmries = baseService.getAllYearSummarys(schoolYear, lclass.getName());

			if (yearSmries != null && yearSmries.size() > 0) {
				ComparatorChain chainComparator = new ComparatorChain();
				BeanComparator rankComparator = new BeanComparator("rankNbr");
				BeanComparator lastNameComparator = new BeanComparator("studentLastName");
				BeanComparator firstNameComparator = new BeanComparator("studentFirstName");

				chainComparator.addComparator(rankComparator);
				chainComparator.addComparator(lastNameComparator);
				chainComparator.addComparator(firstNameComparator);
				Collections.sort(yearSmries, chainComparator);
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

		setAllAverages(yearSmries, termResult);
		termResult.setResultSummaries(yearSmries);

		StringBuffer success = new StringBuffer();
		StringBuffer failure = new StringBuffer();
		boolean f1 = true;
		boolean f2 = true;
		for (ResultSummaryVO rsv : termResult.getResultSummaries()) {
			if (sendEmail(rsv, 3) == null) {
				if (!f1) {
					failure.append(", ");
				}
				failure.append(rsv.getStudentLastName());
				f1 = false;
			} else {
				if (!f2) {
					failure.append(", ");
				}
				success.append(rsv.getStudentLastName());
				f2 = false;
			}
		}
		return " *** Envoi avec succes:  " + success.toString() + "\n\n *** Echec d'Envoi:  " + failure.toString();
	}
	
	

	@RequestMapping(value = "/getStudentYearResults", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody TermResultVO getStudentYearResults(@RequestBody String param) {
		LOGGER.info("getTermResults:" + param);
		System.out.println("getTermResults:" + param);
		List<ResultSummaryVO> bulletins = null;
		TermResultVO termResult = new TermResultVO();		
		String[] params = param.split(","); 
		SchoolYear schoolYear = (SchoolYear) baseService.getById(SchoolYear.class, Long.parseLong(params[0])); 

		termResult = new TermResultVO(); 
		termResult.setYearName(schoolYear.getYear());
		termResult.setTermName("");
		termResult.setTermId(0);
		termResult.setNbrOfStudent(0);
		termResult.setMoyenne(0.0d);

		try {
			bulletins = baseService.getAllBulletins(schoolYear, null,null, null,  Long.parseLong(params[1]));

		} catch (Exception e) {
			e.printStackTrace();
		}  

		setAllAverages(bulletins, termResult);
		termResult.setResultSummaries(bulletins);

		return termResult;
	}
	
	@RequestMapping(value = "/exportTemplate/{examId}", method = RequestMethod.GET)
	public @ResponseBody ResponseEntity<byte[]> exportTemplate(@PathVariable("examId") Long examId) {
	    Workbook wb = null;
	    ByteArrayOutputStream out = null;
	    
	    try {
	        // 1) Récupère l'examen
	        Exam exam = (Exam) baseService.getById(Exam.class, examId);
	        if (exam == null) {
	            return ResponseEntity.badRequest().body(null);
	        }

	        // 2) Récupère la liste des étudiants + notes via ton service existant
	        Long classId = null;
	        if (exam.getCourse() != null && exam.getCourse().getClasse() != null) {
	            classId = exam.getCourse().getClasse().getId();
	        }
	        List<MarkView> marks = baseService.getMarks(examId, classId == null ? 0L : classId);

	        // 3) Crée le workbook
	        wb = new XSSFWorkbook();
	        Sheet sheet = wb.createSheet("Examen_" + (exam.getName() == null ? examId : exam.getName()));

	        // format date
	        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

	        // 4) Métadonnées de l'examen en haut
	        int rownum = 0;
	        Row r0 = sheet.createRow(rownum++);
	        r0.createCell(0).setCellValue("Examen:");
	        r0.createCell(1).setCellValue(exam.getName() == null ? "" : exam.getName());

	        Row r1 = sheet.createRow(rownum++);
	        r1.createCell(0).setCellValue("Date examen:");
	        r1.createCell(1).setCellValue(exam.getExamDate() == null ? "" : sdf.format(exam.getExamDate()));

	        Row r2 = sheet.createRow(rownum++);
	        r2.createCell(0).setCellValue("Classe:");
	        r2.createCell(1).setCellValue(exam.getCourse() != null && exam.getCourse().getClasse() != null
	                ? exam.getCourse().getClasse().getName() : "");

	        Row r3 = sheet.createRow(rownum++);
	        r3.createCell(0).setCellValue("Matière:");
	        r3.createCell(1).setCellValue(exam.getCourse() != null && exam.getCourse().getSubject() != null
	                ? exam.getCourse().getSubject().getName() : "");

	        Row r4 = sheet.createRow(rownum++);
	        r4.createCell(0).setCellValue("Professeur:");
	        r4.createCell(1).setCellValue(exam.getCourse() != null && exam.getCourse().getTeacher() != null
	                ? (exam.getCourse().getTeacher().getFirstName() + " " + exam.getCourse().getTeacher().getLastName()).trim() : "");

	        Row r5 = sheet.createRow(rownum++);
	        r5.createCell(0).setCellValue("Note sur:");
	        r5.createCell(1).setCellValue(exam.getMaxMark() == null ? "" : exam.getMaxMark().toString());

	        rownum++; // ligne vide

	        // 5) En-tête du tableau des étudiants
	        Row header = sheet.createRow(rownum++);
	        int c = 0;
	        header.createCell(c++).setCellValue("ENROLLMENT_ID");
	        header.createCell(c++).setCellValue("STUDENT_ID");
	        header.createCell(c++).setCellValue("MATRICULE");
	        header.createCell(c++).setCellValue("NOM_COMPLET");
	        header.createCell(c++).setCellValue("NOTE");
	        header.createCell(c++).setCellValue("GRADE");
	        header.createCell(c++).setCellValue("STUDENT_COURSE_ID");

	        // 6) Contenu : une ligne par student
	        if (marks != null) {
	            for (MarkView mv : marks) {
	                Row row = sheet.createRow(rownum++);
	                int col = 0;
	                
	                if (mv.getEnrollmentId() != null) 
	                    row.createCell(col++).setCellValue(mv.getEnrollmentId());
	                else 
	                    row.createCell(col++).setCellValue("");

	                if (mv.getStudentId() != null) 
	                    row.createCell(col++).setCellValue(mv.getStudentId());
	                else 
	                    row.createCell(col++).setCellValue("");

	                row.createCell(col++).setCellValue(mv.getMatricule() == null ? "" : mv.getMatricule());
	                row.createCell(col++).setCellValue(mv.getName() == null ? "" : mv.getName());

	                if (mv.getMark() != null) 
	                    row.createCell(col++).setCellValue(mv.getMark());
	                else 
	                    row.createCell(col++).setCellValue("");

	                row.createCell(col++).setCellValue(mv.getGrade() == null ? "" : mv.getGrade());

	                if (mv.getStudentCourseId() != null) 
	                    row.createCell(col++).setCellValue(mv.getStudentCourseId());
	                else 
	                    row.createCell(col++).setCellValue("");
	            }
	        }

	        // 7) Auto size colonnes (version sécurisée)
	        for (int i = 0; i < 7; i++) {
	            try {
	                sheet.autoSizeColumn(i);
	                // Limiter la largeur max pour éviter les colonnes trop larges
	                if (sheet.getColumnWidth(i) > 10000) {
	                    sheet.setColumnWidth(i, 6000);
	                }
	            } catch (Exception e) {
	                // Largeur par défaut si autoSize échoue
	                sheet.setColumnWidth(i, 4000);
	            }
	        }

	        // 8) Écrire en mémoire et renvoyer
	        out = new ByteArrayOutputStream();
	        wb.write(out);
	        
	        String filename = "template_examen_" + (exam.getId()) + ".xlsx";

	        HttpHeaders headers = new HttpHeaders();
	        headers.add("Content-Disposition", "attachment; filename=" + filename);

	        return ResponseEntity.ok()
	                .headers(headers)
	                .contentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
	                .body(out.toByteArray());

	    } catch (Exception e) {
	        e.printStackTrace();
	        return ResponseEntity.status(500).body(null);
	    } finally {
	        // Fermeture sécurisée des ressources
	        try {
	            if (wb != null) wb.close();
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        try {
	            if (out != null) out.close();
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	}
	
	/*
	@RequestMapping(value = "/importMarks/{examId}", method = RequestMethod.POST)
	public @ResponseBody ResponseEntity<String> importMarks(
	        @PathVariable("examId") Long examId,
	        @RequestParam("file") MultipartFile file,
	        @RequestParam(value = "modifiedBy", required = false) Long modifiedBy) {

	    if (file == null || file.isEmpty()) {
	        return ResponseEntity.badRequest().body("Fichier inexistant ou vide.");
	    }

	    try {
	        Exam exam = (Exam) baseService.getById(Exam.class, examId);
	        if (exam == null) {
	            return ResponseEntity.badRequest().body("Examen introuvable.");
	        }

	        // Récupère la liste actuelle pour savoir quels marks existent déjà
	        Long classId = null;
	        if (exam.getCourse() != null && exam.getCourse().getClasse() != null) {
	            classId = exam.getCourse().getClasse() != null ? exam.getCourse().getClasse().getId() : null;
	        }
	        List<MarkView> existing = baseService.getMarks(examId, classId == null ? 0L : classId);
	        Map<Long, MarkView> existingByEnrollment = new HashMap<>();
	        if (existing != null) {
	            for (MarkView mv : existing) {
	                if (mv.getEnrollmentId() != null) existingByEnrollment.put(mv.getEnrollmentId(), mv);
	            }
	        }

	        InputStream in = file.getInputStream();
	        Workbook wb = new XSSFWorkbook(in);
	        Sheet sheet = wb.getSheetAt(0);

	        // détecte la ligne d'en-tête (cherche la cellule contenant "ENROLLMENT_ID" ou "MATRICULE")
	        int headerRowNum = -1;
	        int maxSearch = Math.min(30, sheet.getLastRowNum());
	        for (int i = 0; i <= maxSearch; i++) {
	            Row r = sheet.getRow(i);
	            if (r == null) continue;
	            Cell c0 = r.getCell(0);
	            if (c0 != null) {
	                String v = c0.toString();
	                if (v != null && (v.toUpperCase().contains("ENROLLMENT") || v.toUpperCase().contains("MATRICULE"))) {
	                    headerRowNum = i;
	                    break;
	                }
	            }
	        }
	        if (headerRowNum < 0) {
	            wb.close();
	            return ResponseEntity.badRequest().body("En-tête introuvable dans le fichier.");
	        }

	        int created = 0, updated = 0, skipped = 0;
	        int startRow = headerRowNum + 1;

	        for (int r = startRow; r <= sheet.getLastRowNum(); r++) {
	            Row row = sheet.getRow(r);
	            if (row == null) continue;

	            // Lecture enrollment id (col 0)
	            Long enrollmentId = null;
	            try {
	                Cell cell = row.getCell(0);
	                if (cell != null) {
	                    if (cell.getCellType() == CellType.NUMERIC) {
	                        enrollmentId = (long) cell.getNumericCellValue();
	                    } else {
	                        String s = cell.toString().trim();
	                        if (!s.isEmpty()) enrollmentId = Long.parseLong(s);
	                    }
	                }
	            } catch (Exception ex) {
	                // ignore parse errors -> skip
	            }

	            // Lecture note (col 4 selon template ci-dessus)
	            Double note = null;
	            try {
	                Cell noteCell = row.getCell(4); // NOTE column index in template
	                if (noteCell != null) {
	                    if (noteCell.getCellType() == CellType.NUMERIC) {
	                        note = noteCell.getNumericCellValue();
	                    } else {
	                        String s = noteCell.toString().trim();
	                        if (!s.isEmpty()) note = Double.parseDouble(s);
	                    }
	                }
	            } catch (Exception ex) {
	                note = null;
	            }

	            if (enrollmentId == null) {
	                skipped++;
	                continue;
	            }
	            if (note == null) {
	                // si note vide -> on skip (ou on peut la mettre à null selon besoin)
	                skipped++;
	                continue;
	            }

	            // Vérifie si une mark existe déjà
	            Mark existingMark = null;
	            MarkView mv = existingByEnrollment.get(enrollmentId);
	            if (mv != null && mv.getId() != null) {
	                try {
	                    existingMark = (Mark) baseService.getById(Mark.class, mv.getId());
	                } catch (Exception ex) {
	                    existingMark = null;
	                }
	            }

	            if (existingMark == null) {
	                // creer nouveau Mark
	                existingMark = new Mark();
	                StudentEnrollment enroll = (StudentEnrollment) baseService.getById(StudentEnrollment.class, enrollmentId);
	                if (enroll == null) {
	                    skipped++;
	                    continue;
	                }
	                existingMark.setStudentEnrollment(enroll);
	                existingMark.setExam(exam);
	            }

	            existingMark.setMark(note);
	            existingMark.setMaxMark(exam.getMaxMark());

	            // calcule grade via baseService
	            Grade grade = baseService.findGrade(note, exam.getMaxMark());
	            existingMark.setGrade(grade);

	            if (modifiedBy != null) existingMark.setApprovedBy(modifiedBy);
	            else if (exam.getModifiedBy() != null) existingMark.setApprovedBy(exam.getModifiedBy());

	            // sauvegarde
	            baseService.save(existingMark);
	            if (mv != null && mv.getId() != null) updated++;
	            else created++;
	        }

	        wb.close();
	        String result = "Import terminé. Créés: " + created + " - Mis à jour: " + updated + " - Ignorés: " + skipped;
	        return ResponseEntity.ok(result);

	    } catch (Exception e) {
	        e.printStackTrace();
	        return ResponseEntity.status(500).body("Erreur à l'import: " + e.getMessage());
	    }
	}*/


}