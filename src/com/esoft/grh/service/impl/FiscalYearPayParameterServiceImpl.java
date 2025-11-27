package com.esoft.grh.service.impl;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.esoft.grh.dao.FiscalYearPayParameterDao;
import com.esoft.grh.service.FiscalYearPayParameterService;
import com.esoft.model.grh.FiscalYearPayParameter;




@Service(value = "fiscalYearPayParameterService")
public class FiscalYearPayParameterServiceImpl implements FiscalYearPayParameterService{
	@Autowired
	@Qualifier(value = "fiscalYearPayParameterDao")
	private FiscalYearPayParameterDao dao;

	@Override
	public FiscalYearPayParameter getFiscalYearPayParameter(String code) {
		return this.dao.getFiscalYearPayParameter(code);
	}

}
