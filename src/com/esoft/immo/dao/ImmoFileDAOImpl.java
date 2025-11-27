package com.esoft.immo.dao;

import java.util.List;

import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.orm.hibernate5.support.HibernateDaoSupport;
import org.springframework.stereotype.Repository;


@Repository("immoFileDao")
@Scope("singleton")
public class ImmoFileDAOImpl extends HibernateDaoSupport implements ImmoFileDAO {

	@Autowired
    public ImmoFileDAOImpl(SessionFactory sessionFactory) {
        super.setSessionFactory(sessionFactory);
    }

	@Override
	public List<Object> getNotAssignatedFile() {
		List<Object> files=null;
		try {
			files=(List) getHibernateTemplate().find("from ImmobilizationFile i  Where i.id not in (select a.file from Assignement a )");
		} catch (Exception e) {
//			e.printStackTrace();
			System.out.println(" not assignement file error "+e.getMessage());
		}
		
		return files;
	}
}
