package com.esoft.soutenance.dao;

import java.util.List;

import com.esoft.model.soutenance.DemandeSoutenance;


public interface DemandeSoutenanceDao {
	
	public List<DemandeSoutenance> listDemandeByStudent(Long id);
	
}
