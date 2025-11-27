package com.esoft.service;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.esoft.dao.BaseDaoImpl;
import com.esoft.model.BaseEntity;
import com.esoft.model.Classe;
import com.esoft.model.Country;
import com.esoft.model.Course;
import com.esoft.model.Exam;
import com.esoft.model.ExamType;
import com.esoft.model.Grade;
import com.esoft.model.Mark;
import com.esoft.model.OnlineRegistration;
import com.esoft.model.Parent;
import com.esoft.model.Position;
import com.esoft.model.School;
import com.esoft.model.SchoolYear;
import com.esoft.model.Student;
import com.esoft.model.StudentEnrollment;
import com.esoft.model.Subject;
import com.esoft.model.Teacher;
import com.esoft.model.Term;
import com.esoft.model.User;
import com.esoft.util.Utils;
import com.esoft.vo.StudentVO;
import com.esoft.vo.TeacherVO;

@Service("loadDataService")
// @Scope("session")
public class LoadDataServiceImpl implements LoadDataService {

	@Autowired
	@Qualifier("baseDao")
	private BaseDaoImpl baseDao;

	private static Map<Integer, String> methodMap = new HashMap<Integer, String>();
	private static Map<String, String> parameterMap = new HashMap<String, String>();

	private static Map<Integer, String> teacherMethodMap = new HashMap<Integer, String>();
	private static Map<String, String> teacherParameterMap = new HashMap<String, String>();

	public String uploadStudentData(File tempFile) throws Exception {
		FileInputStream file = null;
		Row row = null;
		Cell cell = null;
		Map<String, Short> smats = new HashMap<String, Short>();
		StringBuffer errorMessage = new StringBuffer();
		try {

			List<StudentVO> students = new ArrayList<StudentVO>();

			file = new FileInputStream(tempFile);

			// Get the workbook instance for XLS file
			XSSFWorkbook workbook = new XSSFWorkbook(file);

			// Get first sheet from the workbook
			XSSFSheet sheet = workbook.getSheetAt(0);
			School school = (School) baseDao.getById(School.class, 1L);
			// Iterate through each rows from first sheet
			Iterator<Row> rowIterator = sheet.iterator();
			while (rowIterator.hasNext()) {
				row = rowIterator.next();
				if (row.getRowNum() > 0) {

					StudentVO student = new StudentVO();

					// For each row, iterate through each columns
					Iterator<Cell> cellIterator = row.cellIterator();
					while (cellIterator.hasNext()) {
						cell = cellIterator.next();
						if (school.getGenerateMatricule() && cell.getColumnIndex() == 0) {
							continue;
						}
						if (parameterMap.get(methodMap.get(cell.getColumnIndex() + 1)) == null || "String"
								.equalsIgnoreCase(parameterMap.get(methodMap.get(cell.getColumnIndex() + 1)))) {
							Method m = student.getClass().getMethod(methodMap.get(cell.getColumnIndex() + 1),
									new Class[] { String.class });

							m.invoke(student,
									new Object[] { cell.getCellTypeEnum() == CellType.NUMERIC
											? String.valueOf((int)cell.getNumericCellValue())
											: cell.getStringCellValue() });

						} else if ("Date"
								.equalsIgnoreCase(parameterMap.get(methodMap.get(cell.getColumnIndex() + 1)))) {
							Method m = student.getClass().getMethod(methodMap.get(cell.getColumnIndex() + 1),
									new Class[] { Date.class });
							m.invoke(student, new Object[] { cell.getDateCellValue() });
						}
					}
					if (StringUtils.isBlank(student.getMatricule())) {
						student.setMatricule(generateMatricule(Student.class, student.getFirstName(),
								student.getLastName(), student.getBirthDate(), smats, null));
						smats.put(student.getMatricule(), (short) 1);

					}
					if (StringUtils.isBlank(student.getFirstName()) && StringUtils.isBlank(student.getLastName())
							&& student.getBirthDate() == null) {
						break;
					}
					if (baseDao.userExists(student.getFirstName(), student.getLastName(), student.getBirthDate())) {
						continue;
					}
					String validateMessage = student.validateForExport();
					if (StringUtils.isNotBlank(validateMessage)) {
						errorMessage.append(validateMessage);
					} else {
						students.add(student);
					}
					// System.out.println(student);
				}
			}

			errorMessage.append(saveStudents(students, new User(1l)));
		}

		catch (IOException e) {

			e.printStackTrace();

			errorMessage.append(". Fichier: " + tempFile == null ? " pas de fichier" : tempFile.getAbsolutePath());
		} catch (IllegalStateException ex) {
			ex.printStackTrace();
			int columnIndex = cell == null ? 0 : cell.getColumnIndex() + 1;
			int rowIndex = row == null ? 0 : row.getRowNum() + 1;
			errorMessage.append(". La donnee presente a la ligne " + rowIndex + " column " + columnIndex
					+ " n'est pas bien formate. ");
		} catch (Exception e) {

			e.printStackTrace();
			int columnIndex = cell == null ? 0 : cell.getColumnIndex() + 1;
			int rowIndex = row == null ? 0 : row.getRowNum() + 1;

			errorMessage.append(" . La donnee presente a la ligne " + rowIndex + " column " + columnIndex
					+ " n'est pas bien formate. ");
		} finally {
			if (file != null)
				file.close();

			if (tempFile != null && !tempFile.delete()) {
				errorMessage.append("Fichier " + tempFile.getName() + " n'a pas ete supprime. ");
			}
		}

		return errorMessage.toString();
	}

	public String uploadTeacherData(File tempFile) throws Exception {
		FileInputStream file = null;
		Row row = null;
		Cell cell = null;
		Map<String, Short> tmats = new HashMap<String, Short>();
		StringBuffer errorMessage = new StringBuffer();
		try {

			List<TeacherVO> teachers = new ArrayList<TeacherVO>();

			file = new FileInputStream(tempFile);

			// Get the workbook instance for XLS file
			XSSFWorkbook workbook = new XSSFWorkbook(file);

			// Get first sheet from the workbook
			XSSFSheet sheet = workbook.getSheetAt(0);

			School school = (School) baseDao.getById(School.class, 1L);

			// Iterate through each rows from first sheet
			Iterator<Row> rowIterator = sheet.iterator();
			while (rowIterator.hasNext()) {
				row = rowIterator.next();
				if (row.getRowNum() > 0) {

					TeacherVO teacher = new TeacherVO();

					// For each row, iterate through each columns
					Iterator<Cell> cellIterator = row.cellIterator();
					while (cellIterator.hasNext()) {
						cell = cellIterator.next();
						if (school.getGenerateMatricule() && cell.getColumnIndex() == 0) {
							continue;
						}
						if (teacherParameterMap.get(teacherMethodMap.get(cell.getColumnIndex() + 1)) == null
								|| "String".equalsIgnoreCase(
										teacherParameterMap.get(teacherMethodMap.get(cell.getColumnIndex() + 1)))) {
							Method m = teacher.getClass().getMethod(teacherMethodMap.get(cell.getColumnIndex() + 1),
									new Class[] { String.class });
							m.invoke(teacher, new Object[] { cell.getCellTypeEnum() == CellType.NUMERIC
									? String.valueOf((int)cell.getNumericCellValue())
									: cell.getStringCellValue()});
						} else if ("Date".equalsIgnoreCase(
								teacherParameterMap.get(teacherMethodMap.get(cell.getColumnIndex() + 1)))) {
							Method m = teacher.getClass().getMethod(teacherMethodMap.get(cell.getColumnIndex() + 1),
									new Class[] { Date.class });
							m.invoke(teacher, new Object[] { cell.getDateCellValue() });
						}
					}
					if (StringUtils.isBlank(teacher.getMatricule())) {
						teacher.setMatricule(
								generateMatricule(Teacher.class, teacher.getFirstName(), teacher.getLastName(),
										teacher.getBirthDate() == null ? teacher.getHireDate() : teacher.getBirthDate(),
										null, tmats));
						tmats.put(teacher.getMatricule(), (short) 1);
					}
					String validateMessage = teacher.validateForExport();
					if (StringUtils.isNotBlank(validateMessage)) {
						errorMessage.append(validateMessage);
					} else {
						teachers.add(teacher);
					}

				}
			}

			errorMessage.append(saveTeachers(teachers, new User(1l)));
		}

		catch (IOException e) {

			e.printStackTrace();

			errorMessage.append(". Fichier: " + tempFile == null ? " pas de fichier" : tempFile.getAbsolutePath());
		} catch (IllegalStateException ex) {
			ex.printStackTrace();
			int columnIndex = cell == null ? 0 : cell.getColumnIndex() + 1;
			int rowIndex = row == null ? 0 : row.getRowNum() + 1;
			errorMessage.append(". La donnee presente a la ligne " + rowIndex + " column " + columnIndex
					+ " n'est pas bien formate. ");
		} catch (Exception e) {

			e.printStackTrace();
			int columnIndex = cell == null ? 0 : cell.getColumnIndex() + 1;
			int rowIndex = row == null ? 0 : row.getRowNum() + 1;

			errorMessage.append(" . La donnee presente a la ligne " + rowIndex + " column " + columnIndex
					+ " n'est pas bien formate. ");
		} finally {
			if (file != null)
				file.close();

			if (tempFile != null && !tempFile.delete()) {
				errorMessage.append("Fichier " + tempFile.getName() + " n'a pas ete supprime. ");
			}
		}

		return errorMessage.toString();
	}

	private String generateMatricule(Class cl, String firstName, String lastName, Date birthDate,
			Map<String, Short> smats, Map<String, Short> tmats) {
		String mat = null;
		if (lastName != null && firstName != null) {
			if (lastName.length() >= 3) {
				mat = lastName.substring(0, 3) + firstName.substring(0, 1);
			} else if (firstName.length() >= 2) {
				mat = lastName + firstName.substring(0, 2);
			} else {
				mat = lastName + firstName;
			}
			mat = mat + (birthDate.getDate() < 10 ? "0" + birthDate.getDate() : birthDate.getDate());
			mat = mat + (birthDate.getMonth() + 1 < 10 ? "0" + (birthDate.getMonth() + 1) : (birthDate.getMonth() + 1));
		}
		boolean exists = true;
		int i = 0;
		while (exists && i <= 99) {
			String matt = mat + (i < 10 ? "0" + i : i);
			i++;
			if ((smats == null || smats.get(matt) == null) && (tmats == null || tmats.get(matt) == null)
					&& baseDao.findByColumn(cl, "matricule", matt) == null) {
				exists = false;
				mat = matt;
			}
		}
		if (exists) {

			int ii = 0;
			while (exists && ii <= 999999999) {
				String matt = mat + Utils.getRandomString(2);
				ii++;
				if ((smats == null || smats.get(matt) == null) && (tmats == null || tmats.get(matt) == null)
						&& baseDao.findByColumn(cl, "matricule", matt) == null) {
					exists = false;
					mat = matt;
				}
			}
		}

		return mat == null ? null : mat.toUpperCase();
	}

	public String uploadExamData(File tempFile) throws Exception {
		FileInputStream file = null;
		Row row = null;
		Cell cell = null;
		StringBuffer errorMessage = new StringBuffer();

		try {
			file = new FileInputStream(tempFile);

			// Get the workbook instance for XLS file
			XSSFWorkbook workbook = new XSSFWorkbook(file);

			Date examDate = null;
			String description = null;
			String examTypeValue = null;
			String examTermValue = null;
			String schoolYearValue = null;
			String subjectValue = null;
			String singleLineSubjectValue = null;
			String classValue = null;
			double ratioValue = 0;
			String maxMarkValue = "";
			double maxMarkValueDouble = 0;
			String evaluationTypeValue = "";
			String publishValue = "";
			ExamType examType = null;
			Term term = null;
			SchoolYear schoolYear = null;
			Course course = null;
			Classe levelClass = null;
			Subject subject = null;

			Map<String, Exam> examMap = new HashMap<String, Exam>();
			Map<Integer, String> subjectMap = new HashMap<Integer, String>();
			Map<String, Student> studentMap = new HashMap<String, Student>();

			int numberOfWorkSheets = workbook.getNumberOfSheets();

			for (int index = 0; index < numberOfWorkSheets - 1; index++) {

				// Get first sheet from the workbook
				XSSFSheet sheet = workbook.getSheetAt(index);

				// Iterate through each rows from first sheet
				Iterator<Row> rowIterator = sheet.iterator();
				while (rowIterator.hasNext()) {
					row = rowIterator.next();
					if (row.getRowNum() == 0) {

						// For each row, iterate through each columns
						Iterator<Cell> cellIterator = row.cellIterator();
						int i = 1;
						while (cellIterator.hasNext()) {
							cell = cellIterator.next();
							if (i == 2) {
								examDate = cell.getDateCellValue();
								if (examDate.compareTo(new Date()) > 0) {
									errorMessage.append(
											"La Date de l'examen ne peut pas etre superieure a la date d'aujourd'hui. <br/>");
								}
								break;
							}
							i++;
						}
					} else if (row.getRowNum() == 1) {
						// For each row, iterate through each columns
						Iterator<Cell> cellIterator = row.cellIterator();
						int i = 1;
						while (cellIterator.hasNext()) {
							cell = cellIterator.next();
							if (i == 2) {
								description = cell.getStringCellValue();
								break;
							}
							i++;
						}
					} else if (row.getRowNum() == 2) {
						// For each row, iterate through each columns
						Iterator<Cell> cellIterator = row.cellIterator();
						int i = 1;
						while (cellIterator.hasNext()) {
							cell = cellIterator.next();
							if (i == 2) {
								examTypeValue = cell.getStringCellValue();
								examType = (ExamType) baseDao.findByName(ExamType.class, examTypeValue);
								if (examType == null) {
									errorMessage.append(" Le type d'examen est obligatoire. <br/>");
								}
								break;
							}
							i++;
						}
					} else if (row.getRowNum() == 3) {
						// For each row, iterate through each columns
						Iterator<Cell> cellIterator = row.cellIterator();
						int i = 1;
						while (cellIterator.hasNext()) {
							cell = cellIterator.next();
							if (i == 2) {
								examTermValue = cell.getStringCellValue();
								term = (Term) baseDao.findByName(Term.class, examTermValue);
								if (term == null) {
									errorMessage.append(" Le Mois/Trimestre n'est pas valide. <br/>");
								}
								break;
							}
							i++;
						}
					} else if (row.getRowNum() == 4) {
						// For each row, iterate through each columns
						Iterator<Cell> cellIterator = row.cellIterator();
						int i = 1;
						while (cellIterator.hasNext()) {
							cell = cellIterator.next();
							if (i == 2) {
								schoolYearValue = cell.getStringCellValue();
								schoolYear = (SchoolYear) baseDao.findByColumn(SchoolYear.class, "year",
										schoolYearValue);
								if (schoolYear == null) {
									errorMessage.append(" L'annee scolaire n'est pas valide. <br/>");
								}
								break;
							}
							i++;
						}
					} else if (row.getRowNum() == 5) {
						// For each row, iterate through each columns
						Iterator<Cell> cellIterator = row.cellIterator();
						int i = 1;
						while (cellIterator.hasNext()) {
							cell = cellIterator.next();
							if (i == 2) {
								classValue = cell.getStringCellValue();
								levelClass = (Classe) baseDao.findByName(Classe.class, classValue);
								if (levelClass == null) {
									errorMessage.append(" Cette classe " + classValue + " n'est pas valide. <br/>");
								}
								break;
							}
							i++;
						}
					} else if (row.getRowNum() == 6) {
						// For each row, iterate through each columns
						Iterator<Cell> cellIterator = row.cellIterator();
						int i = 1;
						while (cellIterator.hasNext()) {
							cell = cellIterator.next();
							if (i == 2) {
								ratioValue = cell.getNumericCellValue();
								if (ratioValue <= 0) {
									errorMessage.append(" Cette note sur: " + ratioValue + " n'est pas valide. <br/>");
								}
								break;
							}
							i++;
						}
					} else if (row.getRowNum() == 7) {
						// For each row, iterate through each columns
						Iterator<Cell> cellIterator = row.cellIterator();
						int i = 1;
						while (cellIterator.hasNext()) {
							cell = cellIterator.next();
							if (i == 2) {
								evaluationTypeValue = cell.getStringCellValue();
								if (!"Note d'Examen".equals(evaluationTypeValue)
										&& !"Note de Classe".equals(evaluationTypeValue)) {
									errorMessage.append(
											" Ce compte pour: " + evaluationTypeValue + " n'est pas valide. <br/>");
								}
								break;
							}
							i++;
						}
					} else if (row.getRowNum() == 8) {
						// For each row, iterate through each columns
						Iterator<Cell> cellIterator = row.cellIterator();
						int i = 1;
						while (cellIterator.hasNext()) {
							cell = cellIterator.next();
							if (i == 2) {
								publishValue = cell.getStringCellValue();
								if (!"Oui".equals(publishValue) && !"Non".equals(publishValue)) {
									errorMessage.append(" Cette valeur pour Publier? : " + publishValue
											+ " n'est pas valide. <br/>");
								}
								break;
							}
							i++;
						}
					}

					if (row.getRowNum() == 8 && StringUtils.isNotBlank(errorMessage.toString()))
						break;

					if (row.getRowNum() == 9) {
						Iterator<Cell> cellIterator = row.cellIterator();
						int i = 1;
						while (cellIterator.hasNext()) {
							cell = cellIterator.next();
							if (i > 3) {

								subjectValue = cell.getStringCellValue();
								subjectValue = subjectValue.toUpperCase();
								if (StringUtils.isNotEmpty(subjectValue)) {
									subjectMap.put(i, subjectValue);
									// course = examService.getCourse(classValue, subjectValue);
									course = (Course) baseDao.findByParents(Course.class, "classe", classValue,
											"subject", subjectValue);
									if (course == null) {
										errorMessage.append(" Cette combination classe/matiere " + classValue + "/"
												+ subjectValue + " n'est pas valide. <br/>");
									} else if (course != null) {
										Exam exam = getExam(examType, term, schoolYear, course, levelClass);
										// if (exam != null && exam.getExamDate().compareTo(examDate) == 0 &&
										// isDeleteOldMarks()) {
										if (exam != null && exam.getExamDate().compareTo(examDate) == 0) {
											deleteMarksByExam(exam);
										}

										if (exam == null || exam.getExamDate().compareTo(examDate) != 0) {
											exam = new Exam();
											exam.setExamDate(examDate);
											exam.setExamType(examType);
											exam.setTerm(term);
											exam.setSchoolYear(schoolYear);
											exam.setCourse(course);
											exam.setEvaluationType(
													"Note d'Examen".equals(evaluationTypeValue) ? new Short("1") : 0);
											exam.setMaxMark(
													maxMarkValueDouble <= 0 ? course.getMaxMark() : maxMarkValueDouble);
											exam.setRatio(new Double(ratioValue).intValue());
											exam.setPublishMarks("Oui".equals(publishValue));
											exam.setName(description);

											baseDao.save(exam);
										}
										examMap.put(subjectValue, exam);
									}
								}
							}
							i++;
						}
					}

					else if (row.getRowNum() > 9) {
						String studentMatricule = "";
						String lastName = "";
						String firstName = "";
						double examScore = 0;

						// For each row, iterate through each columns
						Iterator<Cell> cellIterator = row.cellIterator();
						int i = 1;
						while (cellIterator.hasNext()) {
							cell = cellIterator.next();
							if (i == 1) {
								try {
									studentMatricule = cell.getStringCellValue();
								} catch (Exception e) {
									errorMessage.append("Matricule invalide: " + cell.getNumericCellValue()
											+ ". Le matricule doit etre un text. <br/>");
									e.printStackTrace();
									i++;
									continue;
								}
							}
							if (i == 2) {
								try {
									lastName = cell.getStringCellValue();
								} catch (Exception e) {
									errorMessage.append("Nom invalide: " + cell.getNumericCellValue()
											+ ". Le nom doit etre un text. <br/>");
									e.printStackTrace();
									i++;
									continue;
								}
							}
							if (i == 3) {
								try {
									firstName = cell.getStringCellValue();
								} catch (Exception e) {
									errorMessage.append("Prenom invalide: " + cell.getNumericCellValue()
											+ ". Le prenom doit etre un text. <br/>");
									e.printStackTrace();
									i++;
									continue;
								}
							} else if (i >= 4) {
								try {

									examScore = cell.getNumericCellValue();
								} catch (Exception ex) {
									try {
										examScore = Double.valueOf(cell.getStringCellValue());
									} catch (Exception e) {
										errorMessage.append("Invalide note " + cell.getStringCellValue() + " pour "
												+ studentMatricule + "<br/>");
									}
								}

								Exam exam = examMap.get(subjectMap.get(i));

								if (exam != null) {
									if (examScore > exam.getCourse().getMaxMark()) {
										errorMessage.append(" La note " + examScore
												+ " ne peut etre plus grande que la note maximale du cours: "
												+ exam.getCourse().getMaxMark() + "<br/>");
									}

									Student stud = null;
									if (StringUtils.isNotBlank(studentMatricule)) {
										stud = studentMap.get(studentMatricule);
										if (stud == null) {
											stud = (Student) baseDao.findByColumn(Student.class, "matricule",
													studentMatricule);
											studentMap.put(studentMatricule, stud);
										}

										if (stud == null)
											errorMessage.append("Invalide matricule " + studentMatricule + "<br/>");

									} else if (StringUtils.isNotBlank(firstName) && StringUtils.isNotBlank(lastName)) {
										List<String> columnNames = new ArrayList<String>();
										columnNames.add("lastName");
										columnNames.add("firstName");

										List<String> columnValues = new ArrayList<String>();
										columnValues.add(lastName);
										columnValues.add(firstName);

										stud = studentMap.get(firstName + lastName);

										if (stud == null) {
											List<BaseEntity> studs = baseDao.findByColumns(Student.class, columnNames,
													columnValues);
											for (BaseEntity st : studs) {
												Student stu = (Student) st;
												stud = stu;
												studentMap.put(firstName + lastName, stud);
												break;

											}
										}

										if (stud == null)
											errorMessage.append(
													"Invalide Nom et Prenom: " + lastName + " " + firstName + "<br/>");
									}

									if (stud != null) {
										StudentEnrollment ste = (StudentEnrollment) baseDao.findByParentsIds(
												StudentEnrollment.class, "student", stud.getId(), "levelClass",
												exam.getCourse().getClasse().getId(), "schoolYear",
												exam.getSchoolYear().getId());
										if (ste == null) {
											errorMessage
													.append(" Cet Eleve n'est pas inscrit a cette classe: Matricule:"
															+ studentMatricule + "<br/>");
										} else {
											Mark mark = (Mark) baseDao.findByParents(Mark.class, "exam", exam.getId(),
													"studentEnrollment", ste.getId());
											if (mark == null) {
												mark = new Mark();
												mark.setExam(exam);
												mark.setMark(new Double(examScore));
												normalize(mark, exam.getMaxMark(), exam.getCourse());
												mark.setMaxMark(exam.getCourse().getMaxMark());
												Grade grade = findGrade(mark.getMark(),
														exam.getCourse().getMaxMark().intValue());
												mark.setGrade(grade);
												mark.setStudentEnrollment(ste);
												mark.setApprovedBy(null);

												baseDao.save(mark);
											} else {
												mark.setExam(exam);
												mark.setMark(new Double(examScore));
												normalize(mark, exam.getMaxMark(), exam.getCourse());
												Grade grade = findGrade(mark.getMark(),
														exam.getCourse().getMaxMark().intValue());
												mark.setGrade(grade);
												mark.setApprovedBy(null);
												baseDao.update(mark, new User(1l));
											}
										}
									}
								}
							}

							i++;
						}
					}
				}
			}

			file.close();
			// getAll();

			if (!tempFile.delete()) {
				errorMessage.append("Fichier " + tempFile.getName() + " n'est pas ete supprime. ");
			}
		} catch (Exception e) {
			e.printStackTrace();
			errorMessage.append("Une erreur est survenue lors de l'importation des notes " + e.getMessage());
		}

		return errorMessage.toString();
	}

	private void normalize(Mark mark, Double examMaxMark, Course course) {
		// TODO Auto-generated method stub
		mark.setMark(mark.getMark() * course.getMaxMark() / examMaxMark);
	}

	private Grade findGrade(Double moyenne, Integer maxMark) {
		// TODO Auto-generated method stub

		// ramener le resultat sur 20
		Double moyenneSur20 = moyenne * 20.0 / maxMark;

		List<BaseEntity> grades = baseDao.loadAll(Grade.class);

		for (BaseEntity grade : grades) {

			Grade grd = (Grade) grade;
			if (moyenneSur20 >= grd.getBeginRange() && moyenneSur20 <= grd.getEndRange()) {
				return grd;
			}
		}

		return null;
	}

	private void deleteMarksByExam(final Exam exam) {
		baseDao.deleteByParentIds("Mark", new HashMap<String, Long>() {
			{
				put("exam", exam.getId());
			}
		});
	}

	public Exam getExam(ExamType examType, Term term, SchoolYear schoolYear, Course course, Classe levelClass) {
		return baseDao.getExam(examType, term, schoolYear, course, levelClass);
	}

	public String saveTeachers(List<TeacherVO> teachers, User user1) {
		Map<String, Country> countryMap = new HashMap<String, Country>();

		StringBuffer errorMessage = new StringBuffer();
		List<TeacherVO> validateTeachers = validateTeachers(teachers, countryMap, user1, errorMessage);

		for (TeacherVO tc : validateTeachers) {

			// Create user and student
			String email = StringUtils.isNotEmpty(tc.getEmail()) ? tc.getEmail() : null;
			User tcUser = createUser(tc.getMatricule(), tc.getCountryName(), email, tc.getLastName(), tc.getFirstName(),
					tc.getMiddleName(), tc.getAddress(), tc.getBirthDate(), tc.getCity(), tc.getPhone(), tc.getSex(),
					null, countryMap, (short) 2, tc.getMatricule(),tc.getCellPhone(), tc.getBirthCity());

			Position position = null;

			if (StringUtils.isNotEmpty(tc.getPosition())) {
				position = (Position) baseDao.findByColumn(Position.class, "name", tc.getPosition());
				if (position == null) {
					position = new Position();
					position.setName(tc.getPosition());
					position.setRank(1);
					baseDao.save(position);
				}
			}

			Teacher teacher = createTeacher(tcUser, tc, position, countryMap);

		}

		return errorMessage.toString();
	}

	public String saveStudents(List<StudentVO> students, User user1) {
		Map<String, Country> countryMap = new HashMap<String, Country>();
		Map<String, Classe> levelClassMap = new HashMap<String, Classe>();
		Map<String, SchoolYear> schoolYearMap = new HashMap<String, SchoolYear>();

		StringBuffer errorMessage = new StringBuffer();
		List<StudentVO> validateStudents = validateStudents(students, countryMap, levelClassMap, schoolYearMap, user1,
				errorMessage);

		for (StudentVO st : validateStudents) {

			// Create user and student
			String email = StringUtils.isNotEmpty(st.getEmail()) ? st.getEmail() : null;
			User stUser = createUser(st.getMatricule(), st.getCountryName(), email, st.getLastName(), st.getFirstName(),
					st.getMiddleName(), st.getAddress(), st.getBirthDate(), st.getCity(), st.getPhone(), st.getSex(),
					st.getBirthCountryName(), countryMap, (short) 3, st.getMatricule(), st.getCellPhone(), st.getBirthCity());
			User fatherUser = null;
			User motherUser = null;
			User tutorUser = null;

			if (StringUtils.isNotEmpty(st.getFatherUserName()) && StringUtils.isNotEmpty(st.getFatherLastName())) {
				email = StringUtils.isNotEmpty(st.getFatherEmail()) ? st.getFatherEmail() : null;
				fatherUser = (User) baseDao.findByColumn(User.class, "userName", st.getFatherUserName());
				if (fatherUser == null) {
					// First time this parent is getting created.
					fatherUser = createUser(st.getFatherUserName(), st.getCountryName(), email, st.getFatherLastName(),
							st.getFatherFirstName(), "", st.getFatherAddress(), st.getBirthDate(), st.getFatherCity(),
							st.getFatherPhone(), "M", null, countryMap, (short) 4, st.getMatricule(), st.getCellPhone(), "");

					Parent father = createParent(fatherUser, st.getFatherProfession(), st.getFatherWorkPlace());
				}
			}

			if (StringUtils.isNotEmpty(st.getMotherUserName()) && StringUtils.isNotEmpty(st.getMotherLastName())) {
				email = StringUtils.isNotEmpty(st.getMotherEmail()) ? st.getMotherEmail() : null;
				motherUser = (User) baseDao.findByColumn(User.class, "userName", st.getMotherUserName());
				if (motherUser == null) {
					// First time this parent is getting created.
					motherUser = createUser(st.getMotherUserName(), st.getCountryName(), email, st.getMotherLastName(),
							st.getMotherFirstName(), "", st.getMotherAddress(), st.getBirthDate(), st.getMotherCity(),
							st.getMotherPhone(), "F", null, countryMap, (short) 4, st.getMatricule(), st.getCellPhone(), "");

					Parent mother = createParent(motherUser, st.getMotherProfession(), st.getMotherWorkPlace());
				}
			}

			Student student = createStudent(stUser, fatherUser, motherUser, tutorUser, st, countryMap);

			// Enroll the student
			StudentEnrollment studentEnrollment = new StudentEnrollment();
			studentEnrollment.setLevelClass(levelClassMap.get(st.getLevelClassName()));
			studentEnrollment.setSchoolYear(schoolYearMap.get(st.getSchoolYearName()));
			studentEnrollment.setStudent(student);
			studentEnrollment.setEnrollmentDate(new Date());
			baseDao.save(studentEnrollment, user1);

			OnlineRegistration org = new OnlineRegistration(stUser);
			org.setStatus((short) 3);
			org.setEvent("EXCEL");
			org.setCurrentDiploma(studentEnrollment.getLevelClass().getLevel().getName());
			org.setSchoolYear(studentEnrollment.getSchoolYear());
			org.setCollege(studentEnrollment.getLevelClass().getLevel().getCollege());
			org.setLevel(studentEnrollment.getLevelClass().getLevel());
			baseDao.save(org);

		}

		return errorMessage.toString();
	}

	private User createUser(String userName, String country, String email, String lastName, String firstName,
			String middleName, String address, Date birthDate, String city, String phone, String sex,
			String birthCountry, Map<String, Country> countryMap, short role, String matricule, 
			String cellPhone, String cityOfBirth) {
		User user = new User();
		user.setUserName(userName == null ? matricule : userName);
		user.setCountryResidence(countryMap.get(country));
		user.setEmail(email);
		user.setLastName(lastName);
		user.setFirstName(firstName);
		user.setMiddleName(middleName);
		user.setCellPhone(cellPhone);
		// user.setZipCode(student.get);
		user.setAddress(address);
		user.setBirthDate(new Timestamp(birthDate.getTime()));
		;
		user.setCityResidence(city);

		School school = (School) baseDao.getById(School.class, 1L);
		if (school.getGenerateRandomPassword()) {
			user.setPassword(Utils.getRandomString(8));
		} else {
			user.setPassword(school.getDefaultPassword());
		}
		user.setPhone(phone);
		user.setRole(role);
		user.setSex(sex);
		user.setStatus((short) 1);
		user.setCountryOrigin(countryMap.get(birthCountry));
		user.setCityOfBirth(cityOfBirth);

		if (user.getSex() != null && user.getSex().equals("M")) {
			if (user.getPic() == null || user.getPic().equals("user.jpg") || user.getPic().equals("female.png")) {
				user.setPic("male.png");
			}
		} else {
			if (user.getPic() == null || user.getPic().equals("user.jpg") || user.getPic().equals("male.png")) {
				user.setPic("female.png");
			}
		}

		if (user.getId() != null) {
			baseDao.update(user, new User(1l));
		} else {
			baseDao.save(user, new User(1l));
		}

		return user;
	}

	private Teacher createTeacher(User user, TeacherVO tc, Position position, Map<String, Country> countryMap) {
		Teacher teacher = new Teacher();

		teacher.setMatricule(tc.getMatricule());
		teacher.setUser(user);
		teacher.setLastName(tc.getLastName());
		teacher.setFirstName(tc.getFirstName());
		teacher.setMiddleName(tc.getMiddleName());
		teacher.setStatus((short) 1);
		teacher.setHiredDate(tc.getHireDate());
		teacher.setPosition(position);

		if (teacher.getId() != null) {
			baseDao.update(teacher, new User(1l));
		} else {
			baseDao.save(teacher, new User(1l));
		}

		return teacher;
	}

	private Student createStudent(User user, User father, User mother, User tutorUser, StudentVO st,
			Map<String, Country> countryMap) {
		Student student = new Student();
		student.setMatricule(st.getMatricule());
		student.setUser(user);
		student.setFather(father);
		student.setMother(mother);
		student.setLastName(st.getLastName());
		student.setFirstName(st.getFirstName());
		student.setMiddleName(st.getMiddleName());
		student.setStatus((short) 1);
		student.setRegistrationDate(new Date());
		student.setFatherStatus((short) 0);
		student.setMotherStatus((short) 0);
		student.setTutorStatus((short) 0);
		if (student.getId() != null) {
			baseDao.update(student, new User(1l));
		} else {
			baseDao.save(student, new User(1l));
		}
		return student;
	}

	private Parent createParent(User user, String profession, String workplace) {
		Parent parent = new Parent();
		parent.setUser(user);
		parent.setProfession(profession);
		parent.setWorkPlace(workplace);
		parent.setStatus((short) 0);

		if (parent.getId() != null) {
			baseDao.update(parent, new User(1l));
		} else {
			baseDao.save(parent, new User(1l));
		}

		return parent;
	}

	private List<TeacherVO> validateTeachers(List<TeacherVO> teachers, Map<String, Country> countryMap, User user1,
			StringBuffer errorMessage) {
		List<TeacherVO> valideTeachers = new ArrayList<TeacherVO>();
		for (TeacherVO tcher : teachers) {
			if (baseDao.findByColumn(Teacher.class, "matricule", tcher.getMatricule()) != null) {
				errorMessage
						.append("Le professeur - matricule " + tcher.getMatricule() + " - est deja enregistre. <br/>");
				continue;
			}
			if (getCountry(countryMap, tcher.getCountryName(), user1, errorMessage) == null)
				continue;

			valideTeachers.add(tcher);
		}

		return valideTeachers;
	}

	private List<StudentVO> validateStudents(List<StudentVO> students, Map<String, Country> countryMap,
			Map<String, Classe> levelClassMap, Map<String, SchoolYear> schoolYearMap, User user1,
			StringBuffer errorMessage) {
		List<StudentVO> valideStudents = new ArrayList<StudentVO>();
		for (StudentVO stu : students) {
			if (baseDao.findByColumn(Student.class, "matricule", stu.getMatricule()) != null) {
				errorMessage.append("L'eleve - matricule " + stu.getMatricule() + " - est deja enregistre. <br/>");
				continue;
			}
			if (getLevelClass(levelClassMap, stu, user1, errorMessage) == null)
				continue;
			if (getSchoolYear(schoolYearMap, stu, user1, errorMessage) == null)
				continue;
			if (getCountry(countryMap, stu.getCountryName(), user1, errorMessage) == null)
				continue;
			if (getCountry(countryMap, stu.getBirthCountryName(), user1, errorMessage) == null)
				continue;
			if (StringUtils.isNotBlank(stu.getFatherCountry())
					&& getCountry(countryMap, stu.getFatherCountry(), user1, errorMessage) == null)
				continue;
			if (StringUtils.isNotBlank(stu.getMotherCountry())
					&& getCountry(countryMap, stu.getMotherCountry(), user1, errorMessage) == null)
				continue;
			valideStudents.add(stu);
		}

		return valideStudents;
	}

	private Classe getLevelClass(Map<String, Classe> levelClassMap, StudentVO stu, User user1,
			StringBuffer errorMessage) {
		Classe levelClass = levelClassMap.get(stu.getLevelClassName());
		if (levelClass == null) {
			levelClass = (Classe) baseDao.findByName(Classe.class, stu.getLevelClassName());
			if (levelClass != null)
				levelClassMap.put(stu.getLevelClassName(), levelClass);
			else {
				errorMessage.append(" Cette classe n'est pas dans la base: " + stu.getLevelClassName() + "<br/>");
			}
		}
		return levelClass;
	}

	private SchoolYear getSchoolYear(Map<String, SchoolYear> schoolYearMap, StudentVO stu, User user1,
			StringBuffer errorMessage) {
		SchoolYear schoolYear = schoolYearMap.get(stu.getSchoolYearName());
		if (schoolYear == null) {
			schoolYear = (SchoolYear) baseDao.findByColumn(SchoolYear.class, "year", stu.getSchoolYearName());
			if (schoolYear != null)
				schoolYearMap.put(stu.getSchoolYearName(), schoolYear);
			else {
				errorMessage
						.append(" Cette annee scolaire n'est pas dans la base: " + stu.getSchoolYearName() + "<br/>");
			}
		}
		return schoolYear;
	}

	private Country getCountry(Map<String, Country> countryMap, String countryName, User user1,
			StringBuffer errorMessage) {
		Country country = countryMap.get(countryName);
		if (country == null) {
			country = (Country) baseDao.findByName(Country.class, countryName);
			if (country != null)
				countryMap.put(countryName, country);
			else {
				errorMessage.append(" Ce pays n'est pas dans la base: " + countryName + "<br/>");
			}
		}
		return country;
	}

	static {

		methodMap.put(1, "setMatricule");
		methodMap.put(2, "setLastName");
		methodMap.put(3, "setFirstName");
		methodMap.put(4, "setSex");
		methodMap.put(5, "setBirthDate");
		methodMap.put(6, "setBirthCity");
		methodMap.put(7, "setBirthCountryName");
		methodMap.put(8, "setCity");
		methodMap.put(9, "setCountryName");
		methodMap.put(10, "setAddress");
		methodMap.put(11, "setFatherUserName");
		methodMap.put(12, "setFatherLastName");
		methodMap.put(13, "setFatherFirstName");
		methodMap.put(14, "setMotherUserName");
		methodMap.put(15, "setMotherLastName");
		methodMap.put(16, "setMotherFirstName");
		methodMap.put(17, "setLevelClassName");
		methodMap.put(18, "setSchoolYearName");
		methodMap.put(19, "setMiddleName");
		methodMap.put(20, "setNickName");
		methodMap.put(21, "setEmail");
		methodMap.put(22, "setPhone");
		methodMap.put(23, "setCellPhone");
		// methodMap.put(22, "setSchoolReligionName");
		methodMap.put(24, "setFatherProfession");
		methodMap.put(25, "setFatherWorkPlace");
		methodMap.put(26, "setFatherAddress");
		methodMap.put(27, "setFatherCity");
		methodMap.put(28, "setFatherCountry");
		methodMap.put(29, "setFatherEmail");
		methodMap.put(30, "setFatherPhone");
		methodMap.put(31, "setMotherProfession");
		methodMap.put(32, "setMotherWorkPlace");
		methodMap.put(33, "setMotherAddress");
		methodMap.put(34, "setMotherCity");
		methodMap.put(35, "setMotherCountry");
		methodMap.put(36, "setMotherEmail");
		methodMap.put(37, "setMotherPhone");
		methodMap.put(38, "setTutorLastName");
		methodMap.put(39, "setTutorFirstName");
		methodMap.put(40, "setTutorAddress");
		methodMap.put(41, "setTutorCity");
		methodMap.put(42, "setTutorCountry");
		methodMap.put(43, "setTutorEmail");
		methodMap.put(44, "setTutorPhone");
		methodMap.put(45, "setAllergy");
		methodMap.put(46, "setComments");

		parameterMap.put("setBirthDate", "Date");

		teacherMethodMap.put(1, "setMatricule");
		teacherMethodMap.put(2, "setLastName");
		teacherMethodMap.put(3, "setFirstName");
		teacherMethodMap.put(4, "setMiddleName");
		teacherMethodMap.put(5, "setSex");
		teacherMethodMap.put(6, "setHireDate");
		teacherMethodMap.put(7, "setPosition");
		teacherMethodMap.put(8, "setCity");
		teacherMethodMap.put(9, "setCountryName");
		teacherMethodMap.put(10, "setAddress");
		teacherMethodMap.put(11, "setBirthDate");
		teacherMethodMap.put(12, "setBirthCity");
		teacherMethodMap.put(13, "setBirthCountry");
		teacherMethodMap.put(14, "setEmail");
		teacherMethodMap.put(15, "setPhone");
		teacherMethodMap.put(16, "setCellPhone");

		teacherParameterMap.put("setBirthDate", "Date");
		teacherParameterMap.put("setHireDate", "Date");
	}
}
