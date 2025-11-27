/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.esoft.grh.dao;

import java.util.List;

import com.esoft.model.grh.AvantageValue;
import com.esoft.model.grh.Employee;
import com.esoft.model.grh.EmployeeDocument;
import com.esoft.model.grh.PaySlip;
import com.esoft.model.grh.Periode;

/**
 *
 * @author kpizia
 */

public interface EmployeeDao {
	public List<Employee> findActiveEmployees();
	public List<AvantageValue> findActiveEmployeesAvantageValue(Long employeeId);
	public List<Employee> findActiveServiceProvider() ;
	public List<Employee> findNewActiveEmployeesPeriode(Periode periode);
	public List<EmployeeDocument> getAnotherEmployeeDocument(Long employeeId);

	public List<Employee> findAllActiveEmployeesAndServiceProvider();
}
