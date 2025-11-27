package com.esoft.immo.restservice;

import java.util.List;

import javax.servlet.ServletContext;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.esoft.model.immo.AccountingAccount;
import com.esoft.service.BaseService;

@RestController
@RequestMapping("/service/immobilisation/accountingAccount")
public class AccountingAccountRestService {
	private static final Logger LOGGER = Logger.getLogger(AccountingAccountRestService.class);
	
	@Autowired
    BaseService baseService;
    
    @Autowired
    ServletContext context;
    
    @RequestMapping(value = "/save", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody AccountingAccount save(@RequestBody AccountingAccount accountingAccount) {
		LOGGER.info("Saving AccountingAccount:" + accountingAccount); 
		try {
			baseService.save(accountingAccount);
			LOGGER.info("AccountingAccount saved:" + accountingAccount);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			return accountingAccount;
		}
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST, headers = "Accept=application/json")
	public @ResponseBody String delete(@RequestBody AccountingAccount accountingAccount) {
		LOGGER.info("Deleting AccountingAccount:" + accountingAccount);
		String ret = "Success";
		try {
			baseService.delete(accountingAccount);
			LOGGER.info("AccountingAccount deleted");
		} catch (Exception e) {
			e.printStackTrace();
			ret = "Failure";
		} finally {
			return ret;
		}
	}
	
	@RequestMapping(value = "/getAll", method = RequestMethod.GET, headers = "Accept=application/json")
	public @ResponseBody List<AccountingAccount> getAll() {
		LOGGER.info("AccountingAccount list Requested");
		List<AccountingAccount> retList =(List) baseService.loadAll(AccountingAccount.class); 
		return retList;
	}
	
}
