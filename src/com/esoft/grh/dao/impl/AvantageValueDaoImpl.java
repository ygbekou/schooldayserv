/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.esoft.grh.dao.impl;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Query;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.orm.hibernate5.support.HibernateDaoSupport;
import org.springframework.stereotype.Repository;

import com.esoft.grh.dao.AvantageDao;
import com.esoft.grh.dao.AvantageValueDao;
import com.esoft.model.grh.Avantage;
import com.esoft.model.grh.AvantageType;
import com.esoft.model.grh.AvantageValue;
import com.esoft.model.grh.Employee;

/**
 *
 * @author kpizia
 */
@Repository("avantageValueDao")
@Scope("singleton")
public class AvantageValueDaoImpl extends HibernateDaoSupport implements AvantageValueDao{
//    @Autowired
//    private NamedParameterJdbcTemplate namedParameterJdbcTemplate;
    
	@Autowired
    public AvantageValueDaoImpl(SessionFactory sessionFactory) {
        super.setSessionFactory(sessionFactory);
    }
	
	@Override
	public List<AvantageValue> findActiveAvantageValueByEmploye(Employee employee){
		List<AvantageValue> avantageValues=new ArrayList<>();
		try {
			avantageValues =(List) getHibernateTemplate().find("from AvantageValue av Where av.payDetail.employee.matricule=? and av.status=1",new Object[] {employee.getMatricule()});
		} catch (Exception e) {
			// TODO: handle exception
		}
		System.out.println("Liste avantages"+avantageValues);
		return avantageValues;
	}
	
	
	public List<AvantageValue> findActiveAvantageValueByEmploye(String employeeMatricule){
		List<AvantageValue> avantageValues=new ArrayList<>();
		try {
			avantageValues =(List) getHibernateTemplate().find("from AvantageValue av Where av.payDetail.employee.matricule=? and av.status=1",new Object[] {employeeMatricule});
		} catch (Exception e) {
			// TODO: handle exception
		}
		return avantageValues;
	}

	public List<AvantageValue> findEmployeeAvantageValuesByAvantageType(AvantageType avantageType,Employee employee){
		List<AvantageValue> avantageValues=new ArrayList<>();
		try {
			avantageValues =(List) getHibernateTemplate().find("from AvantageValue av Where av.avantage.avantageType.key=? and av.payDetail.employee.matricule=?",new Object[] {avantageType.getKey(),employee.getMatricule()});
		} catch (Exception e) {
			// TODO: handle exception
		}
		return avantageValues;
	}
	
//	public Double totalPrimeByEmploye(Employee employee) {
//		String hql = "select sum(name) from AvantageValue av Where av.avantage.avantageType.key=? and av.payDetail.employee.matricule=?";
//		 
//		Query query = session.createQuery(hql);
//		List listResult = query.list();
//		Number number = (Number) listResult.get(0);
//		System.out.println(number.intValue());
//	}
//	public Double totalIndemnityByEmploye(Employee employee) {
//		
//	}
//	public Double totalTaxableIndemnityByEmploye(Employee employee) {
//		
//	}
      
}
