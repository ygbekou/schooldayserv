/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.esoft.grh.dao.impl;

import org.hibernate.SessionFactory;
import org.springframework.orm.hibernate5.support.HibernateDaoSupport;

import com.esoft.grh.dao.ContractDao;


//@Repository("contractDao")
//@Scope("singleton")
public class ContractDaoImpl extends HibernateDaoSupport implements ContractDao{

//    @Autowired
//    private NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    public ContractDaoImpl(SessionFactory sessionFactory) {
        super.setSessionFactory(sessionFactory);
    }
    
    
    
}
