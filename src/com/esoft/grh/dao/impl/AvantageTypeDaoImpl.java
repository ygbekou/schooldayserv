/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.esoft.grh.dao.impl;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.orm.hibernate5.support.HibernateDaoSupport;
import org.springframework.stereotype.Repository;

import com.esoft.grh.dao.AvantageTypeDao;
import com.esoft.model.grh.AvantageType;

/**
 *
 * @author kpizia
 */
@Repository("avantageTypeDao")
@Scope("singleton")
public class AvantageTypeDaoImpl extends HibernateDaoSupport implements AvantageTypeDao{
    @Autowired
    private NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    @Autowired
    public AvantageTypeDaoImpl(SessionFactory sessionFactory) {
        setSessionFactory(sessionFactory);
    }
    
    public AvantageTypeDaoImpl() {
	}
    
    public AvantageType getAvantageTypeByCode(String code){
    	List<AvantageType> avantagetypes=new ArrayList<>();
    	AvantageType avantagetype=null;
		try {
			avantagetypes =(List) getHibernateTemplate().find("from AvantageType at Where at.code? and av.status=1",new Object[] {code});
		    return avantagetypes.get(0);
		} catch (Exception e) {
			System.out.println(" getAvantageTypeByCode error "+e.getMessage());
		}
		return null;
    }
}
