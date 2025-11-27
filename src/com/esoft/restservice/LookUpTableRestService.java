package com.esoft.restservice;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletContext;

import org.apache.commons.lang3.StringUtils;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.esoft.model.Bank;
import com.esoft.model.Building;
import com.esoft.model.College;
import com.esoft.model.Company;
import com.esoft.model.CourseGroupeCode;
import com.esoft.model.Department;
import com.esoft.model.DocumentType;
import com.esoft.model.EventType;
import com.esoft.model.Exam;
import com.esoft.model.ExamType;
import com.esoft.model.ExpenseType;
import com.esoft.model.Fee;
import com.esoft.model.GroupStudentsClass;
import com.esoft.model.InformationChannel;
import com.esoft.model.InvoiceDetail;
import com.esoft.model.Payment;
import com.esoft.model.Room;
import com.esoft.model.Schooling;
import com.esoft.model.SemestreGroup;
import com.esoft.model.StudentProjectPromotion;
import com.esoft.model.TermGroup;
import com.esoft.model.TimePeriod;
import com.esoft.model.TimeSheetEntryType;
import com.esoft.model.TimeSheetHourType;
import com.esoft.model.Tuition;
import com.esoft.model.TuitionType;
import com.esoft.model.grh.LetterNumeroRef;
import com.esoft.model.grh.PersonType;
import com.esoft.model.stocks.Author;
import com.esoft.model.stocks.Brand;
import com.esoft.model.stocks.Category;
import com.esoft.model.stocks.Language;
import com.esoft.model.stocks.Publisher;
import com.esoft.service.BaseService;
import com.esoft.vo.LookUpTableVO;

@RestController
@RequestMapping("/service/lookUpTable")
public class LookUpTableRestService {

	private static final Logger LOGGER = Logger.getLogger(LevelRestService.class);
	
	@Autowired
	BaseService baseService;
	
	@Autowired
	ServletContext context;
	
	
	@RequestMapping(value = "{entity}/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody LookUpTableVO save(@RequestBody LookUpTableVO lookUpTable, 
			@PathVariable("entity") String entity) {
		LOGGER.info("Saving Look Up Table:" + lookUpTable); 
		try {
			saveEntity(entity, lookUpTable);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return lookUpTable;
		}
	}
	
	@RequestMapping(value = "{entity}/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody LookUpTableVO lookUpTable, 
			@PathVariable("entity") String entity) {
		LOGGER.info("Saving Look Up Table:" + lookUpTable); 
		String result = "Success";
		try {
			if ("EVENT_TYPE".equals(entity)) {
				List<Schooling> exs = (List) baseService.loadByParentsIds(Schooling.class, "eventType", lookUpTable.getId(), null, null);
				if(exs.isEmpty()){
					baseService.delete(lookUpTable.getId(), EventType.class);
					result = "Success";
				}else{
					result = "Failure";
				}
				
				
			} else if ("EXAM_TYPE".equals(entity)) {
				List<Exam> exs = (List) baseService.loadByParentsIds(Exam.class, "examType", lookUpTable.getId(), null, null);
				if(exs.isEmpty()){
					baseService.delete(lookUpTable.getId(), ExamType.class);
					result = "Success";
				}else{
					result = "Failure";
				}
			} else if ("TUITION_TYPE".equals(entity)) {
				List<Tuition> ts = (List) baseService.loadByParentsIds(Tuition.class, "tuitionType", lookUpTable.getId(), null, null);
				if(ts.isEmpty()){
					baseService.delete(lookUpTable.getId(), TuitionType.class);
					result = "Success";
				}else{
					result = "Failure";
				}
				
			}else if ("EXPENSE_TYPE".equals(entity)) {
				baseService.delete(lookUpTable.getId(), ExpenseType.class);
			} else if ("TERM_GROUP".equals(entity)) {
				baseService.delete(lookUpTable.getId(), TermGroup.class);
			} else if ("DOCUMENT_TYPE".equals(entity)) {
				baseService.delete(lookUpTable.getId(), DocumentType.class);
			} else if ("TIME_PERIOD".equals(entity)) {
				baseService.delete(lookUpTable.getId(), TimePeriod.class);
			} else if ("DEPARTMENT".equals(entity)) {
				baseService.delete(lookUpTable.getId(), Department.class);			
			} else if ("BRAND".equals(entity)) {
				baseService.delete(lookUpTable.getId(), Brand.class);
			} else if ("PUBLISHER".equals(entity)) {
				baseService.delete(lookUpTable.getId(), Publisher.class);
			} else if ("LANGUAGE".equals(entity)) {
				baseService.delete(lookUpTable.getId(), Language.class);
			} else if ("CATEGORY".equals(entity)) {
				baseService.delete(lookUpTable.getId(), Category.class);
			} else if ("BUILDING".equals(entity)) {
				baseService.delete(lookUpTable.getId(), Building.class);
			} else if ("ROOM".equals(entity)) {
				baseService.delete(lookUpTable.getId(), Room.class);
			} else if ("TIMESHEET_BILLING_TYPE".equals(entity)) {
				baseService.delete(lookUpTable.getId(), TimeSheetEntryType.class);
			} else if ("TIMESHEET_HOUR_TYPE".equals(entity)) {
				baseService.delete(lookUpTable.getId(), TimeSheetHourType.class);
			} else if ("FEE".equals(entity)) {
				baseService.delete(lookUpTable.getId(), Fee.class);
			} else if ("INFORMATION_CHANNEL".equals(entity)) {
				baseService.delete(lookUpTable.getId(), InformationChannel.class);
			}else if ("COMPANY".equals(entity)) {
				baseService.delete(lookUpTable.getId(), Company.class);
			}else if ("BANK".equals(entity)) {
				List<Payment> exs = (List) baseService.loadByParentsIds(Payment.class, "bank", lookUpTable.getId(), null, null);
				if(exs.isEmpty()){
					baseService.delete(lookUpTable.getId(), Bank.class);
					result = "Success";
				}else{
					result = "Failure";
				}
				
			}else if ("SEMESTRE_GROUP".equals(entity)) {
				baseService.delete(lookUpTable.getId(), SemestreGroup.class);
			}else if ("COURSE_GROUPE_CODE".equals(entity)) {
				baseService.delete(lookUpTable.getId(), CourseGroupeCode.class);
			}else if ("STUDENTS_PROJECTS_PROMOTION".equals(entity)) {
				baseService.delete(lookUpTable.getId(), StudentProjectPromotion.class);
			}else if ("LETTER_NUMERO_REF".equals(entity)) {
				baseService.delete(lookUpTable.getId(), LetterNumeroRef.class);
			}else if ("GROUP_STUDENTS_CLASS".equals(entity)) {
				baseService.delete(lookUpTable.getId(), GroupStudentsClass.class);
			}else if ("PERSON_TYPE".equals(entity)) {
				baseService.delete(lookUpTable.getId(), PersonType.class);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			result = "Failure";
			return result;
		} finally {
			return result;
		}
	}
	
	@RequestMapping(value = "{entity}/getByParent/{parentId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<LookUpTableVO> getByParentId(@PathVariable("entity") String entity, 
			@PathVariable("parentId") Long parentId) {
		LOGGER.info("LookUpTable list Requested");
		List<LookUpTableVO> lookUpTables = new ArrayList<>();
		
		if ("ROOM".equals(entity)) {
			List<Room> rms = (List) baseService.loadByParentsIds(Room.class, "building", parentId, null, null);
			
			for (Room rm : rms) {
				if (rm.getBuilding() != null) {
					lookUpTables.add(new LookUpTableVO(rm.getId(), rm.getName(), rm.getBuilding().getId().intValue(), 
							rm.getBuilding().getName()));
				}
			}
		}
		return lookUpTables;
	}
	
	@RequestMapping(value = "{entity}/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<LookUpTableVO> getAll(@PathVariable("entity") String entity) {
		LOGGER.info("LookUpTable list Requested");
		List<LookUpTableVO> lookUpTables = new ArrayList<>();
		if ("EVENT_TYPE".equals(entity)) {
			List<EventType> ees = (List) baseService.loadAll(EventType.class);
			
			for (EventType eventType : ees) {
				lookUpTables.add(new LookUpTableVO(eventType.getId(), eventType.getName(), 
						"1".equals(eventType.getShowOnGradeReport()) ? true : false));
			}
		}else if ("DEPARTMENT".equals(entity)) {
			List<Department> ees = (List) baseService.loadAll(Department.class);
			
			for (Department dpt : ees) {
				lookUpTables.add(new LookUpTableVO(dpt.getId(), dpt.getName(), dpt.getDisplay() ==1 ? true : false,dpt.getRank()));
			}
		} else if ("EXAM_TYPE".equals(entity)) {
			List<ExamType> ees = (List) baseService.loadAll(ExamType.class);
			
			for (ExamType examType : ees) {
				lookUpTables.add(new LookUpTableVO(examType.getId(), examType.getName()));
			}
		} else if ("TUITION_TYPE".equals(entity)) {
			List<TuitionType> ees = (List) baseService.loadAll(TuitionType.class);
			
			for (TuitionType tuitionType : ees) {
				lookUpTables.add(new LookUpTableVO(tuitionType.getId(), tuitionType.getName()));
			}
		} else if ("EXPENSE_TYPE".equals(entity)) {
			List<ExpenseType> ees = (List) baseService.loadAll(ExpenseType.class);
			
			for (ExpenseType expenseType : ees) {
				lookUpTables.add(new LookUpTableVO(expenseType.getId(), expenseType.getName()));
			}
		} else if ("TERM_GROUP".equals(entity)) {
			List<TermGroup> ees = (List) baseService.loadAll(TermGroup.class);
			
			for (TermGroup termGroup : ees) {
				lookUpTables.add(new LookUpTableVO(termGroup.getId(), termGroup.getName()));
			}
		} else if ("DOCUMENT_TYPE".equals(entity)) {
			List<DocumentType> dts = (List) baseService.loadAll(DocumentType.class);
			
			for (DocumentType documentType : dts) {
				lookUpTables.add(new LookUpTableVO(documentType.getId(), documentType.getName()));
			}
		} else if ("COLLEGE".equals(entity)) {
			List<College> cs = (List) baseService.loadAll(College.class);
			
			for (College college : cs) {
				lookUpTables.add(new LookUpTableVO(college.getId(), college.getName()));
			}
		} else if ("TIME_PERIOD".equals(entity)) {
			List<TimePeriod> timePeriodes = (List) baseService.loadAll(TimePeriod.class);
			
			for (TimePeriod timePeriod : timePeriodes) {
				LookUpTableVO lk = new LookUpTableVO(timePeriod.getId(), timePeriod.getName(), timePeriod.getBeginHour(), 
						timePeriod.getBeginMinute(), timePeriod.getEndHour(), timePeriod.getEndMinute());
				lk.setString1(StringUtils.leftPad(timePeriod.getBeginHour().toString(), 2, "0") 
						+ ":" + StringUtils.leftPad(timePeriod.getBeginMinute().toString(), 2, "0"));
				lk.setString2(StringUtils.leftPad(timePeriod.getEndHour().toString(), 2, "0") 
						+ ":" + StringUtils.leftPad(timePeriod.getEndMinute().toString(), 2, "0"));
				lookUpTables.add(lk);
			}
		} else if ("BRAND".equals(entity)) {
			List<Brand> bds = (List) baseService.loadAll(Brand.class);
			
			for (Brand brand : bds) {
				lookUpTables.add(new LookUpTableVO(brand.getId(), brand.getName()));
			}
		} else if ("PUBLISHER".equals(entity)) {
			List<Publisher> pbs = (List) baseService.loadAll(Publisher.class);
			
			for (Publisher pb : pbs) {
				lookUpTables.add(new LookUpTableVO(pb.getId(), pb.getName()));
			}
		} else if ("LANGUAGE".equals(entity)) {
			List<Language> pbs = (List) baseService.loadAll(Language.class);
			
			for (Language pb : pbs) {
				lookUpTables.add(new LookUpTableVO(pb.getId(), pb.getName()));
			}
		} else if ("CATEGORY".equals(entity)) {
			List<Category> cats = (List) baseService.loadAll(Category.class);
			
			for (Category cat : cats) {
				if (cat.getParent() != null) {
					lookUpTables.add(new LookUpTableVO(cat.getId(), cat.getName(), cat.getParent().getId().intValue(), 
							cat.getParent().getName(), cat.getFinePerPeriod(), cat.getNbrDaysPerFine(), cat.getLoanPeriod()));
				} else {
					lookUpTables.add(new LookUpTableVO(cat.getId(), cat.getName(), null, null, 
							cat.getFinePerPeriod(), cat.getNbrDaysPerFine(), cat.getLoanPeriod()));
				}
			}
		} else if ("DD_CATEGORY".equals(entity)) {
			List<Category> cats = (List) baseService.loadAll(Category.class);
			
			for (Category cat : cats) {
				lookUpTables.add(new LookUpTableVO(cat.getId(), cat.getName()));
			}
		} else if ("AUTHOR".equals(entity)) {
			List<Author> auts = (List) baseService.loadAll(Author.class);
			
			for (Author aut : auts) {
				lookUpTables.add(new LookUpTableVO(aut.getId(), aut.getLastName() + " " + aut.getFirstName()));
			}
		} else if ("BUILDING".equals(entity)) {
			List<Building> blds = (List) baseService.loadAll(Building.class);
			
			for (Building bld : blds) {
				lookUpTables.add(new LookUpTableVO(bld.getId(), bld.getName()));
			}
		} else if ("ROOM".equals(entity)) {
			List<Room> rms = (List) baseService.loadAll(Room.class);
			
			for (Room rm : rms) {
				if (rm.getBuilding() != null) {
					lookUpTables.add(new LookUpTableVO(rm.getId(), rm.getName(), rm.getBuilding().getId().intValue(), 
							rm.getBuilding().getName()));
				}
			}
		} else if ("TIMESHEET_ENTRY_TYPE".equals(entity)) {
			List<TimeSheetEntryType> tsets = (List) baseService.loadAll(TimeSheetEntryType.class);
			
			for (TimeSheetEntryType tset : tsets) {
				lookUpTables.add(new LookUpTableVO(tset.getId(), tset.getName()));
			}
		} else if ("TIMESHEET_HOUR_TYPE".equals(entity)) {
			List<TimeSheetHourType> tsets = (List) baseService.loadAll(TimeSheetHourType.class);
			
			for (TimeSheetHourType tset : tsets) {
				lookUpTables.add(new LookUpTableVO(tset.getId(), tset.getName()));
			}
		}else if ("FEE".equals(entity)) {
			List<Fee> fees = (List) baseService.loadAll(Fee.class);
			
			for (Fee fee : fees) {
				lookUpTables.add(new LookUpTableVO(fee.getId(), fee.getName(), fee.getCost()));
			}
		}else if ("INFORMATION_CHANNEL".equals(entity)) {
			List<InformationChannel> informationsChannel = (List) baseService.loadAll(InformationChannel.class);
			
			for (InformationChannel channel : informationsChannel) {
				lookUpTables.add(new LookUpTableVO(channel.getId(), channel.getName(), channel.getDescription()));
			}
		} else if ("COMPANY".equals(entity)) {
			List<Company> companies = (List) baseService.loadAll(Company.class);
			
			for (Company company : companies) {
				lookUpTables.add(new LookUpTableVO(company.getId(), company.getName(), company.getAddress(), company.getPhone(), company.getEmail(),company.getContact()));
			}
		} else if ("BANK".equals(entity)) {
			List<Bank> banks = (List) baseService.loadAll(Bank.class);
			
			for (Bank bank : banks) {
				lookUpTables.add(new LookUpTableVO(bank.getId(), bank.getName(), bank.getPhone(), bank.getEmail(), bank.getAddress()));
			}
		} else if ("SEMESTRE_GROUP".equals(entity)) {
			List<SemestreGroup> semestreGroups = (List) baseService.loadAll(SemestreGroup.class);
			
			for (SemestreGroup semestreGroup : semestreGroups) {
				lookUpTables.add(new LookUpTableVO(semestreGroup.getId(), semestreGroup.getName()));
			}
		}  else if ("COURSE_GROUPE_CODE".equals(entity)) {
			List<CourseGroupeCode> courseGroupeCodes = (List) baseService.loadAll(CourseGroupeCode.class);
			
			for (CourseGroupeCode courseGroupeCode : courseGroupeCodes) {
				lookUpTables.add(new LookUpTableVO(courseGroupeCode.getId(), courseGroupeCode.getName()));
			}
		}  else if ("STUDENTS_PROJECTS_PROMOTION".equals(entity)) {
			List<StudentProjectPromotion> studentProjectPromotions = (List) baseService.loadAll(StudentProjectPromotion.class);
			
			for (StudentProjectPromotion studentProjectPromotion : studentProjectPromotions) {
				lookUpTables.add(new LookUpTableVO(studentProjectPromotion.getId(), studentProjectPromotion.getName()));
			}
		} else if ("LETTER_NUMERO_REF".equals(entity)) {
			List<LetterNumeroRef> letterNumeroRefs = (List) baseService.loadAll(LetterNumeroRef.class);
			
			for (LetterNumeroRef letterNumeroRef : letterNumeroRefs) {
				lookUpTables.add(new LookUpTableVO(letterNumeroRef.getId(), letterNumeroRef.getName(),letterNumeroRef.getCode()));
			}
		} else if ("GROUP_STUDENTS_CLASS".equals(entity)) {
			List<GroupStudentsClass> groups = (List) baseService.loadAll(GroupStudentsClass.class);
			
			for (GroupStudentsClass group : groups) {
				lookUpTables.add(new LookUpTableVO(group.getId(), group.getName()));
			}
		} else if ("PERSON_TYPE".equals(entity)) {
			List<PersonType> personTypes = (List) baseService.loadAll(PersonType.class);
			
			for (PersonType personType : personTypes) {
				lookUpTables.add(new LookUpTableVO(personType.getId(), personType.getName(), personType.getRate()));
			}
		} 
		
		
		
	
		return lookUpTables;
	}

	
	private void saveEntity(String entity, LookUpTableVO lookUpTable) {
		if ("EVENT_TYPE".equals(entity)) {
			EventType eventType = new EventType(lookUpTable.getId(), lookUpTable.getName(), lookUpTable.getFlag1() ? "1" : "0");
			baseService.save(eventType);
			lookUpTable.setId(eventType.getId());
		} else if ("DEPARTMENT".equals(entity)) {
			Department dpt = new Department(lookUpTable.getId(), lookUpTable.getName(), lookUpTable.getFlag1() ? (short) 1 : 0,lookUpTable.getInteger1());
			baseService.save(dpt);
			lookUpTable.setId(dpt.getId());
		}  else if ("EXAM_TYPE".equals(entity)) {
			ExamType examType = new ExamType(lookUpTable.getId(), lookUpTable.getName());
			baseService.save(examType);
			lookUpTable.setId(examType.getId());
		} else if ("TUITION_TYPE".equals(entity)) {
			TuitionType tuitionType = new TuitionType(lookUpTable.getId(), lookUpTable.getName());
			baseService.save(tuitionType);
			lookUpTable.setId(tuitionType.getId());
		} else if ("EXPENSE_TYPE".equals(entity)) {
			ExpenseType expenseType = new ExpenseType(lookUpTable.getId(), lookUpTable.getName());
			baseService.save(expenseType);
			lookUpTable.setId(expenseType.getId());
		}  else if ("TERM_GROUP".equals(entity)) {
			TermGroup termGroup = new TermGroup(lookUpTable.getId(), lookUpTable.getName());
			baseService.save(termGroup);
			lookUpTable.setId(termGroup.getId());
		}  else if ("DOCUMENT_TYPE".equals(entity)) {
			DocumentType documentType = new DocumentType(lookUpTable.getId(), lookUpTable.getName());
			baseService.save(documentType);
			lookUpTable.setId(documentType.getId());
		}  else if ("TIME_PERIOD".equals(entity)) {
			TimePeriod timePeriod = new TimePeriod(lookUpTable.getId(), lookUpTable.getName(), lookUpTable.getInteger1()
					, lookUpTable.getInteger2(), lookUpTable.getInteger3(), lookUpTable.getInteger4());
			baseService.save(timePeriod);
			lookUpTable.setId(timePeriod.getId());
		}  else if ("PUBLISHER".equals(entity)) {
			Publisher publicher = new Publisher(lookUpTable.getId(), lookUpTable.getName());
			baseService.save(publicher);
			lookUpTable.setId(publicher.getId());
		} else if ("LANGUAGE".equals(entity)) {
			Language language = new Language(lookUpTable.getId(), lookUpTable.getName());
			baseService.save(language);
			lookUpTable.setId(language.getId());
		}  else if ("BRAND".equals(entity)) {
			Brand brand = new Brand(lookUpTable.getId(), lookUpTable.getName());
			baseService.save(brand);
			lookUpTable.setId(brand.getId());
		} else if ("CATEGORY".equals(entity)) {
			Category category = new Category(lookUpTable.getId(), lookUpTable.getName(), lookUpTable.getInteger1() != null ? 
					new Category(lookUpTable.getInteger1().longValue(), null, null, null, null, null) : null,
					lookUpTable.getDouble1(), lookUpTable.getInteger2(), lookUpTable.getInteger3());
			baseService.save(category);
			lookUpTable.setId(category.getId());
		} else if ("BUILDING".equals(entity)) {
			Building building = new Building(lookUpTable.getId(), lookUpTable.getName());
			baseService.save(building);
			lookUpTable.setId(building.getId());
		} else if ("ROOM".equals(entity)) {
			Room room = new Room(lookUpTable.getId(), lookUpTable.getName(), lookUpTable.getInteger1() != null ? 
					new Building(lookUpTable.getInteger1().longValue(), null) : null);
			baseService.save(room);
			lookUpTable.setId(room.getId());
		} else if ("TIMESHEET_ENTRY_TYPE".equals(entity)) {
			TimeSheetEntryType timeSheetEntryType = new TimeSheetEntryType(lookUpTable.getId(), lookUpTable.getName());
			baseService.save(timeSheetEntryType);
			lookUpTable.setId(timeSheetEntryType.getId());
		} else if ("TIMESHEET_HOUR_TYPE".equals(entity)) {
			TimeSheetHourType timeSheetHourType = new TimeSheetHourType(lookUpTable.getId(), lookUpTable.getName());
			baseService.save(timeSheetHourType);
			lookUpTable.setId(timeSheetHourType.getId());
		} else if ("FEE".equals(entity)) {
			Fee fee = new Fee(lookUpTable.getId(), lookUpTable.getName(), lookUpTable.getDouble1());
			baseService.save(fee);
			lookUpTable.setId(fee.getId());
		} else if ("INFORMATION_CHANNEL".equals(entity)) {
			InformationChannel channel = new InformationChannel(lookUpTable.getId(), lookUpTable.getName(), lookUpTable.getString1());
			baseService.save(channel);
			lookUpTable.setId(channel.getId());
		} else if ("COMPANY".equals(entity)) {
			Company company = new Company(lookUpTable.getId(), lookUpTable.getName(), lookUpTable.getString1(),lookUpTable.getString2(), lookUpTable.getString3(), lookUpTable.getString4());
			baseService.save(company);
			lookUpTable.setId(company.getId());
		} else if ("BANK".equals(entity)) {
			Bank bank = new Bank(lookUpTable.getId(), lookUpTable.getName(), lookUpTable.getString1(),lookUpTable.getString2(), lookUpTable.getString3());
			baseService.save(bank);
			lookUpTable.setId(bank.getId());
		} else if ("SEMESTRE_GROUP".equals(entity)) {
			SemestreGroup semestreGroup = new SemestreGroup(lookUpTable.getId(), lookUpTable.getName());
			baseService.save(semestreGroup);
			lookUpTable.setId(semestreGroup.getId());
		}else if ("COURSE_GROUPE_CODE".equals(entity)) {
			CourseGroupeCode courseGroupeCode =null ;
				List<CourseGroupeCode> courseGroupeCodes = (List) baseService.loadAll(CourseGroupeCode.class);
				boolean isDupicate = false;
				for (CourseGroupeCode courseGroupeCode1 : courseGroupeCodes) {
					if(courseGroupeCode1.getName()==lookUpTable.getName()){
						isDupicate = true;
					}		
			}
			if(isDupicate == false){
				courseGroupeCode= new CourseGroupeCode(lookUpTable.getId(), lookUpTable.getName());
				baseService.save(courseGroupeCode);
			}
			lookUpTable.setId(courseGroupeCode.getId());
		}else if ("STUDENTS_PROJECTS_PROMOTION".equals(entity)) {
			StudentProjectPromotion studentProjectPromotion = new StudentProjectPromotion(lookUpTable.getId(), lookUpTable.getName());
			baseService.save(studentProjectPromotion);
			lookUpTable.setId(studentProjectPromotion.getId());
		}else if ("LETTER_NUMERO_REF".equals(entity)) {
			LetterNumeroRef letterNumeroRef = new LetterNumeroRef(lookUpTable.getId(), lookUpTable.getName(), lookUpTable.getString1());
			baseService.save(letterNumeroRef);
			lookUpTable.setId(letterNumeroRef.getId());
		}else if ("GROUP_STUDENTS_CLASS".equals(entity)) {
			GroupStudentsClass group = new GroupStudentsClass(lookUpTable.getId(), lookUpTable.getName());
			baseService.save(group);
			lookUpTable.setId(group.getId());
		}else if ("PERSON_TYPE".equals(entity)) {
			PersonType personType = new PersonType(lookUpTable.getId(), lookUpTable.getName(), lookUpTable.getDouble1());
			baseService.save(personType);
			lookUpTable.setId(personType.getId());
		}
		
		
	}
	
	@RequestMapping(value = "/saveFee", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody Fee saveFees(@RequestBody Fee fee) {
		LOGGER.info("Saving Fee:" + fee);
		try {
			baseService.save(fee);
			LOGGER.info("Expense saved:" + fee);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return fee;
		}
	}
	
	private @ResponseBody String deleteFee(@RequestBody Fee fee) {
		List<InvoiceDetail> retVal = new ArrayList<InvoiceDetail>();
		String ret="";
		LOGGER.info("Deleting Fee:" + fee);
		
		try {
			retVal = (List) baseService.loadByParentsIds(InvoiceDetail.class, "fee", fee.getId(), null, null);
			if(retVal != null && retVal.size() >0){
				ret ="Echec, la dépense est déja liée à une facture";
			}
			else{
				baseService.delete(fee);
				ret = "Success";
				LOGGER.info("Fee deleted");
			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}
	
	

}