package com.esoft.grh.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.esoft.grh.dao.impl.HourlyCostDaoImpl;
import com.esoft.grh.service.HourlyCostService;
import com.esoft.model.grh.HourlyCost;
import com.esoft.service.BaseService;

@Service("hourlyCostService")
public class HourlyCostServiceImpl implements HourlyCostService{
	    @Autowired
	    @Qualifier(value = "hourlyCostDao")
	    private HourlyCostDaoImpl dao;
	    
	    @Autowired
	    BaseService baseService;

		@Override
		public HourlyCost getHourlyCostByTypeByLevelByTimeSheetEntryType(String type, String level,
				Long timeSheetEntryTypeId) {
			return dao.getHourlyCostByTypeByLevelByTimeSheetEntryType(type, level, timeSheetEntryTypeId);
		}

		@Override
		public HourlyCost save(HourlyCost hourlyCost) {
			try {
				HourlyCost hourlyCost2 = this.getHourlyCostByTypeByLevelByTimeSheetEntryType(hourlyCost.getTeacherType().toString(), hourlyCost.getLevel().toString(),
						hourlyCost.getTimeSheetEntryType().getId());
				if(hourlyCost2==null) {
					baseService.save(hourlyCost);
				}
				return hourlyCost;
			} catch (Exception e) {
				System.out.println(" Hourly Cost Save error "+e.getMessage());
			}
					
			return null;
		}    
			    
}
