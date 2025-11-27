package com.esoft.soutenance.service;

import java.util.List;

import com.esoft.model.soutenance.DemandeSoutenance;

public interface DemandeSoutenanceService {
	
	public List<DemandeSoutenance> listDemandeByStudent(Long id);

	public List<DemandeSoutenance> listDemandeByStudentEndParcours(Long id,String parcour);
}
