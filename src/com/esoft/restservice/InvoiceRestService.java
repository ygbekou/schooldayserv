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
import com.esoft.model.Fee;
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
import com.esoft.vo.RunReportVO;
import com.ibm.icu.text.DecimalFormat;

@RestController
@RequestMapping("/service/invoice")
public class InvoiceRestService {

	private static final Logger LOGGER = Logger.getLogger(InvoiceRestService.class);

	@Autowired
	BaseService baseService;
	@Autowired
	UserService userService;
	@Autowired
	ServletContext context;
	
	@RequestMapping(value = "/generateInvoiceNumber", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody String generateInvoiceNumber() {
		LOGGER.info("Number Requested");
		String number =  baseService.generateInvoiceNumber();
		return number;
	}

	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody InvoiceVO save(@RequestBody Invoice invoice) {
		LOGGER.info("Saving Invoice:" + invoice);
		List<InvoiceDetail> retVal = new ArrayList<InvoiceDetail>();
		
		List<Invoice> factures = new ArrayList<Invoice>();
		
		List<String> factureNumbers = new ArrayList<String>();
		InvoiceVO invoiceRet = new InvoiceVO();
		
		double tH = 0,  cT =0, ttc = 0, iD = 0, tax = 0;
		Proforma proforma = new Proforma();
		try {
			if( invoice.getCompany() != null || invoice.getUser() != null){
			retVal = (List) baseService.loadByParentsIds(InvoiceDetail.class, "invoice", invoice.getId(), null, null);
			String error="";
			String invoiceNb = "";
			if(invoice.getNumber() == null)
				invoice.setError("erreur de numéro");
			else invoiceNb = invoice.getNumber();
				
					if(retVal != null && retVal.size() >0){
						for(int i =0; i<retVal.size(); i++){
							if(retVal.get(i).getTotalCost() == null)
								tH +=0d;
							else
								tH += retVal.get(i).getTotalCost();
						}
						
						if(invoice.getDiscountPerc() == null)
							iD = 0;
						else
							iD = invoice.getDiscountPerc();
						if(invoice.getTax() == null)
							tax = 0;
						else tax = invoice.getTax();
						if(invoice.getProforma() != null){
							proforma = invoice.getProforma();
						}
						else proforma = null;
					} else
						tH = 0d;
					if(invoice.getDiscountPerc() == null)
						iD = 0; 
					else
						iD = invoice.getDiscountPerc();
					if(invoice.getTax() == null)
						tax = 0;
					else tax = invoice.getTax();
					if(invoice.getProforma() != null){
						proforma = invoice.getProforma();
					}
					else proforma = null;
			
			tH = tH*(1-iD/100);
			invoice.setCostHt(tH);
			invoice.setTax(tax);
			cT = invoice.getCostHt() * (tax/100);
			invoice.setCostTax(cT);
			ttc = invoice.getCostHt() + invoice.getCostTax();
			invoice.setCostTtc(ttc);
			invoice.setModDate(new Date());
			invoice.setNumber(invoiceNb);
			
			baseService.save(invoice);
			LOGGER.info("Invoice saved:" + invoice);
			invoiceRet = (InvoiceVO)baseService.getInvoicesById(invoice.getId());
			
		} else
				invoice.setError("Merci de spécifier le client");
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return invoiceRet;
		}
	}

	@RequestMapping(value = "/update", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody InvoiceVO update(@RequestBody InvoiceVO invoicev) {
		Invoice invoice = (Invoice)baseService.getById(Invoice.class, invoicev.getInvoiceId());
		LOGGER.info("Saving Invoice:" + invoice);
		List<InvoiceDetail> retVal = new ArrayList<InvoiceDetail>();
		
		double tH = 0,  cT =0, ttc = 0, iD = 0, tax = 0;
		Proforma proforma = new Proforma();
		User user = new User();
		User vendeur = new User();
		Company company = new Company();
		InvoiceVO invoiceRet = new InvoiceVO();
		try {
			if( invoicev.getCompanyId() != null || invoicev.getUserId() != null){
			retVal = (List) baseService.loadByParentsIds(InvoiceDetail.class, "invoice", invoicev.getInvoiceId(), null, null);
			String error="";
			String invoiceNb = "";
			if(invoicev.getNumber() == null)
				invoicev.setError("erreur de numéro");
			else invoiceNb = invoicev.getNumber();
				
					if(retVal != null && retVal.size() >0){
						for(int i =0; i<retVal.size(); i++){
							if(retVal.get(i).getTotalCost() == null)
								tH +=0d;
							else
								tH += retVal.get(i).getTotalCost();
						}
						
						if(invoicev.getDiscountPerc() == null)
							iD = 0;
						else
							iD = invoicev.getDiscountPerc();
						if(invoicev.getTax() == null)
							tax = 0;
						else tax = invoice.getTax();
						if(invoicev.getProformaId() != null){
							proforma = (Proforma)baseService.getById(Proforma.class, invoicev.getProformaId());
						}
						else proforma = null;
						if(invoicev.getUserId()!=null)
							user = (User)baseService.getById(User.class, invoicev.getUserId());
						else
							user = null;
						if(invoicev.getCompanyId()!=null)
							company = (Company)baseService.getById(Company.class, invoicev.getCompanyId());
						else
							company = null;
					
					} else
						tH = 0d;
					if(invoicev.getDiscountPerc() == null)
						iD = 0; 
					else
						iD = invoicev.getDiscountPerc();
					if(invoicev.getTax() == null)
						tax = 0;
					else tax = invoicev.getTax();
					if(invoicev.getProformaId() != null){
						proforma = (Proforma)baseService.getById(Proforma.class, invoicev.getProformaId());
					}
					else proforma = null;
					if(invoicev.getUserId()!=null)
						user = (User)baseService.getById(User.class, invoicev.getUserId());
					else
						user = null;
					if(invoicev.getCompanyId()!=null)
						company = (Company)baseService.getById(Company.class, invoicev.getCompanyId());
					else
						company = null;
					if(invoicev.getVendeurId()!=null)
						vendeur = (User)baseService.getById(User.class, invoicev.getVendeurId());
					else
						vendeur = null;
					
			invoice.setUser(user);
			invoice.setCompany(company);
			invoice.setProforma(proforma);
			invoice.setDescription(invoicev.getDescription()!=null?invoicev.getDescription():null);
			invoice.setTtcToLetter(invoicev.getTtcToLetter()!=null?invoicev.getTtcToLetter():null);
			invoice.setNumber(invoicev.getNumber());
			invoice.setInvoiceDate(invoicev.getInvoiceDate()!=null?(Date)invoicev.getInvoiceDate():null);
			invoice.setPaymentDate(invoicev.getPaymentDate()!=null?(Date)invoicev.getPaymentDate():null);
			invoice.setVendeur(vendeur);
			invoice.setSaleCond(invoicev.getSaleCond()!=null?invoicev.getSaleCond():null);
			invoice.setStatus((short)invoicev.getStatus());
			tH = tH*(1-iD/100);
			invoice.setCostHt(tH);
			invoice.setTax(tax);
			cT = invoice.getCostHt() * (tax/100);
			invoice.setCostTax(cT);
			ttc = invoice.getCostHt() + invoice.getCostTax();
			invoice.setCostTtc(ttc);
			invoice.setModDate(new Date());
			invoice.setNumber(invoiceNb);
			
			baseService.save(invoice);
			
			LOGGER.info("Invoice saved:" + invoice);
			invoiceRet = (InvoiceVO)baseService.getInvoicesById(invoice.getId());
			
		} else
				invoice.setError("Merci de spécifier le client");
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return invoiceRet;
		}
	}
	//Invoice invoice = (Invoice)baseService.getById(Invoice.class, invoicev.getInvoiceId());
	@RequestMapping(value = "/deleteInvoice", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String deleteInvoice(@RequestBody Invoice invoice) {
		List<InvoiceDetail> retVal = new ArrayList<InvoiceDetail>();
		String ret="";
		LOGGER.info("Deleting Invoice:" + invoice);
		
		try {
			retVal = (List) baseService.loadByParentsIds(InvoiceDetail.class, "invoice", invoice.getId(), null, null);
			if(retVal != null && retVal.size() >0){
				ret = "impossible de supprimer la facture car elle cotient des article";
			}
			else{
				baseService.delete(invoice);
				ret = "Success";
				LOGGER.info("Invoice deleted");
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}
	
	@RequestMapping(value = "/deleteInvoiceByView", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String deleteInvoiceByView(@RequestBody InvoiceVO invoicev) {
		List<InvoiceDetail> retVal = new ArrayList<InvoiceDetail>();
		Invoice invoice = (Invoice)baseService.getById(Invoice.class, invoicev.getInvoiceId());
		String ret="";
		LOGGER.info("Deleting Invoice:" + invoice);
		
		try {
			retVal = (List) baseService.loadByParentsIds(InvoiceDetail.class, "invoice", invoice.getId(), null, null);
			if(retVal != null && retVal.size() >0){
				ret = "impossible de supprimer la facture car elle cotient des article";
			}
			else{
				baseService.delete(invoice);
				ret = "Success";
				LOGGER.info("Invoice deleted");
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}
	
	
	@RequestMapping(value = "/clientAproveInvoiceByView", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody InvoiceVO clientAproveInvoiceByView(@RequestBody InvoiceVO invoicev) {
		
		Invoice invoice = (Invoice)baseService.getById(Invoice.class, invoicev.getInvoiceId());
		InvoiceVO retInvoice = new InvoiceVO();
		LOGGER.info("Updating Invoice:" + invoice);
		try {
			invoice.setStatus((short)2);
			if(invoice.getProforma() != null)
				invoice.getProforma().setStatus((short)2);
			else invoice.setProforma(null);
			baseService.save(invoice);
			baseService.save(invoice.getProforma());
			retInvoice = (InvoiceVO)baseService.getInvoicesById(invoice.getId());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return retInvoice;
	}
	
	@RequestMapping(value = "/clientAproveInvoice", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody InvoiceVO clientAproveInvoice(@RequestBody InvoiceVO invoicev) {
		
		Invoice invoice = (Invoice)baseService.getById(Invoice.class, invoicev.getInvoiceId());
		InvoiceVO retInvoice = new InvoiceVO();
		
		LOGGER.info("Updating Invoice:" + invoice);
		try {
			invoice.setStatus((short)2);
			if(invoicev.getProformaId() != null)
				invoice.getProforma().setStatus((short)2);
			else invoice.setProforma(null);
			baseService.save(invoice);
			if(invoice.getProforma() != null)
				baseService.save(invoice.getProforma());
			retInvoice = (InvoiceVO)baseService.getInvoicesById(invoice.getId());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return retInvoice;
	}
	
	@RequestMapping(value = "/sendToclient", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody InvoiceVO sendToclient(@RequestBody InvoiceVO invoicev) {
		Invoice invoice = (Invoice)baseService.getById(Invoice.class, invoicev.getInvoiceId());
		InvoiceVO retInvoice = new InvoiceVO();
		LOGGER.info("Updating Invoice:" + invoice);
		try {
			invoice.setStatus((short)1);
			if(invoicev.getProformaId() != null)
				invoice.getProforma().setStatus((short)1);
			else
				invoice.setProforma(null);
			baseService.save(invoice);
			if(invoice.getProforma() != null)
				baseService.save(invoice.getProforma());
			retInvoice = (InvoiceVO)baseService.getInvoicesById(invoicev.getInvoiceId());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return retInvoice;
	}
	
	@RequestMapping(value = "/clientreject", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody InvoiceVO clientreject(@RequestBody InvoiceVO invoicev) {
		Invoice invoice = (Invoice)baseService.getById(Invoice.class, invoicev.getInvoiceId());
		InvoiceVO retInvoice = new InvoiceVO();
		LOGGER.info("Updating Invoice:" + invoice);
		try {
			invoice.setStatus((short)3);
			if(invoicev.getProformaId() != null)
				invoice.getProforma().setStatus((short)3);
			else invoice.setProforma(null);
			baseService.save(invoice);
			if(invoice.getProforma() != null)
				baseService.save(invoice.getProforma());
			retInvoice = (InvoiceVO)baseService.getInvoicesById(invoice.getId());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return retInvoice;
	}
	
	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Invoice> getAll() {
		LOGGER.info("Invoice list Requested");
		List<Invoice> retList = (List) baseService.loadAll(Invoice.class);
		return retList;
	}
	
	@RequestMapping(value = "/getAllInvoicesView", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<InvoiceVO> getInvoices() {
		LOGGER.info("Invoice list Requested");
		List<InvoiceVO> retList = (List) baseService.getInvoices();
		return retList;
	}

	
	@RequestMapping(value = "/getByInvoice/{invoiceId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody Invoice getByInvoice(@PathVariable("invoiceId") Long invoiceId) {
		LOGGER.info("Invoice Requested for id: " + invoiceId);
		Invoice invoice = (Invoice) baseService.findByColumn(Invoice.class, "id", invoiceId.intValue());
		return invoice == null ? new Invoice() : invoice;
	}
	
	@RequestMapping(value = "/getByInvoiceViewById/{invoiceId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody InvoiceVO getByInvoiceViewById(@PathVariable("invoiceId") Long invoiceId) {
		LOGGER.info("Invoice Requested for id: " + invoiceId);
		InvoiceVO invoice = (InvoiceVO) baseService.getInvoicesById(invoiceId.longValue());
		return invoice == null ? new InvoiceVO() : invoice;
	}
	
	
	@RequestMapping(value = "/searchInvoice", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<Invoice> searchInvoice(@RequestBody SearchInvoice searchInvoice) {
		LOGGER.info("Invoice Requested for  " + searchInvoice.getSearchString());
		  List<Invoice> retList= (List)baseService.searchInvoice(searchInvoice);
		  return retList;
	}
	
	@RequestMapping(value = "/searchInvoiceView", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<InvoiceVO> getInvoicesSearch(@RequestBody SearchInvoice searchInvoice) {
		LOGGER.info("Invoice Requested for  " + searchInvoice.getSearchString());
		 return baseService.getInvoicesSearch(searchInvoice);
		  //return searchInvoice.getSearchText();
	}
	
	@RequestMapping(value = "/printInvoice", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String printCourseFinance(@RequestBody InvoiceVO invoicev) {
		Invoice invoice = (Invoice)baseService.getById(Invoice.class, invoicev.getInvoiceId());
		LOGGER.info("getTuitionList:" + invoice);
		try {
			// generate acceptation
			RunReportVO runReport = new RunReportVO();
			List<Parameter> parameters = new ArrayList<Parameter>();
			Parameter p = new Parameter();
			p.setName("invoiceId");
			p.setValue(invoice.getId().toString());
			parameters.add(p);
			runReport.setParameters(parameters);
			runReport.setReportName("invoice");
			return baseService.createReport(runReport);

		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
}