/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.esoft.grh.service;

import java.util.List;

import com.esoft.grh.dao.*;
import com.esoft.model.grh.Employee;
import com.esoft.model.grh.EmployeeDocument;
import com.esoft.model.grh.LetterContentVo;
import com.esoft.model.grh.PaiementMode;
import com.esoft.model.grh.PaySlip;
import com.esoft.model.grh.PaySlipHisory;
import com.esoft.model.grh.Periode;

/**
 *
 * @author kpizia
 */

public interface EmployeeService {
	PaySlip calculateEmployePaySlip(Employee employee,Periode periode, PaySlip paySlip);

	public PaySlipHisory updateCalculateAllEmployeePaySlipAndReturnPaySlipHistory(PaySlipHisory paySlipHistory);
	
	List<PaySlip> calculateAllEmployeePaySlip(Periode periode);
	List<PaySlip> calculateAllEmployeePaySlip(Periode periode, PaiementMode paiementMode);
	PaySlipHisory calculateAllEmployeePaySlipAndReturnPaySlipHistory(Periode periode, PaiementMode paiementMode);
//	public List<Employee> findActiveServiceProvider() ;
	public List<EmployeeDocument> getAnotherEmployeeDocument(Long employeeId);
	
	/* 10/11/2020 - Adébayor */
	public PaySlipHisory createAllEmployeePaySlipAndReturnPaySlipHistory(PaySlipHisory paySlipHistory);
	
	// 07/09/2021 - @Adébayor
	public PaySlipHisory updateCalculateAllEmployeePaySlipAndReturnPaySlipHistoryByDeleteAndCreate(PaySlipHisory paySlipHistory);

}
