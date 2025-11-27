package com.esoft.restservice;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import javax.servlet.ServletContext;
import javax.sql.DataSource;

import org.apache.commons.lang3.StringUtils;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.esoft.model.BaseEntity;
import com.esoft.model.Classe;
import com.esoft.model.Course;
import com.esoft.model.CourseView;
import com.esoft.model.Cycle;
import com.esoft.model.Degree;
import com.esoft.model.NewsLetter;
import com.esoft.model.Parameter;
import com.esoft.model.Report;
import com.esoft.model.ReportResponse;
import com.esoft.model.SchoolYear;
import com.esoft.model.Student;
import com.esoft.model.StudentBulletin;
import com.esoft.model.StudentEnrollment;
import com.esoft.model.StudentTranscript;
import com.esoft.model.TimeSheetEntryDetail;
import com.esoft.model.User;
import com.esoft.service.BaseService;
import com.esoft.service.UserService;
import com.esoft.vo.Reference;
import com.esoft.vo.ReportTree;
import com.esoft.vo.RunReportVO;

@RestController
@RequestMapping("/service/report")
public class ReportRestService {

	private static final Logger LOGGER = Logger.getLogger(ReportRestService.class);

	@Autowired
	BaseService baseService;
	@Autowired
	ServletContext context;

	@Autowired
	DataSource datasource;

	@Autowired
	UserService userService;

	@RequestMapping(value = "/getActiveReports", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Report> getActiveReports() {
		LOGGER.info("Report list Requested");
		List<Report> retList = (List) baseService.findByColumn(Report.class, "status", (short) 1);
		Collections.sort(retList);
		return retList;
	}

	@RequestMapping(value = "/getActiveReportsWithCategory", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<ReportTree> getActiveReportsWithCategory() {
		LOGGER.info("Report list Requested");
		List<Report> retList = (List) baseService.findByColumn(Report.class, "status", (short) 1);

		List<ReportTree> reportTrees = new ArrayList<ReportTree>();

		boolean found = false;

		for (Report report : retList) {
			found = false;
			for (ReportTree reportTree : reportTrees) {
				if (reportTree.getData().equals(report.getCategory())) {
					reportTree.addChild(report.getDescription(), "", report.getId().toString());
					found = true;
					break;
				}
			}

			if (!found) {
				ReportTree repTr = new ReportTree(report.getCategory(), report.getCategory(), "fa-folder-open",
						"fa-folder");
				reportTrees.add(repTr);
				repTr.addChild(report.getDescription(), "", report.getId().toString());
			}
		}

		return reportTrees;
	}

	@RequestMapping(value = "/report/{reportId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody Report getById(@PathVariable("reportId") Long reportId) {
		LOGGER.info("Report Requested for id: " + reportId);
		Report report = (Report) baseService.getById(Report.class, reportId);

		return report == null ? new Report() : report;
	}

	@RequestMapping(value = "/getParameters/{reportId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Parameter> getParameters(@PathVariable("reportId") Long reportId) {
		LOGGER.info("Parameter list Requested for report id: " + reportId);

		Report report = (Report) baseService.getById(Report.class, reportId);
		System.out.println(report.getName());
		List<String> parameterNames = baseService.getParameterNames(report.getName());
		System.out.println(parameterNames);

		List<Parameter> parameters = (List) baseService.findByColumnValues(Parameter.class, "name", parameterNames);
		for (Parameter param : parameters) {
			if (param.getParameterValues() != null && !param.getParameterValues().isEmpty()) {
				param.setValues(new ArrayList<Reference>());
				for (String val : Arrays.asList(param.getParameterValues().split(","))) {
					param.getValues().add(new Reference(val, val));
				}
			} else if (StringUtils.isNotBlank(param.getParameterSql())) {
				List<Object[]> objects = baseService.getReportParameterValues(param.getParameterSql());
				if (objects != null && !objects.isEmpty()) {
					param.setValues(new ArrayList<Reference>());
					for (Object[] obj : objects) {
						Reference item = new Reference(obj[0].toString(), obj[1].toString());
						param.getValues().add(item);
					}
				}

			}
		}

		return parameters;
	}

	@RequestMapping(value = "/printReport", method = RequestMethod.POST, headers = "Accept=application/json", produces = "application/pdf")
	public @ResponseBody ReportResponse printReport(@RequestBody RunReportVO runReport) {
		
		try {
			
			Report report = (Report) baseService.getById(Report.class, runReport.getReportId());

			if (report.getName().equals("bulletinStudentLMD") || report.getName().equals("attestationFormationLMD")) {
				String matricule = runReport.getParameters().get(0).getValue();
				Long termId = new Long(runReport.getParameters().get(1).getValue());
				Long colgId = new Long(runReport.getParameters().get(2).getValue());

				Student st = (Student) userService.findByColumn(Student.class, "matricule", matricule);
				
				List<CourseView> listCours = new ArrayList<CourseView>();
				
				String message = "";
				boolean coursNc = false;


				if (st != null) {
					if (userService.isStudentEnrolledInCycle(st, colgId)) {

						if (!st.isPrintDegree()) {
							
							listCours = baseService.getUserCourses(st.getUser().getId());
							
							for(CourseView cv : listCours) {
								
								Course cours = (Course) baseService.getById(Course.class, cv.getCourseId());
								
								if(cours.getStatus() != 1 && cours.getTerm().getId() <= termId) {
									
									message += "\n "
											+ "\t "+cours.getSchoolYear().getYear()+" - "+ cours.getSubject().getName()
											+ " - trimestre : "+cours.getTerm().getName()
											+ " - "+ cours.getSessionTypeDesc() + "\n";
									coursNc = true;
									
								}
													
							}
							if(coursNc) {
								String listCoursNc = "le(s) cours ci-desssous ne sont pas clôturé(s) : \n "
										+ message;
								return new ReportResponse(false, listCoursNc , null);
							}else {
								this.gerenerMoyenneStudentUE(matricule, colgId);
							}

						} else {
							return new ReportResponse(false, "Le diplôme et le relevé de notes de cet étudiant ont déjà été émis. Veuillez accéder à son espace personnel pour télécharger son relevé.", null);
						}
					} else {
						return new ReportResponse(false, st.getLastName() + " " + st.getFirstName() + " n'est pas inscrit dans ce cycle d'études", null);
					}

				} else {
					return new ReportResponse(false, "Aucun étudiant retrouvé avec ce matricule", null);
				}

				// stockage du relevé de notes dans la BD

				if (report.getName().equals("bulletinStudentLMD") && st != null) {

					runReport.setReportName(report.getName());
					String relevePdf = baseService.createReport(runReport);

					List<String> listElmt = new ArrayList<>();
					listElmt.add("studentId");
					listElmt.add("cycleId");

					List<Long> listVlues = new ArrayList<>();
					listVlues.add(st.getId());
					listVlues.add(colgId);
					List<BaseEntity> stBullts = baseService.findByColumnsLongValues(StudentBulletin.class, listElmt,
							listVlues);

					if (relevePdf != null) {
						if (!stBullts.isEmpty() && stBullts.size() == 1) { // la taille doit être toujours 1

							StudentBulletin stB = (StudentBulletin) stBullts.get(0);
							stB.setBulletinPdfName(relevePdf);

							baseService.save(stB);
						} else {

							StudentBulletin stBulletin = new StudentBulletin();
							stBulletin.setMatricule(matricule);
							stBulletin.setBulletinPdfName(relevePdf);
							stBulletin.setStudentId(st.getId());
							stBulletin.setCycleId(colgId);

							baseService.save(stBulletin);

						}
					}

				}
			} else if (report.getName().equals("bulletinStudentLMDSchoolyearClass")) {
				List<Parameter> parameters = runReport.getParameters();

				this.bulletinStudentLMDSchoolyearClassGenerationManagment(parameters);
			} else if (report.getName().equals("bulletinStudentLMDSchoolyearClassInvalidOrValid")) {
				List<Parameter> parameters = runReport.getParameters();

				/*
				 * 
				 * for (Parameter p : parameters) {
				 * System.out.println(p.getValue()+" .........................................."
				 * ); }
				 */

				this.bulletinStudentLMDSchoolyearClassInvalidOrValidGenerationManagment(parameters);
			}
//			17-05-2022
//			else if(report.getName().equals("etatHeuresEffectueesTousEnseignant") || report.getName().equals("etatGlobalPaieTous") 
//					 || report.getName().equals("etatGlobalPaieInterne") || report.getName().equals("etatGlobalPaieExterne") 
//					 || report.getName().equals("etatIndividuelPaieHonoraireEnseignantInterne") || report.getName().equals("etatIndividuelPaieHonoraireEnseignant") 
//					 || report.getName().equals("etatIndividuelHonoraireEnseignant") || report.getName().equals("etatIndividuelPaieHonoraireEnseignantUnique") 
//					 || report.getName().equals("etatPayeMensuel") || report.getName().equals("etatPayeMensuelEnsInterne") 
//					 || report.getName().equals("etatIndividuelPaieHonoraireEnseignantInterneUnique") 
//					 || report.getName().equals("etatIndividuelPaieHonoraireEnseignantInterne")) {
//				List<Parameter> parameters = runReport.getParameters();
//				System.out.println("Passe ICI");
//				//this.recaclculTimeSheetEntryDetailHorus(parameters);
//			}

			runReport.setReportName(report.getName());
			String reportName = baseService.createReport(runReport);

			if (!report.getName().equals("diplomeStudentLMD")) {

				if (reportName == null) {
					return new ReportResponse(false, "Le rapport ne contient aucune donnée à afficher.", null);

				} else {
					return new ReportResponse(true, null, reportName);
				}

			} else {
				String matricule = runReport.getParameters().get(0).getValue();

				Student st = (Student) baseService.findByColumn(Student.class, "matricule", matricule);
				Long colgId = new Long(runReport.getParameters().get(1).getValue());

				if (st != null) {

					if (userService.isStudentEnrolledInCycle(st, colgId)) {

						if (st.getStatus() == 1) {

							if (!userService.oweMoney(st)) {

								StudentTranscript stt = (StudentTranscript) baseService
										.findByColumn(StudentTranscript.class, "matricule", matricule);

								if (stt != null) {

									if (st.isBulletin_status()) {

										List<String> listElmt = new ArrayList<>();

										listElmt.add("matricule");
										listElmt.add("reussi");

										List<String> listVlues = new ArrayList<>();

										listVlues.add(matricule);
										listVlues.add("NON");
										List<BaseEntity> listUeNonValides = userService
												.findByColumns(StudentTranscript.class, listElmt, listVlues);

										if (listUeNonValides.isEmpty()) {

											double sommeTotaleNotePonderee = 0;
											int totalCreditValide = 0;
											double moyenne = 0;
											String mention = "";
											int nOrdre = 0;

											System.out.println("matricule : " + matricule);
											System.out.println("cycle : " + colgId.toString());

											List<String> listElmts = new ArrayList<>();
											listElmts.add("matricule");
											listElmts.add("college_id");

											List<Object> listValues = new ArrayList<>();
											listValues.add(matricule);
											listValues.add(colgId);

											List<BaseEntity> stTrscrptions = baseService
													.findByColumnsAllValues(StudentTranscript.class, listElmts, listValues);

											List<StudentTranscript> studentTranscripts = stTrscrptions.stream()
													.map(entity -> (StudentTranscript) entity).toList();

											if (stTrscrptions.isEmpty()) {
												moyenne = 0.0;
											} else {
												for (StudentTranscript stdTr : studentTranscripts) {

													sommeTotaleNotePonderee += stdTr.getMoyenneValide()
															* stdTr.getCreditValide();
													totalCreditValide += stdTr.getCreditValide();
												}
												moyenne = sommeTotaleNotePonderee / totalCreditValide;

												// System.out.println("la moyenne GENERALE EST : " + moyenne);
											}

											if (moyenne < 10) {
												mention = "INSUFFISANT";
											} else if (moyenne >= 10 && moyenne < 12) {
												mention = "PASSABLE";
											} else if (moyenne >= 12 && moyenne < 14) {
												mention = "ASSEZ BIEN";
											} else if (moyenne >= 14 && moyenne < 16) {
												mention = "BIEN";
											} else if (moyenne >= 16 && moyenne <= 20) {
												mention = "TRES BIEN";
											} else {
												mention = "INVALID";
											}

											LocalDate aujourdHui = LocalDate.now();

											DateTimeFormatter formatteur = DateTimeFormatter.ofPattern("ddMMyyyy");
											String dateFormatee = aujourdHui.format(formatteur);

											List<BaseEntity> degrees = baseService
													.loadAllOrderByDateColumnDesc(Degree.class, "createDate");

											if (degrees.isEmpty()) {
												nOrdre = 1;
											} else {

												List<Degree> dgrs = degrees.stream().map(entity -> (Degree) entity)
														.toList();

												Degree lastDegree = dgrs.get(0);

												nOrdre = lastDegree.getOrderNumber() + 1;

											}

											List<String> Elmts = new ArrayList<>();
											Elmts.add("studentId");
											Elmts.add("cycleId");

											List<Long> Vlues = new ArrayList<>();
											Vlues.add(st.getId());
											Vlues.add(colgId);
											List<BaseEntity> stDegrees = baseService.findByColumnsLongValues(Degree.class,
													Elmts, Vlues);

											if (!stDegrees.isEmpty() && stDegrees.size() == 1) { // la taille doit être
																									// toujours
																									// 1

												Degree dGr = (Degree) stDegrees.get(0);
												dGr.setDegreePdfName(reportName);

												baseService.save(dGr);

											} else {

												Degree degree = new Degree();

												degree.setMatricule(matricule);
												degree.setStudentId(st.getId());
												degree.setCycleId(colgId);
												degree.setDegreeNumber(dateFormatee + nOrdre);
												degree.setBulletinAverage(moyenne);
												degree.setMention(mention);
												degree.setDegreePdfName(reportName);
												degree.setOrderNumber(nOrdre);

												baseService.save(degree);

												st.setPrintDegree(true);
												baseService.save(st);

											}
											return new ReportResponse(true, null, reportName);

										} else {
											return new ReportResponse(false, "L'étudiant n'a pas validé toutes ses unités d'enseignement au cours de son parcours", null);
										}

									} else {

										return new ReportResponse(false, "Veuillez confirmer que le relevé de notes de l'étudiant est correct", null);
									}
								} else {
									return new ReportResponse(false, "Imprimez le relevé de notes de l'étudiant, puis validez-le avant de continuer", null);
								}

							} else {

								return new ReportResponse(false, "L'étudiant n'est pas en règle avec ses frais de scolarité", null);
							}

						} else {
							return new ReportResponse(false, "Le compte de l'étudiant n'est pas actif", null);
						}

					} else {
						return new ReportResponse(false, st.getLastName() + " " + st.getFirstName() + " n'est pas inscrit dans ce cycle d'études", null);
					}

				} else {
					return new ReportResponse(false, "Aucun étudiant retrouvé avec ce matricule", null);
				}

			}

			
		}catch (Exception e) {
			return new ReportResponse(false, "Erreur interne lors du traitement du rapport : " + e.getMessage(), null);
        }
		
	}

	public void bulletinStudentLMDSchoolyearClassGenerationManagment(List<Parameter> parameters) {
		// Récupération des paramètres
		Long schoolYearId = (long) 0;
		Long classId = (long) 0;
		System.out.println("IL passe par ici");

		for (Parameter parameter : parameters) {
			if (parameter.getName().equalsIgnoreCase("yearId")) {
				schoolYearId = Long.valueOf(parameter.getValue());
			}
			if (parameter.getName().equalsIgnoreCase("classId")) {
				classId = Long.valueOf(parameter.getValue());
			}
		}

		System.out.println("Schoolyear ID : " + schoolYearId);
		System.out.println("Classe ID : " + classId);

		if (schoolYearId > 0 && classId > 0) {
			// Récuperation de la liste des étudiants de la classe durant cette année
			// universitaire
			List<StudentEnrollment> studentEnrollments = baseService
					.getStudentEnrollmentsBySchoolYearAndClass(schoolYearId, classId);

			System.out.println("Nombre d'étudiants : " + studentEnrollments.size());

			for (StudentEnrollment studentEnrollment : studentEnrollments) {
				Student student = studentEnrollment.getStudent();
				Cycle c = studentEnrollment.getLevelClass().getLevel().getCollege().getCycle();
				this.gerenerMoyenneStudentUE(student.getMatricule(), c.getId());
			}
		}

	}

	public void bulletinStudentLMDSchoolyearClassInvalidOrValidGenerationManagment(List<Parameter> parameters) {
		// Récupération des paramètres
		Long schoolYearId = (long) 0;
		Long classId = (long) 0;
		String invalidOrValidOrAll = "";
		System.out.println("IL passe par ici");

		for (Parameter parameter : parameters) {
			if (parameter.getName().equalsIgnoreCase("yearId")) {
				schoolYearId = Long.valueOf(parameter.getValue());
			}
			if (parameter.getName().equalsIgnoreCase("classId")) {
				classId = Long.valueOf(parameter.getValue());
			}
			if (parameter.getName().equalsIgnoreCase("invalidOrValidOrAll")) {
				invalidOrValidOrAll = String.valueOf(parameter.getValue());
			}
		}

		System.out.println(
				"schoolYId " + schoolYearId + "classId " + classId + "invalidOrValidOrAll " + invalidOrValidOrAll);

		if (schoolYearId > 0 && classId > 0) {
			// Récuperation de la liste des étudiants de la classe durant cette année
			// universitaire
			List<StudentEnrollment> studentEnrollments = baseService
					.getStudentEnrollmentsBySchoolYearAndClass(schoolYearId, classId);

			for (StudentEnrollment studentEnrollment : studentEnrollments) {
				Student student = studentEnrollment.getStudent();
				Cycle c = studentEnrollment.getLevelClass().getLevel().getCollege().getCycle();
				this.gerenerMoyenneStudentUEInvalidOrValidOrAll(student.getMatricule(), c.getId(), invalidOrValidOrAll);
			}
		}

	}

	public void gerenerMoyenneStudentUE(String matricule, Long colgId) {
		// supprimer les anciennes données liées à l'étudiant
		baseService.deleteStudentTranscript(matricule);
		// recupérer les notes d'un détudiant

		List<StudentTranscript> listSTN = baseService.getStudentTranscript(matricule);

		List<StudentTranscript> listST = new ArrayList<>();
		for (StudentTranscript s : listSTN) {
			if (s.getCollege_id().longValue() == colgId.longValue() && s.getCreditValide() != null) {
				// Selectionner uniquement les moyennes du parcours selectionné et credits
				// validés non nul
				listST.add(s);
			}
		}

		// Liste 1 des éléments à supprimer avant enregistrement
		List<StudentTranscript> listSTAsupprimer1 = new ArrayList<>();

		for (StudentTranscript st : listST) {
			// vérifier s'il y a rattrapage
			if (st.getSessionType().equals("Rattrapage")) {
				for (StudentTranscript st1 : listST) {
					if (st.getCode().toString().equals(st1.getCode()) && st.getSchoolYear().equals(st1.getSchoolYear())
							&& st1.getSessionType().equals("Normale")) {

						/*
						 * baseService.deleteStudentTranscriptByCode(st1.getCode());
						 * baseService.save(st);
						 */
						listSTAsupprimer1.add(st1);

					}
				}
			}
			/*
			 * else{ baseService.save(st); }
			 */

		}

		// Suppression des élément de la liste 1
		for (StudentTranscript s : listSTAsupprimer1)
			System.out.println(s.getSchoolYear() + " " + s.getSubjectName() + " " + s.getReussi());
		listST.removeAll(listSTAsupprimer1);

		// Liste des éléments à supprimer avant enregistrement
		List<StudentTranscript> listSTAsupprimer2 = new ArrayList<>();
		for (StudentTranscript st : listST) {
			for (StudentTranscript st1 : listST) {
				if (!st.getSchoolYear().equals(st1.getSchoolYear()) && st.getCode().equals(st1.getCode())
						&& !st.getAverage_id().equals(st1.getAverage_id())) {
					// Recherche de la dernière année
//					if(Integer.parseInt(st.getSchoolYear().substring(0, 4)) < Integer.parseInt(st1.getSchoolYear().substring(0, 4))) {
//						//st = st1;
//						st.setMoyenne(st1.getMoyenne());
//						st.setMoyenneValide(st1.getMoyenneValide());
//						st.setCredit(st1.getCredit());
//						st.setCreditValide(st1.getCreditValide());
//						st.setReussi(st1.getReussi());
//						st.setCompteur(st1.getCompteur());
//						st.setGradeName(st1.getGradeName());
//						st.setSessionType(st1.getSessionType());
//						st.setSchoolYear(st1.getSchoolYear());
//						
//						listSTAsupprimer2.add(st);
//						
//					}
//					else {
//						//st1 = st;
//						st1.setMoyenne(st.getMoyenne());
//						st1.setMoyenneValide(st.getMoyenneValide());
//						st1.setCredit(st.getCredit());
//						st1.setCreditValide(st.getCreditValide());
//						st1.setReussi(st.getReussi());
//						st1.setCompteur(st.getCompteur());
//						st1.setGradeName(st.getGradeName());
//						st1.setSessionType(st.getSessionType());
//						st1.setSchoolYear(st.getSchoolYear());
//						
//						listSTAsupprimer2.add(st);
//						
//					}
					if (Integer.parseInt(st.getSchoolYear().substring(0, 4)) < Integer
							.parseInt(st1.getSchoolYear().substring(0, 4))) {
						// st1.setCredit(st.getCredit());
						// st1.setGradeName(st.getGradeName());
						listSTAsupprimer2.add(st);
					}
				}
			}

		}

		for (StudentTranscript s : listSTAsupprimer2) {
			System.out.println("Liste 2");
			System.out.println(s.getSchoolYear() + " " + s.getSubjectName() + " " + s.getReussi());
		}

		// Suppression des élément de la liste 2
		listST.removeAll(listSTAsupprimer2);

		// Recherche des cours doublons dans la meme annee scolaire
		// inverser la liste
		// Collections.reverse(listST);
		// List<StudentTranscript> newlistST = new ArrayList<>(listST);
		// Collections.reverse(newlistST);
		List<StudentTranscript> listSTAsupprimerDoublons = new ArrayList<>();
		for (StudentTranscript st : listST) {
			for (StudentTranscript st1 : listST) {
				if (st.getSchoolYear().equals(st1.getSchoolYear()) && st.getCode().equals(st1.getCode())
						&& !st.getAverage_id().equals(st1.getAverage_id())) {
					if (st.getMoyenne() >= st1.getMoyenne()) {
						if (!this.listeHaveContainCodeCourse(listSTAsupprimerDoublons, st1))
							listSTAsupprimerDoublons.add(st1);
					} else {
						if (!this.listeHaveContainCodeCourse(listSTAsupprimerDoublons, st))
							listSTAsupprimerDoublons.add(st);
					}
				}
			}
		}
		for (StudentTranscript s : listSTAsupprimerDoublons) {
			System.out.println("listSTAsupprimerDoublons");
			System.out.println(s.getSchoolYear() + " " + s.getSubjectName() + " " + s.getReussi());
		}
		// Supprimer les cours doublons dans la meme annee scolaire
		listST.removeAll(listSTAsupprimerDoublons);

		// 13/04/2022
		// Suppression des UEs non validés POUR les master de PROMO 2020
		List<StudentTranscript> listSTAsupprimerUENonValides = new ArrayList<>();
		for (StudentTranscript st : listST) {
			try {// Gerer le probleme de non existant de subjectGroup
//				comment 18-05-2022
//				if(st.getSubjectGroup().equals("UE libre") && st.getReussi().equals("NON") && st.getFiliere().contains("Master") && Integer.parseInt(st.getSchoolYear().substring(0, 4)) == 2020)
//					listSTAsupprimerUENonValides.add(st);
				if (st.getSubjectGroup().equals("UE libre") && st.getReussi().equals("NON")
						&& st.getFiliere().contains("Master")) {
					if (Integer.parseInt(st.getSchoolYear().substring(0, 4)) == 2019
							|| Integer.parseInt(st.getSchoolYear().substring(0, 4)) == 2020)
						listSTAsupprimerUENonValides.add(st);
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		listST.removeAll(listSTAsupprimerUENonValides);// Suppression des UEs non validés

		for (StudentTranscript s : listST) {
			if (s.getGradeName() == null) {
				System.out.println("Code: " + s.getCode() + " Matière: " + s.getSubjectName() + " Grade: "
						+ s.getGradeName() + " Moyene :" + s.getMoyenne() + " Année scolaire: " + s.getSchoolYear()
						+ " Session: " + s.getSessionType());
			}
		}
		this.baseService.save(listST);
	}

	// 13-04-2022 ---
	public void gerenerMoyenneStudentUEInvalidOrValidOrAll(String matricule, Long colgId, String invalidOrValidOrAll) {
		// supprimer les anciennes données liées à l'étudiant
		baseService.deleteStudentTranscript(matricule);
		// recupérer les notes d'un détudiant

		List<StudentTranscript> listSTN = baseService.getStudentTranscript(matricule);

		List<StudentTranscript> listST = new ArrayList<>();
		for (StudentTranscript s : listSTN) {
			if (s.getCollege_id().longValue() == colgId.longValue() && s.getCreditValide() != null) {
				// Selectionner uniquement les moyennes du parcours selectionné et credits
				// validés non nul
				listST.add(s);
			}
		}

		// Liste 1 des éléments à supprimer avant enregistrement
		List<StudentTranscript> listSTAsupprimer1 = new ArrayList<>();

		for (StudentTranscript st : listST) {
			// vérifier s'il y a rattrapage
			if (st.getSessionType().equals("Rattrapage")) {
				for (StudentTranscript st1 : listST) {
					if (st.getCode().toString().equals(st1.getCode()) && st.getSchoolYear().equals(st1.getSchoolYear())
							&& st1.getSessionType().equals("Normale")) {
						listSTAsupprimer1.add(st1);

					}
				}
			}

		}

		// Suppression des élément de la liste 1
		for (StudentTranscript s : listSTAsupprimer1)
			System.out.println(s.getSchoolYear() + " " + s.getSubjectName() + " " + s.getReussi());
		listST.removeAll(listSTAsupprimer1);

		// Liste des éléments à supprimer avant enregistrement
		List<StudentTranscript> listSTAsupprimer2 = new ArrayList<>();
		for (StudentTranscript st : listST) {
			for (StudentTranscript st1 : listST) {
				if (!st.getSchoolYear().equals(st1.getSchoolYear()) && st.getCode().equals(st1.getCode())
						&& !st.getAverage_id().equals(st1.getAverage_id())) {
					// Recherche de la dernière année
					if (Integer.parseInt(st.getSchoolYear().substring(0, 4)) < Integer
							.parseInt(st1.getSchoolYear().substring(0, 4))) {
						// st1.setCredit(st.getCredit());
						// st1.setGradeName(st.getGradeName());
						listSTAsupprimer2.add(st);
					}
				}
			}

		}

		for (StudentTranscript s : listSTAsupprimer2) {
			System.out.println("Liste 2");
			System.out.println(s.getSchoolYear() + " " + s.getSubjectName() + " " + s.getReussi());
		}

		// Suppression des élément de la liste 2
		listST.removeAll(listSTAsupprimer2);

		// Recherche des cours doublons dans la meme annee scolaire
		// inverser la liste
		List<StudentTranscript> listSTAsupprimerDoublons = new ArrayList<>();
		for (StudentTranscript st : listST) {
			for (StudentTranscript st1 : listST) {
				if (st.getSchoolYear().equals(st1.getSchoolYear()) && st.getCode().equals(st1.getCode())
						&& !st.getAverage_id().equals(st1.getAverage_id())) {
					if (st.getMoyenne() >= st1.getMoyenne()) {
						if (!this.listeHaveContainCodeCourse(listSTAsupprimerDoublons, st1))
							listSTAsupprimerDoublons.add(st1);
					} else {
						if (!this.listeHaveContainCodeCourse(listSTAsupprimerDoublons, st))
							listSTAsupprimerDoublons.add(st);
					}
				}
			}
		}
		for (StudentTranscript s : listSTAsupprimerDoublons) {
			System.out.println("listSTAsupprimerDoublons");
			System.out.println(s.getSchoolYear() + " " + s.getSubjectName() + " " + s.getReussi());
		}
		// Supprimer les cours doublons dans la meme annee scolaire
		listST.removeAll(listSTAsupprimerDoublons);

		// 13/04/2022
		// Suppression des UEs non validés POUR les master de PROMO 2020
		List<StudentTranscript> listSTAsupprimerUENonValides = new ArrayList<>();
		for (StudentTranscript st : listST) {
			try {// Gerer le probleme de non existant de subjectGroup
				if (st.getSubjectGroup().equals("UE libre") && st.getReussi().equals("NON")
						&& st.getFiliere().contains("Master")
						&& Integer.parseInt(st.getSchoolYear().substring(0, 4)) == 2020)
					listSTAsupprimerUENonValides.add(st);
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
		listST.removeAll(listSTAsupprimerUENonValides);// Suppression des UEs non validés

		for (StudentTranscript l : listST) {
			System.out.println(l + "...........");
			System.out.println(l.getMoyenne() + "...........");
			System.out.println(l.getReussi() + "..........." + "\n");
		}

		System.out.println(listST.size() + "   size");

		if (invalidOrValidOrAll.equals("NON")) {
			int countNbrValid = 0;
			for (StudentTranscript st : listST) {
				if (st.getReussi().equals("OUI"))
					countNbrValid++;
			}
			if (countNbrValid != listST.size())
				this.baseService.save(listST);
		} else if (invalidOrValidOrAll.equals("OUI")) {
			boolean allValid = true;
			for (StudentTranscript st : listST) {
				if (st.getReussi().equals("NON")) {
					allValid = false;
					break;
				}
			}
			if (allValid)
				this.baseService.save(listST);
		} else {
			this.baseService.save(listST);
		}

	}

	@RequestMapping(value = "/printReportByName", method = RequestMethod.POST, headers = "Accept=application/json", produces = "application/pdf")
	public @ResponseBody String printReportByName(@RequestBody RunReportVO runReport) {
		String reportName = baseService.createReport(runReport);

		return reportName;

	}

	private boolean listeHaveContainCodeCourse(List<StudentTranscript> liste, StudentTranscript o) {
		for (StudentTranscript v : liste) {
			if (v.getCode().equals(o.getCode()))
				return true;
		}
		return false;
	}

	public void recaclculTimeSheetEntryDetailHorus(List<Parameter> parameters) {
		// Récupération des paramètres
		Long schoolYearId = (long) 0;
		Long monthId = (long) 0;
		System.out.println("IL passe par ici");

		for (Parameter parameter : parameters) {
			if (parameter.getName().equalsIgnoreCase("yearId")) {
				schoolYearId = Long.valueOf(parameter.getValue());
			}
			if (parameter.getName().equalsIgnoreCase("monthId")) {
				monthId = Long.valueOf(parameter.getValue());
			}
		}

		if (schoolYearId > 0 && monthId > 0) {
			List<TimeSheetEntryDetail> timeSheetEntryDetails = baseService
					.getTimeSheetEntryDetailsByYearIdAndMonthIdWithCourseId(schoolYearId, monthId, null);
		}

	}

}