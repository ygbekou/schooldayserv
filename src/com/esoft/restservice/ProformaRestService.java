package com.esoft.restservice;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

import javax.servlet.ServletContext;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.esoft.model.BaseEntity;
import com.esoft.model.Classe;
import com.esoft.model.Company;
import com.esoft.model.Course;
import com.esoft.model.CoursePayment;
import com.esoft.model.CourseRegistration;
import com.esoft.model.CourseView;
import com.esoft.model.Exam;
import com.esoft.model.ExamType;
import com.esoft.model.Expense;
import com.esoft.model.Invoice;
import com.esoft.model.InvoiceDetail;
import com.esoft.model.Mark;
import com.esoft.model.Parameter;
import com.esoft.model.Payment;
import com.esoft.model.Prerequisit;
import com.esoft.model.PrerequisitWaiver;
import com.esoft.model.Proforma;
import com.esoft.model.SchoolYear;
import com.esoft.model.Search;
import com.esoft.model.SearchInvoice;
import com.esoft.model.Student;
import com.esoft.model.StudentCourse;
import com.esoft.model.StudentEnrollment;
import com.esoft.model.StudentTuition;
import com.esoft.model.Subject;
import com.esoft.model.Term;
import com.esoft.model.User;
import com.esoft.service.BaseService;
import com.esoft.service.UserService;
import com.esoft.vo.InvoiceVO;
import com.esoft.vo.ProformaVO;
import com.esoft.vo.RunReportVO;
import com.ibm.icu.text.DecimalFormat;

@RestController
@RequestMapping("/service/proforma")
public class ProformaRestService {

	private static final Logger LOGGER = Logger.getLogger(ProformaRestService.class);

	@Autowired
	BaseService baseService;
	@Autowired
	UserService userService;
	@Autowired
	ServletContext context;
	
	@RequestMapping(value = "/generateProformaNumber", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody String generateProformaNumber() {
		LOGGER.info("Number Requested");
		String number =  baseService.generateProformaNumber();
		return number;
	}


	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody ProformaVO save(@RequestBody Proforma proforma) {
		LOGGER.info("Saving Proforma:" + proforma);
		List<InvoiceDetail> retVal = new ArrayList<InvoiceDetail>();
		//List<Proforma> factures = new ArrayList<Proforma>();
		ProformaVO retProforma = new ProformaVO();
		String proformaNb="";
		double tH = 0,  cT =0, ttc = 0, iD = 0, tax = 0;
		try {
			if( proforma.getCompany() != null || proforma.getUser() != null){
			retVal = (List) baseService.loadByParentsIds(InvoiceDetail.class, "proforma", proforma.getId(), null, null);
			
			//factures = (List) baseService.loadAll(Proforma.class);
			if(proforma.getNumber() == null){
				proforma.setError("error problème de numéro");
			}
			else proformaNb = proforma.getNumber();
				
					if(retVal != null && retVal.size() >0){
						for(int i =0; i<retVal.size(); i++){
							tH += retVal.get(i).getTotalCost();
						}
						
						if(proforma.getDiscountPerc() == null)
							iD = 0;
						else
							iD = proforma.getDiscountPerc();
						if(proforma.getTax() == null)
							tax = 0;
						else tax = proforma.getTax();
					} else if(retVal == null && retVal.size() ==0){
						tH = 0d;
						if(proforma.getDiscountPerc() == null)
							iD = 0; 
						else
							iD = proforma.getDiscountPerc();
						if(proforma.getTax() == null)
							tax = 0;
						else tax = proforma.getTax();
					}
					else tH = 0d;
			
			tH = tH*(1-iD/100);
			proforma.setCostHt(tH);
			proforma.setTax(tax);
			cT = proforma.getCostHt() * (tax/100);
			proforma.setCostTax(cT);
			ttc = proforma.getCostHt() + proforma.getCostTax();
			proforma.setCostTtc(ttc);
			proforma.setModDate(new Date());
			proforma.setNumber(proformaNb);
			baseService.save(proforma);
			
			retProforma = baseService.getProformaById(proforma.getId());
			LOGGER.info("Proforma saved:" + proforma);
			
		} else
			proforma.setError("Merci de spécifier le client");
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return retProforma;
		}
	}
	
	@RequestMapping(value = "/update", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody ProformaVO update(@RequestBody ProformaVO proformav) {
		Proforma proforma = (Proforma)baseService.getById(Proforma.class, proformav.getProformaId());
		LOGGER.info("Updating Invoice:" + proforma);
		List<InvoiceDetail> retVal = new ArrayList<InvoiceDetail>();
		
		double tH = 0,  cT =0, ttc = 0, iD = 0, tax = 0;
		String proformaNb = "";
		User user = new User();
		Company company = new Company();
		ProformaVO retProformav = new ProformaVO();
		try {
			if( proformav.getCompanyId() != null || proformav.getUserId() != null){
			retVal = (List) baseService.loadByParentsIds(InvoiceDetail.class, "proforma", proformav.getProformaId(), null, null);
			String error="";
			if(proformav.getNumber() == null)
				proformav.setError("erreur de numéro");
			else proformaNb = proformav.getNumber();
				
					if(retVal != null && retVal.size() >0){
						for(int i =0; i<retVal.size(); i++){
							if(retVal.get(i).getTotalCost() == null)
								tH +=0d;
							else
								tH += retVal.get(i).getTotalCost();
						}
						
						if(proformav.getDiscountPerc() == null)
							iD = 0;
						else
							iD = proformav.getDiscountPerc();
						if(proformav.getTax() == null)
							tax = 0;
						else tax = proformav.getTax();
						
						if(proformav.getUserId()!=null)
							user = (User)baseService.getById(User.class, proformav.getUserId());
						else
							user = null;
						if(proformav.getCompanyId()!=null)
							company = (Company)baseService.getById(Company.class, proformav.getCompanyId());
						else
							company = null;
					
					} else
						tH = 0d;
					if(proformav.getDiscountPerc() == null)
						iD = 0; 
					else
						iD = proformav.getDiscountPerc();
					if(proformav.getTax() == null)
						tax = 0;
					else tax = proformav.getTax();
				
					if(proformav.getUserId()!=null)
						user = (User)baseService.getById(User.class, proformav.getUserId());
					else
						user = null;
					if(proformav.getCompanyId()!=null)
						company = (Company)baseService.getById(Company.class, proformav.getCompanyId());
					else
						company = null;
			proforma.setUser(user);
			proforma.setCompany(company);
			proforma.setDescription(proformav.getDescription()!=null?proformav.getDescription():null);
			proforma.setTtcToLetter(proformav.getTtcToLetter()!=null?proformav.getTtcToLetter():null);
			proforma.setNumber(proformav.getNumber());
			proforma.setInvoiceDate(proformav.getInvoiceDate()!=null?(Date)proformav.getInvoiceDate():null);
			proforma.setSaleCond(proformav.getSaleCond()!=null?proformav.getSaleCond():null);
			proforma.setStatus((short)proformav.getStatus());
			tH = tH*(1-iD/100);
			proforma.setCostHt(tH);
			proforma.setTax(tax);
			cT = proforma.getCostHt() * (tax/100);
			proforma.setCostTax(cT);
			ttc = proforma.getCostHt() + proforma.getCostTax();
			proforma.setCostTtc(ttc);
			proforma.setModDate(new Date());
			proforma.setNumber(proformaNb);
			
			baseService.save(proforma);
			
			LOGGER.info("Proforma saved:" + proforma);
			retProformav = (ProformaVO)baseService.getProformaById(proforma.getId());
			
		} else
			proforma.setError("Merci de spécifier le client");
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return retProformav;
		}
	}
	
	@RequestMapping(value = "/deleteProforma", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String deleteInvoice(@RequestBody ProformaVO proformav) {
		Proforma proforma = (Proforma)baseService.getById(Proforma.class, proformav.getProformaId());
		List<InvoiceDetail> retVal = new ArrayList<InvoiceDetail>();
		String ret="";
		LOGGER.info("Deleting proforma:" + proforma);
		
		try {
			retVal = (List) baseService.loadByParentsIds(InvoiceDetail.class, "proforma", proforma.getId(), null, null);
			if(retVal != null && retVal.size() >0){
				proforma.setError("impossible de supprimer la facture car elle cotient des article");
			}
			else{
				if(proforma.getStatus() == 2)
					proforma.setError("impossible de supprimer la proforma car déja validé par le client");
				else
				{
					baseService.delete(proforma);
					ret = "Success";
					LOGGER.info("Invoice deleted");
				}
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}

	
	@RequestMapping(value = "/getProformaDetails", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<InvoiceDetail> getProformaDetails(@RequestBody Proforma proforma) {
		LOGGER.info("Proforma detail requested");
		List<InvoiceDetail> retVal = new ArrayList<InvoiceDetail>();
		try {
			retVal = (List) baseService.loadByParentsIds(InvoiceDetail.class, "invoice", proforma.getId(), null, null);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return retVal == null ? new ArrayList<InvoiceDetail>() : retVal;
	}
	
	
	@RequestMapping(value = "/getProformaDetailsByView", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<InvoiceDetail> getProformaDetailsByView(@RequestBody ProformaVO proformav) {
		LOGGER.info("Proforma detail requested");
		List<InvoiceDetail> retVal = new ArrayList<InvoiceDetail>();
		Proforma proforma =(Proforma) baseService.getById(Proforma.class, proformav.getProformaId());
		try {
			retVal = (List) baseService.loadByParentsIds(InvoiceDetail.class, "invoice", proforma.getId(), null, null);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return retVal == null ? new ArrayList<InvoiceDetail>() : retVal;
	}
	

	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Proforma> getAll() {
		LOGGER.info("Proforma list Requested");
		List<Proforma> retList = (List) baseService.loadAll(Proforma.class);
		return retList;
	}
	
	@RequestMapping(value = "/getAllProformasView", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<ProformaVO> getAllProformas() {
		LOGGER.info("Proforma list Requested");
		List<ProformaVO> retList = (List) baseService.getProformas();
		return retList;
	}
	
	@RequestMapping(value = "/getByProforma/{proformaId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody Proforma getByInvoice(@PathVariable("proformaId") Long proformaId) {
		LOGGER.info("Proforma Requested for id: " + proformaId);
		Proforma proforma = (Proforma) baseService.findByColumn(Proforma.class, "id", proformaId.intValue());
		return proforma == null ? new Proforma() : proforma;
	}
	
	@RequestMapping(value = "/getByProformaViewById/{proformaId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody ProformaVO getByProformaViewById(@PathVariable("proformaId") Long proformaId) {
		LOGGER.info("Proforma Requested for id: " + proformaId);
		ProformaVO proformav = (ProformaVO) baseService.getProformaById(proformaId);
		return proformav == null ? new ProformaVO() : proformav;
	}
	

	@RequestMapping(value = "/searchProforma", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<Proforma> searchProforma(@RequestBody SearchInvoice searchInvoice) {
		LOGGER.info("Proforma Requested for  " + searchInvoice.getSearchString());
		  List<Proforma> proformas= (List)baseService.searchProforma(searchInvoice);
		  return proformas;
	}
	
	@RequestMapping(value = "/searchProformaView", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<ProformaVO> searchProformaView(@RequestBody SearchInvoice searchInvoice) {
		LOGGER.info("Proforma Requested for  " + searchInvoice.getSearchString());
		  List<ProformaVO> proformavs= (List)baseService.getProformasSearch(searchInvoice);
		  return proformavs;
	}
	
	@RequestMapping(value = "/clientAproveProforma", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody ProformaVO clientAproveProforma(@RequestBody ProformaVO proformav) {
		
		Proforma proforma = (Proforma)baseService.getById(Proforma.class, proformav.getProformaId());
		ProformaVO retProforma = new ProformaVO();
		
		LOGGER.info("Updating Proforma:" + proforma);
		try {
			proforma.setStatus((short)2);
			baseService.save(proforma);
			retProforma = (ProformaVO)baseService.getProformaById(proformav.getProformaId());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return retProforma;
	}
	
	@RequestMapping(value = "/sendToclient", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody ProformaVO sendToclient(@RequestBody ProformaVO proformav) {
		//0= new, 1 = SENT to client, 2 = CLIENT Approved, 3= CLIENT Rejected
		Proforma proforma = (Proforma)baseService.getById(Proforma.class, proformav.getProformaId());
		ProformaVO retProforma = new ProformaVO();
		
		LOGGER.info("Updating Proforma:" + proforma);
		try {
			proforma.setStatus((short)1);
			baseService.save(proforma);
			retProforma = (ProformaVO)baseService.getProformaById(proformav.getProformaId());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return retProforma;
	}
	
	@RequestMapping(value = "/clientreject", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody ProformaVO clientreject(@RequestBody ProformaVO proformav) {
		//0= new, 1 = SENT to client, 2 = CLIENT Approved, 3= CLIENT Rejected
		Proforma proforma = (Proforma)baseService.getById(Proforma.class, proformav.getProformaId());
		ProformaVO retProforma = new ProformaVO();
		
		LOGGER.info("Updating Proforma:" + proforma);
		try {
			proforma.setStatus((short)3);
			baseService.save(proforma);
			retProforma = (ProformaVO)baseService.getProformaById(proformav.getProformaId());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return retProforma;
	}
	
	
	@RequestMapping(value = "/printProforma", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String printCourseFinance(@RequestBody ProformaVO proformav) {
		Proforma proforma =(Proforma) baseService.getById(Proforma.class, proformav.getProformaId());
		LOGGER.info("print proforma:" + proforma);
		try {
			// generate acceptation
			RunReportVO runReport = new RunReportVO();
			List<Parameter> parameters = new ArrayList<Parameter>();
			Parameter p = new Parameter();
			p.setName("proformaId");
			p.setValue(proforma.getId().toString());
			parameters.add(p);
			runReport.setParameters(parameters);
			runReport.setReportName("proforma");
			return baseService.createReport(runReport);

		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
}