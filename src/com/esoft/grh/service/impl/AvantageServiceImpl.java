/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.esoft.grh.service.impl;

import com.esoft.grh.dao.impl.AvantageDaoImpl;
import com.esoft.grh.service.AvantageService;
import com.esoft.model.grh.Avantage;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

/**
 *
 * @author kpizia
 */
@Service("avantageService")
public class AvantageServiceImpl implements AvantageService{

    @Autowired
    @Qualifier(value = "avantageDao")
    private AvantageDaoImpl dao;
    
    public List<Avantage> getAvantageByTypeCode(String code){
    	return this.dao.getAvantageByTypeCode(code);
    }
    
}
