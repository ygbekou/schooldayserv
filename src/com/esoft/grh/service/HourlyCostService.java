package com.esoft.grh.service;

import java.util.List;

import com.esoft.model.grh.HourlyCost;

public interface HourlyCostService {
	
    public HourlyCost getHourlyCostByTypeByLevelByTimeSheetEntryType(String type,String level,Long timeSheetEntryTypeId);
    public HourlyCost save(HourlyCost hourlyCost);
}
