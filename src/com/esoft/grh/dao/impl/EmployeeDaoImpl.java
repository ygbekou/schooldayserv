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

import com.esoft.grh.dao.EmployeeDao;
import com.esoft.model.grh.AvantageValue;
import com.esoft.model.grh.Employee;
import com.esoft.model.grh.EmployeeDocument;
import com.esoft.model.grh.Periode;

/**
 *
 * @author kpizia
 */
@Repository("employeeDao")
@Scope("singleton")
public class EmployeeDaoImpl extends HibernateDaoSupport implements EmployeeDao{

//    @Autowired
//    private NamedParameterJdbcTemplate namedParameterJdbcTemplate;
	   
	@Autowired
    public EmployeeDaoImpl(SessionFactory sessionFactory) {
        setSessionFactory(sessionFactory);
    }

	@Override
	public List<Employee> findAllActiveEmployeesAndServiceProvider() {
		List<Employee> employees=new ArrayList<>();
		try {
			employees =(List) getHibernateTemplate().find("from Employee emp Where emp.status=1");
		} catch (Exception e) {
			// TODO: handle exception
		}
		return employees;
	}

	@Override
	public List<Employee> findActiveEmployees() {
		List<Employee> employees=new ArrayList<>();
		try {
			employees =(List) getHibernateTemplate().find("from Employee emp Where emp.status=1 AND emp.employeeType not in ('STAGIAIRE','CONTRACTUEL') ");
		} catch (Exception e) {
			// TODO: handle exception
		}
		return employees;
	}
	
	public List<Employee> findActiveServiceProvider() {
		List<Employee> employees=new ArrayList<>();
		try {
			employees =(List) getHibernateTemplate().find("from Employee emp Where emp.status=1 AND emp.employeeType in ('STAGIAIRE','CONTRACTUEL') ");
		} catch (Exception e) {
			// TODO: handle exception
		}
		return employees;
	}
	
	/* Mise à jour de la paie d'une période - Recupération de la liste des employés actifs qui n'étaient pas pris en compte avant */
	public List<Employee> findNewActiveEmployeesPeriode(Periode periode) {
		List<Employee> employees=new ArrayList<>();
		try {
			employees =(List) getHibernateTemplate().find("FROM EMPLOYEE E " + 
					"WHERE E.STATUS = 1 " + 
					"AND " + 
					"NOT EXISTS (SELECT PS.EMPLOYEE_ID FROM PAY_SLIP PS WHERE PS.EMPLOYEE_ID = E.EMPLOYEE_ID AND PS.PERIODE_ID=?)",new Object[] {periode.getId()});
		} catch (Exception e) {
			// TODO: handle exception
		}
		return employees;
	}
	
	@Override
	public List<AvantageValue> findActiveEmployeesAvantageValue(Long employeeId) {
		List<AvantageValue> avantageValues=new ArrayList<>();
		try {
			avantageValues =(List) getHibernateTemplate().find("from AvantageValue av, Employee emp, PayDetail pd Where av.id=pd.id AND emp.id=pd.id AND emp.id=? AND emp.status=1",new Object[] {employeeId});
		} catch (Exception e) {
			// TODO: handle exception
		}
		return avantageValues;
	}
	
	@Override
	public List<EmployeeDocument> getAnotherEmployeeDocument(Long employeeId) {
		List<EmployeeDocument> employeeAnotherDocuments = new ArrayList<>();
		try {
			employeeAnotherDocuments =(List) getHibernateTemplate().find("from EmployeeDocument emp Where emp.anotherDocument=1 AND emp.id = ?",new Object[] {employeeId});
		} catch (Exception e) {
			// TODO: handle exception
		}
		return employeeAnotherDocuments;
	}
	
	
}
