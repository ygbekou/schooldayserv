package com.esoft.soutenance.dao;

import java.util.List;

import com.esoft.model.soutenance.Jury;


public interface JuryDao {
	
	public List<Jury> listJuryBySoutenance(Long id);
	
}
