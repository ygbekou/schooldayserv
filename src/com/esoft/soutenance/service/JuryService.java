package com.esoft.soutenance.service;

import java.util.List;

import com.esoft.model.soutenance.Jury;

public interface JuryService {
	
	public List<Jury> listBySoutennaceStudent(Long id);


}
