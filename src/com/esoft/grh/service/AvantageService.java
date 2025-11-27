/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.esoft.grh.service;

import java.util.List;

import com.esoft.model.grh.Avantage;

/**
 *
 * @author kpizia
 */

public interface AvantageService {
	
    public List<Avantage> getAvantageByTypeCode(String code);
    
    
}
