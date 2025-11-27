package com.esoft.grh.dao;

import com.esoft.model.grh.HourlyCost;

public interface HourlyCostDao {
	 public HourlyCost getHourlyCostByTypeByLevelByTimeSheetEntryType(String type,String level,Long timeSheetEntryTypeId);

}
