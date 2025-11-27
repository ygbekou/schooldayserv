/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.esoft.grh.dao.impl;

import com.esoft.grh.dao.PayParameterTypeDao;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.orm.hibernate5.support.HibernateDaoSupport;
import org.springframework.stereotype.Repository;

/**
 *
 * @author kpizia
 */
//@Repository("paySlipAvantageValueDao")
//@Scope("singleton")
public class PaySlipAvantageValueDaoImpl extends HibernateDaoSupport implements PayParameterTypeDao{
//    @Autowired
//    private NamedParameterJdbcTemplate namedParameterJdbcTemplate;

//    @Autowired
    public PaySlipAvantageValueDaoImpl(SessionFactory sessionFactory) {
        setSessionFactory(sessionFactory);
    }
}
