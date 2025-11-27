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
import org.springframework.orm.hibernate5.support.HibernateDaoSupport;
import org.springframework.stereotype.Repository;

import com.esoft.grh.dao.FiscalYearPayParameterDao;
import com.esoft.model.grh.FiscalYearPayParameter;


/**
 *
 * @author kpizia
 */
@Repository("fiscalYearPayParameterDao")
@Scope("singleton")
public class FiscalYearPayParameterDaoImpl extends HibernateDaoSupport implements FiscalYearPayParameterDao{
    
	@Autowired
	public FiscalYearPayParameterDaoImpl(SessionFactory sessionFactory) {
		setSessionFactory(sessionFactory);
	}
	
	@Override
    public FiscalYearPayParameter getFiscalYearPayParameter(String code) {
        List<FiscalYearPayParameter> fiscalYearPayParameter = new ArrayList<>();
        try {

        	fiscalYearPayParameter =(List) getHibernateTemplate().find("from FiscalYearPayParameter fp Where fp.payParameter.key=?",new Object[] {code});
        	if(fiscalYearPayParameter!=null)
        		return fiscalYearPayParameter.get(0);
        	else return null;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
