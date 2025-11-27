/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.esoft.grh.dao;


import com.esoft.model.grh.AvantageType;
import com.esoft.model.grh.AvantageValue;
import com.esoft.model.grh.Employee;

import java.util.List;



/**		
 *
 * @author kpizia
 */

public interface AvantageValueDao{
    
	public List<AvantageValue> findActiveAvantageValueByEmploye(Employee employee);
	public List<AvantageValue> findActiveAvantageValueByEmploye(String employeeMatricule);
	public List<AvantageValue> findEmployeeAvantageValuesByAvantageType(AvantageType avantageType,Employee employee);
//	public Double totalPrimeByEmploye(Employee employee);
//	public Double totalIndemnityByEmploye(Employee employee);
//	public Double totalTaxableIndemnityByEmploye(Employee employee);
}
