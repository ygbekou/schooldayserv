package com.esoft.soutenance.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.esoft.model.soutenance.DemandeSoutenance;
import com.esoft.soutenance.dao.DemandeSoutenanceDaoImpl;

@Service("demandeSoutenanceService")
public class DemandeSoutenanceServiceImpl implements DemandeSoutenanceService {

	@Autowired
    @Qualifier(value = "demandeSoutenanceDao")
	private DemandeSoutenanceDaoImpl demandeSoutenanceDaoImpl;


	@Override
	public List<DemandeSoutenance> listDemandeByStudent(Long id) {
		
		return demandeSoutenanceDaoImpl.listDemandeByStudent(id);
	}


	@Override
	public List<DemandeSoutenance> listDemandeByStudentEndParcours(Long id, String parcour) {
		// TODO Auto-generated method stub
		return demandeSoutenanceDaoImpl.listDemandeByStudentAndParcours(id,parcour);
	};
	

}
