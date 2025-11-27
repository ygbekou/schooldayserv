/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.esoft.grh.service;

import java.util.List;
import java.util.Map;

import com.esoft.model.grh.AvantageType;
import com.esoft.model.grh.AvantageValue;
import com.esoft.model.grh.Employee;

/**
 *
 * @author kpizia
 */

public interface AvantageValueService{
    
	public List<AvantageValue> findActiveAvantageValueByEmploye(Employee employee);
	public List<AvantageValue> findActiveAvantageValueByEmploye(String employeeMatricule);
	public Map<AvantageType, List<AvantageValue>> findActiveEmployeAvantageValueByType(Employee employee);
}
