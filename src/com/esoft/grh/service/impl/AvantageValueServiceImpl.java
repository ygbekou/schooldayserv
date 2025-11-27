/**
 * 
 */
package com.esoft.grh.service.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.esoft.grh.dao.AvantageTypeDao;
import com.esoft.grh.dao.AvantageValueDao;
import com.esoft.grh.service.AvantageValueService;
import com.esoft.model.grh.AvantageType;
import com.esoft.model.grh.AvantageValue;
import com.esoft.model.grh.Employee;
import com.esoft.service.BaseService;

/**
*
* @author kpizia
*/
@Service("avantageValueService")
public class AvantageValueServiceImpl implements AvantageValueService{
	
	@Autowired
    @Qualifier(value = "avantageValueDao")
    private AvantageValueDao dao;
	
//	@Autowired
//    @Qualifier(value = "avantageTypeDao")
//    private AvantageTypeDao avantageTypeDao;
	
	@Autowired
    BaseService baseService;

	@Override
	public List<AvantageValue> findActiveAvantageValueByEmploye(Employee employee) {
		
		return dao.findActiveAvantageValueByEmploye(employee);
	}

	@Override
	public List<AvantageValue> findActiveAvantageValueByEmploye(String employeeMatricule) {
		return dao.findActiveAvantageValueByEmploye(employeeMatricule);
	}

	@Override
	public Map<AvantageType, List<AvantageValue>> findActiveEmployeAvantageValueByType(Employee employee) {
		List<AvantageValue> avantageValues=this.findActiveAvantageValueByEmploye(employee);
//		List<AvantageType> avantageTypes=avantageTypeDao.findAll();
		List<AvantageType> avantageTypes=(List) baseService.loadAll(AvantageType.class);
		
		Map<AvantageType, List<AvantageValue>> map= new HashMap<AvantageType, List<AvantageValue>>();
		List<AvantageValue> avantageValuesTemp;
		for (AvantageType avantageType : avantageTypes) {
			avantageValuesTemp=new ArrayList<AvantageValue>();
			avantageValuesTemp=dao.findEmployeeAvantageValuesByAvantageType(avantageType, employee);
			if(!avantageValues.isEmpty()) map.put(avantageType, avantageValuesTemp);
		}
		
		return map;
	}
	
//	public Map<AvantageType, List<AvantageValue>> findActiveEmployeAvantageValueByType(Employee employee) {
//		List<AvantageValue> avantageValues=this.findActiveAvantageValueByEmploye(employee);
//		List<AvantageType> avantageTypes=avantageTypeDao.findAll();
//		Map<AvantageType, List<AvantageValue>> map= new HashMap<AvantageType, List<AvantageValue>>();
//		List<AvantageValue> avantageValuesTemp;
//		for (AvantageType avantageType : avantageTypes) {
//			avantageValuesTemp=new ArrayList<AvantageValue>();
//			for (AvantageValue avantageValue : avantageValues) {
//			    if(avantageType.getKey()==avantageValue.getAvantage().getAvantageType().getKey())	{
//			    	avantageValuesTemp.add(avantageValue);
//			    }
//			}
//			if(!avantageValues.isEmpty()) map.put(avantageType, avantageValuesTemp);
//		}
//		
//		return map;
//	}
	
	
}
