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
import com.esoft.model.InvoicePay;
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
@RequestMapping("/service/invoicePay")
public class InvoicePayRestService {

	private static final Logger LOGGER = Logger.getLogger(InvoicePayRestService.class);

	@Autowired
	BaseService baseService;
	@Autowired
	UserService userService;
	@Autowired
	ServletContext context;
	

	@RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody InvoicePay save(@RequestBody InvoicePay invoiceP) {
		LOGGER.info("Saving InvoicePay:" + invoiceP);
		Double invoiceHT = 0d, invoiceTTC = 0d;
		Short status = 0;
	
		try {
			System.out.println(invoiceP.getCaissier().getName());
			baseService.save(invoiceP);
			
			Invoice invoice = new Invoice();
			invoice = invoiceP.getInvoice();
			invoiceTTC = invoice.getCostTtc() - invoiceP.getAmount();
			if(invoiceTTC > 0){
				status = 4;
				invoice.setUiStatus("OUVERT");
			}
				
			if(invoiceTTC == 0){
				status = 5;
				invoice.setUiStatus("PAYE");
			}
				
			invoice.setCostTtc(invoiceTTC);
			invoice.setStatus(status);
			baseService.save(invoice);
				
			LOGGER.info("InvoiceP saved:" + invoiceP);
		
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return invoiceP;
		}
	}

	@RequestMapping(value = "/getInvoiceAllInvoicePay", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<Invoice> getAll() {
		LOGGER.info("Invoice list Requested");
		List<Invoice> retList = (List) baseService.loadAll(Invoice.class);
		return retList;
	}
	
	@RequestMapping(value = "/getInvoiceAllInvoicePay/{invoiceId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<InvoicePay> getInvoiceAllInvoicePay(@PathVariable("invoiceId") Long invoiceId) {
		LOGGER.info("Invoice Requested for id: " + invoiceId);
		List<InvoicePay> invoicePs = new ArrayList<InvoicePay>();
		invoicePs = (List) baseService.loadByParentsIds(InvoicePay.class, "invoice",invoiceId, null, null);
		
		return invoicePs;
	}
	
	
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