/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.esoft.grh.dao.impl;

import java.util.List;

import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.orm.hibernate5.support.HibernateDaoSupport;
import org.springframework.stereotype.Repository;

import com.esoft.grh.dao.AvantageDao;
import com.esoft.model.grh.Avantage;
import java.util.ArrayList;

/**
 *
 * @author kpizia
 */
@Repository("avantageDao")
@Scope("singleton")
public class AvantageDaoImpl extends HibernateDaoSupport implements AvantageDao {

//    @Autowired
//    private NamedParameterJdbcTemplate namedParameterJdbcTemplate;
    
    @Autowired
    public AvantageDaoImpl(SessionFactory sessionFactory) {
        super.setSessionFactory(sessionFactory);
    }

    @Override
    public List<Avantage> getAvantageByTypeCode(String code) {
        List<Avantage> avantages = new ArrayList<>();
        try {

        	avantages =(List) getHibernateTemplate().find("from Avantage a Where a.avantageType.key=?",new Object[] {code});

        } catch (Exception e) {
            e.printStackTrace();
        }
        return avantages;
    }

}
