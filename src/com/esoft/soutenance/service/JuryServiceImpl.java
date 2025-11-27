package com.esoft.soutenance.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.esoft.model.soutenance.Jury;
import com.esoft.soutenance.dao.JuryDaoImpl;


@Service("juryService")
public class JuryServiceImpl implements JuryService {

	@Autowired
    @Qualifier(value = "juryDao")
	private JuryDaoImpl juryDaoImpl;

	@Override
	public List<Jury> listBySoutennaceStudent(Long id) {
		
		return juryDaoImpl.listJuryBySoutenance(id);
	}

	



}
