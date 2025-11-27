package com.esoft.soutenance.dao;

import java.util.List;

import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.orm.hibernate5.support.HibernateDaoSupport;
import org.springframework.stereotype.Repository;

import com.esoft.model.soutenance.Jury;

@Repository("juryDao")
@Scope("singleton")
public class JuryDaoImpl extends HibernateDaoSupport implements JuryDao {

	
	@Autowired
	public JuryDaoImpl(SessionFactory sessionFactory) {
        super.setSessionFactory(sessionFactory);
    }

	
	@SuppressWarnings("unchecked")
	@Override
	public List<Jury> listJuryBySoutenance(Long id) {
		List<Jury> files = null;
		try {
		    files = (List<Jury>) getHibernateTemplate().find("from Jury j where j.soutenance.id = ?", id);
		} catch (Exception e) {
		    System.out.println("Error retrieving files: " + e.getMessage());
		}
		
		return files;
	}


}
