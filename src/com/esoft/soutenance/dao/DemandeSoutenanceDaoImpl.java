package com.esoft.soutenance.dao;

import java.util.List;

import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.orm.hibernate5.support.HibernateDaoSupport;
import org.springframework.stereotype.Repository;

import com.esoft.model.soutenance.DemandeSoutenance;

@Repository("demandeSoutenanceDao")
@Scope("singleton")
public class DemandeSoutenanceDaoImpl extends HibernateDaoSupport implements DemandeSoutenanceDao {

	
	@Autowired
	public DemandeSoutenanceDaoImpl(SessionFactory sessionFactory) {
        super.setSessionFactory(sessionFactory);
    }

	
	@SuppressWarnings("unchecked")
	@Override
	public List<DemandeSoutenance> listDemandeByStudent(Long id) {
		List<DemandeSoutenance> files = null;
		try {
		    files = (List<DemandeSoutenance>) getHibernateTemplate().find("from DemandeSoutenance d where d.user.id = ?", id);
		} catch (Exception e) {
		    System.out.println("Error retrieving files: " + e.getMessage());
		}
		
		return files;
	}


	public List<DemandeSoutenance> listDemandeByStudentAndParcours(Long id, String parcour) {
		List<DemandeSoutenance> files = null;
		try {
		    files = (List<DemandeSoutenance>) getHibernateTemplate().find("from DemandeSoutenance d where d.user.id = ? and d.parcours=?", id,parcour);
		} catch (Exception e) {
		    System.out.println("Error retrieving files: " + e.getMessage());
		}
		
		return files;
	}

}
