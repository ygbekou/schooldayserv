package com.esoft.restservice;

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


import com.esoft.model.Invoice;
import com.esoft.model.InvoiceDetail;
import com.esoft.model.Proforma;
import com.esoft.service.BaseService;
import com.esoft.vo.InvoiceVO;
import com.esoft.vo.ProformaVO;

@RestController
@RequestMapping("/service/invoiceDetail")
public class InvoiceDetailRestService {

	private static final Logger LOGGER = Logger.getLogger(InvoiceDetailRestService.class);

	@Autowired
	BaseService baseService;
	@Autowired
	ServletContext context;
	
	@RequestMapping(value = "/saveInvoiceDetail", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody InvoiceDetail saveInvoiceDetail(@RequestBody InvoiceDetail invoiceDetail) {
		Double uPrice = 0d, disc = 0d, cost = 0d; Short qt = 0;
		Invoice invoice = new Invoice();
		Invoice invoice1 = new Invoice();
		Proforma proforma1 = new Proforma();
		
		if(invoiceDetail.getInvoice()!=null)
			invoice1 = invoiceDetail.getInvoice();
		else{
			if(invoiceDetail.getInvoiceId()!=null)
				invoice1 = (Invoice)baseService.getById(Invoice.class, invoiceDetail.getInvoiceId());
			else 
				invoice1 = null;
		}
		if(invoiceDetail.getProforma()!=null)
			proforma1 = invoiceDetail.getProforma();
		else{
			if(invoiceDetail.getProformaId()!=null)
				proforma1 = (Proforma)baseService.getById(Proforma.class,invoiceDetail.getProformaId() );
			else proforma1 = null;
		}
		
		LOGGER.info("Saving InvoiceDetail:" + invoiceDetail);
		try {
			if(invoiceDetail.getCourse() != null || invoiceDetail.getFee() != null){
				uPrice = invoiceDetail.getUnitPrice();
				if(uPrice != null){
					qt = invoiceDetail.getQty();
					if(qt != null){ 
						if(disc == null)
							disc = (double)0.0;
						else disc = invoiceDetail.getDiscPerc();
						invoiceDetail.setInvoice(invoice1);
						invoiceDetail.setProforma(proforma1);
						cost = invoiceDetail.getTotalCost();
						invoiceDetail.setUnitPrice(uPrice);
						invoiceDetail.setQty(qt);
						invoiceDetail.setDiscPerc(disc);
						invoiceDetail.setTotalCost(cost);
						baseService.save(invoiceDetail);
						LOGGER.info("InvoiceDetail saved:" + invoiceDetail);
						List<InvoiceDetail> retVal = new ArrayList<InvoiceDetail>();
						if(invoiceDetail.getInvoice()!= null){
							invoice = invoiceDetail.getInvoice();
							retVal = (List) baseService.loadByParentsIds(InvoiceDetail.class, "invoice", invoiceDetail.getInvoice().getId(), null, null);
						}
							
						else{
							if(invoiceDetail.getInvoiceId()!= null){
								invoice = (Invoice)baseService.getById(Invoice.class, invoiceDetail.getInvoiceId());
								retVal = (List) baseService.loadByParentsIds(InvoiceDetail.class, "invoice", invoiceDetail.getInvoiceId(), null, null);
							}
								
						}
						
				
						Double tH = 0d, cT = 0d, ttc = 0d; double iD =0;
						if(retVal != null && retVal.size() >0){
							for(InvoiceDetail idetail: retVal){
								tH += idetail.getTotalCost();
							}
							
							if(invoice.getDiscountPerc() == null)
								iD = 0;
							else
								iD = invoice.getDiscountPerc();
							if(invoice.getTax() == null)
								cT = 0d;
							else cT = invoice.getTax();
						} else{
							tH = 0d;
						}	
						
						tH = tH*(1-iD/100);
						invoice.setCostHt(tH);
						cT = invoice.getCostHt() * (invoice.getTax()/100);
						invoice.setCostTax(cT);
						ttc = invoice.getCostHt() + invoice.getCostTax();
						invoice.setCostTtc(ttc);
						invoice.setModDate(new Date());
						baseService.save(invoice);
						invoiceDetail.setInvoice(invoice);
						LOGGER.info("Invoice saved:" + invoiceDetail);
						
					} else invoiceDetail.setError("Il manque la quantité");
				}else
					invoiceDetail.setError("Il manque le prix unitaire");	
				
			}
			else{
				invoiceDetail.setError("Sélectionnez un article");
			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return invoiceDetail;
		}
	} 
	
	
	@RequestMapping(value = "/saveProformaDetail", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody InvoiceDetail saveProformaDetail(@RequestBody InvoiceDetail invoiceDetail) {
		Double uPrice = 0d, disc = 0d, cost = 0d; Short qt = 0;
		Invoice invoice1 = new Invoice();
		Proforma proforma = new Proforma();
		Proforma proforma1 = new Proforma();
		LOGGER.info("Saving InvoiceDetail:" + invoiceDetail);
		try {
			if(invoiceDetail.getFee() != null || invoiceDetail.getSubject() != null){
				uPrice = invoiceDetail.getUnitPrice();
				if(uPrice != null){
					qt = invoiceDetail.getQty();
					if(qt != null){
						if(disc == null)
							disc = (double)0.0;
						else disc = invoiceDetail.getDiscPerc();
						if(invoiceDetail.getProforma()!=null)
							proforma1 = invoiceDetail.getProforma();
						else{
							if(invoiceDetail.getProformaId()!=null)
								proforma1 = (Proforma)baseService.getById(Proforma.class, invoiceDetail.getProformaId());
						}
						cost = invoiceDetail.getTotalCost();
						invoiceDetail.setUnitPrice(uPrice);
						invoiceDetail.setQty(qt);
						invoiceDetail.setDiscPerc(disc);
						invoiceDetail.setTotalCost(cost);
						invoiceDetail.setProforma(proforma1);
						baseService.save(invoiceDetail);
						List<InvoiceDetail> retVal = new ArrayList<InvoiceDetail>();
						if(invoiceDetail.getProforma()!= null){
							proforma = (Proforma)baseService.getById(Proforma.class, invoiceDetail.getProforma().getId());
							retVal = (List) baseService.loadByParentsIds(InvoiceDetail.class, "proforma", proforma.getId(), null, null);
						}
						else{
							if(invoiceDetail.getProformaId()!=null){
								proforma = (Proforma)baseService.getById(Proforma.class, invoiceDetail.getProformaId());
								retVal = (List) baseService.loadByParentsIds(InvoiceDetail.class, "proforma", proforma.getId(), null, null);
							}
						}
						
						
						Double tH = 0d, cT = 0d, ttc = 0d; double iD =0;
						if(retVal != null && retVal.size() >0){
							for(InvoiceDetail idetail: retVal){
								tH += idetail.getTotalCost();
							}
							
							if(proforma.getDiscountPerc() == null)
								iD = 0;
							else
								iD = proforma.getDiscountPerc();
							if(proforma.getTax() == null)
								cT = 0d;
							else cT = proforma.getTax();
						} else{
							tH = 0d;
						}	
						
						tH = tH*(1-iD/100);
						proforma.setCostHt(tH);
						cT = proforma.getCostHt() * (proforma.getTax()/100);
						proforma.setCostTax(cT);
						ttc = proforma.getCostHt() + proforma.getCostTax();
						proforma.setCostTtc(ttc);
						proforma.setModDate(new Date());
						baseService.save(proforma);
						invoiceDetail.setProforma(proforma);
						LOGGER.info("InvoiceDetail saved:" + invoiceDetail);
						
					} else invoiceDetail.setError("Il manque la quantité");
				}else
					invoiceDetail.setError("Il manque le prix unitaire");	
				
			}
			else{
				invoiceDetail.setError("Sélectionnez un article");
			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return invoiceDetail;
		}
	} 
	
	
	
	@RequestMapping(value = "/deleteInvoiceDetail", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody InvoiceDetail deleteInvoiceDetail(@RequestBody InvoiceDetail invoiceDetail) {
		Invoice invoice = new Invoice();
		Double uPrice = 0d, disc = 0d, cost = 0d; Short qt = 0;
		if(invoiceDetail.getInvoice()!=null)
			invoice = invoiceDetail.getInvoice();
		else{
			if(invoiceDetail.getInvoiceId()!=null)
				invoice = (Invoice)baseService.getById(Invoice.class, invoiceDetail.getInvoiceId());
		}
		LOGGER.info("Deleting InvoiceDetail:" + invoiceDetail);
		try {
			if(invoice.getStatus() != null && invoice.getStatus() != (short)2){
						baseService.delete(invoiceDetail);
						
						List<InvoiceDetail> retVal = new ArrayList<InvoiceDetail>();
						retVal = (List) baseService.loadByParentsIds(InvoiceDetail.class, "invoice", invoice.getId(), null, null);
						Double tH = 0d, cT = 0d, ttc = 0d; double iD =0;
						if(retVal != null && retVal.size() >0){
							for(InvoiceDetail idetail: retVal){
								tH += idetail.getTotalCost();
							}
							
							if(invoice.getDiscountPerc() == null)
								iD = 0;
							else
								iD = invoice.getDiscountPerc();
							if(invoice.getTax() == null)
								cT = 0d;
							else cT = invoice.getTax();
						} else{
							tH = 0d;
						}	
						invoice.setDiscountPerc(iD);
						tH = tH*(1-iD/100);
						invoice.setCostHt(tH);
						cT = invoice.getCostHt() * (invoice.getTax()/100);
						invoice.setCostTax(cT);
						ttc = invoice.getCostHt() + invoice.getCostTax();
						invoice.setCostTtc(ttc);
						invoice.setModDate(new Date());
						baseService.save(invoice);
							
						LOGGER.info("InvoiceDetail deleted:" + invoiceDetail);
			}
			else{
				invoiceDetail.setError("Impossible de supprimer car le client a déja validé la facture ou la facture n'a pas d'éta");
			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return invoiceDetail;
		}
	}
	
	@RequestMapping(value = "/deleteProformaDetail", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody InvoiceDetail deleteProformaDetail(@RequestBody InvoiceDetail invoiceDetail) {
		Proforma proforma = new Proforma();
		if(invoiceDetail.getProforma()!=null)
			proforma = invoiceDetail.getProforma();
		else{
			if(invoiceDetail.getProformaId()!=null)
				proforma = (Proforma)baseService.getById(Proforma.class, invoiceDetail.getProformaId());
		}
		Double uPrice = 0d, disc = 0d, cost = 0d; Short qt = 0;
		
		LOGGER.info("Deleting InvoiceDetail:" + invoiceDetail);
		try {
			if(proforma.getStatus() != null && proforma.getStatus() != (short)2){
						baseService.delete(invoiceDetail);
						
						List<InvoiceDetail> retVal = new ArrayList<InvoiceDetail>();
						retVal = (List) baseService.loadByParentsIds(InvoiceDetail.class, "proforma", proforma.getId(), null, null);
						Double tH = 0d, cT = 0d, ttc = 0d; double iD =0;
						if(retVal != null && retVal.size() >0){
							for(InvoiceDetail idetail: retVal){
								tH += idetail.getTotalCost();
							}
							
							if(proforma.getDiscountPerc() == null)
								iD = 0;
							else
								iD = proforma.getDiscountPerc();
							if(proforma.getTax() == null)
								cT = 0d;
							else cT = proforma.getTax();
						} else{
							tH = 0d;
						}	
						proforma.setDiscountPerc(iD);
						tH = tH*(1-iD/100);
						proforma.setCostHt(tH);
						cT = proforma.getCostHt() * (proforma.getTax()/100);
						proforma.setCostTax(cT);
						ttc = proforma.getCostHt() + proforma.getCostTax();
						proforma.setCostTtc(ttc);
						proforma.setModDate(new Date());
						baseService.save(proforma);
							
						LOGGER.info("InvoiceDetail deleted:" + invoiceDetail);
			}
			else{
				invoiceDetail.setError("Impossible de supprimer car le client a déja validé la facture ou la facture n'a pas d'éta");
			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return invoiceDetail;
		}
	}
	
	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<InvoiceDetail> getAll() {
		LOGGER.info("Invoice detail Requested");
		List<InvoiceDetail> retList = (List) baseService.loadAll(InvoiceDetail.class);
		return retList;
	}
	
	
	
	@RequestMapping(value = "/getInvoiceDetails", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<InvoiceDetail> getInvoiceDetails(@RequestBody InvoiceVO invoicev) {
		Invoice invoice = (Invoice)baseService.getById(Invoice.class, invoicev.getInvoiceId());
		LOGGER.info("Detail request for:" + invoice);
		List<InvoiceDetail> invoicedetails = new ArrayList<InvoiceDetail>();
		List<InvoiceDetail> retVal = new ArrayList<InvoiceDetail>();
		try {
			invoicedetails = (List) baseService.loadByParentsIds(InvoiceDetail.class, "invoice", invoice.getId(), null, null);
			if(invoicedetails!=null && invoicedetails.size()>0){
				for(InvoiceDetail invoicedetail:invoicedetails){
					if(invoicedetail.getCourse()!=null)
						retVal.add(invoicedetail);
					
				}
			}else retVal = null;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return retVal == null ? new ArrayList<InvoiceDetail>() : retVal;
	}
	
	@RequestMapping(value = "/getInvoiceDetailsByInvoiceId/{invoiceId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<InvoiceDetail> getInvoiceDetailsByInvoiceId(@PathVariable("invoiceId") Long invoiceId) {
		Invoice invoice = (Invoice)baseService.getById(Invoice.class, invoiceId);
		LOGGER.info("Detail request for:" + invoiceId);
		List<InvoiceDetail> invoicedetails = new ArrayList<InvoiceDetail>();
		List<InvoiceDetail> retVal = new ArrayList<InvoiceDetail>();
		try {
			invoicedetails = (List) baseService.loadByParentsIds(InvoiceDetail.class, "invoice", invoiceId, null, null);
			for(InvoiceDetail invoicedetail:invoicedetails){
				if(invoicedetail.getCourse()!=null)
					retVal.add(invoicedetail);
				
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return retVal == null ? new ArrayList<InvoiceDetail>() : retVal;
	}
	
	@RequestMapping(value = "/getInvoiceDetailsById/{invoiceDetailId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody InvoiceDetail getInvoiceDetailsById(@PathVariable("invoiceDetailId") Long invoiceDetailId) {
		LOGGER.info("Detail request for:" + invoiceDetailId);
		InvoiceDetail invoiceDetail = new InvoiceDetail();
		try {
			invoiceDetail = (InvoiceDetail) baseService.getById(InvoiceDetail.class, invoiceDetailId);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return invoiceDetail == null ? new InvoiceDetail() : invoiceDetail;
	}
	
	@RequestMapping(value = "/getinvoiceDetailsFees", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<InvoiceDetail> getInvoiceDetailsFees(@RequestBody Invoice invoice) {
		LOGGER.info("Fees request for:" + invoice);
		List<InvoiceDetail> invoicedetails = new ArrayList<InvoiceDetail>();
		List<InvoiceDetail> retVal = new ArrayList<InvoiceDetail>();
		try {
			invoicedetails = (List) baseService.loadByParentsIds(InvoiceDetail.class, "invoice", invoice.getId(), null, null);
			if(invoicedetails!=null && invoicedetails.size()>0){
				for(InvoiceDetail invoicedetail:invoicedetails){
					if(invoicedetail.getFee() != null)
						retVal.add(invoicedetail);
					
				}
			}else retVal = null;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return retVal == null ? new ArrayList<InvoiceDetail>() : retVal;
	}
	
	@RequestMapping(value = "/getinvoiceViewDetailsFees", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<InvoiceDetail> getinvoiceViewDetailsFees(@RequestBody InvoiceVO invoicev) {
		Invoice invoice =(Invoice) baseService.getById(Invoice.class, invoicev.getInvoiceId());
		LOGGER.info("Detail request for:" + invoice);
		List<InvoiceDetail> invoicedetails = new ArrayList<InvoiceDetail>();
		List<InvoiceDetail> retVal = new ArrayList<InvoiceDetail>();
		try {
			invoicedetails = (List) baseService.loadByParentsIds(InvoiceDetail.class, "invoice", invoice.getId(), null, null);
			if(invoicedetails!=null && invoicedetails.size()>0){
				for(InvoiceDetail invoicedetail:invoicedetails){
					if(invoicedetail.getFee() != null)
						retVal.add(invoicedetail);
				}
			}else retVal = null;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return retVal == null ? new ArrayList<InvoiceDetail>() : retVal;
	}
	
	
	@RequestMapping(value = "/getInvoiceDetailsFeesByInvoiceId/{invoiceId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<InvoiceDetail> getInvoiceDetailsFeesByInvoiceId(@PathVariable("invoiceId") Long invoiceId) {
		Invoice invoice = (Invoice)baseService.getById(Invoice.class, invoiceId);
		LOGGER.info("Fees request for :" + invoice);
		List<InvoiceDetail> invoicedetails = new ArrayList<InvoiceDetail>();
		List<InvoiceDetail> retVal = new ArrayList<InvoiceDetail>();
		try {
			invoicedetails = (List) baseService.loadByParentsIds(InvoiceDetail.class, "invoice",invoiceId, null, null);
			if(invoicedetails!= null && invoicedetails.size()>0){
				for(InvoiceDetail invoicedetail:invoicedetails){
					if(invoicedetail.getFee() != null)
						retVal.add(invoicedetail);
					
				}
			}else retVal = null;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return retVal == null ? new ArrayList<InvoiceDetail>() : retVal;
	}
	
	@RequestMapping(value = "/getProformaDetailsFeesByproformaId/{proformaId}", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<InvoiceDetail> getProformaDetailsFeesByproformaId(@PathVariable("proformaId") Long proformaId) {
		Proforma proforma = (Proforma)baseService.getById(Proforma.class, proformaId);
		LOGGER.info("Fees request for:" + proformaId);
		List<InvoiceDetail> invoicedetails = new ArrayList<InvoiceDetail>();
		List<InvoiceDetail> retVal = new ArrayList<InvoiceDetail>();
		try {
			invoicedetails = (List) baseService.loadByParentsIds(InvoiceDetail.class, "proforma",proformaId, null, null);
			if(invoicedetails!=null && invoicedetails.size()>0){
				for(InvoiceDetail invoicedetail:invoicedetails){
					if(invoicedetail.getFee() != null)
						retVal.add(invoicedetail);
					
				}
			}else retVal = null;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return retVal == null ? new ArrayList<InvoiceDetail>() : retVal;
	}
	
	
	@RequestMapping(value = "/getProformaDetails", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<InvoiceDetail> getProformaDetails(@RequestBody Proforma proforma) {
		LOGGER.info("Details request for" + proforma);
		List<InvoiceDetail> retVal = new ArrayList<InvoiceDetail>();
		try {
			retVal = (List) baseService.loadByParentsIds(InvoiceDetail.class, "proforma", proforma.getId(), null, null);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return retVal == null ? new ArrayList<InvoiceDetail>() : retVal;
	}
	
	@RequestMapping(value = "/getProformaViewDetails", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<InvoiceDetail> getProformaViewDetails(@RequestBody ProformaVO proformav) {
		Proforma proforma = (Proforma)baseService.getById(Proforma.class, proformav.getProformaId());
		LOGGER.info("Details request for:" + proforma);
		List<InvoiceDetail> invoicedetails = new ArrayList<InvoiceDetail>();
		List<InvoiceDetail> retVal = new ArrayList<InvoiceDetail>();
		try {
			invoicedetails = (List) baseService.loadByParentsIds(InvoiceDetail.class, "proforma", proforma.getId(), null, null);
			if(invoicedetails.size()>0 && invoicedetails!=null){
				for(InvoiceDetail iv: invoicedetails){
					if(iv.getSubject()!=null)
						retVal.add(iv);
				}
			}
			else retVal = null;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return retVal == null ? new ArrayList<InvoiceDetail>() : retVal;
	}

	@RequestMapping(value = "/getProformaViewDetailsFees", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody List<InvoiceDetail> getProformaViewDetailsFees(@RequestBody ProformaVO proformav) {
		Proforma proforma =(Proforma) baseService.getById(Proforma.class, proformav.getProformaId());
		LOGGER.info("Fees request for:" + proforma);
		List<InvoiceDetail> invoicedetails = new ArrayList<InvoiceDetail>();
		List<InvoiceDetail> retVal = new ArrayList<InvoiceDetail>();
		try {
			invoicedetails = (List) baseService.loadByParentsIds(InvoiceDetail.class, "proforma", proforma.getId(), null, null);
			if(invoicedetails != null &&  invoicedetails.size()>0){
				for(InvoiceDetail invoicedetail:invoicedetails){
					if(invoicedetail.getFee() != null)
						retVal.add(invoicedetail);
				}
			}else retVal = null;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return retVal == null ? new ArrayList<InvoiceDetail>() : retVal;
	}
}