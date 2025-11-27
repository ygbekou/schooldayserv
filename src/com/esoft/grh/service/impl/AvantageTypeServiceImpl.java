package com.esoft.grh.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.esoft.grh.dao.impl.AvantageTypeDaoImpl;
import com.esoft.grh.service.AvantageTypeService;
import com.esoft.model.grh.AvantageType;

@Service(value = "avantageTypeService")
public class AvantageTypeServiceImpl implements AvantageTypeService{
	@Autowired
    @Qualifier(value = "avantageTypeDao")
    private AvantageTypeDaoImpl dao;
    
    @Override
    public AvantageType getAvantageTypeByCode(String code){
    	return this.dao.getAvantageTypeByCode(code);
    }

}
