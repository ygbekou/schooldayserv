package com.esoft.grh.restservice;

import java.util.List;

import javax.servlet.ServletContext;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.esoft.model.grh.PaiementMode;
import com.esoft.model.grh.PaySlipHisory;
import com.esoft.model.grh.Periode;
import com.esoft.service.BaseService;

@RestController
@RequestMapping("/service/paySlipHistory")
public class PaySlipHisoryRestService {
	 private static final Logger LOGGER = Logger.getLogger(PaySlipHisoryRestService.class);

	    @Autowired
	    BaseService baseService;
	    @Autowired
	    ServletContext context;
	    
	    @RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	    public @ResponseBody
	    PaySlipHisory save(@RequestBody PaySlipHisory paySlipHisory) {
	        LOGGER.info("Saving PaySlip Hisory:" + paySlipHisory);
	        try {
//	        	Periode periode=paySlipHisory.getPeriode();
//	        	PaiementMode paiementMode=paySlipHisory.getPaiementMode();
	            baseService.save(paySlipHisory);
	            LOGGER.info("PaySlipHisory saved:" + paySlipHisory);
	        } catch (Exception e) {
	            e.printStackTrace();
	        } finally {
	            return paySlipHisory;
	        }
	    }

	    @RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	    public @ResponseBody
	    String delete(@RequestBody PaySlipHisory paySlipHisory) {
	        LOGGER.info("Deleting PaySlip Hisory:" + paySlipHisory);
	        String ret = "Success";
	        try {
	            baseService.delete(paySlipHisory);
	            LOGGER.info("PaySlipHisory deleted");
	        } catch (Exception e) {
	            e.printStackTrace();
	            ret = "Failure";
	        } finally {
	            return ret;
	        }
	    }

	    @RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	    public @ResponseBody
	    List<PaySlipHisory> getAll() {
	        LOGGER.info("PaySlipHisory list Requested");
	        List<PaySlipHisory> retList = (List) baseService.loadAll(PaySlipHisory.class);
	        return retList;
	    }

	    @RequestMapping(value = "/getAllOrderByPeriodeStartDateDesc", method = RequestMethod.GET, headers = "Accept=application/json")
	    public @ResponseBody
	    List<PaySlipHisory> getAllOrderByPeriodeStartDateDesc() {
	        LOGGER.info("PaySlipHisory list Requested");
	        List<PaySlipHisory> retList = (List) baseService.loadAllOrderByDateColumnDesc(PaySlipHisory.class, "payDate");
	        return retList;
	    }

	    @RequestMapping(value = "/getAllOrderByPeriodeStartDateAsc", method = RequestMethod.GET, headers = "Accept=application/json")
	    public @ResponseBody
	    List<PaySlipHisory> getAllOrderByPeriodeStartDateAsc() {
	        LOGGER.info("PaySlipHisory list Requested");
	        List<PaySlipHisory> retList = (List) baseService.loadAllOrderByDateColumnAsc(PaySlipHisory.class, "payDate");
	        return retList;
	    }
}
